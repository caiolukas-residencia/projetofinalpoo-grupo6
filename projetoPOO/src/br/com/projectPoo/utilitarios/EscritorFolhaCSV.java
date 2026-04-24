package br.com.projectPoo.utilitarios;

import br.com.projectPoo.modelos.FolhaPagamento;
import br.com.projectPoo.modelos.Funcionario;

import java.io.*;
import java.util.List;

/**
 * Exporta uma lista de FolhaDePagamento para um arquivo CSV.
 *
 * Formato de saída:
 *   NOME;CPF;INSS;IR;SALARIO_LIQUIDO
 *
 * Exemplo:
 *   Ana Silva;123.456.789-00;550.00;325.00;4125.00
 */
public class EscritorFolhaCSV {

    private static final String SEPARADOR      = ";";
    private static final String CABECALHO      = "NOME;CPF;INSS;IR;SALARIO_LIQUIDO";

    /**
     * Exporta a lista de folhas para o arquivo no caminho informado.
     * Cria o arquivo (e diretórios necessários) se não existirem.
     * Sobrescreve o arquivo caso já exista.
     */

    public void exportar(String caminhoArquivo, List<FolhaPagamento> folhas) {
        if (folhas == null || folhas.isEmpty()) {
            System.err.println("Nenhuma folha de pagamento para exportar.");
            return;
        }

        // Garante que os diretórios pai existam
        File arquivo = new File(caminhoArquivo);
        if (arquivo.getParentFile() != null) {
            arquivo.getParentFile().mkdirs();
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(arquivo))) {

            // Escreve o cabeçalho
            bw.write(CABECALHO);
            bw.newLine();

            // Escreve uma linha por folha
            for (FolhaPagamento folha : folhas) {
                String linha = formatarLinha(folha);
                bw.write(linha);
                bw.newLine();
            }

            System.out.printf("Exportação concluída: %d registro(s) gravado(s) em '%s'.%n",
                    folhas.size(), caminhoArquivo);

        } catch (IOException e) {
            System.err.println("Erro ao escrever o arquivo CSV: " + e.getMessage());
        }
    }

    /**
     * Formata um objeto FolhaDePagamento em uma linha CSV.
     */
    private String formatarLinha(FolhaPagamento folha) {
        Funcionario func = folha.getFuncionario();

        // 1. Extraímos apenas os 5 campos necessários
        String nome           = func != null ? func.getNome() : "";
        String cpf            = func != null ? func.getCpf()  : "";
        double valorInss      = folha.getValorInss();
        double valorIr        = folha.getValorIr();
        double salarioLiquido = folha.getSalarioLiquido();

        // 2. Juntamos tudo na ordem exata da documentação
        return String.join(SEPARADOR,
                escaparCampo(nome),
                cpf,
                String.format("%.2f", valorInss),
                String.format("%.2f", valorIr),
                String.format("%.2f", salarioLiquido)
        );
    }

    /**
     * Escapa campos que possam conter o separador ou quebras de linha,
     * envolvendo-os em aspas duplas.
     */
    private String escaparCampo(String valor) {
        if (valor == null) return "";
        if (valor.contains(SEPARADOR) || valor.contains("\"") || valor.contains("\n")) {
            return "\"" + valor.replace("\"", "\"\"") + "\"";
        }
        return valor;
    }
}
