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

        Node resultado = consulta(value, root);

        System.out.println("resultadoooooooo " + resultado);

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

                if (pai != null) { //caso não seja a raiz -- OK
                    try {

                        if (search != esq) {

                            parent.setDireita(null);
                            search.setEsquerda(null);
                            parent.setDireita(searchChild);
                            pai.setEsquerda(null);
                            resultado.setDireita(null);
                            resultado.setEsquerda(null);
                            resultado = null;
//                            esq.setEsquerda(null);
                            search.setDireita(dir);
                            search.setEsquerda(esq);
                            
                            try {
                                pai.setEsquerda(search);
                            }catch (Exception e) {
                                
                                pai.setDireita(null);
                                pai.setDireita(esq);
                                
                            }
                            splay(pai);

                        } else {

                            if (resultado.getDireita() == null) { //caso o Nó encontrado não possua subarvore direita -- OK
                                pai.setEsquerda(null);
                                pai.setEsquerda(search);
                                resultado = null;
                                splay(pai);

                            } else { //caso o Nó encontrado possua subarvore direita -- OK

                                pai.setEsquerda(null);

                                resultado.setEsquerda(null);
                                resultado.setDireita(null);
                                resultado = null;

                                esq.setDireita(dir);
                                
                                try {
                                    
                                    pai.setEsquerda(esq);
                                    
                                }catch (Exception e) {
                                    
                                    pai.setDireita(null);
                                    pai.setDireita(esq);
                                }
                                

                                splay(pai);

                                resultado = null;
                            }

                        }


                    } catch (Exception ex) {
                        Logger.getLogger(ArvoreSplay.class.getName()).log(Level.SEVERE, null, ex);
                    }
                } else {
                    try {
                        //caso ele seja a raiz
                        
                        if (esq != search) { //caso o nó procurado tenha subarvore direira -- OK

                            parent.setDireita(null);
                            search.setEsquerda(null);
                            parent.setDireita(searchChild);

                            resultado.setDireita(null);
                            resultado.setEsquerda(null);
                            resultado = null;

                            search.setDireita(dir);
                            search.setEsquerda(esq);
                            splay(search);

                        }
                        
                        else { //caso o nó procurado não tenha subarvore direira -- OK
                            
                            resultado.setDireita(null);
                            resultado.setEsquerda(null);
                            resultado = null;
                            
                            esq.setDireita(dir);
                            splay(esq);
                            
                        }
                        
                    } catch (Exception ex) {
                        Logger.getLogger(ArvoreSplay.class.getName()).log(Level.SEVERE, null, ex);
                    }

                }
            } else if (resultado.getDireita() != null) {
                //caso resultado tenha a subarvore direita e não tenha a subarvore esquerda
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

                        if (search != dir) { //OK

                            parent.setEsquerda(null);
                            search.setDireita(null);
                            parent.setEsquerda(searchChild);
                            resultado.setDireita(null);
                            pai.setDireita(null);
                            resultado = null;
                            search.setDireita(dir);
                            pai.setDireita(search);
                            splay(pai);

                        } else {

                            pai.setDireita(null);
                            resultado.setDireita(null);
                            resultado = null;
                            pai.setDireita(dir);
                            splay(pai);
                        }

                    } catch (Exception ex) {
                        Logger.getLogger(ArvoreSplay.class.getName()).log(Level.SEVERE, null, ex);
                    }

                } else {
                    try {
                        //é raiz

                        if (dir != search) {

                            resultado.setDireita(null);
                            resultado = null;
                            
                            dir.setEsquerda(null);
                            
                            search.setDireita(null);
                            
                            dir.setEsquerda(searchChild);
                            search.setDireita(dir);                       
                            
                            splay(search);

                        } else {

                            parent = null;
                            resultado.setDireita(null);
                            search = null;
                            searchChild = null;
                            splay(dir);
                        }

                    } catch (Exception ex) {
                        Logger.getLogger(ArvoreSplay.class.getName()).log(Level.SEVERE, null, ex);
                    }

                }

            } else {
                try {

                    if (resultado.getParent() == null) {

                        root = null;

                    } else {

                        Node tmp = resultado.getParent();
                        tmp.setEsquerda(null);
                        tmp.setDireita(null);
                        resultado = null;
                        splay(tmp);
                        System.out.println("foooi");

                    }

                } catch (Exception ex) {
                    Logger.getLogger(ArvoreSplay.class.getName()).log(Level.SEVERE, null, ex);
                }

                System.out.println("entrooou");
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
                    System.out.println("Nó encontrado: " + aux);
                    return aux;
                }
            }
        }

        System.out.println("Nó encontrado: " + raiz);
        return raiz;
    }

    private void splay(Node no) {
        Node pai = no.getParent();
        Node avo = null;
        if (pai != null) {
            avo = pai.getParent();
        }
        try {
            while (pai != null) {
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
                System.out.println("\n");
                pai = no.getParent();
                avo = pai.getParent();
            }
        } catch (Exception e) {
            System.out.println("Um erro ocorreu");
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
