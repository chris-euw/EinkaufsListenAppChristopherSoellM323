import { api, setToken, clearToken } from "../api/client";

export function isLoggedIn() {
  return !!localStorage.getItem("token");
}

export async function login(username, password) {
  const data = await api("/api/auth/login", {
    method: "POST",
    body: JSON.stringify({ username, password }),
  });
  setToken(data.token);
}

export async function register(username, password) {
  await api("/api/auth/register", {
    method: "POST",
    body: JSON.stringify({ username, password }),
  });
}

export function logout() {
  clearToken();
}
