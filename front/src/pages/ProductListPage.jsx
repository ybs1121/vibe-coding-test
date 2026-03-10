import { useEffect, useState } from 'react';
import { useLocation, useNavigate } from 'react-router-dom';
import { fetchProducts, fetchProductSummary } from '../api/products';
import { FeedbackBanner } from '../components/FeedbackBanner';
import { PageHeader } from '../components/PageHeader';
import { ProductTable } from '../components/ProductTable';
import { StatCard } from '../components/StatCard';

const FILTERS = {
  all: 'all',
  lowStock: 'lowStock',
};

const initialSummary = {
  totalProducts: 0,
  lowStockProducts: 0,
  totalQuantity: 0,
};

export function ProductListPage() {
  const navigate = useNavigate();
  const location = useLocation();
  const [products, setProducts] = useState([]);
  const [summary, setSummary] = useState(initialSummary);
  const [keyword, setKeyword] = useState('');
  const [activeFilter, setActiveFilter] = useState(FILTERS.all);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [notice, setNotice] = useState(location.state?.message || '');

  async function loadProducts(nextKeyword = '', nextFilter = FILTERS.all) {
    const data = await fetchProducts({
      keyword: nextKeyword.trim(),
      lowStockOnly: nextFilter === FILTERS.lowStock,
    });

    setProducts(data);
  }

  async function loadSummary() {
    const data = await fetchProductSummary();
    setSummary(data);
  }

  async function initializePage() {
    setLoading(true);
    setError('');

    try {
      await Promise.all([
        loadProducts('', FILTERS.all),
        loadSummary(),
      ]);
    } catch (loadError) {
      setError(loadError.message);
    } finally {
      setLoading(false);
    }
  }

  useEffect(() => {
    initializePage();
  }, []);

  useEffect(() => {
    if (location.state?.message) {
      window.history.replaceState({}, document.title);
    }
  }, [location.state]);

  async function handleSearch(event) {
    event.preventDefault();
    setLoading(true);
    setNotice('');
    setError('');

    try {
      await loadProducts(keyword, activeFilter);
    } catch (loadError) {
      setError(loadError.message);
    } finally {
      setLoading(false);
    }
  }

  async function handleFilterChange(nextFilter) {
    setActiveFilter(nextFilter);
    setLoading(true);
    setNotice('');
    setError('');

    try {
      await loadProducts(keyword, nextFilter);
    } catch (loadError) {
      setError(loadError.message);
    } finally {
      setLoading(false);
    }
  }

  async function handleReset() {
    setKeyword('');
    setActiveFilter(FILTERS.all);
    setNotice('');
    setLoading(true);
    setError('');

    try {
      await loadProducts('', FILTERS.all);
      await loadSummary();
    } catch (loadError) {
      setError(loadError.message);
    } finally {
      setLoading(false);
    }
  }

  const activeFilterLabel = activeFilter === FILTERS.lowStock ? '재고 부족 상품 목록' : '전체 상품 목록';
  const activeFilterDescription =
    activeFilter === FILTERS.lowStock
      ? '재고 부족 기준에 걸린 상품만 보고 있습니다.'
      : '등록된 전체 상품을 보고 있습니다.';

  return (
    <div className="page-stack">
      <PageHeader
        title="상품 목록"
        description="통계 카드를 눌러 전체 상품 또는 재고 부족 상품 목록으로 바로 전환할 수 있습니다."
        actions={
          <button type="button" className="primary-button" onClick={() => navigate('/products/new')}>
            새 상품 등록
          </button>
        }
      />

      <FeedbackBanner tone="success" message={notice} />
      <FeedbackBanner tone="error" message={error} />

      <section className="stats-grid">
        <StatCard
          label="전체 상품 수"
          value={`${summary.totalProducts}개`}
          helperText="클릭해서 전체 품목 보기"
          active={activeFilter === FILTERS.all}
          onClick={() => handleFilterChange(FILTERS.all)}
        />
        <StatCard
          label="재고 부족 상품"
          value={`${summary.lowStockProducts}개`}
          tone={summary.lowStockProducts ? 'alert' : 'normal'}
          helperText="클릭해서 재고 부족 품목 보기"
          active={activeFilter === FILTERS.lowStock}
          onClick={() => handleFilterChange(FILTERS.lowStock)}
        />
        <StatCard label="전체 재고 수량" value={`${summary.totalQuantity}개`} helperText="현재 등록된 전체 재고 합계" />
      </section>

      <section className="panel search-panel">
        <div className="panel-header compact">
          <div>
            <h3>상품 검색</h3>
            <p>상품명 또는 SKU로 검색할 수 있고, 현재 선택한 목록 필터와 함께 적용됩니다.</p>
          </div>
        </div>

        <form className="toolbar" onSubmit={handleSearch}>
          <input
            value={keyword}
            onChange={(event) => setKeyword(event.target.value)}
            placeholder="예: SHIRT-001 또는 셔츠"
          />
          <button type="submit" className="secondary-button" disabled={loading}>
            검색
          </button>
          <button type="button" className="ghost-button" onClick={handleReset} disabled={loading}>
            초기화
          </button>
        </form>
      </section>

      <section className="panel">
        <div className="panel-header compact">
          <div>
            <h3>{activeFilterLabel}</h3>
            <p>
              {loading
                ? '목록을 불러오는 중입니다.'
                : `${products.length}개의 상품이 표시되고 있습니다. ${activeFilterDescription}`}
            </p>
          </div>
          <div className="filter-chip-wrap">
            <span className={`filter-chip ${activeFilter === FILTERS.lowStock ? 'alert' : 'normal'}`}>
              {activeFilter === FILTERS.lowStock ? '재고 부족 보기' : '전체 보기'}
            </span>
          </div>
        </div>

        {loading ? (
          <div className="loading-state">상품 목록을 불러오는 중입니다...</div>
        ) : (
          <ProductTable products={products} onSelect={(productId) => navigate(`/products/${productId}`)} />
        )}
      </section>
    </div>
  );
}