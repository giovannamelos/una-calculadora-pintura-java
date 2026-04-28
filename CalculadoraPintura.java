public class CalculadoraPintura {

  public static void main(String[] args) {
     Scanner entrada = new Scanner(System.in);

     final double ALTURA_PAREDE = 2.7; // metros
     final double RENDIMENTO_LITRO = 10.0; // m²
     final double DESCONTO_ABERTURAS = 0.10 // 10% para portas/janelas

     \\ 1. Entrada de dados
     System.out.print("Digite o comprimento de um dos lados do quarto (em metros): ");
     double lado = entrada.nextDouble();

     \\ 2. Processamento Logico 
     double areaUsaParede = lado = ALTURA_PAREDE;
     double areaTotalParedes = areaUsaParede * 4;

     \\ Aplicando o desconto de portas e janelas 
     double areaLiquida = areaTotalParede * (1 - DESCONTO_ABERTURAS);

     \\ Calculo final de litros 
     double LitrosNecessarios = areaLiquida / RENDIMENTO_LITRO;

     \\ 3. Saída de dados fornecida 
     System.out.println("\n--- Resumo de Orçamento ---");
     System.out.println("Área bruta das paredes: %.2f m'\n", areaTotalParedes);
     System.out.println("Área a ser pintada (com descontos): %.2f m\n", areaLiquida);
     System.out.println("Total de tinta necessária: %.2f Litros\n", litrosNecessarios);
     System.out.println("----------------------------");

     entrada.close();

  }

}