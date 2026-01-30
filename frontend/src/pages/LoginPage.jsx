import { useState } from "react";
import { login, register } from "../auth/auth";

export default function LoginPage({ onLogin }) {
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [mode, setMode] = useState("login");
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);

  async function onSubmit(e) {
    e.preventDefault();
    setError("");
    setLoading(true);
    try {
      if (mode === "register") await register(username, password);
      await login(username, password);
      onLogin();
    } catch (err) {
      setError(err.message || "Error");
    } finally {
      setLoading(false);
    }
  }

  return (
    <div className="card">
      <div className="row space-between">
        <h2>{mode === "login" ? "Login" : "Register"}</h2>
        <button
          type="button"
          className="link"
          onClick={() => setMode(mode === "login" ? "register" : "login")}
        >
          {mode === "login" ? "Register" : "Back to Login"}
        </button>
      </div>

      <form onSubmit={onSubmit} className="form">
        <label>
          Username
          <input value={username} onChange={(e) => setUsername(e.target.value)} />
        </label>

        <label>
          Password
          <input
            type="password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
          />
        </label>

        {error && <div className="error">{error}</div>}

        <button disabled={loading || !username || !password} type="submit">
          {loading ? "..." : mode === "login" ? "Login" : "Register + Login"}
        </button>
      </form>

      <p className="hint">Tipp: admin/admin</p>
    </div>
  );
}
