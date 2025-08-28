import java.util.HashSet;
import java.util.Set;

public class Teste02 {

    public static void main(String[] args) {

        Set<Aluno> lista = new HashSet<>();

        lista.add(new Aluno(50000, "Renato Rivaldex", "Engenharia"));
        lista.add(new Aluno(30000, "Ismael Ligeirinho", "SI"));
        lista.add(new Aluno(20000, "Patricia Árvore Binária", "ADM"));
        lista.add(new Aluno(10000, "Ana Maria", "SI"));
        lista.add(new Aluno(40000, "Cleiton Ravier", "ADM"));
        lista.add(new Aluno(60000, "Cleiton Ravier", "Engenharia"));
        lista.add(new Aluno(60000, "Manuel do Grau", "SI"));
        lista.add(new Aluno(10000, "Carlinhos da Esquina", "ADM"));


        lista.forEach(aluno -> System.out.println(aluno));

    }// main

}// class
