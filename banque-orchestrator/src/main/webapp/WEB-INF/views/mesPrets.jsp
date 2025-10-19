<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.banque.dto.PretDTO" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Mes Prêts - Banque</title>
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
        }

        .container {
            background: white;
            border-radius: 15px;
            box-shadow: 0 10px 40px rgba(0, 0, 0, 0.1);
            padding: 30px;
            margin-top: 20px;
        }

        .header {
            margin-bottom: 30px;
        }

        .header h1 {
            color: #2c3e50;
            font-size: 28px;
            margin-bottom: 10px;
        }

        .header p {
            color: #7f8c8d;
            font-size: 14px;
        }

        .search-section {
            background: #f8f9fa;
            padding: 20px;
            border-radius: 10px;
            margin-bottom: 25px;
        }

        .search-form {
            display: flex;
            gap: 15px;
            align-items: flex-end;
        }

        .form-group {
            flex: 1;
        }

        .form-group label {
            display: block;
            color: #2c3e50;
            font-weight: 600;
            margin-bottom: 8px;
            font-size: 14px;
        }

        .form-group input {
            width: 100%;
            padding: 12px;
            border: 2px solid #e0e6ed;
            border-radius: 8px;
            font-size: 14px;
            transition: all 0.3s ease;
        }

        .form-group input:focus {
            outline: none;
            border-color: #667eea;
        }

        .btn-search {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border: none;
            padding: 12px 30px;
            border-radius: 8px;
            cursor: pointer;
            font-size: 14px;
            font-weight: 600;
            transition: all 0.3s ease;
        }

        .btn-search:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(102, 126, 234, 0.4);
        }

        .message {
            padding: 15px;
            border-radius: 8px;
            margin-bottom: 25px;
            display: none;
            animation: slideDown 0.3s ease;
        }

        .message.success {
            background-color: #d4edda;
            border: 1px solid #c3e6cb;
            color: #155724;
            display: block;
        }

        .message.error {
            background-color: #f8d7da;
            border: 1px solid #f5c6cb;
            color: #721c24;
            display: block;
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

        .pret-table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }

        .pret-table thead {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
        }

        .pret-table th {
            padding: 15px;
            text-align: left;
            font-weight: 600;
            font-size: 14px;
        }

        .pret-table td {
            padding: 15px;
            border-bottom: 1px solid #e0e6ed;
            color: #2c3e50;
        }

        .pret-table tr:hover {
            background-color: #f8f9fa;
        }

        .badge {
            padding: 5px 12px;
            border-radius: 20px;
            font-size: 12px;
            font-weight: 600;
        }

        .badge.en-cours {
            background-color: #fff3cd;
            color: #856404;
        }

        .badge.termine {
            background-color: #d4edda;
            color: #155724;
        }

        .badge.annule {
            background-color: #f8d7da;
            color: #721c24;
        }

        .no-data {
            text-align: center;
            padding: 40px;
            color: #7f8c8d;
        }

        .montant {
            font-weight: 600;
            color: #28a745;
        }

        .taux {
            font-weight: 600;
            color: #667eea;
        }

        .btn-action {
            display: inline-block;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            text-decoration: none;
            padding: 8px 16px;
            border-radius: 20px;
            font-size: 13px;
            font-weight: 600;
            transition: all 0.3s ease;
        }

        .btn-action:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(102, 126, 234, 0.4);
        }

        @media (max-width: 768px) {
            .main-content {
                margin-left: 70px;
                width: calc(100% - 70px);
            }

            .search-form {
                flex-direction: column;
            }

            .pret-table {
                font-size: 12px;
            }

            .pret-table th,
            .pret-table td {
                padding: 10px;
            }
        }
    </style>
</head>
<body>
    <% request.setAttribute("activePage", "mesPrets"); %>
    <jsp:include page="sidebar.jsp" />

    <div class="main-content">
        <div class="container">
            <div class="header">
                <h1>💼 Mes Prêts</h1>
                <p>Consultez vos prêts en cours et historique</p>
            </div>

            <div class="search-section">
                <form action="/banque-orchestrator/pret/mes-prets" method="get" class="search-form">
                    <div class="form-group">
                        <label for="numeroCompte">Numéro de Compte *</label>
                        <input type="number" id="numeroCompte" name="numeroCompte" 
                               value="<%= request.getParameter("numeroCompte") != null ? request.getParameter("numeroCompte") : "" %>" 
                               required>
                    </div>
                    <button type="submit" class="btn-search">Rechercher</button>
                </form>
            </div>

            <% 
                String message = (String) request.getAttribute("message");
                String status = (String) request.getAttribute("status");

                if (message != null && status != null) {
            %>
                <div class="message <%= status.equals("success") ? "success" : "error" %>">
                    <%= message %>
                </div>
            <% } %>

            <% 
                List<PretDTO> prets = (List<PretDTO>) request.getAttribute("prets");
                String numeroCompteParam = request.getParameter("numeroCompte");
                
                if (prets != null && !prets.isEmpty()) {
            %>
                <table class="pret-table">
                    <thead>
                        <tr>
                            <th>ID Prêt</th>
                            <th>Type Prêt</th>
                            <th>Montant (Ar)</th>
                            <th>Durée (mois)</th>
                            <th>Taux Annuel (%)</th>
                            <th>Statut</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% for (PretDTO pret : prets) { 
                            String statutClass = "";
                            if (pret.getStatut() != null) {
                                String statut = pret.getStatut().toLowerCase();
                                if (statut.contains("cours")) {
                                    statutClass = "en-cours";
                                } else if (statut.contains("termin") || statut.contains("rembours")) {
                                    statutClass = "termine";
                                } else if (statut.contains("annul")) {
                                    statutClass = "annule";
                                }
                            }
                        %>
                            <tr>
                                <td><%= pret.getIdPret() != null ? pret.getIdPret() : "-" %></td>
                                <td>Type #<%= pret.getIdTypePret() != null ? pret.getIdTypePret() : "-" %></td>
                                <td class="montant">
                                    <%= String.format("%,.2f", pret.getMontant()) %> Ar
                                </td>
                                <td><%= pret.getDureeMois() != null ? pret.getDureeMois() : "-" %></td>
                                <td class="taux">
                                    <%= String.format("%.2f", pret.getTauxAnnuel()) %> %
                                </td>
                                <td>
                                    <span class="badge <%= statutClass %>">
                                        <%= pret.getStatut() != null ? pret.getStatut() : "Non défini" %>
                                    </span>
                                </td>
                                <td>
                                    <a href="/banque-orchestrator/pret/echeanciers?idPret=<%= pret.getIdPret() %>" class="btn-action">
                                        📅 Échéanciers
                                    </a>
                                </td>
                            </tr>
                        <% } %>
                    </tbody>
                </table>
            <% } else if (numeroCompteParam != null && !numeroCompteParam.isEmpty()) { %>
                <div class="no-data">
                    <p>Aucun prêt trouvé pour ce compte.</p>
                </div>
            <% } else { %>
                <div class="no-data">
                    <p>Veuillez saisir un numéro de compte pour afficher vos prêts.</p>
                </div>
            <% } %>
        </div>
    </div>
</body>
</html>
