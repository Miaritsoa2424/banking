<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.banque.dto.EcheanceDTO" %>
<%@ page import="java.time.format.DateTimeFormatter" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Échéanciers - Banque</title>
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

        .back-link {
            display: inline-block;
            color: #667eea;
            text-decoration: none;
            margin-bottom: 20px;
            font-weight: 600;
            transition: all 0.3s ease;
        }

        .back-link:hover {
            color: #764ba2;
        }

        .pret-info {
            background: #f8f9fa;
            padding: 20px;
            border-radius: 10px;
            margin-bottom: 25px;
        }

        .pret-info h3 {
            color: #2c3e50;
            margin-bottom: 10px;
        }

        .pret-info p {
            color: #7f8c8d;
            font-size: 14px;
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

        .echeance-table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }

        .echeance-table thead {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
        }

        .echeance-table th {
            padding: 15px;
            text-align: left;
            font-weight: 600;
            font-size: 14px;
        }

        .echeance-table td {
            padding: 15px;
            border-bottom: 1px solid #e0e6ed;
            color: #2c3e50;
        }

        .echeance-table tr:hover {
            background-color: #f8f9fa;
        }

        .badge {
            padding: 5px 12px;
            border-radius: 20px;
            font-size: 12px;
            font-weight: 600;
        }

        .badge.paye {
            background-color: #d4edda;
            color: #155724;
        }

        .badge.impaye {
            background-color: #f8d7da;
            color: #721c24;
        }

        .badge.en-attente {
            background-color: #fff3cd;
            color: #856404;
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

        @media (max-width: 768px) {
            .main-content {
                margin-left: 70px;
                width: calc(100% - 70px);
            }

            .echeance-table {
                font-size: 12px;
            }

            .echeance-table th,
            .echeance-table td {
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
            <a href="/banque-orchestrator/pret/mes-prets" class="back-link">← Retour aux prêts</a>

            <div class="header">
                <h1>📅 Échéanciers du Prêt</h1>
                <p>Détail des échéances de remboursement</p>
            </div>

            <div class="pret-info">
                <h3>Informations du Prêt</h3>
                <p>ID Prêt : <strong><%= request.getParameter("idPret") %></strong></p>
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
                List<EcheanceDTO> echeances = (List<EcheanceDTO>) request.getAttribute("echeances");
                DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                
                if (echeances != null && !echeances.isEmpty()) {
            %>
                <table class="echeance-table">
                    <thead>
                        <tr>
                            <th>N° Échéance</th>
                            <th>Date Échéance</th>
                            <th>Montant Capital (Ar)</th>
                            <th>Montant Intérêt (Ar)</th>
                            <th>Montant Total (Ar)</th>
                            <th>Capital Restant (Ar)</th>
                            <th>Statut</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% 
                        double totalCapital = 0;
                        double totalInteret = 0;
                        double totalMontant = 0;
                        
                        for (EcheanceDTO echeance : echeances) { 
                            String statutClass = "";
                            if (echeance.getStatut() != null) {
                                String statut = echeance.getStatut().toLowerCase();
                                if (statut.contains("pay")) {
                                    statutClass = "paye";
                                } else if (statut.contains("impay")) {
                                    statutClass = "impaye";
                                } else {
                                    statutClass = "en-attente";
                                }
                            }
                            
                            totalCapital += echeance.getCapital();
                            totalInteret += echeance.getInteret();
                            totalMontant += echeance.getMontantEcheance();
                        %>
                            <tr>
                                <td><%= echeance.getNumeroEcheance() != null ? echeance.getNumeroEcheance() : "-" %></td>
                                <td><%= echeance.getDateEcheance() != null ? echeance.getDateEcheance().format(dtf) : "-" %></td>
                                <td class="montant">
                                    <%= String.format("%,.2f", echeance.getCapital()) %> Ar
                                </td>
                                <td class="montant">
                                    <%= String.format("%,.2f", echeance.getInteret()) %> Ar
                                </td>
                                <td class="montant">
                                    <%= String.format("%,.2f", echeance.getMontantEcheance()) %> Ar
                                </td>
                                <td class="montant">
                                    <%= String.format("%,.2f", echeance.getCapitalRestant()) %> Ar
                                </td>
                                <td>
                                    <span class="badge <%= statutClass %>">
                                        <%= echeance.getStatut() != null ? echeance.getStatut() : "En attente" %>
                                    </span>
                                </td>
                            </tr>
                        <% } %>
                        <tr style="background-color: #f0f3ff; font-weight: bold;">
                            <td colspan="2">TOTAL</td>
                            <td class="montant"><%= String.format("%,.2f", totalCapital) %> Ar</td>
                            <td class="montant"><%= String.format("%,.2f", totalInteret) %> Ar</td>
                            <td class="montant"><%= String.format("%,.2f", totalMontant) %> Ar</td>
                            <td colspan="2"></td>
                        </tr>
                    </tbody>
                </table>
            <% } else { %>
                <div class="no-data">
                    <p>Aucun échéancier trouvé pour ce prêt.</p>
                </div>
            <% } %>
        </div>
    </div>
</body>
</html>
