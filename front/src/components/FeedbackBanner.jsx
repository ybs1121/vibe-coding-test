export function FeedbackBanner({ tone = 'info', message }) {
  if (!message) {
    return null;
  }

  return <div className={`feedback-banner ${tone}`}>{message}</div>;
}
