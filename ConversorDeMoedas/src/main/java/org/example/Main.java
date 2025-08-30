package  br.com.main;

import br.com.model.ConversorDeMoeda;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
            try {
                int option = -1;
                ConversorDeMoeda conversorDeMoeda = new ConversorDeMoeda();
                double valor = 0;
                String moedaOrigem, moedaDestino;
                double taxaDolar = 5.47;
                double taxaEuro = 6.35;
                double taxaLibra = 7.43;

                while (option != 0) {

                    var menu = """
                               OPÇÕES
                                
                            1 - Digitar Valor
                            2 - Escolher moeda de Origem
                            3 - Escolher moeda de Destino
                            
                            0 - Sair
                            """;
                    option = Integer.parseInt(JOptionPane.showInputDialog(menu));

                    switch (option) {
                        case 1:
                            valor = Double.parseDouble(JOptionPane.showInputDialog("Digite o valor para transferência"));
                            conversorDeMoeda.setValor(valor);
                            break;
                        case 2:
                            moedaOrigem = JOptionPane.showInputDialog("Digite a moeda de Origem");
                            conversorDeMoeda.setMoedaOrigem(moedaOrigem);
                            break;
                        case 3:
                            moedaDestino = JOptionPane.showInputDialog("Digite a moeda de Destino");
                            if (moedaDestino.equalsIgnoreCase("dolar")) {
                                conversorDeMoeda.setTaxa(taxaDolar);
                            } else if (moedaDestino.equalsIgnoreCase("euro")) {
                                conversorDeMoeda.setTaxa(taxaEuro);
                            } else if (moedaDestino.equalsIgnoreCase("Libra")) {
                                conversorDeMoeda.setTaxa(taxaLibra);
                            } else {
                                conversorDeMoeda.setTaxa(0);
                            }
                            conversorDeMoeda.setMoedaDestino(moedaDestino);
                            break;
                        case 4:
                            JOptionPane.showMessageDialog(null, String.format("Dados de Conversão: \nValor Inicial: %2f %s \n Valor final: %.2f %s",
                            conversorDeMoeda.getValor(), conversorDeMoeda.getMoedaOrigem(), conversorDeMoeda.converterMoeda(conversorDeMoeda.getValor(),
                            conversorDeMoeda.getTaxa()), conversorDeMoeda.getMoedaDestino()));
                            break;
                        case 0:
                            JOptionPane.showMessageDialog(null, "Obrigado pela interação", "INFORMAÇÃO", JOptionPane.INFORMATION_MESSAGE);
                            break;
                        default:
                            JOptionPane.showMessageDialog(null, "Esse valor não existe", "ATENÇÃO", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            }   catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Erro: " + e.getMessage(), "ERRO", JOptionPane.ERROR_MESSAGE);
            }
    }
}