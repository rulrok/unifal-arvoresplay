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

import java.util.logging.Level;
import java.util.logging.Logger;

public class ArvoreSplay {

    private Node root;

    public ArvoreSplay() {
    }

    public void inserir(String value) {
    }

    public void remover(String value) {

        Node resultado = consulta(value, root);

        if (!resultado.getInfo().equals(value)) {
            //não existe o valor na arvore
        } else {
            //existe o valor na árvore
            if (resultado.getEsquerda() != null) {
                //caso resultado tenha a subarvore esquerda

                Node esq = resultado.getEsquerda();
                Node dir = resultado.getDireita();

                Node search = esq;
                while (search.getDireita() != null) {

                    search = search.getDireita();

                }

                Node pai = resultado.getParent();
                Node parent = search.getParent();
                Node searchChild = search.getEsquerda();

                if (pai != null) { //caso não seja a raiz
                    try {
                        if (search != esq) {

                            parent.setDireita(null);
                            search.setEsquerda(null);
                            parent.setDireita(searchChild);
                            pai.setEsquerda(null);
                            resultado.setDireita(null);
                            resultado.setEsquerda(null);
                            resultado = null;
                            search.setDireita(dir);
                            search.setEsquerda(esq);
                            pai.setEsquerda(search);
                            splay(pai);

                        } else {
                            search = null;
                            resultado.setDireita(null);
                            resultado.setEsquerda(null);
                            esq.setDireita(dir);
                            pai.setEsquerda(null);
                            resultado = null;
                            pai.setEsquerda(esq);
                            splay(pai);
                        }

                    } catch (Exception ex) {
                        Logger.getLogger(ArvoreSplay.class.getName()).log(Level.SEVERE, null, ex);
                    }
                } else {
                    try {
                        //caso ele seja a raiz
                        parent.setDireita(null);
                        search.setEsquerda(null);
                        parent.setDireita(searchChild);
                        resultado.setDireita(null);
                        resultado.setEsquerda(null);
                        resultado = null;
                        search.setDireita(dir);
                        search.setEsquerda(esq);
                        splay(parent);
                    } catch (Exception ex) {
                        Logger.getLogger(ArvoreSplay.class.getName()).log(Level.SEVERE, null, ex);
                    }

                }
            } else if (resultado.getDireita() != null) {
                //caso resultado tenha a subarvore direita
                Node dir = resultado.getDireita();
                Node search = dir;
                while (search.getEsquerda() != null) {

                    search = search.getEsquerda();

                }

                Node pai = resultado.getParent();
                Node parent = search.getParent();
                Node searchChild = search.getDireita();

                if (pai != null) {
                    //não é raiz
                    try {
                        parent.setEsquerda(null);
                        search.setDireita(null);
                        parent.setEsquerda(searchChild);
                        resultado.setDireita(null);
                        pai.setDireita(null);
                        resultado = null;
                        if (search != dir) {
                            search.setDireita(dir);
                        }
                        pai.setDireita(search);
                        splay(pai);
                    } catch (Exception ex) {
                        Logger.getLogger(ArvoreSplay.class.getName()).log(Level.SEVERE, null, ex);
                    }

                } else {
                    try {
                        //é raiz
                        search.setDireita(null);
                        resultado.setDireita(null);
                        resultado = null;
                        parent = null;
                        dir.setDireita(searchChild);
                        if (dir != search) {
                            search.setDireita(dir);
                        }
                    } catch (Exception ex) {
                        Logger.getLogger(ArvoreSplay.class.getName()).log(Level.SEVERE, null, ex);
                    }

                }

            } else {
                //não tenha nenhuma subarvore
            }

        }
    }

    public String consulta(String value) {
        return null;
    }

    public Node consulta(String value, Node origin) {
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
