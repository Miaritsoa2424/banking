package com.banque.orchestrator.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class EpargneService {
    public double getSoldeCalculeSimple(String numeroCompte) throws Exception {
        String url = "http://localhost:5154/api/OperationEpargne/valeur-solde/" + numeroCompte;
        
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        
        if (response.statusCode() != 200) {
            throw new Exception("HTTP Error: " + response.statusCode());
        }
        
        // Extraire la valeur directement du JSON sans bibliothèque externe
        String json = response.body();
        return extractSoldeFromJson(json);
    }

    public String effectuerDepot(String numeroCompte, double montant, int idProduit, String description) throws Exception {
        StringBuilder urlBuilder = new StringBuilder("http://localhost:5154/api/OperationEpargne/depot");
        urlBuilder.append("?numeroCompte=").append(numeroCompte);
        urlBuilder.append("&montant=").append(montant);
        urlBuilder.append("&idProduit=").append(idProduit);
        if (description != null && !description.isEmpty()) {
            urlBuilder.append("&description=").append(description);
        }
        
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(urlBuilder.toString()))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();
        
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        
        if (response.statusCode() != 201 && response.statusCode() != 200) {
            throw new Exception("HTTP Error: " + response.statusCode() + " - " + response.body());
        }
        
        return response.body();
    }
    
    public List<ProduitEpargne> getProduits() throws Exception {
        String url = "http://localhost:5154/api/OperationEpargne/produits";
        
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        
        if (response.statusCode() != 200) {
            throw new Exception("HTTP Error: " + response.statusCode());
        }
        
        // Parser le JSON pour extraire les produits
        return extractProduitsFromJson(response.body());
    }
    
    private List<ProduitEpargne> extractProduitsFromJson(String json) {
        List<ProduitEpargne> produits = new ArrayList<>();
        
        // Retirer les crochets de début et fin si présents
        json = json.trim();
        if (json.startsWith("[")) json = json.substring(1);
        if (json.endsWith("]")) json = json.substring(0, json.length() - 1);
        
        // Diviser par les objets
        String[] objects = json.split("\\},\\{");
        
        for (String obj : objects) {
            obj = obj.replace("{", "").replace("}", "");
            
            int idProduit = extractIntValue(obj, "idProduit");
            String libelle = extractStringValue(obj, "libelle");
            String description = extractStringValue(obj, "description");
            double montantMinimum = extractDoubleValue(obj, "montantMinimum");
            double tauxInteret = extractDoubleValue(obj, "tauxInteret");
            int dureeMinimum = extractIntValue(obj, "dureeMinimum");
            
            produits.add(new ProduitEpargne(idProduit, libelle, description, montantMinimum, tauxInteret, dureeMinimum));
        }
        
        return produits;
    }
    
    private int extractIntValue(String json, String fieldName) {
        String pattern = "\"" + fieldName + "\":";
        int startIndex = json.indexOf(pattern);
        if (startIndex == -1) return 0;
        
        startIndex += pattern.length();
        while (startIndex < json.length() && Character.isWhitespace(json.charAt(startIndex))) {
            startIndex++;
        }
        
        int endIndex = startIndex;
        while (endIndex < json.length() && (Character.isDigit(json.charAt(endIndex)) || json.charAt(endIndex) == '-')) {
            endIndex++;
        }
        
        return Integer.parseInt(json.substring(startIndex, endIndex));
    }
    
    private double extractDoubleValue(String json, String fieldName) {
        String pattern = "\"" + fieldName + "\":";
        int startIndex = json.indexOf(pattern);
        if (startIndex == -1) return 0.0;
        
        startIndex += pattern.length();
        while (startIndex < json.length() && Character.isWhitespace(json.charAt(startIndex))) {
            startIndex++;
        }
        
        int endIndex = startIndex;
        while (endIndex < json.length()) {
            char c = json.charAt(endIndex);
            if (c == ',' || Character.isWhitespace(c)) break;
            endIndex++;
        }
        
        return Double.parseDouble(json.substring(startIndex, endIndex));
    }
    
    private String extractStringValue(String json, String fieldName) {
        String pattern = "\"" + fieldName + "\":\"";
        int startIndex = json.indexOf(pattern);
        if (startIndex == -1) return "";
        
        startIndex += pattern.length();
        int endIndex = json.indexOf("\"", startIndex);
        
        return json.substring(startIndex, endIndex);
    }
    
    private static double extractSoldeFromJson(String json) {
        // Méthode simple pour extraire "soldeCalcule" du JSON
        int startIndex = json.indexOf("\"soldeCalcule\":");
        if (startIndex == -1) {
            throw new RuntimeException("Field 'soldeCalcule' not found in JSON");
        }
        
        // Skip past the field name and colon
        startIndex += "\"soldeCalcule\":".length();
        
        // Skip whitespace
        while (startIndex < json.length() && Character.isWhitespace(json.charAt(startIndex))) {
            startIndex++;
        }
        
        // Find the end of the number (comma, brace, or end of string)
        int endIndex = startIndex;
        while (endIndex < json.length()) {
            char c = json.charAt(endIndex);
            if (c == ',' || c == '}' || Character.isWhitespace(c)) {
                break;
            }
            endIndex++;
        }
        
        String valueStr = json.substring(startIndex, endIndex).trim();
        return Double.parseDouble(valueStr);
    }
    
    public static class ProduitEpargne {
        private int idProduit;
        private String libelle;
        private String description;
        private double montantMinimum;
        private double tauxInteret;
        private int dureeMinimum;
        
        public ProduitEpargne(int idProduit, String libelle, String description, 
                             double montantMinimum, double tauxInteret, int dureeMinimum) {
            this.idProduit = idProduit;
            this.libelle = libelle;
            this.description = description;
            this.montantMinimum = montantMinimum;
            this.tauxInteret = tauxInteret;
            this.dureeMinimum = dureeMinimum;
        }
        
        public int getIdProduit() { return idProduit; }
        public String getLibelle() { return libelle; }
        public String getDescription() { return description; }
        public double getMontantMinimum() { return montantMinimum; }
        public double getTauxInteret() { return tauxInteret; }
        public int getDureeMinimum() { return dureeMinimum; }
    }
}
