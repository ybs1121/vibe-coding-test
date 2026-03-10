function formatDateTime(value) {
  if (!value) {
    return '-';
  }

  return new Intl.DateTimeFormat('ko-KR', {
    dateStyle: 'medium',
    timeStyle: 'short',
  }).format(new Date(value));
}

function renderMovementQuantity(movement) {
  if (movement.type === 'IN') {
    return `+${movement.quantity}`;
  }

  if (movement.type === 'OUT') {
    return `-${movement.quantity}`;
  }

  if (movement.quantity > 0) {
    return `+${movement.quantity}`;
  }

  return `${movement.quantity}`;
}

function renderMovementLabel(type) {
  if (type === 'IN') {
    return '입고';
  }

  if (type === 'OUT') {
    return '출고';
  }

  return '조정';
}

export function MovementList({ movements }) {
  return (
    <section className="panel">
      <div className="panel-header compact">
        <div>
          <h3>재고 변경 이력</h3>
          <p>최근 기록부터 확인할 수 있습니다.</p>
        </div>
      </div>

      {!movements.length ? (
        <div className="empty-state compact">
          <strong>아직 재고 변경 이력이 없습니다.</strong>
          <p>입고, 출고, 조정을 처리하면 이력이 이곳에 표시됩니다.</p>
        </div>
      ) : (
        <div className="movement-list">
          {movements.map((movement) => (
            <article key={movement.id} className="movement-item">
              <div className="movement-head">
                <span className={`status-badge ${movement.type === 'OUT' ? 'alert' : 'normal'}`}>
                  {renderMovementLabel(movement.type)}
                </span>
                <strong>{renderMovementQuantity(movement)}</strong>
              </div>
              <p>{movement.memo || '메모 없음'}</p>
              <span>{formatDateTime(movement.createdAt)}</span>
            </article>
          ))}
        </div>
      )}
    </section>
  );
}
