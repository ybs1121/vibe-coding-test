import { apiRequest } from './client';

export function fetchProducts({ keyword = '', lowStockOnly = false } = {}) {
  const query = new URLSearchParams();

  if (keyword) {
    query.set('keyword', keyword);
  }

  if (lowStockOnly) {
    query.set('lowStockOnly', 'true');
  }

  const queryString = query.toString();
  return apiRequest(`/api/products${queryString ? `?${queryString}` : ''}`);
}

export function fetchProductSummary() {
  return apiRequest('/api/products/summary');
}

export function fetchProduct(productId) {
  return apiRequest(`/api/products/${productId}`);
}

export function createProduct(payload) {
  return apiRequest('/api/products', {
    method: 'POST',
    body: JSON.stringify(payload),
  });
}

export function updateProduct(productId, payload) {
  return apiRequest(`/api/products/${productId}`, {
    method: 'PUT',
    body: JSON.stringify(payload),
  });
}

export function deleteProduct(productId) {
  return apiRequest(`/api/products/${productId}`, {
    method: 'DELETE',
  });
}

export function fetchProductStock(productId) {
  return apiRequest(`/api/products/${productId}/stock`);
}

export function fetchStockMovements(productId) {
  return apiRequest(`/api/products/${productId}/movements`);
}

export function increaseStock(productId, payload) {
  return apiRequest(`/api/products/${productId}/stock/in`, {
    method: 'POST',
    body: JSON.stringify(payload),
  });
}

export function decreaseStock(productId, payload) {
  return apiRequest(`/api/products/${productId}/stock/out`, {
    method: 'POST',
    body: JSON.stringify(payload),
  });
}

export function adjustStock(productId, payload) {
  return apiRequest(`/api/products/${productId}/stock/adjust`, {
    method: 'POST',
    body: JSON.stringify(payload),
  });
}