# Projeto 1 — CSV para Banco de Dados

Aplicação Spring Boot e Maven para importar o dataset Cyber Security Attacks para PostgreSQL.

## Etapas

1. Preparar o ambiente e criar um projeto executável — Java 25 compilou; Maven Wrapper configurado.
2. Analisar as 25 colunas e modelar AtaqueCibernetico — concluída; veja [análise e modelagem](MODELAGEM.md).
3. Ler o CSV e contar registros — concluída; execução conferida com BOM, vírgulas e quebra de linha em campos.
4. Converter cada registro em AtaqueCibernetico — concluída; o mapper usa o construtor completo e os tipos definidos no modelo.
5. Validar os dados e tratar exceções — concluída; interface, classe abstrata, validações por campo e exceção com número do registro.
6. Configurar PostgreSQL e mapear classes para tabelas.
7. Persistir registros e conferir por SQL.
8. Tratar falhas de importação e gerar relatório de erros.
9. Impedir duplicidades em novas importações.
10. Testar o processo completo e documentar a execução.

O projeto usa Java 25. O dataset tem 25 cabeçalhos e 40.000 registros.

## Executar a validação e conversão do CSV

Baixe `cybersecurity_attacks.csv` da [página do Kaggle](https://www.kaggle.com/datasets/teamincribo/cyber-security-attacks?select=cybersecurity_attacks.csv), coloque-o em `data/` e rode no PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

O Maven Wrapper usa o Maven 3.10.2 definido pelo projeto e o baixa na primeira execução, se necessário. No macOS/Linux, use `sh ./mvnw spring-boot:run`.

Por padrão, o programa lê `data/cybersecurity_attacks.csv`. Para passar outro caminho no PowerShell:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--csv=C:/dados/cybersecurity_attacks.csv"
```

A leitura e a conversão validam o cabeçalho, a quantidade de campos, a data, os tipos numéricos, IPs, portas e tamanho do pacote. Valores opcionais vazios permanecem como `null`. Um erro informa o número do registro e interrompe a execução; o relatório agregado será implementado no passo 8.
