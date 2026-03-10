const actionMeta = {
  in: {
    title: '입고 처리',
    description: '새 재고가 들어왔을 때 수량을 추가합니다.',
    fieldLabel: '입고 수량',
    buttonLabel: '입고 저장',
    fieldName: 'quantity',
  },
  out: {
    title: '출고 처리',
    description: '판매 또는 반출로 재고를 차감합니다.',
    fieldLabel: '출고 수량',
    buttonLabel: '출고 저장',
    fieldName: 'quantity',
  },
  adjust: {
    title: '재고 조정',
    description: '실사 결과에 맞춰 목표 재고 수량으로 맞춥니다.',
    fieldLabel: '조정 후 수량',
    buttonLabel: '조정 저장',
    fieldName: 'targetQuantity',
  },
};

export function StockActionForm({ type, loading = false, onSubmit }) {
  const meta = actionMeta[type];

  async function handleSubmit(event) {
    event.preventDefault();
    const formData = new FormData(event.currentTarget);

    await onSubmit({
      [meta.fieldName]: Number(formData.get(meta.fieldName)),
      memo: String(formData.get('memo') || '').trim(),
    });

    event.currentTarget.reset();
  }

  return (
    <section className="panel small-panel">
      <div className="panel-header compact">
        <div>
          <h3>{meta.title}</h3>
          <p>{meta.description}</p>
        </div>
      </div>

      <form className="stack-form" onSubmit={handleSubmit}>
        <label>
          <span>{meta.fieldLabel}</span>
          <input name={meta.fieldName} type="number" min="0" step="1" required />
        </label>

        <label>
          <span>메모</span>
          <textarea name="memo" rows="3" maxLength={200} placeholder="선택 입력" />
        </label>

        <button type="submit" className="secondary-button" disabled={loading}>
          {loading ? '처리 중...' : meta.buttonLabel}
        </button>
      </form>
    </section>
  );
}
