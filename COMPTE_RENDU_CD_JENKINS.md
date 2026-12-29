# Compte Rendu — Automatisation du processus CD avec Jenkinsfile

**Étudiant :** Aziz Jdidi (`4ssa16`)  
**Dépôt GitHub :** `https://github.com/aziz875/4ssa16-azizjdidi`  
**Docker Hub :** `azizj11/backend-app:latest`

---

## 1. Les différentes étapes du pipeline CD (`backend/Jenkinsfile`)

Le pipeline Jenkins automatise l'intégration et le déploiement continu selon les étapes suivantes :

1. **Checkout** : Récupération du code source depuis le dépôt GitHub (`main`) via `checkout scm`.
2. **Build & Tests Maven** : Compilation et exécution des tests (`mvn -B clean test`) dans `backend/`. Les tests utilisent une base H2 en mémoire et ne dépendent pas du conteneur MySQL de déploiement.
3. **SonarQube Analysis** : Analyse statique de la qualité du code sur SonarQube (`-Dsonar.projectKey=devops-backend`) à l'aide du jeton stocké dans les Credentials Jenkins (`sonarqube-token`).
4. **Quality Gate** : Attente du résultat SonarQube (délai maximal de 5 minutes). Le pipeline s'arrête si le Quality Gate échoue.
5. **Package Maven** : Génération du JAR (`mvn -B package -DskipTests`) uniquement après la réussite des tests et du Quality Gate.
6. **Docker Build** : Construction de l'image Docker à partir de `backend/Dockerfile` avec les tags `backend-app:latest` et `azizj11/backend-app:latest`.
7. **Docker Push** : Authentification au registre Docker Hub via les Credentials Jenkins (`dockerhub-creds`) et publication de l'image.
8. **Déploiement MySQL** : Création du réseau Docker (`devops-stack_default`) et lancement du conteneur `mysql` (`mysql:8.0`) avec la base `test_db`.
9. **Déploiement backend-app** : Arrêt et suppression de l'ancien conteneur `backend-app` s'il existe, récupération (`docker pull`) de l'image publiée, puis lancement du nouveau conteneur `backend-app` connecté au conteneur `mysql`.
10. **Vérification avec logs** : Exécution de `docker ps` et `docker logs backend-app` pour confirmer que les conteneurs fonctionnent et que Spring Boot a démarré correctement.

**Configuration Jenkins/SonarQube requise :** le plugin SonarQube Scanner for Jenkins doit être installé, le credential `sonarqube-token` doit exister, et un webhook SonarQube doit pointer vers `http://<URL_JENKINS>/sonarqube-webhook/` pour que l'étape Quality Gate reçoive le résultat. `SONAR_URL` dans le Jenkinsfile doit être une adresse accessible depuis l'agent Jenkins.

---

## 2. Les commandes Docker utilisées

- **Construction de l'image :**
  ```bash
  docker build -t backend-app:latest -t azizj11/backend-app:latest -t azizj11/azizjdidi-4ssa16-appgestiondesprojets:latest ./backend
  ```

- **Connexion et publication sur Docker Hub :**
  ```bash
  echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin
  docker push azizj11/backend-app:latest
  docker push azizj11/azizjdidi-4ssa16-appgestiondesprojets:latest
  ```

- **Création du réseau et lancement du conteneur MySQL :**
  ```bash
  docker network create devops-stack_default || true
  docker run -d \
    --name mysql \
    --network devops-stack_default \
    --restart unless-stopped \
    -e MYSQL_ROOT_PASSWORD=root \
    -e MYSQL_DATABASE=test_db \
    -p 3307:3306 \
    mysql:8.0
  ```

- **Mise à jour et déploiement du conteneur `backend-app` :**
  ```bash
  docker rm -f backend-app devops-backend || true
  docker pull azizj11/backend-app:latest
  docker run -d \
    --name backend-app \
    --network devops-stack_default \
    --restart unless-stopped \
    -p 8081:8081 \
    -e SPRING_DATASOURCE_URL="jdbc:mysql://mysql:3306/test_db?createDatabaseIfNotExist=true" \
    -e SPRING_DATASOURCE_USERNAME=root \
    -e SPRING_DATASOURCE_PASSWORD=root \
    azizj11/backend-app:latest
  ```

- **Vérification des conteneurs et des logs :**
  ```bash
  docker ps
  docker logs backend-app
  ```

---

## 3. Captures d'écran de validation

### 3.1 Pipeline Jenkins terminé avec le statut `SUCCESS`
*(Insérer ici la capture d'écran de `http://localhost:8080/job/4ssa16-devops-pipeline/` montrant toutes les étapes en vert et `Finished: SUCCESS`.)*

### 3.2 Commande `docker ps` montrant les conteneurs `mysql` et `backend-app`
*(Insérer ici la capture d'écran de `docker ps` dans le terminal WSL ou dans la Console Output de Jenkins.)*

### 3.3 Logs confirmant le démarrage du backend (`docker logs backend-app`)
*(Insérer ici la capture d'écran de `docker logs backend-app` montrant `Started BackendApplication in ... seconds`.)*
