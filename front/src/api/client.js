const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || '';

function buildUrl(path) {
  return `${API_BASE_URL}${path}`;
}

function buildErrorMessage(payload, fallbackMessage) {
  if (!payload) {
    return fallbackMessage;
  }

  if (Array.isArray(payload.errors) && payload.errors.length > 0) {
    return payload.errors.map((error) => `${error.field}: ${error.reason}`).join(' / ');
  }

  return payload.message || fallbackMessage;
}

export async function apiRequest(path, options = {}) {
  const response = await fetch(buildUrl(path), {
    headers: {
      'Content-Type': 'application/json',
      ...(options.headers || {}),
    },
    ...options,
  });

  const contentType = response.headers.get('content-type') || '';
  const hasJsonBody = contentType.includes('application/json');
  const payload = hasJsonBody ? await response.json() : null;

  if (!response.ok) {
    throw new Error(buildErrorMessage(payload, '요청 처리 중 오류가 발생했습니다.'));
  }

  return payload;
}
