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

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Panel;
import java.awt.Toolkit;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ArvoreSplay extends Panel {

    public boolean ligarSplay = true;
    boolean mudada;
    Graphics offgraphics;
    Image offscreen;
    Dimension offscreensize;
    Image img;
    final Color nodeColor = new Color(100, 220, 100);
    private Node root;

    public ArvoreSplay() {
        Toolkit kit = Toolkit.getDefaultToolkit();
        img = kit.getImage(getClass().getResource("/arvoresplay/amarelo.gif"));
        setMinimumSize(new Dimension(100, 100));
        mudada = true;
        root = null;
    }

    public String getRootValue() {
        if (root != null) {
            return root.getInfo();
        } else {
            return "";
        }
    }

    public void inserir(String value) throws Exception {
        //        Node no = new Node(value);
//        if (getRaiz == null){ //Se a árvore estiver vazia, não há possibilidade de fazer o Splay
//            no.setDireita(null);
//            no.setEsquerda(null);
//            setRaiz(no);
//        } else {
//            no = splay(value);
//            setRaiz(no);
//        }
        Node no = consulta(value, root); // se arvore for vazia, retorna null. SE nao for vazia retornará o proprio valor ou seu pai.
        Node noFinal = new Node(value);
        if (no != null) {
            if (!(no.getInfo().equals(value))) {
                if (no.getInfo().compareTo(value) < 0) {
                    //Node noFinal = new Node(value);
                    no.setDireita(noFinal);
                } else {
                    //Node noFinal = new Node(value);
                    no.setEsquerda(noFinal);
                }
                if (ligarSplay) {
                    splay(noFinal);
                }
            } else {
                if (ligarSplay) {
                    splay(no);
                }
            }
        } else {
            root = new Node(value);
        }
    }

    public void remover(String value) {

        Node resultadoConsulta = consulta(value, root);

        //System.out.println("resultadoooooooo " + resultado);
        if (resultadoConsulta != null) {
            if (!resultadoConsulta.getInfo().equals(value)) {
                //não existe o valor na arvore
                if (ligarSplay) {
                    splay(resultadoConsulta);
                }
            } else {
                //existe o valor na árvore
                if (resultadoConsulta.getEsquerda() != null) {
                    //caso resultado tenha a subarvore esquerda

                    Node esq = resultadoConsulta.getEsquerda();
                    Node dir = resultadoConsulta.getDireita();

                    Node noAntecessor = esq;
                    while (noAntecessor.getDireita() != null) {

                        noAntecessor = noAntecessor.getDireita();

                    }

                    Node paiConsulta = resultadoConsulta.getParent();
                    Node paiAntecessor = noAntecessor.getParent();

                    Node esqAntecessor = noAntecessor.getEsquerda();

                    if (paiConsulta != null) { //caso não seja a raiz -- OK
                        try {
                            if (noAntecessor != esq) {
                                //Caso o maior valor dos menores valores não seja o próprio valor a esquerda
                                paiAntecessor.setDireita(null);
                                noAntecessor.setEsquerda(null);
                                paiAntecessor.setDireita(esqAntecessor);
                                if (paiConsulta.getInfo().compareTo(resultadoConsulta.getInfo()) < 0) {
                                    paiConsulta.setDireita(null);
                                } else {
                                    paiConsulta.setEsquerda(null);
                                }
                                resultadoConsulta.setDireita(null);
                                resultadoConsulta.setEsquerda(null);
                                noAntecessor.setDireita(dir);
                                noAntecessor.setEsquerda(esq);

                                if (paiConsulta.getInfo().compareTo(resultadoConsulta.getInfo()) < 0) {
                                    paiConsulta.setDireita(noAntecessor);
                                } else {
                                    paiConsulta.setEsquerda(noAntecessor);
                                }

                                if (ligarSplay) {
                                    splay(paiConsulta);
                                }

                            } else {
                                //O valor diretamente a esquerda do nó que será removido ocupará seu lugar
//                            if (resultadoConsulta.getDireita() == null) { //caso o Nó encontrado não possua subarvore direita -- OK
//                                paiConsulta.setEsquerda(null);
//                                paiConsulta.setEsquerda(noAntecessor);
//                                resultadoConsulta = null;
//                                splay(paiConsulta);
//
//                            } else { //caso o Nó encontrado possua subarvore direita -- OK
//
//                                paiConsulta.setEsquerda(null);
//
//                                resultadoConsulta.setEsquerda(null);
//                                resultadoConsulta.setDireita(null);
//                                resultadoConsulta = null;
//
//                                esq.setDireita(dir);
//
//                                try {
//
//                                    paiConsulta.setEsquerda(esq);
//
//                                } catch (Exception e) {
//
//                                    paiConsulta.setDireita(null);
//                                    paiConsulta.setDireita(esq);
//                                }
//
//
//                                splay(paiConsulta);
//
//                                resultadoConsulta = null;
//                            }
                                resultadoConsulta.setEsquerda(null);
                                resultadoConsulta.setDireita(null);
                                if (paiConsulta.getInfo().compareTo(resultadoConsulta.getInfo()) < 0) {
                                    paiConsulta.setDireita(null);
                                } else {
                                    paiConsulta.setEsquerda(null);
                                }
                                paiAntecessor = null;
                                //resultadoConsulta = null;
                                esq.setDireita(dir);
                                if (paiConsulta.getInfo().compareTo(resultadoConsulta.getInfo()) < 0) {
                                    paiConsulta.setDireita(esq);
                                } else {
                                    paiConsulta.setEsquerda(esq);
                                }
                                if (ligarSplay) {
                                    splay(paiConsulta);
                                }
                            }


                        } catch (Exception ex) {
                            Logger.getLogger(ArvoreSplay.class.getName()).log(Level.SEVERE, null, ex);
                        }
                    } else {
                        try {
                            //caso ele seja a raiz
                            if (esq != noAntecessor) {
                                //O maior dos menores valores não está diretamente a esquerda

                                paiAntecessor.setDireita(null);
                                noAntecessor.setEsquerda(null);
                                paiAntecessor.setDireita(esqAntecessor);

                                resultadoConsulta.setDireita(null);
                                resultadoConsulta.setEsquerda(null);
                                resultadoConsulta = null;

                                noAntecessor.setDireita(dir);
                                noAntecessor.setEsquerda(esq);
                                if (ligarSplay) {
                                    splay(noAntecessor);
                                } else {
                                    root = noAntecessor;
                                }

                            } else {
                                //O maior dos menores valores ESTÁ diretamente a esquerda

                                resultadoConsulta.setDireita(null);
                                resultadoConsulta.setEsquerda(null);
                                resultadoConsulta = null;

                                esq.setDireita(dir);
                                if (ligarSplay) {
                                    splay(esq);
                                } else {
                                    root = esq;
                                }

                            }
                        } catch (Exception ex) {
                            Logger.getLogger(ArvoreSplay.class.getName()).log(Level.SEVERE, null, ex);
                        }

                    }
                } else if (resultadoConsulta.getDireita() != null) {
                    //caso resultado tenha a subarvore direita E não tenha a subarvore esquerda
                    Node dir = resultadoConsulta.getDireita();
                    Node noSucessor = dir;
                    while (noSucessor.getEsquerda() != null) {

                        noSucessor = noSucessor.getEsquerda();
                    }

                    Node paiConsulta = resultadoConsulta.getParent();
                    Node paiSucessor = noSucessor.getParent();
                    Node dirSucessor = noSucessor.getDireita();

                    if (paiConsulta != null) {
                        //não é raiz
                        try {

                            if (noSucessor != dir) {
                                //O sucessor está mais a esquerda possível
                                paiSucessor.setEsquerda(null);
                                noSucessor.setDireita(null);
                                paiSucessor.setEsquerda(dirSucessor);
                                resultadoConsulta.setDireita(null);
                                if (paiConsulta.getInfo().compareTo(resultadoConsulta.getInfo()) < 0) {
                                    paiConsulta.setDireita(null);
                                } else {
                                    paiConsulta.setEsquerda(null);
                                }
                                //resultadoConsulta = null;
                                noSucessor.setDireita(dir);

                                if (paiConsulta.getInfo().compareTo(resultadoConsulta.getInfo()) < 0) {
                                    paiConsulta.setDireita(noSucessor);
                                } else {
                                    paiConsulta.setEsquerda(noSucessor);
                                }

                                if (ligarSplay) {
                                    splay(paiConsulta);
                                }

                            } else {
                                //O nó sucessor está diretamente a direita
                                if (paiConsulta.getInfo().compareTo(resultadoConsulta.getInfo()) < 0) {
                                    paiConsulta.setDireita(null);
                                } else {
                                    paiConsulta.setEsquerda(null);
                                }
                                resultadoConsulta.setDireita(null);
                                //resultadoConsulta = null;
                                if (paiConsulta.getInfo().compareTo(resultadoConsulta.getInfo()) < 0) {
                                    paiConsulta.setDireita(dir);
                                } else {
                                    paiConsulta.setEsquerda(dir);
                                }
                                if (ligarSplay) {
                                    splay(paiConsulta);
                                }
                            }

                        } catch (Exception ex) {
                            Logger.getLogger(ArvoreSplay.class.getName()).log(Level.SEVERE, null, ex);
                        }

                    } else {
                        try {
                            //é raiz

                            if (dir != noSucessor) {

                                resultadoConsulta.setDireita(null);

                                noSucessor.setDireita(null);
                                paiSucessor.setEsquerda(null);
                                paiSucessor.setEsquerda(dirSucessor);

                                noSucessor.setDireita(dir);
                                if (ligarSplay) {
                                    splay(noSucessor);
                                } else {
                                    root = noSucessor;
                                }

                            } else {

                                paiSucessor = null;
                                resultadoConsulta.setDireita(null);
                                noSucessor = null;
                                dirSucessor = null;
                                //noSucessor.setDireita(null);
                                if (ligarSplay) {
                                    splay(dir);
                                }else {
                                    root = dir;
                                }
                            }

                        } catch (Exception ex) {
                            Logger.getLogger(ArvoreSplay.class.getName()).log(Level.SEVERE, null, ex);
                        }

                    }

                } else {
                    try {

                        if (resultadoConsulta.getParent() == null) {

                            root = null;

                        } else {

                            Node pai = resultadoConsulta.getParent();
//                        tmp.setEsquerda(null);
//                        tmp.setDireita(null);
                            if (pai.getInfo().compareTo(resultadoConsulta.getInfo()) > 0) {
                                //Vou remover uma folha a esquerda do pai
                                pai.setEsquerda(null);
                            } else {
                                //Vou remover uma folha a direita do pai
                                pai.setDireita(null);
                            }
                            if (ligarSplay) {
                                splay(pai);
                            }

                        }

                    } catch (Exception ex) {
                        Logger.getLogger(ArvoreSplay.class.getName()).log(Level.SEVERE, null, ex);
                    }

//                System.out.println("entrooou");
                }

            }
        }
    }

    public String consultar(String value) {
        Node retorno = consulta(value, root);
        if (ligarSplay) {
            splay(retorno);
        }
        return (retorno != null ? retorno.getInfo() : "NULL");

    }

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
//                    System.out.println("Nó encontrado: " + aux);
                    return aux;
                }
            }
        }

//        System.out.println("Nó encontrado: " + raiz);
        return raiz;
    }

    private void splay(Node no) {
        Node pai = no.getParent();
        Node avo = null;

        try {
            while (pai != null) {

                avo = pai.getParent();
                if (no.getInfo().compareTo(pai.getInfo()) > 0) {
                    //Está a direita do pai
                    if (avo != null) {
                        if (pai.getInfo().compareTo(avo.getInfo()) > 0) {
                            //Está a direita do avo
                            //zag <== zag <==
//                            System.out.println("Zag & Zag");
                            pai.zag();
//                            System.out.println("Zag feito em " + pai);
                            no.zag();
//                            System.out.println("Zag feito em " + no);
                        } else {
                            //Está a esquerda do avo
//                            System.out.println("Zag & Zig");
                            //zag <== zig ==>
                            no.zag();
//                            System.out.println("Zag feito em " + no);
                            no.zig();
//                            System.out.println("Zig feito em " + no);
                        }
                    } else {
                        //zag <==
//                        System.out.println("Zag");
                        no.zag();
//                        System.out.println("Apenas um Zag feito em " + no);
                    }
                } else {
                    //Está a esquerda do pai
                    if (avo != null) {
                        if (pai.getInfo().compareTo(avo.getInfo()) < 0) {
                            //zig ==> zig ==>
//                            System.out.println("Zig & Zig");
                            pai.zig();
//                            System.out.println("Zig feito em " + pai);
                            no.zig();
//                            System.out.println("Zig feito em " + no);
                        } else {
                            //zig ==> zag <==
//                            System.out.println("Zig & Zag");
                            no.zig();
//                            System.out.println("Zig feito em " + no);
                            no.zag();
//                            System.out.println("Zag feito em " + no);
                        }
                    } else {
                        //zig ==>
//                        System.out.println("Zig");
                        no.zig();
//                        System.out.println("Apenas um Zig feito em " + no);
                    }
                }
//                System.out.println("\n");
                pai = no.getParent();
            }
        } catch (Exception e) {
            System.out.println("Um erro ocorreu na função splay:");
            System.out.println(e);
        }
        root = no;
    }

    /*
     * *********************************************************************
     */
    @Override
    public void paint(Graphics g) {
        Dimension d = getSize();
        if (offscreen == null || d.width != offscreensize.width || d.height != offscreensize.height) {
            offscreen = createImage(d.width, d.height);
            offscreensize = d;
            offgraphics = offscreen.getGraphics();
            offgraphics.setFont(getFont());
        }
        offgraphics.setColor(getBackground());
        offgraphics.fillRect(0, 0, d.width, d.height);
        if (mudada) {
            int col = calculaPosicaoNo(root, 10, 50);
            posicaoCentral(root, (d.width - col) / 2);
            mudada = false;
        }
        desenhaNo(offgraphics, root);
        g.drawImage(offscreen, 0, 0, null);
    }

    public void desenhaNo(Graphics g, Node n) {
        if (n != null) {
            int x = (int) n.x;
            int y = (int) n.y;
            g.setColor(Color.BLACK);
            if (n.getEsquerda() != null) {
                Node esq = n.getEsquerda();
                int x1 = (int) esq.x;
                int y1 = (int) esq.y;
                g.drawLine(x, y, x1, y1);
                desenhaNo(g, esq);
            }
            if (n.getDireita() != null) {
                Node dir = n.getDireita();
                int x1 = (int) dir.x;
                int y1 = (int) dir.y;
                g.drawLine(x, y, x1, y1);
                desenhaNo(g, dir);
            }
            g.setColor(Color.LIGHT_GRAY);
            g.drawLine(x + 3, 0, x + 3, y);
            g.setColor(Color.BLACK);
            g.drawImage(img, x - 9, y - 9, this);
            g.drawString(n.getInfo(), x - 3, y + 8);
        }
    }

    public int calculaPosicaoNo(Node n, int lin, int col) {
        if (n != null) {
            col = calculaPosicaoNo(n.getEsquerda(), lin + 30, col);
            n.y = lin;
            n.x = col;
            col = col + 15;
            col = calculaPosicaoNo(n.getDireita(), lin + 30, col);
        }
        return col;
    }

    public void posicaoCentral(Node n, int delta) {
        if (n != null) {
            n.x += delta;
            posicaoCentral(n.getEsquerda(), delta);
            posicaoCentral(n.getDireita(), delta);
        }
    }
}
