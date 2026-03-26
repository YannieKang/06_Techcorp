package main;

import departamento.Departamento;
import funcionario.Funcionario;

public class Main {
    public static void main(String[] args) {
        Funcionario f1 = new Funcionario("f01", "Roberto", "Gerente", 35000);
        Funcionario f2 = new Funcionario("f02", "Roberto", "Gerente", 35000);
        Funcionario f3 = new Funcionario("f03", "Roberto", "Gerente", 35000);

        Departamento departamento = new Departamento("TI01", "TI", 20);
        departamento.adicionarFuncionario(f1);
        departamento.adicionarFuncionario(f2);
        departamento.adicionarFuncionario(f3);

        System.out.println(departamento.buscarFuncionario("f02"));
    }
}
