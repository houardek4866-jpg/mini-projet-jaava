# Mini-Projet : Système de Gestion de Paie (POO & JDBC)

## Structure du projet

```
projet_paie/
├── IPaye.java                   ← Interface contrat de paie
├── InvalidWorkDataException.java← Exception personnalisée (checked)
├── Employe.java                 ← Classe abstraite (classe mère)
├── EmployeFixe.java             ← Salaire fixe + prime performance
├── EmployeHoraire.java          ← Payé à l'heure + heures sup
├── DatabaseConnection.java      ← Singleton connexion MySQL
├── EmployeDAO.java              ← Couche DAO (JDBC)
├── Main.java                    ← Programme principal (tests)
└── create_db.sql                ← Script SQL création base
```

---

## Réponses aux questions du sujet

### Question 1 — Polymorphisme sans instanceof
Le polymorphisme est assuré grâce à l'héritage et la redéfinition (@Override) de `calculerSalaireBrut()` dans chaque sous-classe :
- `EmployeFixe.calculerSalaireBrut()` retourne `salaireBase + primePerformance`
- `EmployeHoraire.calculerSalaireBrut()` applique la majoration des heures sup

La méthode `calculerNetAPayer()` est définie **une seule fois** dans `Employe` (classe mère). Elle appelle `calculerSalaireBrut()` qui est polymorphe. Donc quand on écrit :
```java
IPaye[] employes = { empFixe, empHoraire };
for (IPaye e : employes) {
    e.calculerNetAPayer();
}
```
Java appelle dynamiquement la bonne version selon le type réel de l'objet. **Aucun `instanceof` nécessaire.**

---

### Question 2 — Validation dès l'instanciation
La validation est faite **dans le constructeur** de chaque classe :
- `EmployeFixe` : vérifie `salaireBase >= 3000` sinon lance `InvalidWorkDataException`
- `EmployeHoraire` : vérifie `heuresTravaillees <= 240` sinon lance `InvalidWorkDataException`

Ainsi, il est **impossible** de créer un objet avec des données invalides.

---

### Question 3 — Conversion LocalDate ↔ SQL DATE
```java
// Java → SQL (dans save())
ps.setDate(4, java.sql.Date.valueOf(e.getDateEmbauche()));

// SQL → Java (dans findAll())
LocalDate date = rs.getDate("date_embauche").toLocalDate();
```
`Date.valueOf(LocalDate)` convertit directement sans passer par des String.

---

### Question 4 — Instanciation dynamique dans findAll()
On lit la colonne `type` en base :
```java
if ("FIXE".equals(type)) {
    
} else if ("HORAIRE".equals(type)) {
  
}
```

---

## Comment compiler et exécuter

### Sans MySQL (test des classes seulement)
```bash
javac *.java
java Main
```
La partie JDBC affichera une erreur de connexion (normal), mais tout le reste fonctionnera.

### Avec MySQL
1. Installer MySQL + le driver JDBC (mysql-connector-j)
2. Exécuter `create_db.sql` dans MySQL
3. Modifier les paramètres dans `DatabaseConnection.java` (URL, USER, PASSWORD)
4. Compiler avec le driver :
```bash
javac -cp mysql-connector-j-8.x.x.jar *.java
java -cp .:mysql-connector-j-8.x.x.jar Main
```

---

## Exemple de sortie attendue

```
=== Systeme de Gestion de Paie ===

--- TEST DES CLASSES METIER ---
EmployeFixe{nom='Ali Benmoussa', salaireBase=5000.0, primePerf=800.0, brut=5800.0, net=4698.00 DH}
  Salaire Brut       : 5800.0 DH
  Anciennete         : 3 ans
  Prime Anciennete   : 290.0 DH   (5% car anciennete entre 2 et 5 ans)
  Charges (20%)      : 1218.00 DH
  Net a Payer        : 4872.00 DH

EmployeHoraire{nom='Fatima Zahra', taux=50.0, heures=200.0, brut=9250.00, net=...}
  (180h × 50 = 9000) + (20h × 50 × 1.25 = 1250) = 10250 DH brut
  Anciennete > 5 ans -> prime 10%
```
