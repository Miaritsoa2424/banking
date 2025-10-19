<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Virement d'Argent - Banque</title>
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
            display: flex;
            justify-content: center;
            align-items: center;
            min-height: 100vh;
        }

        .container {
            background: white;
            border-radius: 15px;
            box-shadow: 0 10px 40px rgba(0, 0, 0, 0.1);
            width: 100%;
            max-width: 500px;
            padding: 40px;
        }

        .header {
            text-align: center;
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

        .form-group {
            margin-bottom: 25px;
        }

        label {
            display: block;
            color: #2c3e50;
            font-weight: 600;
            margin-bottom: 8px;
            font-size: 14px;
        }

        input[type="text"],
        input[type="number"] {
            width: 100%;
            padding: 12px 15px;
            border: 2px solid #e0e6ed;
            border-radius: 8px;
            font-size: 16px;
            transition: all 0.3s ease;
            color: #2c3e50;
        }

        input[type="text"]:focus,
        input[type="number"]:focus {
            outline: none;
            border-color: #667eea;
            box-shadow: 0 0 0 3px rgba(102, 126, 234, 0.1);
        }

        .btn-submit {
            width: 100%;
            padding: 14px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border: none;
            border-radius: 8px;
            font-size: 16px;
            font-weight: 600;
            cursor: pointer;
            transition: transform 0.2s ease, box-shadow 0.2s ease;
        }

        .btn-submit:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 20px rgba(102, 126, 234, 0.4);
        }

        .btn-submit:active {
            transform: translateY(0);
        }

        .icon {
            font-size: 50px;
            margin-bottom: 20px;
        }

        /* Responsive */
        @media (max-width: 768px) {
            .main-content {
                margin-left: 70px;
                width: calc(100% - 70px);
            }
        }
    </style>
</head>
<body>
    <% request.setAttribute("activePage", "virement"); %>
    <jsp:include page="sidebar.jsp" />

    <!-- Main Content -->
    <div class="main-content">
        <div class="container">
            <div class="header">
                <div class="icon">💸</div>
                <h1>Virement d'Argent</h1>
                <p>Transférez de l'argent entre comptes</p>
            </div>

            <!-- Section pour afficher le résultat de la transaction -->
            <% 
                String message = (String) request.getAttribute("message");
                String status = (String) request.getAttribute("status");

                if (message != null && status != null) {
            %>
                <div class="message <%= status.equals("success") ? "success" : "error" %>">
                    <%= message %>
                </div>
            <% } %>

            <form action="virement" method="post">
                <div class="form-group">
                    <label for="numeroCompteSource">Numéro de Compte Source</label>
                    <input 
                        type="number" 
                        id="numeroCompteSource" 
                        name="numeroCompteSource" 
                        placeholder="Entrez le numéro de compte source"
                        required
                    >
                </div>

                <div class="form-group">
                    <label for="numeroCompteDestination">Numéro de Compte Destination</label>
                    <input 
                        type="number" 
                        id="numeroCompteDestination" 
                        name="numeroCompteDestination" 
                        placeholder="Entrez le numéro de compte destination"
                        required
                    >
                </div>

                <div class="form-group">
                    <label for="montant">Montant du Virement (Ar)</label>
                    <input 
                        type="number" 
                        id="montant" 
                        name="montant" 
                        placeholder="Entrez le montant"
                        step="0.01"
                        min="0.01"
                        required
                    >
                </div>

                <button type="submit" class="btn-submit">
                    Effectuer le Virement
                </button>
            </form>
        </div>
    </div>
</body>
</html>