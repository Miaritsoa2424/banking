#!/bin/bash

# === VARIABLES ===
WILDFLY_HOME="/home/miaritsoa/Documents/wildfly-37.0.1.Final"
PROJECT_DIR="$HOME/ITU/ArchiLog/banque-compte"
BUILD_DIR="$PROJECT_DIR/target"
CLIENT_SRC="$PROJECT_DIR/src/testclient/"      # dossier contenant TestClient.java
CLIENT_CLASS_DIR="$BUILD_DIR/client-classes"
REMOTE_JAR="$BUILD_DIR/banque-compte-remote.jar"
CLIENT_MAIN="src.testclient.ClientTest"   # nom complet de la classe main du client

# === ÉTAPE 1 : Nettoyage ===
echo "🧹 Nettoyage des anciens fichiers..."
rm -rf "$CLIENT_CLASS_DIR" "$REMOTE_JAR"
mkdir -p "$CLIENT_CLASS_DIR"

# === ÉTAPE 2 : Compilation des classes du projet ===
echo "⚙️  Compilation du projet EJB..."
mvn clean package -f "$PROJECT_DIR/pom.xml"
if [ $? -ne 0 ]; then
    echo "❌ Erreur lors de la compilation Maven"
    exit 1
fi

# === ÉTAPE 3 : Création du JAR contenant les Remote ===
echo "📦 Création du JAR Remote..."
cd "$BUILD_DIR/classes" || exit 1
jar cf "$REMOTE_JAR" $(find com/banque/services -name "*Remote.class")

# === ÉTAPE 4 : Compilation du client ===
echo "🧪 Compilation du client..."
javac -cp "$REMOTE_JAR:$WILDFLY_HOME/bin/client/jboss-client.jar" \
      -d "$CLIENT_CLASS_DIR" \
      $(find "$CLIENT_SRC" -name "*.java")

if [ $? -ne 0 ]; then
    echo "❌ Erreur lors de la compilation du client"
    exit 1
fi

# === ÉTAPE 5 : Exécution du client ===
echo "🚀 Exécution du client..."
java -cp "$CLIENT_CLASS_DIR:$REMOTE_JAR:$WILDFLY_HOME/bin/client/jboss-client.jar" \
     "$CLIENT_MAIN"

echo "✅ Terminé."
