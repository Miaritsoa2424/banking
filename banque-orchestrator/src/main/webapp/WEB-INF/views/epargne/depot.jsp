<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.banque.orchestrator.service.EpargneService.ProduitEpargne" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dépôt Épargne - Ma Banque</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            display: flex;
        }

        .main-content {
            margin-left: 250px;
            width: calc(100% - 250px);
            padding: 20px;
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .page-header {
            margin-bottom: 30px;
        }

        .page-title {
            font-size: 28px;
            color: #2c3e50;
            margin-bottom: 10px;
        }

        .page-subtitle {
            color: #7f8c8d;
            font-size: 14px;
        }

        .depot-card {
            background: white;
            border-radius: 15px;
            box-shadow: 0 10px 40px rgba(0, 0, 0, 0.1);
            padding: 30px;
            max-width: 600px;
        }

        .form-group {
            margin-bottom: 25px;
        }

        .form-label {
            display: block;
            margin-bottom: 8px;
            color: #2c3e50;
            font-weight: 500;
            font-size: 14px;
        }

        .form-input {
            width: 100%;
            padding: 12px 15px;
            border: 2px solid #e0e6ed;
            border-radius: 8px;
            font-size: 16px;
            transition: all 0.3s ease;
        }

        .form-input:focus {
            outline: none;
            border-color: #667eea;
            box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);
        }

        .form-select {
            width: 100%;
            padding: 12px 15px;
            border: 2px solid #e0e6ed;
            border-radius: 8px;
            font-size: 16px;
            background-color: white;
            cursor: pointer;
            transition: all 0.3s ease;
        }

        .form-select:focus {
            outline: none;
            border-color: #667eea;
            box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);
        }

        .btn-submit {
            width: 100%;
            padding: 15px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border: none;
            border-radius: 8px;
            font-size: 16px;
            font-weight: 600;
            cursor: pointer;
            transition: transform 0.2s ease;
        }

        .btn-submit:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 20px rgba(102, 126, 234, 0.4);
        }

        .alert {
            padding: 15px;
            border-radius: 8px;
            margin-bottom: 25px;
            animation: slideDown 0.3s ease;
        }

        .alert-success {
            background-color: #d4edda;
            border: 1px solid #c3e6cb;
            color: #155724;
        }

        .alert-error {
            background-color: #f8d7da;
            border: 1px solid #f5c6cb;
            color: #721c24;
        }

        @keyframes slideDown {
            from {
                opacity: 0;
                transform: translateY(-10px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }

        @media (max-width: 768px) {
            .main-content {
                margin-left: 70px;
                width: calc(100% - 70px);
            }

            .depot-card {
                padding: 20px;
            }
        }
    </style>
</head>
<body>
    <% request.setAttribute("activePage", "depotEpargne"); %>
    <%@ include file="../sidebar.jsp" %>
    
    <div class="main-content">
        <div class="depot-card">
            <div class="page-header">
                <h1 class="page-title">💰 Dépôt Épargne</h1>
                <p class="page-subtitle">Effectuez un dépôt sur votre compte épargne</p>
            </div>

            <% if (request.getAttribute("successMessage") != null) { %>
                <div class="alert alert-success">
                    <%= request.getAttribute("successMessage") %>
                </div>
            <% } %>

            <% if (request.getAttribute("errorMessage") != null) { %>
                <div class="alert alert-error">
                    <%= request.getAttribute("errorMessage") %>
                </div>
            <% } %>

            <form action="/banque-orchestrator/epargne/depot" method="post">
                <div class="form-group">
                    <label class="form-label" for="numeroCompte">Numéro de Compte</label>
                    <input type="text" 
                           id="numeroCompte" 
                           name="numeroCompte" 
                           class="form-input" 
                           placeholder="Ex: 1234567890"
                           maxlength="30"
                           required>
                </div>

                <div class="form-group">
                    <label class="form-label" for="montant">Montant (Ar)</label>
                    <input type="number" 
                           id="montant" 
                           name="montant" 
                           class="form-input" 
                           placeholder="0.00"
                           step="0.01"
                           min="0.01"
                           required>
                </div>

                <div class="form-group">
                    <label class="form-label" for="idProduit">Type de Produit</label>
                    <select id="idProduit" name="idProduit" class="form-select" required>
                        <option value="">-- Sélectionnez un produit --</option>
                        <% 
                            List<ProduitEpargne> produits = (List<ProduitEpargne>) request.getAttribute("produits");
                            if (produits != null) {
                                for (ProduitEpargne produit : produits) {
                        %>
                                    <option value="<%= produit.getIdProduit() %>" 
                                            title="<%= produit.getDescription() != null && !produit.getDescription().isEmpty() ? produit.getDescription() : "Aucune description" %>">
                                        <%= produit.getLibelle() %> - Taux: <%= String.format("%.2f", produit.getTauxInteret()) %>% 
                                        <%= produit.getMontantMinimum() > 0 ? "(Min: " + String.format("%.2f", produit.getMontantMinimum()) + " Ar)" : "" %>
                                    </option>
                        <%      }
                            }
                        %>
                    </select>
                </div>

                <div class="form-group">
                    <label class="form-label" for="description">Description (optionnel)</label>
                    <input type="text" 
                           id="description" 
                           name="description" 
                           class="form-input" 
                           placeholder="Ajouter une description...">
                </div>

                <button type="submit" class="btn-submit">
                    Effectuer le Dépôt
                </button>
            </form>
        </div>
    </div>
</body>
</html>
