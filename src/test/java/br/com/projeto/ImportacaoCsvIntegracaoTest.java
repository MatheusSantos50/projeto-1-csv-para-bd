package br.com.projeto;

import br.com.projeto.repository.AtaqueCiberneticoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.DefaultApplicationArguments;
import org.springframework.boot.test.context.SpringBootTest;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(
        args = {
                "--csv=src/test/resources/cybersecurity_attacks_test.csv",
                "--relatorio-erros=target/test-reports/step10-errors.csv"
        },
        properties = {
                "spring.datasource.url=jdbc:h2:mem:importacao;DB_CLOSE_DELAY=-1",
                "spring.datasource.driver-class-name=org.h2.Driver",
                "spring.datasource.username=sa",
                "spring.datasource.password="
        }
)
class ImportacaoCsvIntegracaoTest {
    private static final String CSV_FIXTURE = "src/test/resources/cybersecurity_attacks_test.csv";
    private static final String RELATORIO = "target/test-reports/step10-errors.csv";

    @Autowired
    private AtaqueCiberneticoRepository repositorio;

    @Autowired
    private ConversaoCsvRunner runner;

    @Test
    void importaValidosRelataInvalidosEIgnoraDuplicidadesAoReexecutar() throws Exception {
        assertEquals(1, repositorio.count(), "A primeira execução deve gravar apenas o registro único válido.");
        assertEquals("STEP10-FIXTURE-ATTACK", repositorio.findAll().getFirst().getAttackSignature());

        List<String> linhasRelatorio = Files.readAllLines(Path.of(RELATORIO));
        assertEquals(3, linhasRelatorio.size(), "O relatório deve conter cabeçalho e duas linhas inválidas.");
        assertTrue(linhasRelatorio.get(1).startsWith("3,"));
        assertTrue(linhasRelatorio.get(1).contains("Packet Length"));
        assertTrue(linhasRelatorio.get(2).startsWith("4,"));
        assertTrue(linhasRelatorio.get(2).contains("24 campos"));

        runner.run(new DefaultApplicationArguments(
                "--csv=" + CSV_FIXTURE,
                "--relatorio-erros=" + RELATORIO
        ));

        assertEquals(1, repositorio.count(), "A segunda execução não deve inserir duplicatas.");
        assertEquals(3, Files.readAllLines(Path.of(RELATORIO)).size());
    }
}
