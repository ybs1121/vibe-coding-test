import { NavLink } from 'react-router-dom';

export function AppShell({ children }) {
  return (
    <div className="app-shell">
      <aside className="app-sidebar">
        <div className="brand-block">
          <span className="brand-kicker">Vibe Admin</span>
          <h1>Clothing Inventory</h1>
          <p>재고 현황, 상품 정보, 입출고 기록을 한 화면 흐름으로 관리합니다.</p>
        </div>

        <nav className="sidebar-nav">
          <NavLink to="/products" className={({ isActive }) => `nav-link${isActive ? ' active' : ''}`}>
            상품 목록
          </NavLink>
          <NavLink to="/products/new" className={({ isActive }) => `nav-link${isActive ? ' active' : ''}`}>
            상품 등록
          </NavLink>
        </nav>
      </aside>

      <main className="app-main">{children}</main>
    </div>
  );
}
