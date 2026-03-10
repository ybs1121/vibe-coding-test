import { useEffect, useState } from 'react';
import { useNavigate, useParams } from 'react-router-dom';
import {
  adjustStock,
  decreaseStock,
  deleteProduct,
  fetchProduct,
  fetchProductStock,
  fetchStockMovements,
  increaseStock,
  updateProduct,
} from '../api/products';
import { FeedbackBanner } from '../components/FeedbackBanner';
import { MovementList } from '../components/MovementList';
import { PageHeader } from '../components/PageHeader';
import { ProductForm } from '../components/ProductForm';
import { StatCard } from '../components/StatCard';
import { StatusBadge } from '../components/StatusBadge';
import { StockActionForm } from '../components/StockActionForm';

function formatCurrency(value) {
  return new Intl.NumberFormat('ko-KR', {
    style: 'currency',
    currency: 'KRW',
    maximumFractionDigits: 0,
  }).format(value || 0);
}

export function ProductDetailPage() {
  const { productId } = useParams();
  const navigate = useNavigate();
  const [product, setProduct] = useState(null);
  const [stock, setStock] = useState(null);
  const [movements, setMovements] = useState([]);
  const [loading, setLoading] = useState(true);
  const [updateLoading, setUpdateLoading] = useState(false);
  const [stockLoading, setStockLoading] = useState('');
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');

  async function loadDetail({ showLoading = true } = {}) {
    if (showLoading) {
      setLoading(true);
    }

    setError('');

    try {
      const [productData, stockData, movementData] = await Promise.all([
        fetchProduct(productId),
        fetchProductStock(productId),
        fetchStockMovements(productId),
      ]);

      setProduct(productData);
      setStock(stockData);
      setMovements(movementData);
    } catch (loadError) {
      setError(loadError.message);
    } finally {
      if (showLoading) {
        setLoading(false);
      }
    }
  }

  useEffect(() => {
    loadDetail();
  }, [productId]);

  async function handleUpdate(payload) {
    setUpdateLoading(true);
    setError('');
    setSuccess('');

    try {
      await updateProduct(productId, payload);
      await loadDetail({ showLoading: false });
      setSuccess('상품 정보를 수정했습니다.');
    } catch (updateError) {
      setError(updateError.message);
    } finally {
      setUpdateLoading(false);
    }
  }

  async function handleStockAction(type, payload) {
    setStockLoading(type);
    setError('');
    setSuccess('');

    try {
      if (type === 'in') {
        await increaseStock(productId, payload);
      }

      if (type === 'out') {
        await decreaseStock(productId, payload);
      }

      if (type === 'adjust') {
        await adjustStock(productId, payload);
      }

      await loadDetail({ showLoading: false });
      setSuccess('재고 정보를 업데이트했습니다.');
    } catch (stockError) {
      setError(stockError.message);
    } finally {
      setStockLoading('');
    }
  }

  async function handleDelete() {
    const shouldDelete = window.confirm('정말로 이 상품을 삭제할까요?');
    if (!shouldDelete) {
      return;
    }

    try {
      await deleteProduct(productId);
      navigate('/products', {
        state: { message: '상품을 삭제했습니다.' },
      });
    } catch (deleteError) {
      setError(deleteError.message);
    }
  }

  if (loading) {
    return <div className="loading-state">상품 상세 정보를 불러오는 중입니다...</div>;
  }

  if (!product || !stock) {
    return (
      <div className="page-stack">
        <FeedbackBanner tone="error" message={error || '상품 정보를 찾을 수 없습니다.'} />
      </div>
    );
  }

  return (
    <div className="page-stack">
      <PageHeader
        title={product.name}
        description={`${product.category} 카테고리 · SKU ${product.sku}`}
        actions={
          <div className="inline-actions">
            <StatusBadge lowStock={stock.lowStock}>{stock.lowStock ? '재고 부족' : '정상'}</StatusBadge>
            <button type="button" className="ghost-button danger" onClick={handleDelete}>
              상품 삭제
            </button>
          </div>
        }
      />

      <FeedbackBanner tone="success" message={success} />
      <FeedbackBanner tone="error" message={error} />

      <section className="stats-grid detail-stats">
        <StatCard label="현재 재고" value={`${stock.quantity}개`} tone={stock.lowStock ? 'alert' : 'normal'} />
        <StatCard label="재고 부족 기준" value={`${stock.lowStockThreshold}개`} />
        <StatCard label="판매 가격" value={formatCurrency(product.price)} />
      </section>

      <div className="detail-grid">
        <ProductForm
          title="상품 기본 정보 수정"
          description="수량은 아래 재고 처리 영역에서 변경하고, 기본 정보는 여기서 수정합니다."
          submitLabel="상품 정보 저장"
          includeQuantity={false}
          initialValues={{
            name: product.name,
            sku: product.sku,
            category: product.category,
            price: product.price,
            lowStockThreshold: product.lowStockThreshold,
          }}
          loading={updateLoading}
          onSubmit={handleUpdate}
        />

        <section className="panel summary-panel">
          <div className="panel-header compact">
            <div>
              <h3>현재 상태</h3>
              <p>상품 기본 정보와 재고 상태를 빠르게 확인합니다.</p>
            </div>
          </div>

          <dl className="summary-list">
            <div>
              <dt>상품명</dt>
              <dd>{product.name}</dd>
            </div>
            <div>
              <dt>SKU</dt>
              <dd>{product.sku}</dd>
            </div>
            <div>
              <dt>카테고리</dt>
              <dd>{product.category}</dd>
            </div>
            <div>
              <dt>현재 재고</dt>
              <dd>{stock.quantity}개</dd>
            </div>
            <div>
              <dt>재고 상태</dt>
              <dd>{stock.lowStock ? '재고 부족' : '정상'}</dd>
            </div>
          </dl>
        </section>
      </div>

      <section className="stock-grid">
        <StockActionForm type="in" loading={stockLoading === 'in'} onSubmit={(payload) => handleStockAction('in', payload)} />
        <StockActionForm type="out" loading={stockLoading === 'out'} onSubmit={(payload) => handleStockAction('out', payload)} />
        <StockActionForm
          type="adjust"
          loading={stockLoading === 'adjust'}
          onSubmit={(payload) => handleStockAction('adjust', payload)}
        />
      </section>

      <MovementList movements={movements} />
    </div>
  );
}
