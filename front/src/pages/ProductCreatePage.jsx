import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { createProduct } from '../api/products';
import { FeedbackBanner } from '../components/FeedbackBanner';
import { PageHeader } from '../components/PageHeader';
import { ProductForm } from '../components/ProductForm';

export function ProductCreatePage() {
  const navigate = useNavigate();
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  async function handleCreate(payload) {
    setLoading(true);
    setError('');

    try {
      const created = await createProduct(payload);
      navigate(`/products/${created.id}`);
    } catch (createError) {
      setError(createError.message);
    } finally {
      setLoading(false);
    }
  }

  return (
    <div className="page-stack">
      <PageHeader
        title="상품 등록"
        description="상품 기본 정보와 초기 재고를 입력해 새 상품을 등록합니다."
      />

      <FeedbackBanner tone="error" message={error} />

      <div className="detail-grid single-column">
        <ProductForm
          title="신규 상품 입력"
          description="등록 직후 목록과 상세 화면에서 바로 확인할 수 있습니다."
          submitLabel="상품 등록"
          includeQuantity
          loading={loading}
          onSubmit={handleCreate}
        />

        <section className="panel accent-panel">
          <div className="panel-header compact">
            <div>
              <h3>입력 가이드</h3>
              <p>백엔드 검증 규칙과 맞춰 쉽게 입력할 수 있도록 정리했습니다.</p>
            </div>
          </div>

          <ul className="guide-list">
            <li>SKU는 중복될 수 없고, 저장 시 대문자 기준으로 관리됩니다.</li>
            <li>초기 재고와 재고 부족 기준은 0 이상으로 입력해주세요.</li>
            <li>가격은 0보다 큰 값이어야 합니다.</li>
          </ul>
        </section>
      </div>
    </div>
  );
}
