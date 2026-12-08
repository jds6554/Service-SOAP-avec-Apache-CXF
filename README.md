# TP SOAP avec Apache CXF (Code-First → WSDL → Client → WS-Security)

Ce projet implémente toutes les étapes du TP :

1. **Modèle JAXB** : `com.example.cxf.model.Person`
2. **Service SOAP Code-First** : `com.example.cxf.api.HelloService` & `com.example.cxf.impl.HelloServiceImpl`
3. **Exposition locale & WSDL** : `com.example.cxf.Server`
4. **Client SOAP** : `com.example.cxf.Client`
5. **Sécurité WS-Security (UsernameToken)** : `com.example.cxf.SecuredServer`, `com.example.cxf.SecuredClient`, `UTPasswordCallback`, `ClientPasswordCallback`

## Prérequis
- **JDK 17+** (`java -version`)
- **Apache Maven** (`mvn -version`)

## Exécution

### 1. Compiler le projet
```bash
mvn clean compile
```

### 2. Lancer le serveur SOAP non sécurisé
```bash
mvn exec:java -Dexec.mainClass="com.example.cxf.Server"
```
Le WSDL est accessible sur : `http://localhost:8080/services/hello?wsdl`

### 3. Tester avec le client SOAP (dans un autre terminal)
```bash
mvn exec:java -Dexec.mainClass="com.example.cxf.Client"
```

### 4. Lancer le serveur sécurisé (WS-Security UsernameToken)
```bash
mvn exec:java -Dexec.mainClass="com.example.cxf.SecuredServer"
```
Identifiants configurés : `student` / `secret123`.

### 5. Tester avec le client sécurisé (dans un autre terminal)
```bash
mvn exec:java -Dexec.mainClass="com.example.cxf.SecuredClient"
```
