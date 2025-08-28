import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Teste01 {

    public static void main(String[] args) {

        List<Aluno> lista = new ArrayList<>();

        lista.add(new Aluno(50000, "Renato Rivaldex", "Engenharia"));
        lista.add(new Aluno(30000, "Ismael Ligeirinho", "SI"));
        lista.add(new Aluno(20000, "Patricia Árvore Binária", "ADM"));
        lista.add(new Aluno(10000, "Ana Maria", "SI"));
        lista.add(new Aluno(40000, "Cleiton Ravier", "ADM"));
        lista.add(new Aluno(60000, "Cleiton Ravier", "Engenharia"));

        //lista.forEach(aluno -> System.out.println(aluno));

        lista.sort(Comparator.comparing(Aluno::getNome).thenComparing(Aluno::getCurso));
        lista.forEach(aluno -> System.out.println(aluno));


    }// main

}// class
