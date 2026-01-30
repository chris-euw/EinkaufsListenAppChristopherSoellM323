import { isLoggedIn } from "../auth/auth";

export function ProtectedRoute({ children, onUnauthorized }) {
  if (!isLoggedIn()) {
    onUnauthorized?.();
    return null;
  }
  return children;
}