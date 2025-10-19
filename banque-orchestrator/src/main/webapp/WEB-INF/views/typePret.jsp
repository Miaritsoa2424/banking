<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.banque.dto.TypePretDTO" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Types de Prêt - Banque</title>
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
            background-color: #e3f2fd;
            color: #1976d2;
        }

        .no-data {
            text-align: center;
            padding: 40px;
            color: #7f8c8d;
        }

        .description {
            max-width: 300px;
            overflow: hidden;
            text-overflow: ellipsis;
            white-space: nowrap;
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
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border: none;
            padding: 8px 16px;
            border-radius: 20px;
            cursor: pointer;
            font-size: 13px;
            font-weight: 600;
            transition: all 0.3s ease;
        }

        .btn-action:hover {
            transform: translateY(-2px);
            box-shadow: 0 5px 15px rgba(102, 126, 234, 0.4);
        }

        /* Modal Styles */
        .modal {
            display: none;
            position: fixed;
            z-index: 1000;
            left: 0;
            top: 0;
            width: 100%;
            height: 100%;
            background-color: rgba(0, 0, 0, 0.5);
            animation: fadeIn 0.3s ease;
        }

        .modal.show {
            display: flex;
            align-items: center;
            justify-content: center;
        }

        @keyframes fadeIn {
            from { opacity: 0; }
            to { opacity: 1; }
        }

        .modal-content {
            background: white;
            border-radius: 15px;
            padding: 30px;
            width: 90%;
            max-width: 500px;
            box-shadow: 0 10px 40px rgba(0, 0, 0, 0.2);
            animation: slideUp 0.3s ease;
        }

        @keyframes slideUp {
            from {
                opacity: 0;
                transform: translateY(50px);
            }
            to {
                opacity: 1;
                transform: translateY(0);
            }
        }

        .modal-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 25px;
        }

        .modal-header h2 {
            color: #2c3e50;
            font-size: 24px;
        }

        .close-btn {
            font-size: 28px;
            color: #7f8c8d;
            cursor: pointer;
            border: none;
            background: none;
            padding: 0;
            width: 30px;
            height: 30px;
            line-height: 30px;
        }

        .close-btn:hover {
            color: #2c3e50;
        }

        .form-group {
            margin-bottom: 20px;
        }

        .form-group label {
            display: block;
            color: #2c3e50;
            font-weight: 600;
            margin-bottom: 8px;
            font-size: 14px;
        }

        .form-group input,
        .form-group select {
            width: 100%;
            padding: 12px;
            border: 2px solid #e0e6ed;
            border-radius: 8px;
            font-size: 14px;
            transition: all 0.3s ease;
        }

        .form-group input:focus,
        .form-group select:focus {
            outline: none;
            border-color: #667eea;
        }

        .form-group .info-text {
            font-size: 12px;
            color: #7f8c8d;
            margin-top: 5px;
        }

        .modal-footer {
            display: flex;
            justify-content: flex-end;
            gap: 10px;
            margin-top: 25px;
        }

        .btn-cancel {
            background: #e0e6ed;
            color: #2c3e50;
            border: none;
            padding: 10px 20px;
            border-radius: 8px;
            cursor: pointer;
            font-size: 14px;
            font-weight: 600;
        }

        .btn-submit {
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            color: white;
            border: none;
            padding: 10px 20px;
            border-radius: 8px;
            cursor: pointer;
            font-size: 14px;
            font-weight: 600;
        }

        .btn-submit:hover,
        .btn-cancel:hover {
            opacity: 0.9;
        }

        @media (max-width: 768px) {
            .main-content {
                margin-left: 70px;
                width: calc(100% - 70px);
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
    <% request.setAttribute("activePage", "pret"); %>
    <jsp:include page="sidebar.jsp" />

    <div class="main-content">
        <div class="container">
            <div class="header">
                <h1>📋 Types de Prêt Disponibles</h1>
                <p>Découvrez nos différentes offres de prêt</p>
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
                List<TypePretDTO> typePrets = (List<TypePretDTO>) request.getAttribute("typePret");
                
                if (typePrets != null && !typePrets.isEmpty()) {
            %>
                <table class="pret-table">
                    <thead>
                        <tr>
                            <th>Type</th>
                            <th>Description</th>
                            <th>Durée Max (mois)</th>
                            <th>Montant Min (Ar)</th>
                            <th>Montant Max (Ar)</th>
                            <th>Taux Annuel (%)</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        <% for (TypePretDTO typePret : typePrets) { %>
                            <tr>
                                <td>
                                    <span class="badge">
                                        <%= typePret.getNom() != null ? typePret.getNom() : "-" %>
                                    </span>
                                </td>
                                <td>
                                    <div class="description" title="<%= typePret.getDescription() != null ? typePret.getDescription() : "" %>">
                                        <%= typePret.getDescription() != null ? typePret.getDescription() : "-" %>
                                    </div>
                                </td>
                                <td><%= typePret.getDureeMaxMois() != null ? typePret.getDureeMaxMois() : "-" %></td>
                                <td class="montant">
                                    <%= String.format("%,.2f", typePret.getMontantMin()) %> Ar
                                </td>
                                <td class="montant">
                                    <%= String.format("%,.2f", typePret.getMontantMax()) %> Ar
                                </td>
                                <td class="taux">
                                    <%= String.format("%.2f", typePret.getTauxAnnuel()) %> %
                                </td>
                                <td>
                                    <button class="btn-action" onclick="openModal(<%= typePret.getIdTypePret() %>, '<%= typePret.getNom() %>', <%= typePret.getMontantMin() %>, <%= typePret.getMontantMax() %>, <%= typePret.getDureeMaxMois() %>)">
                                        Réaliser
                                    </button>
                                </td>
                            </tr>
                        <% } %>
                    </tbody>
                </table>
            <% } else { %>
                <div class="no-data">
                    <p>Aucun type de prêt disponible pour le moment.</p>
                </div>
            <% } %>
        </div>
    </div>

    <!-- Modal pour réaliser un prêt -->
    <div id="pretModal" class="modal">
        <div class="modal-content">
            <div class="modal-header">
                <h2>Réaliser un Prêt</h2>
                <button class="close-btn" onclick="closeModal()">&times;</button>
            </div>
            <form action="/banque-orchestrator/pret/realiser" method="post">
                <input type="hidden" id="idTypePret" name="idTypePret">
                
                <div class="form-group">
                    <label>Type de Prêt</label>
                    <input type="text" id="nomTypePret" readonly style="background-color: #f8f9fa;">
                </div>

                <div class="form-group">
                    <label for="numeroCompte">Numéro de Compte *</label>
                    <input type="number" id="numeroCompte" name="numeroCompte" required>
                </div>

                <div class="form-group">
                    <label for="montant">Montant (Ar) *</label>
                    <input type="number" id="montant" name="montant" step="0.01" required>
                    <div class="info-text" id="montantInfo">Montant min/max : -</div>
                </div>

                <div class="form-group">
                    <label for="duree">Durée (mois) *</label>
                    <input type="number" id="duree" name="duree" required>
                    <div class="info-text" id="dureeInfo">Durée max : -</div>
                </div>

                <div class="modal-footer">
                    <button type="button" class="btn-cancel" onclick="closeModal()">Annuler</button>
                    <button type="submit" class="btn-submit">Confirmer</button>
                </div>
            </form>
        </div>
    </div>

    <script>
        function openModal(idTypePret, nomTypePret, montantMin, montantMax, dureeMax) {
            document.getElementById('pretModal').classList.add('show');
            document.getElementById('idTypePret').value = idTypePret;
            document.getElementById('nomTypePret').value = nomTypePret;
            document.getElementById('montantInfo').textContent = 
                `Montant min/max : ${montantMin.toLocaleString('fr-FR', {minimumFractionDigits: 2})} - ${montantMax.toLocaleString('fr-FR', {minimumFractionDigits: 2})} Ar`;
            document.getElementById('dureeInfo').textContent = `Durée max : ${dureeMax} mois`;
            
            // Set validation attributes
            document.getElementById('montant').setAttribute('min', montantMin);
            document.getElementById('montant').setAttribute('max', montantMax);
            document.getElementById('duree').setAttribute('max', dureeMax);
        }

        function closeModal() {
            document.getElementById('pretModal').classList.remove('show');
            document.querySelector('#pretModal form').reset();
        }

        // Close modal when clicking outside
        window.onclick = function(event) {
            const modal = document.getElementById('pretModal');
            if (event.target === modal) {
                closeModal();
            }
        }
    </script>
</body>
</html>
