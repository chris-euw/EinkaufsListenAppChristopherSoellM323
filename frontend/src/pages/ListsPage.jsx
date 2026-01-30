import { useEffect, useMemo, useState } from "react";
import { api } from "../api/client";
import { logout } from "../auth/auth";

export function ListsPage({ onLogout }) {
  const [lists, setLists] = useState([]);
  const [selectedListId, setSelectedListId] = useState(null);
  const [items, setItems] = useState([]);
  const [newListName, setNewListName] = useState("");
  const [newItemName, setNewItemName] = useState("");
  const [error, setError] = useState("");

  const selectedList = useMemo(
    () => lists.find((l) => l.id === selectedListId) || null,
    [lists, selectedListId]
  );

  async function loadLists() {
    const data = await api("/api/lists");
    setLists(data);
    if (!selectedListId && data.length > 0) setSelectedListId(data[0].id);
  }

  async function loadItems(listId) {
    const data = await api(`/api/lists/${listId}/items`);
    setItems(data);
  }

  useEffect(() => {
    (async () => {
      try {
        setError("");
        await loadLists();
      } catch (e) {
        setError(e.message || "Failed to load lists");
      }
    })();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, []);

  useEffect(() => {
    if (!selectedListId) {
      setItems([]);
      return;
    }
    (async () => {
      try {
        setError("");
        await loadItems(selectedListId);
      } catch (e) {
        setError(e.message || "Failed to load items");
      }
    })();
  }, [selectedListId]);

  async function createList() {
    try {
      setError("");
      const created = await api("/api/lists", {
        method: "POST",
        body: JSON.stringify({ name: newListName }),
      });
      setNewListName("");
      await loadLists();
      setSelectedListId(created.id);
    } catch (e) {
      setError(e.message || "Create list failed");
    }
  }

  async function deleteList(listId) {
    try {
      setError("");
      await api(`/api/lists/${listId}`, { method: "DELETE" });
      setSelectedListId(null);
      await loadLists();
    } catch (e) {
      setError(e.message || "Delete list failed");
    }
  }

  async function addItem() {
    if (!selectedListId) return;
    try {
      setError("");
      await api(`/api/lists/${selectedListId}/items`, {
        method: "POST",
        body: JSON.stringify({ name: newItemName }),
      });
      setNewItemName("");
      await loadItems(selectedListId);
    } catch (e) {
      setError(e.message || "Add item failed");
    }
  }

  async function toggleItem(itemId) {
    try {
      setError("");
      await api(`/api/items/${itemId}/toggle`, { method: "PATCH" });
      if (selectedListId) await loadItems(selectedListId);
    } catch (e) {
      setError(e.message || "Toggle failed");
    }
  }

  async function deleteItem(itemId) {
    try {
      setError("");
      await api(`/api/items/${itemId}`, { method: "DELETE" });
      if (selectedListId) await loadItems(selectedListId);
    } catch (e) {
      setError(e.message || "Delete item failed");
    }
  }

  function doLogout() {
    logout();
    onLogout();
  }

  return (
    <div className="grid">
      <div className="card">
        <div className="row space-between">
          <h2>Lists</h2>
          <button onClick={doLogout}>Logout</button>
        </div>

        <div className="row">
          <input
            placeholder="New list name"
            value={newListName}
            onChange={(e) => setNewListName(e.target.value)}
          />
          <button onClick={createList} disabled={!newListName.trim()}>
            Add
          </button>
        </div>

        <ul className="list">
          {lists.map((l) => (
            <li key={l.id} className="row space-between">
              <button
                className={l.id === selectedListId ? "link active" : "link"}
                onClick={() => setSelectedListId(l.id)}
              >
                {l.name}
              </button>
              <button className="danger" onClick={() => deleteList(l.id)}>
                ✕
              </button>
            </li>
          ))}
        </ul>
      </div>

      <div className="card">
        <h2>Items {selectedList ? `— ${selectedList.name}` : ""}</h2>

        {error && <div className="error">{error}</div>}

        {!selectedListId ? (
          <p className="hint">Create/select a list.</p>
        ) : (
          <>
            <div className="row">
              <input
                placeholder="New item"
                value={newItemName}
                onChange={(e) => setNewItemName(e.target.value)}
              />
              <button onClick={addItem} disabled={!newItemName.trim()}>
                Add
              </button>
            </div>

            <ul className="list">
              {items.map((it) => (
                <li key={it.id} className="row space-between">
                  <label className="row" style={{ gap: 8 }}>
                    <input
                      type="checkbox"
                      checked={it.purchased}
                      onChange={() => toggleItem(it.id)}
                    />
                    <span className={it.purchased ? "done" : ""}>{it.name}</span>
                  </label>
                  <button className="danger" onClick={() => deleteItem(it.id)}>
                    ✕
                  </button>
                </li>
              ))}
            </ul>
          </>
        )}
      </div>
    </div>
  );
}
