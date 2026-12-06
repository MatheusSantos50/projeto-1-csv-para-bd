# Projeto 1 — CSV para Banco de Dados

Aplicação Spring Boot e Maven para importar o dataset Cyber Security Attacks para PostgreSQL.

## Etapas

1. Preparar o ambiente e criar um projeto executável — Java 25 compilou; Maven Wrapper configurado.
2. Analisar as 25 colunas e modelar AtaqueCibernetico — concluída; veja [análise e modelagem](MODELAGEM.md).
3. Ler o CSV e contar registros — concluída; execução conferida com BOM, vírgulas e quebra de linha em campos.
4. Converter cada registro em AtaqueCibernetico — concluída; o mapper usa o construtor completo e os tipos definidos no modelo.
5. Validar os dados e tratar exceções — concluída; interface, classe abstrata, validações por campo e exceção com número do registro.
6. Configurar PostgreSQL e mapear classes para tabelas — concluída; tabela `ataque_cibernetico` verificada no PostgreSQL com 26 colunas (25 do CSV e `id`).
7. Persistir registros e conferir por SQL — concluída; `AtaqueCiberneticoRepository.saveAll` grava os objetos lidos e validados.
8. Tratar falhas de importação e gerar relatório de erros — concluída; registros inválidos são registrados e separados em relatório CSV enquanto os válidos seguem para o banco.
9. Impedir duplicidades em novas importações — concluída; impressão digital SHA-256 dos 25 campos e restrição única no PostgreSQL.
10. Testar o processo completo e documentar a execução — concluída; teste de integração JUnit com banco H2 isolado.

O projeto usa Java 25. O dataset tem 25 cabeçalhos e 40.000 registros.

## PostgreSQL

A aplicação conecta ao banco `cybersecurity`. A entidade `AtaqueCibernetico` é mapeada para a tabela `ataque_cibernetico`, com chave primária `id` gerada pelo banco. O Hibernate cria ou atualiza o esquema durante o desenvolvimento.

No computador usado no desenvolvimento, o serviço PostgreSQL 18 está instalado como `postgresql-x64-18`. Se estiver parado, abra o PowerShell como Administrador e inicie-o:

```powershell
Start-Service postgresql-x64-18
```

Crie o banco uma vez, usando a senha configurada na instalação do PostgreSQL:

```powershell
psql -U postgres -c "CREATE DATABASE cybersecurity;"
```

Defina a senha local da conexão no PowerShell; ela não fica salva no repositório:

```powershell
$env:DB_USERNAME = "postgres"
$env:DB_PASSWORD = "SUA_SENHA_LOCAL"
```

A URL padrão é `jdbc:postgresql://localhost:5432/cybersecurity`. Para usar outra URL ou usuário, defina também `DB_URL` ou altere `DB_USERNAME`.

## Executar a validação e conversão do CSV

Baixe `cybersecurity_attacks.csv` da [página do Kaggle](https://www.kaggle.com/datasets/teamincribo/cyber-security-attacks?select=cybersecurity_attacks.csv), coloque-o em `data/` e rode:

```powershell
.\mvnw.cmd spring-boot:run
```

O Maven Wrapper usa o Maven 3.10.2 definido pelo projeto e o baixa na primeira execução, se necessário. No macOS/Linux, use `sh ./mvnw spring-boot:run`.

Por padrão, o programa lê `data/cybersecurity_attacks.csv`. Para passar outro caminho no PowerShell:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--csv=C:/dados/cybersecurity_attacks.csv"
```

A leitura e a conversão validam o cabeçalho, a quantidade de campos, a data, os tipos numéricos, IPs, portas e tamanho do pacote. Valores opcionais vazios permanecem como `null`. Cada registro é tratado separadamente: os inválidos são ignorados, registrados no log e incluídos em um relatório CSV; os válidos continuam para persistência. Falhas gerais de arquivo, cabeçalho ou sintaxe do CSV interrompem a importação e aparecem no log.

Quando houver registros inválidos, o relatório padrão é criado em `relatorios/erros-importacao-<data>-<id>.csv`, com as colunas `numero_registro` e `erro`. Para escolher outro caminho, passe `--relatorio-erros` como argumento da aplicação:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--relatorio-erros=C:/dados/erros-importacao.csv"
```

A configuração JPA cria a tabela ao iniciar a aplicação com o banco disponível. O runner agora persiste os objetos convertidos com Spring Data JPA e informa quantos registros foram gravados na execução.

Depois de executar a importação, confira os dados diretamente no PostgreSQL:

```sql
SELECT COUNT(*) AS total_registros FROM ataque_cibernetico;

SELECT id, event_timestamp, source_ip_address, destination_ip_address, attack_type
FROM ataque_cibernetico
ORDER BY id DESC
LIMIT 10;
```

O processo calcula uma impressão digital SHA-256 dos 25 campos para comparar os registros do arquivo com os já armazenados. Registros repetidos no banco ou dentro do próprio CSV são ignorados. O PostgreSQL também mantém uma restrição única na coluna `csv_fingerprint` como proteção adicional. Ao final, o console informa quantos registros foram inseridos e quantos duplicados foram ignorados.

## Testes automatizados

Execute os testes no Windows PowerShell, na pasta do projeto:

```powershell
.\mvnw.cmd test
```

O teste de integração inicia a aplicação Spring com um banco H2 em memória, sem alterar o PostgreSQL de desenvolvimento. Ele importa um CSV de fixture com registros válidos e inválidos, confere a gravação e o relatório de erros e executa a mesma importação novamente para confirmar que nenhuma duplicata é criada. Para compilar, testar e empacotar em uma única execução:

```powershell
.\mvnw.cmd clean verify
```

## Roteiro de execução completa

1. Instale o Java 25 e deixe o PostgreSQL em execução.
2. Crie o banco `cybersecurity` uma vez e defina `DB_USERNAME` e `DB_PASSWORD` no PowerShell, como explicado acima.
3. Baixe `cybersecurity_attacks.csv` da página do Kaggle e coloque-o em `data/cybersecurity_attacks.csv`.
4. Rode `.\mvnw.cmd test` para executar o teste de integração automatizado.
5. Rode `.\mvnw.cmd spring-boot:run` para importar o arquivo real.
6. Confira no console os totais persistidos e ignorados. Se houver linhas inválidas, abra o relatório criado em `relatorios/`.
7. Execute novamente o mesmo comando: registros já importados devem aparecer como duplicados ignorados.
8. Use as consultas SQL abaixo para conferir a tabela e verificar que nenhum fingerprint aparece mais de uma vez.

```sql
SELECT COUNT(*) AS total_registros FROM ataque_cibernetico;

SELECT csv_fingerprint, COUNT(*) AS quantidade
FROM ataque_cibernetico
GROUP BY csv_fingerprint
HAVING COUNT(*) > 1;
```
