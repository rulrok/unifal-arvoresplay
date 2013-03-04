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

    private Node root;

    public ArvoreSplay() {
    }

    public void inserir(String value) {
    }

    public void remover(String value) {

        Node result;
        if ((result = consulta(value, root)) != null) {

            splay(consulta(value));

            Node aux = getRaiz();

            if (aux != null && aux.getInfo().equals(value)) { //Caso a raiz seja diferente de null e ela possua o exatamente o valor buscado

                if (aux.getEsquerda() != null) { //Caso não exista sub-arvore esquerda

                    root = aux.getDireita();

                    aux.setDireita(null);

                    if (root != null) {
                        root.setParent(null);
                    }
                } else {

                    Node esq = aux.getEsquerda();
                    esq.setParent(null);
                    aux.setEsquerda(null);
                    aux.setDireita(null);
                    result = consulta(value, esq);
                    splay(result);
                    result.setParent(null);
                    root = result;
                    result.setDireita(null);
                }
            }

        }

    }

    public String consulta(String value) {
        return null;
    }

    public String consulta(String value, Node origin) {
        return null;
    }

    private void splay(Node no) {
        Node parent = no.getParent();
        try {
            while (parent != null) {
                if (no.getInfo().compareTo(parent.getInfo()) < 0) {
                    //zig ==>
                    no.zig();
                } else {
                    //zag <==
                    no.zag();
                }
                parent = no.getParent();
            }
        } catch (Exception e) {
            System.out.println("Um erro ocorreu");
        }
    }
}
