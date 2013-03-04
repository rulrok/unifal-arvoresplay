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

public class Node {

    private Node dir;
    private Node esq;
    private String info;

    public Node(String info) {
        this.esq = null;
        this.dir = null;
        this.info = info;
    }
    
    public String getInfo() {
        
        return this.info;
    }
    
    public Node getDireita() {
//        if (esq != null) {
//            if (esq.dir != this) {
//                return esq.dir;
//            } else if (esq.dir == this && esq.info < this.info) {
//                return null;
//            } else {
//                return esq;
//            }
//        } else {
//            return null;
//        }
        return getNode(Lado.DIREITO);
    }

    public Node getEsquerda() {
//        if (esq != null) {
//            if (esq.dir != this) {
//                return esq;
//            } else if (esq.dir == this && esq.info < this.info) {
//                return esq;
//            } else {
//                return null;
//            }
//        } else {
//            return null;
//        }
        return getNode(Lado.ESQUERDO);
    }

    private Node getNode(Lado lado) {
        Node foundNode;
        if (esq != null) {
            if (esq.dir != this) {
                foundNode = (lado == Lado.ESQUERDO ? esq : esq.dir);
            } else if (esq.dir == this && esq.info.compareTo(this.info) < 0) {
                foundNode = (lado == Lado.ESQUERDO ? esq : null);
            } else {
                foundNode = (lado == Lado.ESQUERDO ? null : esq);
            }
        } else {
            foundNode = null;
        }
        return foundNode;
    }
    
    public Node getParent(){
        if (dir.esq != null){
            if (dir.esq == this){
                return dir;
            } else {
                return dir.dir;
            }
        } else {
            return dir.dir;
        }
    }

    public void setDireita(Node node) {
//        if (this.getDireita() == null) {
        if (this.getEsquerda() == null) {
            esq = node;
            esq.dir = this;
        } else {
            esq.dir = node;
            esq.dir.dir = this;
        }
//        } else {
//            if (this.getEsquerda() == null) {
//                esq = node;
//                esq.dir = this;
//            } else {
//                esq.dir = node;
//                esq.dir.dir = this;
//            }
//        }
//    }
    }

    public void setEsquerda(Node node) {
        if (this.getDireita() == null) {
            esq = node;
            esq.dir = this;
        } else {
            Node aux = esq;
            esq = node;
            esq.dir = aux;
        }
    }

    enum Lado {

        ESQUERDO, DIREITO;
    }
}