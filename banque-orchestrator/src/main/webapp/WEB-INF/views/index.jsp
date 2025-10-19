<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Banque Orchestrator</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: Arial, sans-serif; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); min-height: 100vh; padding: 20px; }
        .container { max-width: 1200px; margin: 0 auto; }
        header { text-align: center; color: white; margin-bottom: 40px; }
        header h1 { font-size: 2.5em; margin-bottom: 10px; }
        .grid { display: grid; grid-template-columns: 1fr 1fr; gap: 30px; margin-bottom: 40px; }
        .card { background: white; padding: 30px; border-radius: 15px; box-shadow: 0 10px 30px rgba(0,0,0,0.2); }
        .card h2 { color: #333; margin-bottom: 20px; border-bottom: 2px solid #667eea; padding-bottom: 10px; }
        .form { margin-bottom: 25px; padding-bottom: 25px; border-bottom: 1px solid #eee; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; font-weight: 600; color: #555; }
        input { width: 100%; padding: 12px; border: 2px solid #ddd; border-radius: 8px; font-size: 16px; }
        button { background: #667eea; color: white; border: none; padding: 12px 24px; border-radius: 8px; font-size: 16px; cursor: pointer; width: 100%; }
        button:hover { background: #764ba2; }
        .btn-danger { background: #e74c3c; }
        .btn-danger:hover { background: #c0392b; }
        .alert { padding: 15px; border-radius: 8px; margin-bottom: 20px; text-align: center; }
        .alert-info { background: #d4edda; color: #155724; }
        .alert-success { background: #d1ecf1; color: #0c5460; }
        .alert-error { background: #f8d7da; color: #721c24; }
        .result { background: #f8f9fa; padding: 20px; border-radius: 8px; margin-top: 20px; }
        .solde { font-size: 1.5em; font-weight: bold; color: #27ae60; }
        footer { text-align: center; color: white; opacity: 0.8; }
    </style>
</head>
<body>
    <div class="container">
        <header>
            <h1>🏦 Banque Orchestrator</h1>
            <p>Application Spring MVC déployée avec succès!</p>
        </header>

        <% if (request.getAttribute("message") != null) { %>
            <div class="alert alert-info"><%= request.getAttribute("message") %></div>
        <% } %>
        <% if (request.getAttribute("success") != null) { %>
            <div class="alert alert-success"><%= request.getAttribute("success") %></div>
        <% } %>
        <% if (request.getAttribute("error") != null) { %>
            <div class="alert alert-error"><%= request.getAttribute("error") %></div>
        <% } %>

        <div class="grid">
            <div class="card">
                <h2>👋 Service Hello</h2>
                <form action="saluer" method="post" class="form">
                    <div class="form-group">
                        <label for="nom">Votre nom:</label>
                        <input type="text" id="nom" name="nom" required>
                    </div>
                    <button type="submit">Saluer</button>
                </form>
                <form action="solde-total" method="post">
                    <button type="submit">Afficher le solde total</button>
                </form>
                <% if (request.getAttribute("soldeTotal") != null) { %>
                    <div class="result">
                        <h3>💰 Solde total:</h3>
                        <p class="solde"><%= request.getAttribute("soldeTotal") %> Ar</p>
                    </div>
                <% } %>
            </div>

            <div class="card">
                <h2>💳 Gestion Comptes</h2>
                <form action="consulter-solde" method="post" class="form">
                    <div class="form-group">
                        <label for="numeroCompte">Numéro de compte:</label>
                        <input type="number" id="numeroCompte" name="numeroCompte" 
                               value="<%= request.getAttribute("numeroCompteConsult") != null ? request.getAttribute("numeroCompteConsult") : "" %>" required>
                    </div>
                    <button type="submit">Consulter solde</button>
                </form>
                <form action="retirer" method="post">
                    <div class="form-group">
                        <label for="montant">Montant à retirer:</label>
                        <input type="number" id="montant" name="montant" step="0.01" required>
                    </div>
                    <button type="submit" class="btn-danger">Effectuer retrait</button>
                </form>
                <% if (request.getAttribute("solde") != null) { %>
                    <div class="result">
                        <h3>📊 Solde compte <%= request.getAttribute("numeroCompteConsult") %>:</h3>
                        <p class="solde"><%= request.getAttribute("solde") %> Ar</p>
                    </div>
                <% } %>
            </div>
        </div>

        <footer>
            <p>Powered by Spring MVC • WildFly</p>
        </footer>
    </div>
</body>
</html>