import { useState } from "react";
import { isLoggedIn } from "./auth/auth";
import LoginPage from "./pages/LoginPage";
import { ListsPage } from "./pages/ListsPage";
import "./styles.css";

export default function App() {
  const [authed, setAuthed] = useState(() => isLoggedIn());

  return (
    <div className="container">
      <h1>Einkaufs Listen App Christopher</h1>

      {authed ? (
        <ListsPage onLogout={() => setAuthed(false)} />
      ) : (
        <LoginPage onLogin={() => setAuthed(true)} />
      )}
    </div>
  );
  
}
