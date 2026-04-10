package testepratico.iniflex.lucaspontessoares;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Principal {

    public void inserirFuncionarios(List<Funcionario> funcionarios){     
        try {
            funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
            funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
            funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
            funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
            funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
            funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
            funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
            funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
            funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
            funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));
        } catch (Exception e) {
            System.out.println("Erro ao inserir funcionarios");
        }
    }
    
    public void removerFuncionarioPeloNome(List<Funcionario> funcionarios, String nome){
        // Se realmente for remover pelo nome, não pelo ID como falei
        // Poderia fazer um lowerCase, tirar acento, para não ter problema
        funcionarios.removeIf(f -> f.getNome().equals(nome));
    }
    
    public String formatarDataNascimento(LocalDate data){
        return data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }
    
    public String formatarSalario(BigDecimal salario){
        String salario_string = salario.toString();
        
        int posicaoPonto = salario_string.lastIndexOf(".");
        String centavos = salario_string.substring(posicaoPonto + 1);
        String dinheiro = salario_string.substring(0, posicaoPonto); 
        
        StringBuilder dinheiro_milhar = new StringBuilder(dinheiro);

        for (int i = dinheiro.length() - 3; i > 0; i -= 3) {
            dinheiro_milhar.insert(i, ".");
        }

        return dinheiro_milhar.toString() + "," + centavos;
    }
    
    public void imprimirFuncionarios(List<Funcionario> funcionarios){
        System.out.println("---Lista de Todos Funcionarios: ---");
        System.out.println("Nome | Data Nascimento | Salario | Funcao");
        for(Funcionario f: funcionarios){
            
            String data_nascimento_formatada = formatarDataNascimento(f.getData_nascimento());
            String salario_formatado = formatarSalario(f.getSalario());
            
            System.out.println(f.getNome() + " | " + data_nascimento_formatada + " | " + salario_formatado + " | " + f.getFuncao());
        }
    }
    
    public void aumentoPorcentagem(List<Funcionario> funcionarios, double porcentagem){
        if(porcentagem < 0){
            System.out.println("A porcentagem nao pode ser negativa.");
            return;
        }
        
        double fator = 1 + (porcentagem / 100.0);
        BigDecimal multiplicador = BigDecimal.valueOf(fator);

        for (Funcionario f : funcionarios) {
            BigDecimal novoSalario = f.getSalario().multiply(multiplicador);
        
            f.setSalario(novoSalario);
        }
    }
    
    public Map<String, List<Funcionario>> agruparPorFuncao(List<Funcionario> funcionarios) {
        Map<String, List<Funcionario>> funcionarios_por_funcao = new HashMap<>();

        for (Funcionario f : funcionarios) {
            String funcao = f.getFuncao();

            if (!funcionarios_por_funcao.containsKey(funcao)) {
                funcionarios_por_funcao.put(funcao, new ArrayList<>());
            }

            funcionarios_por_funcao.get(funcao).add(f);
        }

        return funcionarios_por_funcao;
    }
    
    public void imprimirAgrupadosPorFuncao(Map<String, List<Funcionario>> mapa) {
        System.out.println("\nFuncionarios agrupados por funcao: ");
        
        for (String funcao : mapa.keySet()) {
            System.out.println(funcao + ":");
            for (Funcionario f : mapa.get(funcao)) {
                System.out.println(" - " + f.getNome());
            }
        }
    }
    
    public void imprimirFuncionariosAniversarioMes(List<Funcionario> funcionarios, int mes){
        System.out.println("\nFuncionarios que fazem aniversario no mes " + mes + ":");
        
        for (Funcionario f : funcionarios) {
            int mes_nascimento = f.getData_nascimento().getMonthValue();
            
            if(mes == mes_nascimento){
                System.out.println(" - " + f.getNome());
            }
        }
    }   
    
    public void imprimirFuncionarioMaiorIdade(List<Funcionario> funcionarios) {
        List<Funcionario> maisVelhos = new ArrayList<>();
        int idade_maior = 0;

        for (Funcionario f : funcionarios) {
            int idade = LocalDate.now().getYear() - f.getData_nascimento().getYear();

            if (idade > idade_maior) {
                idade_maior = idade;
                maisVelhos.clear();
                maisVelhos.add(f);
            } else if (idade == idade_maior) {
                maisVelhos.add(f);
            }
        }

        System.out.println("\nFuncionario(s) com maior idade (" + idade_maior + " anos)");
        for (Funcionario f : maisVelhos) {
            System.out.println("- " + f.getNome());
        }
    }
    
    public void imprimirFuncionariosAlfabetico(List<Funcionario> funcionarios){
        List<Funcionario> funcionariosOrdenados = new ArrayList<>(funcionarios);

        funcionariosOrdenados.sort(Comparator.comparing(Funcionario::getNome));
    
        imprimirFuncionarios(funcionariosOrdenados);
    }
    
    public void imprimirTotalSalarios(List<Funcionario> funcionarios) {
        BigDecimal totalSalarios = BigDecimal.ZERO;

        for (Funcionario f : funcionarios) {
            totalSalarios = totalSalarios.add(f.getSalario());
        }

        System.out.println("\nSalario total dos funcionarios: " + formatarSalario(totalSalarios));
    }
    
    public void imprimirQuantosSalariosMinimosCadaFuncionario(List<Funcionario> funcionarios){
        System.out.println("\nQuantos salarios minimos ganha cada funcionario: ");
    
        for (Funcionario f : funcionarios) {
            BigDecimal salarios_minimos = f.getSalario().divide(new BigDecimal("1212.00"), 2, RoundingMode.HALF_UP);

            System.out.println("- " + f.getNome() + ": " + salarios_minimos.setScale(1, RoundingMode.HALF_UP));
        }
    }
    
    public static void main(String[] args) {
        Principal app = new Principal();
        
        List<Funcionario> funcionarios = new ArrayList<>();
        
        // 3.1 Inserir todos funcionários
        app.inserirFuncionarios(funcionarios);
        app.imprimirFuncionarios(funcionarios);
        
        // 3.2 Remover funcionário João
        // O ideial aqui, era ter nos funcionarios o ID, para remover apenas 1
        // Pois se eu fizer assim, ele remove todos os João.
        app.removerFuncionarioPeloNome(funcionarios, "João");
        
        // 3.3 Imprimir todos funcionarios
        System.out.println("\n*João removido");
        app.imprimirFuncionarios(funcionarios);
        
        // 3.4 Os funcionarios receberam 10% de aumento de salário
        double porcentagem = 10;
        app.aumentoPorcentagem(funcionarios, porcentagem);
        // aqui eu poderia formatar para 2 casas decimais na hora de exibir, com: setScale(2, RoundingMode.HALF_UP) 
        // mas como é dinheiro, achei melhor mostrar literalmente tudo
        System.out.println("\n*Aumento de " + porcentagem + "% no salario");
        app.imprimirFuncionarios(funcionarios);        
        
        // 3.5 Agrupar os funcionários por função em um MAP
        Map<String, List<Funcionario>> funcionarios_por_funcao = app.agruparPorFuncao(funcionarios);
        
        // 3.6 Exibir funcionarios por funcao
        app.imprimirAgrupadosPorFuncao(funcionarios_por_funcao);
        
        // 3.7 Imprimir os funcionáiros que fazem aniversário no mês 10 e 12
        app.imprimirFuncionariosAniversarioMes(funcionarios, 10);
        app.imprimirFuncionariosAniversarioMes(funcionarios, 12);
        
        // 3.8 Imprimir funcionario com a maior idade
        app.imprimirFuncionarioMaiorIdade(funcionarios);
        
        // 3.9 Imprimir os funcionarios em ordem alfabetica
        System.out.println("\n*Em ordem alfabetica");
        app.imprimirFuncionariosAlfabetico(funcionarios);
        
        // 3.10 Imprimir total salários
        app.imprimirTotalSalarios(funcionarios);

        // 3.11 Imprimir quantos salarios minimos ganha cada funcionairo
        app.imprimirQuantosSalariosMinimosCadaFuncionario(funcionarios);
    }
}
