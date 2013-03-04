/*+---------------------------------------------------------------------+
 | UNIFAL – Universidade Federal de Alfenas.                             |
 | BACHARELADO EM CIENCIA DA COMPUTACAO.                                 |
 | Atividade.: 1 – Arvore Splay                                          |
 | Disciplina: Estrutura de Dados II                                     |
 | Professor.: Luiz Eduardo da Silva                                     |
 | Aluno(s)..: Alberto Carilo, Daniel Rey, Gabriela Moreira, Reuel Ramos |
 | Data......: 08/03/2013                                                |
 +-----------------------------------------------------------------------+*/
package arvoresplay;

public class ArvoreSplay {

    private Node raiz;

    public ArvoreSplay() {
    }

    public void inserir(String value) {
    }

    public void remover(String value) {
    }

    public void consultar(String value) {
    }

    private void splay(Node no) {
        Node parent = no.getParent();
        try {
            while (parent != null) {
                if (no.getInfo().compareTo(parent.getInfo()) < 0) {
                    //zig ==>
                    parent.setEsquerda(no.getDireita());
                    no.setDireita(parent);
                    //no.setParent(parent.getParent());
                    //parent.setParent(no);
                } else {
                    //zag <==
                    parent.setDireita(no.getEsquerda());
                    no.setEsquerda(parent);
                    //no.setParent(parent.getParent());
                    //parent.setParent(no);
                }
                parent = no.getParent();
            }
        } catch (Exception e){
            System.out.println("Um erro ocorreu");
        }
    }

    public void exibir() {
    }
}
