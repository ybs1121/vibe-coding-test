function formatCurrency(value) {
  return new Intl.NumberFormat('ko-KR', {
    style: 'currency',
    currency: 'KRW',
    maximumFractionDigits: 0,
  }).format(value);
}

function formatDateTime(value) {
  if (!value) {
    return '-';
  }

  return new Intl.DateTimeFormat('ko-KR', {
    dateStyle: 'medium',
    timeStyle: 'short',
  }).format(new Date(value));
}

export function ProductTable({ products, onSelect }) {
  if (!products.length) {
    return (
      <div className="empty-state">
        <strong>표시할 상품이 없습니다.</strong>
        <p>검색어를 바꾸거나 새 상품을 등록해보세요.</p>
      </div>
    );
  }

  return (
    <div className="table-wrap">
      <table className="inventory-table">
        <thead>
          <tr>
            <th>상품명</th>
            <th>SKU</th>
            <th>카테고리</th>
            <th>가격</th>
            <th>재고</th>
            <th>상태</th>
            <th>최근 수정</th>
            <th></th>
          </tr>
        </thead>
        <tbody>
          {products.map((product) => (
            <tr key={product.id}>
              <td>
                <strong>{product.name}</strong>
              </td>
              <td>{product.sku}</td>
              <td>{product.category}</td>
              <td>{formatCurrency(product.price)}</td>
              <td>{product.quantity}</td>
              <td>
                <span className={`status-badge ${product.lowStock ? 'alert' : 'normal'}`}>
                  {product.lowStock ? '재고 부족' : '정상'}
                </span>
              </td>
              <td>{formatDateTime(product.updatedAt)}</td>
              <td>
                <button type="button" className="ghost-button" onClick={() => onSelect(product.id)}>
                  상세 보기
                </button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
