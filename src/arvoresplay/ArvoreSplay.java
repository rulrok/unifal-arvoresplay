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
        Node result = consulta(value, root);
        if (result != null) {
            return result.getInfo();
        } else {
            return null;
        }
    }

    public void exibir() {
    }
    /*
     private Object getRaiz() {
     throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
     }*/

    private Node consulta(String value, Node origin) {
        Node raiz = origin;
        Node aux;
        if (raiz == null) {
            return null; // se a arvore for vazia retorna null
        } else {
            //Enquanto o valor nao for igual ao da raiz OU a raiz nao tiver nenhum filho.
            while ((raiz.getInfo().compareTo(value) != 0) && (raiz.getDireita() != null || raiz.getEsquerda() != null)) {
                aux = raiz;
                if (raiz.getInfo().compareTo(value) > 0) {
                    raiz = raiz.getEsquerda();
                } else {
                    raiz = raiz.getDireita();
                }
                if (raiz == null) {
                    return aux;
                }
            }
        }

        return raiz;
    }
}
