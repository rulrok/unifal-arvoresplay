/*+---------------------------------------------------------------------+
 | UNIFAL – Universidade Federal de Alfenas.                             |
 | BACHARELADO EM CIENCIA DA COMPUTACAO.                                 |
 | Atividade.: 1 – Arvore Splay                                          |
 | Disciplina: Estrutura de Dados II                                     |
 | Professor.: Luiz Eduardo da Silva                                     |
 | Aluno(s)..: Alberto Carilo, Daniel Rey, Gabriela Moreira, Reuel Ramos |
 | Data......: 14/03/2013                                                |
 +-----------------------------------------------------------------------+*/
package arvoresplay;

/**
 * Classe que irá representar um objeto Nó da árvore Splay. A classe nó possui
 * uma interface pública básica para operações comuns, como colocar um nó a
 * direita ou a esquerda de um determinado nó. A informação do nó será
 * determinada apenas na criação do nó; após isso, não é possível alterar esse
 * valor.
 *
 * @author rulrok
 */
public class Node {

    private Node dir;
    private Node esq;
    private String info;
    public int x;
    public int y;

    /**
     * Constrói um objeto Node, contendo a informação que é passada por
     * parâmetro. Após a criação, o seu conteúdo não pode ser alterado. Por
     * padrão, getEsquerda() e getDireita() retornam NULL.
     *
     * @param info - Valor do Nó
     */
    public Node(String info) {
        this.esq = null;
        this.dir = null;
        this.info = info;
    }

    /**
     *
     * @return Obtém a informação armazenada no nó.
     */
    public String getInfo() {
        return info;
    }

    /**
     * Obtém o nó que está à direita do nó corrente. Se nenhum nó está definido,
     * NULL é então retornado.
     *
     * @return
     */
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

    /**
     * Obtém o nó que está à esquerda do nó corrente. Se nenhum nó está
     * definido, NULL é então retornado.
     *
     * @return
     */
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
        if (this.esq != null) {
            if (esq.dir != this) {
                foundNode = (lado == Lado.ESQUERDO ? esq : esq.dir);
            } else if (esq.info.compareTo(this.info) < 0) {
                foundNode = (lado == Lado.ESQUERDO ? esq : null);
            } else {
                foundNode = (lado == Lado.ESQUERDO ? null : esq);
            }
        } else {
            foundNode = null;
        }
        return foundNode;
    }

    /**
     * Retorna o objeto Node que é pai do nó corrente. NULL é retornado se o nó
     * for a raiz da árvore.
     *
     * @return
     */
    public Node getParent() {
        if (dir != null) {
            if (dir.esq == this) {
                //Não tem irmão
                return dir;
            } else {
                if (dir.dir != null && dir.dir.esq == this) {
                    //Filho da esquerda
                    return dir.dir;
                } else {
                    //Filho da direita
                    return dir;
                }
            }
        } else {
            return null;
        }
    }

    /**
     * Define como nó a direita do nó corrente, o object Node que é passado como
     * parâmetro. Caso um nó já exista a direita, apenas é permitido definir
     * setDireita(NULL), caso contrário, uma excessão é lançada; além disso, se
     * você tentar definir um nó a direita com um valor que fere a propriedade
     * de árvore de busca, uma excessão também é lançada. Se for inserido um nó
     * com o mesmo valor do nó corrente, nada é feito.
     *
     * @param node Nó que será definido a direita do nó corrente.
     * @throws Exception Se você tentar definir um nó, sendo que outro já existe
     * a direita, ou então um nó com um valor menor que o nó corrente.
     */
    public void setDireita(Node node) throws Exception {
        if (node != null && node.getInfo().compareTo(this.getInfo()) < 0) {
            throw new Exception("Valor " + node.getInfo() + " não pode estar a direita de " + this.getInfo());
        }
        if (esq == null) {
            //Não tem nenhum filho
            if (node != null) {
                esq = node;
                node.dir = this;
            }
        } else if (esq.dir != this) {
            //Tem dois filhos
            if (node != null) {
                throw new Exception("Já possui um valor a direita");
            } else {
                esq.dir.dir = null;
                esq.dir = this;
            }
        } else {
            if (esq.getInfo().compareTo(this.getInfo()) < 0) {
                //Tem um filho a esquerda
                if (node != null) {
                    esq.dir = node;
                    node.dir = this;
                }
            } else {
                //Tem um filho a direita
                if (node != null) {
                    throw new Exception("Já possui um valor a direita");
                } else {
                    esq.dir = null;
                    esq = null;
                }
            }
        }
    }

    /**
     * Define como nó a esquerda do nó corrente, o object Node que é passado
     * como parâmetro. Caso um nó já exista a esquerda, apenas é permitido
     * definir setEsquerda(NULL), caso contrário, uma excessão é lançada; além
     * disso, se você tentar definir um nó a esquerda com um valor que fere a
     * propriedade de árvore de busca, uma excessão também é lançada. Se for
     * inserido um nó com o mesmo valor do nó corrente, nada é feito.
     *
     * @param node Nó que será definido a esquerda do nó corrente.
     * @throws Exception Se você tentar definir um nó, sendo que outro já existe
     * a esquerda, ou então um nó com um valor maior que o nó corrente.
     */
    public void setEsquerda(Node node) throws Exception {
        if (node != null && node.getInfo().compareTo(this.getInfo()) > 0) {
            throw new Exception("Valor " + node.getInfo() + " não pode estar a esquerda de " + this.getInfo());
        }
        if (esq == null) {
            //Não tem nenhum filho
            if (node != null) {
                esq = node;
                node.dir = this;
            }
        } else if (esq.dir != this) {
            //Tem dois filhos
            if (node != null) {
                throw new Exception("Já possui um valor a direita");
            } else {
                Node aux = esq.dir;
                esq.dir = null;
                esq = aux;
            }
        } else {
            if (esq.getInfo().compareTo(this.getInfo()) < 0) {
                //Tem um filho a esquerda
                if (node != null) {
                    throw new Exception("Já possui um valor a direita");
                } else {
                    esq.dir = null;
                    esq = null;
                }
            } else {
                //Tem um filho a direita
                if (node != null) {
                    Node aux = esq;
                    esq = node;
                    node.dir = aux;
                }
            }
        }
    }

    public void zag() {
        Node pai, avo, T1, T2, T3;
        pai = this.getParent();
        if (pai != null) {
            avo = pai.getParent();
            if (esq != null) {
                if (esq.dir != this) {
                    T2 = esq;
                    T3 = esq.dir;
                } else {
                    if (esq.getInfo().compareTo(this.getInfo()) < 0) {
                        T2 = esq;
                        T3 = null;
                    } else {
                        T2 = null;
                        T3 = esq;
                    }
                }
            } else {
                T2 = null;
                T3 = null;

            }

            T1 = pai.esq;
            if (T1 == this) {
                T1 = null;
            } else {
                T1 = pai.esq;
            }



            this.dir = pai.dir;
            if (avo != null) {
                if (avo.esq == pai) {
                    avo.esq = this;
                } else {
                    avo.esq.dir = this;
                }
            }
            if (T3 != null) {
                pai.dir = T3;
                T3.dir = this;
            } else {
                pai.dir = this;
            }

            this.esq = pai;
            if (T2 != null) {
                T2.dir = pai;
                if (T1 != null) {
                    pai.esq = T1;
                    T1.dir = T2;
                } else {
                    pai.esq = T2;
                }
            } else {
                if (T1 != null) {
                    pai.esq = T1;
                    T1.dir = pai;
                } else {
                    pai.esq = null;
                }
            }
        }
    }

    public void zig() {
        Node pai, avo, T1, T2, T3;
        //Identifica as sub-árvores
        pai = this.getParent();
        if (pai != null) {
            avo = pai.getParent();
            if (esq != null) {
                if (esq.dir != this) {
                    T1 = esq;
                    T2 = esq.dir;
                } else {
                    if (esq.getInfo().compareTo(this.getInfo()) < 0) {
                        T1 = esq;
                        T2 = null;
                    } else {
                        T1 = null;
                        T2 = esq;
                    }
                }
            } else {
                T1 = null;
                T2 = null;

            }

            if (dir != pai) {
                T3 = dir;
            } else {
                T3 = null;
            }

            //Acerta as ligações
            this.dir = pai.dir;
            if (avo != null) {
                if (avo.esq == pai) {
                    avo.esq = this;
                } else {
                    avo.esq.dir = this;
                }
            }
            pai.dir = this;

            if (T1 != null) {
                esq = T1;
                T1.dir = pai;
            } else {
                esq = pai;
            }
//
//            if (T3 != null) {
//                T3.dir = pai; //Redundante
//            }

            if (T2 != null) {
                if (T3 != null) {
                    T2.dir = T3;
                    pai.esq = T2;
                    T3.dir = pai;
                } else {
                    pai.esq = T2;
                    T2.dir = pai;
                }
            } else {
                if (T3 != null) {
                    pai.esq = T3;
                    T3.dir = pai;
                } else {
                    pai.esq = null;
                }
            }
        }
    }

    /**
     * Exibe o valor do Nó na saída padrão (console).
     *
     * @return
     */
    @Override
    public String toString() {
        String esq;
        try {
            esq = getEsquerda().getInfo();
        } catch (NullPointerException n) {
            esq = "null";
        }
        String dir;
        try {
            dir = getDireita().getInfo();
        } catch (NullPointerException n) {
            dir = "null";
        }
        String pai;
        try {
            pai = getParent().getInfo();
        } catch (NullPointerException n) {
            pai = "null";
        }
        return "[ " + info + " ] E: [" + esq + "] D:[" + dir + "] Pai:[" + pai + "]";
    }

    private enum Lado {

        ESQUERDO, DIREITO;
    }
//    public static void main(String[] args) throws Exception {
//        Node a = new Node("a");
//        Node b = new Node("b");
//        Node c = new Node("c");
//        Node d = new Node("d");
//        b.setDireita(c);
//        b.setEsquerda(a);
//        c.setDireita(d);
//
//        System.out.printf("[E] B: %s, [D] B: %s\n", b.getEsquerda().getInfo(), b.getDireita().getInfo());
//        System.out.printf("[E] C: %s, [D] C: %s\n", c.getEsquerda() == null ? "NULL" : c.getEsquerda().getInfo(), c.getDireita().getInfo());
//        c.zag();
//        System.out.printf("[E] B: %s, [D] B: %s\n", b.getEsquerda() == null ? "NULL" : b.getEsquerda().getInfo(), b.getDireita() == null ? "NULL" : b.getDireita().getInfo());
//        System.out.printf("[E] C: %s, [D] C: %s\n", c.getEsquerda() == null ? "NULL" : c.getEsquerda().getInfo(), c.getDireita() == null ? "NULL" : c.getDireita().getInfo());
//        b.zig();
//        System.out.printf("[E] B: %s, [D] B: %s\n", b.getEsquerda() == null ? "NULL" : b.getEsquerda().getInfo(), b.getDireita() == null ? "NULL" : b.getDireita().getInfo());
//        System.out.printf("[E] C: %s, [D] C: %s\n", c.getEsquerda() == null ? "NULL" : c.getEsquerda().getInfo(), c.getDireita() == null ? "NULL" : c.getDireita().getInfo());
//    }
}
