# Projeto 1 — CSV para Banco de Dados

Aplicação Spring Boot e Maven para importar o dataset Cyber Security Attacks para PostgreSQL.

## Etapas

1. Preparar ambiente e criar projeto executável — compilação Java 25 confirmada; execução completa pendente.
2. Analisar as 25 colunas e modelar AtaqueCibernetico — concluída; veja [análise e modelagem](MODELAGEM.md).
3. Ler corretamente o CSV e contar registros — concluída.
4. Converter registros CSV em objetos Java.
5. Validar os dados e tratar exceções.
6. Configurar PostgreSQL e mapear classes para tabelas.
7. Persistir registros e conferir por SQL.
8. Tratar falhas de importação e gerar relatório de erros.
9. Impedir duplicidades em novas importações.
10. Testar o processo completo e documentar a execução.

O projeto usa Java 25. O dataset tem 25 cabeçalhos e 40.000 registros.

## Executar a contagem do CSV

Baixe `cybersecurity_attacks.csv` da [página do Kaggle](https://www.kaggle.com/datasets/teamincribo/cyber-security-attacks?select=cybersecurity_attacks.csv), coloque-o em `data/` e rode:

```powershell
mvn spring-boot:run
```

Por padrão, o programa lê `data/cybersecurity_attacks.csv`. Para passar outro caminho:

```powershell
mvn spring-boot:run "-Dspring-boot.run.arguments=--csv=C:/dados/cybersecurity_attacks.csv"
```

O leitor usa UTF-8, trata BOM inicial, aspas e campos que contenham vírgulas ou quebras de linha. Ele valida os 25 cabeçalhos na ordem esperada e imprime a quantidade de registros de dados (sem contar o cabeçalho).
