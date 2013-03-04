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
    
    public ArvoreSplay(){
        
    }
    public void inserir(String value){
        
    }
    
    public void remover(String value){
        
    }
    
  
 
    
    public void exibir(){
        
    }
/*
    private Object getRaiz() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }*/

 public Node consultar(String value){
		Node raiz = root;
		Node aux = root;
        if (raiz==null) return null; // se a arvore for vazia retorna null
        else{
            //Enquanto o valor nao for igual ao da raiz OU a raiz nao tiver nenhum filho.
         while((raiz.getInfo().compareTo(value) != 0) && (raiz.getDireita()!=null || raiz.getEsquerda()!=null) ){ 
				aux = raiz;
                if (raiz.getInfo().compareTo(value) > 0 ){				
                       raiz = raiz.getEsquerda();
                } 
                else {
                        raiz = raiz.getDireita();
                }
				if (raiz == null){
					return aux;
				} 
            }
        }
       
        return raiz; 
    }
}