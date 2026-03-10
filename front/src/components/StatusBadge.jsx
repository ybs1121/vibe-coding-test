export function StatusBadge({ lowStock, children }) {
  return <span className={`status-badge ${lowStock ? 'alert' : 'normal'}`}>{children}</span>;
}
