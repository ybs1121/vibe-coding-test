const emptyValues = {
  name: '',
  sku: '',
  category: '',
  price: '',
  quantity: '0',
  lowStockThreshold: '0',
};

export function ProductForm({
  title,
  description,
  submitLabel,
  initialValues,
  includeQuantity = true,
  loading = false,
  onSubmit,
}) {
  const values = {
    ...emptyValues,
    ...(initialValues || {}),
  };

  async function handleSubmit(event) {
    event.preventDefault();
    const formData = new FormData(event.currentTarget);

    const payload = {
      name: String(formData.get('name') || '').trim(),
      sku: String(formData.get('sku') || '').trim(),
      category: String(formData.get('category') || '').trim(),
      price: Number(formData.get('price')),
      lowStockThreshold: Number(formData.get('lowStockThreshold')),
    };

    if (includeQuantity) {
      payload.quantity = Number(formData.get('quantity'));
    }

    await onSubmit(payload);
  }

  return (
    <section className="panel">
      <div className="panel-header">
        <div>
          <h3>{title}</h3>
          <p>{description}</p>
        </div>
      </div>

      <form className="stack-form" onSubmit={handleSubmit}>
        <div className="form-grid">
          <label>
            <span>상품명</span>
            <input name="name" defaultValue={values.name} placeholder="예: 코튼 셔츠" required maxLength={100} />
          </label>

          <label>
            <span>SKU</span>
            <input name="sku" defaultValue={values.sku} placeholder="예: SHIRT-001" required maxLength={50} />
          </label>

          <label>
            <span>카테고리</span>
            <input name="category" defaultValue={values.category} placeholder="예: TOP" required maxLength={50} />
          </label>

          <label>
            <span>가격</span>
            <input name="price" type="number" min="1" step="1" defaultValue={values.price} required />
          </label>

          {includeQuantity ? (
            <label>
              <span>초기 재고</span>
              <input name="quantity" type="number" min="0" step="1" defaultValue={values.quantity} required />
            </label>
          ) : null}

          <label>
            <span>재고 부족 기준</span>
            <input
              name="lowStockThreshold"
              type="number"
              min="0"
              step="1"
              defaultValue={values.lowStockThreshold}
              required
            />
          </label>
        </div>

        <div className="form-actions">
          <button type="submit" className="primary-button" disabled={loading}>
            {loading ? '처리 중...' : submitLabel}
          </button>
        </div>
      </form>
    </section>
  );
}
