# 💰 Sistema Bancário Digital

Projeto desenvolvido utilizando:

- Java 21+
- Spring Boot 3
- Spring Framework 6
- Spring Data JPA
- Banco H2
- Swagger OpenAPI
- Angular 21
- Maven
- JUnit 5

---

## Funcionalidades

### Conta Bancária

- Criar conta
- Consultar saldo
- Consultar cheque especial
- Depositar dinheiro
- Sacar dinheiro
- Pagar boleto
- Verificar utilização do cheque especial

---

## Regras de Negócio

### Cheque Especial

- Depósito inicial até R$ 500,00:
  - Cheque especial = R$ 50,00

- Depósito inicial acima de R$ 500,00:
  - Cheque especial = 50% do valor depositado

### Taxa

Ao utilizar o cheque especial:

- Taxa de 20% sobre o valor utilizado
- Cobrada no próximo depósito

---

## Backend

### Executar

```bash
mvn spring-boot:run
```
Swagger
```
http://localhost:8080/swagger-ui.html
```
```H2 Console
http://localhost:8080/h2-console
```
```Frontend Instalar Dependências
npm install
Executar
ng serve
Acessar
http://localhost:4200
```
Autor

Edvan Figuerêdo
