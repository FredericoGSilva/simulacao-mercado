//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Funcionario funcionario = new Funcionario("Maria");
        funcionario.cadastrarAlimentos();

        Cliente cliente = new Cliente("João", 200.00, 50.00);
        cliente.comprarRealizada(funcionario.getAlimentos(), funcionario.getPrecos(),
                funcionario.getTotalItens());


    }
}