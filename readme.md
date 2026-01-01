# Compte Rendu TP 4 - Développement d'une Application Full-Stack avec Angular Framework et Spring Boot

Ce compte rendu détaille le quatrième TP réalisé dans le cadre du cours de développement web.  
L'objectif principal était de concevoir une application web full-stack séparant serveur et client.  
Le backend expose des endpoints REST et le frontend offre une interface réactive.

## Introduction

Dans ce TP, nous avons mis en place une architecture client-serveur moderne.  
Le backend Spring Boot gère la logique métier et les données.  
Le frontend Angular Framework fournit une SPA réactive consommant les APIs.

## Architecture 

L'application suit une architecture client-serveur claire et modulable.  
Chaque partie peut être développée et déployée indépendamment.  

- Le **backend** Spring Boot gère la logique métier et les endpoints REST.  
- La base **H2** en mémoire stocke temporairement les produits.  
- Le **frontend** Angular Framework constitue une application monopage réactive.  
- **Bootstrap** assure le style et la mise en page responsive.  

```mermaid
flowchart LR
  AngularClient[Angular Client] -->|REST API| SpringBootBackend[Spring Boot Backend]
  SpringBootBackend -->|JPA| H2Database[H2 Database]
  SpringBootBackend -->|JSON| AngularClient
```

## Technologies utilisées 

Nous utilisons plusieurs technologies pour le frontend et le backend.  

| Côté     | Technologies                                                             |
|----------|--------------------------------------------------------------------------|
| Backend  | Spring Boot, Spring Data JPA, Spring Web, H2, Lombok, Maven             |
| Frontend | Angular Framework, HttpClientModule, Bootstrap, icônes Bootstrap, npm    |

## Mise en œuvre du backend 

Le backend se structure en couches pour séparer les responsabilités.  

- **Entité Product** annotée JPA et validations pour assurer l'intégrité.  
- **ProductRepository** étend `JpaRepository` pour opérations CRUD.  
- **ProductService** centralise la logique métier sur les produits.  
- **ProductRestAPI** expose les endpoints REST et gère le CORS.  
- **CommandLineRunner** initialise la base H2 avec des produits de test.  

### Fichier principal Java

La classe principale contient le point d'entrée Spring Boot.  

| Nom de fichier                   | Description                                                      |
|----------------------------------|------------------------------------------------------------------|
| APPLICATION_BACKEND_IDRISS.java  | Point d'entrée et initialisation de la base H2 avec produits.    |

```java
@SpringBootApplication
public class APPLICATION_BACKEND_IDRISS {
    public static void main(String[] args) {
        SpringApplication.run(APPLICATION_BACKEND_IDRISS.class, args);
    }

    @Bean
    public CommandLineRunner initData(ProductRepository repo) {
        return args -> {
            repo.saveAll(Arrays.asList(
                new Product(null, "computer", 2300, true),
                new Product(null, "printer", 1200, false),
                new Product(null, "smart phone", 1100, true)
            ));
        };
    }
}
```

| Nom         | Prix | Sélectionné |
|-------------|------|-------------|
| computer    | 2300 | true        |
| printer     | 1200 | false       |
| smart phone | 1100 | true        |

## Documentation API

Les endpoints REST permettent la communication entre client et serveur.  
Chaque méthode renvoie des données JSON standardisées.

### GET /api/products

Récupère la liste de tous les produits.

```api
{
    "title": "Obtenir tous les produits",
    "description": "Récupère la liste complète des produits",
    "method": "GET",
    "baseUrl": "http://localhost:8080",
    "endpoint": "/api/products",
    "headers": [],
    "queryParams": [],
    "pathParams": [],
    "bodyType": "none",
    "responses": {
        "200": {
            "description": "Succès",
            "body": "[{\"id\":1,\"name\":\"computer\",\"price\":2300,\"selected\":true}]"
        }
    }
}
```

### DELETE /api/products/{id}

Supprime un produit par son identifiant.

```api
{
    "title": "Supprimer un produit",
    "description": "Supprime un produit par son id",
    "method": "DELETE",
    "baseUrl": "http://localhost:8080",
    "endpoint": "/api/products/{id}",
    "headers": [],
    "queryParams": [],
    "pathParams": [
        {
            "key": "id",
            "value": "ID du produit",
            "required": true
        }
    ],
    "bodyType": "none",
    "responses": {
        "204": {
            "description": "Aucun contenu"
        },
        "404": {
            "description": "Produit non trouvé",
            "body": "{\"error\":{\"message\":\"Produit non trouvé\"}}"
        }
    }
}
```

## Mise en œuvre du frontend 

Le frontend s'appuie sur Angular et suit une architecture par composants.  

- **ProductService** encapsule la communication HTTP avec le backend.  
- Le composant **Products** gère l'affichage et la suppression des produits.  
- Le template utilise **Bootstrap** et les icônes pour l'interface utilisateur.  

```html
<div class='p-3'>
  <div class='card-body'>
    <h3>Products</h3>
  </div>
  <div class='card-body'>
    <table class='table'>
      <thead>
        <tr>
          <th>Id</th>
          <th>Name</th>
          <th>Price</th>
          <th>Selected</th>
        </tr>
      </thead>
      @if (products) {
        <tbody>
          @for (p of products; track p){
            <tr>
              <td>{{p.id}}</td>
              <td>{{p.name}}</td>
              <td>{{p.price}}</td>
              <td>
                @if (p.selected) {
                  <i class='bi bi-check-circle'></i>
                }
                @else {
                  <i class='bi bi-circle'></i>
                }
              </td>
              <td>
                <button (click)='handleDelete(p)' class='btn btn-outline-danger'>
                  <i class='bi bi-trash'></i>
                </button>
              </td>
            </tr>
          }}
        </tbody>
      }}
    </table>
  </div>
</div>
```

## Problèmes et solutions 

Nous avons rencontré des défis techniques importants.  

- Erreurs CORS bloquant les appels entre origines.  
- Vue Angular non rafraîchie après réception des données.  

```card
{
    "title": "Résolution CORS",
    "content": "Ajout de @CrossOrigin(*) dans ProductRestAPI pour autoriser Angular."
}
```

```card
{
    "title": "Mise à jour Vue",
    "content": "Utilisation de ChangeDetectorRef.detectChanges() pour rafraîchir l'interface."
}
```

## Conclusion

Ce TP a permis de maîtriser une architecture full-stack moderne.  
L'initialisation des données via CommandLineRunner a facilité les tests.  
La séparation claire entre frontend et backend assure une maintenance plus simple.

## Captures d’écran

Voici les différents écrans et tests réalisés.

<img src="screenshots/a.png" alt="a" width="600" style="border:2px solid #003366; margin-bottom:10px;">
<img src="screenshots/b.png" alt="b" width="600" style="border:2px solid #003366; margin-bottom:10px;">
<img src="screenshots/c.png" alt="c" width="600" style="border:2px solid #003366; margin-bottom:10px;">
<img src="screenshots/d.png" alt="d" width="600" style="border:2px solid #003366; margin-bottom:10px;">
<img src="screenshots/e.png" alt="e" width="600" style="border:2px solid #003366; margin-bottom:10px;">
<img src="screenshots/f.png" alt="f" width="600" style="border:2px solid #003366; margin-bottom:10px;">
<img src="screenshots/g.png" alt="g" width="600" style="border:2px solid #003366; margin-bottom:10px;">
<img src="screenshots/h.png" alt="h" width="600" style="border:2px solid #003366; margin-bottom:10px;">


