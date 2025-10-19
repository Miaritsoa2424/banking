<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!-- Sidebar -->
<div class="sidebar">
    <div class="logo-section">
        <div class="logo">🏦</div>
        <div class="logo-text">Ma Banque</div>
    </div>
    <nav class="nav-menu">
        <a href="/banque-orchestrator/courant/transactions" class="nav-item <%= "accueil".equals(request.getAttribute("activePage")) ? "active" : "" %>">
            <span class="nav-icon">🏠</span>
            <span>Transaction courante</span>
        </a>
        <a href="/banque-orchestrator/courant/depot" class="nav-item <%= "depot".equals(request.getAttribute("activePage")) ? "active" : "" %>">
            <span class="nav-icon">💰</span>
            <span>Dépôt</span>
        </a>
        <a href="/banque-orchestrator/courant/retrait" class="nav-item <%= "retrait".equals(request.getAttribute("activePage")) ? "active" : "" %>">
            <span class="nav-icon">💸</span>
            <span>Retrait</span>
        </a>
        <a href="/banque-orchestrator/courant/virement" class="nav-item <%= "transfert".equals(request.getAttribute("activePage")) ? "active" : "" %>">
            <span class="nav-icon">🔄</span>
            <span>Transférer</span>
        </a>
        <a href="/banque-orchestrator/pret/list" class="nav-item <%= "pret".equals(request.getAttribute("activePage")) ? "active" : "" %>">
            <span class="nav-icon">📋</span>
            <span>Prêt</span>
        </a>
        <a href="/banque-orchestrator/pret/mes-prets" class="nav-item <%= "mesPrets".equals(request.getAttribute("activePage")) ? "active" : "" %>">
            <span class="nav-icon">💼</span>
            <span>Mes Prêts</span>
        </a>
        <a href="/banque-orchestrator/epargne/depot" class="nav-item <%= "depotEpargne".equals(request.getAttribute("activePage")) ? "active" : "" %>">
            <span class="nav-icon">🏦</span>
            <span>Dépôt Épargne</span>
        </a>
    </nav>
    
    <!-- Section Solde Utilisateur -->
    <div class="user-balance">
        <div class="balance-header">Solde Total</div>
        <div class="balance-amount">
            <% 
                Double soldeTotal = (Double) request.getAttribute("soldeTotal");
                if (soldeTotal != null) {
            %>
                <%= String.format("%,.2f", soldeTotal) %> Ar
            <% } else { %>
                -- Ar
            <% } %>
        </div>
        <div class="balance-header">Solde Epargne</div>
        <div class="balance-amount">
            <% 
                Double soldeEpargne = (Double) request.getAttribute("soldeEpargne");
                if (soldeEpargne != null) {
            %>
                <%= String.format("%,.2f", soldeEpargne) %> Ar
            <% } else { %>
                -- Ar
            <% } %>
        </div>
        <div class="balance-footer">
            <span class="user-icon">👤</span>
            <span class="user-name">
                <% 
                    String userName = (String) request.getAttribute("userName");
                    out.print(userName != null ? userName : "Utilisateur");
                %>
            </span>
        </div>
    </div>
</div>

<style>
    /* Sidebar Styles */
    .sidebar {
        width: 250px;
        background: white;
        height: 100vh;
        position: fixed;
        left: 0;
        top: 0;
        box-shadow: 2px 0 10px rgba(0, 0, 0, 0.1);
        display: flex;
        flex-direction: column;
    }

    .logo-section {
        padding: 30px 20px;
        text-align: center;
        border-bottom: 2px solid #e0e6ed;
    }

    .logo {
        font-size: 40px;
        margin-bottom: 10px;
    }

    .logo-text {
        color: #667eea;
        font-size: 24px;
        font-weight: bold;
    }

    .nav-menu {
        flex: 1;
        padding: 20px 0;
        overflow-y: auto;
    }

    .nav-item {
        display: flex;
        align-items: center;
        padding: 15px 25px;
        color: #2c3e50;
        text-decoration: none;
        transition: all 0.3s ease;
        border-left: 3px solid transparent;
    }

    .nav-item:hover {
        background-color: #f8f9fa;
        border-left-color: #667eea;
        color: #667eea;
    }

    .nav-item.active {
        background-color: #f0f3ff;
        border-left-color: #667eea;
        color: #667eea;
        font-weight: 600;
    }

    .nav-icon {
        font-size: 20px;
        margin-right: 15px;
        width: 25px;
        text-align: center;
    }

    .user-balance {
        padding: 20px;
        background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
        color: white;
        border-top: 2px solid #e0e6ed;
    }

    .balance-header {
        font-size: 12px;
        opacity: 0.9;
        margin-bottom: 8px;
        text-transform: uppercase;
        letter-spacing: 0.5px;
    }

    .balance-amount {
        font-size: 24px;
        font-weight: bold;
        margin-bottom: 15px;
    }

    .balance-footer {
        display: flex;
        align-items: center;
        padding-top: 15px;
        border-top: 1px solid rgba(255, 255, 255, 0.3);
    }

    .user-icon {
        font-size: 20px;
        margin-right: 10px;
    }

    .user-name {
        font-size: 14px;
        font-weight: 500;
    }

    /* Responsive */
    @media (max-width: 768px) {
        .sidebar {
            width: 70px;
        }

        .logo-text, .nav-item span:not(.nav-icon) {
            display: none;
        }

        .nav-item {
            justify-content: center;
            padding: 15px 10px;
        }

        .nav-icon {
            margin-right: 0;
        }

        .user-balance {
            padding: 15px 5px;
        }

        .balance-header, .balance-footer {
            display: none;
        }

        .balance-amount {
            font-size: 14px;
            text-align: center;
            margin-bottom: 0;
        }
    }
</style>