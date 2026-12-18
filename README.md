<p align="center">
  <img src="./docs/banner.svg" alt="E-commerce sécurisé — Spring Boot, Angular et Keycloak" width="960">
</p>

# E-commerce sécurisé

Application de consultation de produits et de commandes, organisée en microservices Spring Boot. Le frontend Angular utilise Keycloak pour la session et les rôles. Les API vérifient les jetons JWT avec Spring Security.

<p align="center">
  <img src="./docs/architecture.svg" alt="Angular communique avec Keycloak et les API. Order Service appelle Inventory Service via OpenFeign." width="960">
</p>

## 01 — Backend

Les deux services exposent des API REST et utilisent chacun une base H2 en mémoire. Keycloak fournit les jetons et les rôles du realm `zoungrana-realm`.

### Inventory Service

Port `8081` · Catalogue et stock des produits.

| Route | Accès |
| --- | --- |
| `GET /api/products` | Rôle `ADMIN` |
| `GET /api/products/{id}` | Rôle `USER` |
| `GET /api/auth` | Utilisateur authentifié |

Le service charge des produits de démonstration au démarrage. Les rôles du jeton sont convertis en autorités Spring Security.

<details>
  <summary>Authentification et contrôle des rôles</summary>
  <p>Obtention d’un jeton pour un compte administrateur.</p>
  <img src="./captures/authentification-charly-qui-a-un-role-admin.png" alt="Authentification du compte administrateur" width="780">
  <p>Obtention d’un jeton pour un compte utilisateur.</p>
  <img src="./captures/authentification-laurene-role-user.png" alt="Authentification du compte utilisateur" width="780">
  <p>Lecture des autorités du compte utilisateur.</p>
  <img src="./captures/laurene-a-un-role-user-pas-de-role-admin-preuve.png" alt="Autorités du compte USER" width="780">
  <p>La liste des produits répond avec le rôle <code>ADMIN</code>.</p>
  <img src="./captures/charly-peut-voir-les-produits-car-il-a-un-role-admin.png" alt="Réponse 200 pour le rôle ADMIN" width="780">
  <p>Un compte sans ce rôle reçoit une réponse <code>403</code>.</p>
  <img src="./captures/laurene-peut-pas-acceder-aux-produits-car-il-a-pas-le-role-admin-necessaire.png" alt="Réponse 403 sans rôle ADMIN" width="780">
  <p>Appel de l’API depuis un client HTTP avec un jeton Bearer.</p>
  <img src="./captures/http-client-authentification-et-acces-ressource-protege.png" alt="Appel HTTP authentifié des produits" width="780">
</details>

<details>
  <summary>Ancien écran de connexion Spring Security</summary>
  <p>Capture d’une étape antérieure du développement. La configuration actuelle utilise Keycloak comme fournisseur d’identité.</p>
  <img src="./captures/login-spring-security.png" alt="Ancien formulaire de connexion Spring Security" width="780">
</details>

### Order Service

Port `8082` · Consultation des commandes et de leurs lignes.

| Route | Accès |
| --- | --- |
| `GET /api/orders` | Utilisateur authentifié |
| `GET /api/orders/{id}` | Utilisateur authentifié |

Le service récupère les produits auprès d’Inventory Service via OpenFeign. Un intercepteur transmet le jeton Bearer à cet appel. Les lignes sont enrichies avec les informations produit disponibles.

<details>
  <summary>Accès à l’API des commandes</summary>
  <p>Sans jeton, l’API répond <code>401</code>.</p>
  <img src="./captures/orders-service-access-sans-token-impossible.png" alt="Réponse 401 sans jeton" width="780">
  <p>Avec un jeton valide, la liste est accessible.</p>
  <img src="./captures/orders-service-securise-access-avec-token.png" alt="Réponse 200 avec jeton" width="780">
</details>

## 02 — Frontend Angular

Application Angular sur `http://localhost:4200`. La session Keycloak et les gardes de navigation contrôlent l’accès aux écrans. Les signaux portent les données affichées.

### Connexion et navigation

La connexion passe par le realm Keycloak. Le menu masque le lien vers les produits lorsque le rôle `ADMIN` est absent.

<p><img src="./captures/frontend-connexion-avec-charly-admin.png" alt="Écran de connexion Keycloak" width="760"></p>

<details>
  <summary>Menu avec un compte USER</summary>
  <img src="./captures/pour-laurene-produit-masque-dans-le-menu.png" alt="Menu sans lien Products pour USER" width="900">
</details>

### Produits

La page présente les identifiants, noms, prix et quantités du catalogue. La route `/products` demande le rôle `ADMIN`.

<p><img src="./captures/charly-frontent-peut-voir-les-produits.png" alt="Catalogue des produits affiché pour ADMIN" width="960"></p>

### Commandes

La route `/orders` demande le rôle `USER`. La liste affiche la date, l’état et le nombre de lignes. La page de détail présente les produits, quantités, montants et total.

<p><img src="./captures/orders.png" alt="Liste des commandes avec accès au détail" width="960"></p>
<p><img src="./captures/orders-role-users-ui-access-laurene-user.png" alt="Commandes accessibles au compte USER" width="960"></p>
<p><img src="./captures/order-details.png" alt="Détail d’une commande et total" width="960"></p>

## Démarrage local

### Prérequis

- Java 21 et Node.js avec npm.
- Keycloak accessible sur `http://localhost:8080`, avec le realm `zoungrana-realm` et le client `ecom-app-ang`.
- Les rôles de realm `ADMIN` et `USER` attribués aux comptes concernés. L’accès au détail produit exige `USER`, y compris pour un administrateur qui consulte les commandes.

### Configuration Keycloak

Pour le client Angular, activer **Standard Flow**, utiliser un client public avec PKCE et renseigner les adresses suivantes.

| Paramètre | Valeur locale |
| --- | --- |
| Valid redirect URIs | `http://localhost:4200/*` |
| Web origins | `http://localhost:4200` |

Vérifier que les rôles nécessaires figurent dans les jetons. Les API utilisent l’issuer du realm et son endpoint de clés publiques, configurés dans leurs fichiers `application.properties`.

### Lancer les services

Depuis la racine du dépôt, lancer chaque commande dans un terminal distinct.

```powershell
Set-Location inventory-service
.\mvnw.cmd spring-boot:run
```

```powershell
Set-Location order-service
.\mvnw.cmd spring-boot:run
```

```powershell
Set-Location ecom-angular-app
npm ci
npm start
```

Ouvrir `http://localhost:4200`. Pour appeler les API protégées depuis Angular, les requêtes doivent transmettre `Authorization: Bearer <access_token>`. Vérifier la configuration de l’intercepteur HTTP si les API répondent `401`.

## Organisation du dépôt

```text
inventory-service/   API du catalogue et du stock
order-service/       API des commandes et client OpenFeign
ecom-angular-app/    Interface Angular et intégration Keycloak
captures/            Captures des parcours et réponses HTTP
docs/                Illustrations du README
```

Les bases H2 sont recréées au démarrage. Les données de démonstration sont générées par les services. Les captures de requêtes ont été masquées lorsque des identifiants ou des jetons étaient visibles.
