export function StatCard({ label, value, tone = 'normal', helperText, onClick, active = false }) {
  const Component = onClick ? 'button' : 'article';

  return (
    <Component
      {...(onClick ? { type: 'button', onClick } : {})}
      className={`stat-card ${tone}${onClick ? ' clickable' : ''}${active ? ' active' : ''}`}
    >
      <span>{label}</span>
      <strong>{value}</strong>
      {helperText ? <small>{helperText}</small> : null}
    </Component>
  );
}