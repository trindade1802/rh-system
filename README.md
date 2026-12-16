# RH System

Aplicação web acadêmica para cadastrar funcionários, cargos e departamentos. Usa Java 17, Spring Boot, Spring Data JPA, Thymeleaf e MySQL.

## Executar localmente

1. Com Java 17 e Maven instalados, crie um banco de desenvolvimento chamado `rhdb` e uma conta MySQL com acesso a ele. O Hibernate cria as tabelas no primeiro acesso.
2. Configure `DB_USER` e `DB_PASSWORD` no ambiente do processo. A conexão usa `jdbc:mysql://localhost:3306/rhdb` por padrão. Para outro endereço, configure `DB_URL`.
3. Execute `mvn spring-boot:run` e abra [http://localhost:8080/funcionarios](http://localhost:8080/funcionarios).
4. Cadastre um departamento e um cargo antes de cadastrar o primeiro funcionário. Use registros fictícios.

O teste de contexto com `mvn test` requer a mesma configuração de banco.
