<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.banque.dto.TransactionDTO" %>
<%@ page import="java.text.SimpleDateFormat" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Liste des Transactions - Banque</title>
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

        /* Main Content */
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

        .transactions-table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }

        .transactions-table thead {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
        }

        .transactions-table th {
            padding: 15px;
            text-align: left;
            font-weight: 600;
            font-size: 14px;
        }

        .transactions-table td {
            padding: 15px;
            border-bottom: 1px solid #e0e6ed;
            color: #2c3e50;
        }

        .transactions-table tr:hover {
            background-color: #f8f9fa;
        }

        .badge {
            padding: 5px 10px;
            border-radius: 20px;
            font-size: 12px;
            font-weight: 600;
        }

        .badge.depot {
            background-color: #d4edda;
            color: #155724;
        }

        .badge.retrait {
            background-color: #f8d7da;
            color: #721c24;
        }

        .badge.virement {
            background-color: #d1ecf1;
            color: #0c5460;
        }

        .no-data {
            text-align: center;
            padding: 40px;
            color: #7f8c8d;
        }

        .amount {
            font-weight: 600;
        }

        .amount.positive {
            color: #28a745;
        }

        .amount.negative {
            color: #dc3545;
        }

        /* Responsive */
        @media (max-width: 768px) {
            .main-content {
                margin-left: 70px;
                width: calc(100% - 70px);
            }

            .transactions-table {
                font-size: 12px;
            }

            .transactions-table th,
            .transactions-table td {
                padding: 10px;
            }
        }
    </style>
</head>
<body>
    <% request.setAttribute("activePage", "transaction"); %>
    <jsp:include page="sidebar.jsp" />

    <!-- Main Content -->
    <div class="main-content">
        <div class="container">
            <div class="header">
                <h1>📊 Liste des Transactions</h1>
                <p>Historique complet de toutes les transactions</p>
            </div>

            <!-- Section pour afficher les messages d'erreur -->
            <% 
                String message = (String) request.getAttribute("message");
                String status = (String) request.getAttribute("status");

                if (message != null && status != null && !status.equals("success")) {
            %>
                <div class="message <%= status.equals("success") ? "success" : "error" %>">
                    <%= message %>
                </div>
            <% } %>

            <% 
                List<TransactionDTO> transactions = (List<TransactionDTO>) request.getAttribute("transactions");
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
                
                if (transactions != null && !transactions.isEmpty()) {
            %>
                <table class="transactions-table">
                    <thead>
                        <tr>
                            <th>ID Transaction</th>
                            <th>N° Compte</th>
                            <th>Type</th>
                            <th>Montant (Ar)</th>
                            <th>Date</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% for (TransactionDTO transaction : transactions) { 
                            String typeLibelle = transaction.getTypeTransactionLibelle() != null ? 
                                               transaction.getTypeTransactionLibelle().toLowerCase() : "autre";
                        %>
                            <tr>
                                <td><%= transaction.getIdTransaction() != null ? transaction.getIdTransaction() : "-" %></td>
                                <td><%= transaction.getCompteId() != null ? transaction.getCompteId() : "-" %></td>
                                <td>
                                    <span class="badge <%= typeLibelle %>">
                                        <%= transaction.getTypeTransactionLibelle() != null ? transaction.getTypeTransactionLibelle() : "Autre" %>
                                    </span>
                                </td>
                                <td class="amount <%= transaction.getValeur() >= 0 ? "positive" : "negative" %>">
                                    <%= String.format("%,.2f", transaction.getValeur()) %> Ar
                                </td>
                                <td><%= transaction.getDate() != null ? sdf.format(transaction.getDate()) : "-" %></td>
                            </tr>
                        <% } %>
                    </tbody>
                </table>
            <% } else { %>
                <div class="no-data">
                    <p>Aucune transaction disponible pour le moment.</p>
                </div>
            <% } %>
        </div>
    </div>
</body>
</html>
