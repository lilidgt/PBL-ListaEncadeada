package listaencadeada;
import java.util.Scanner;
public class ListaEncadeada {
    private Node Lista;
    public ListaEncadeada(){
        this.Lista = null;
    }

//professor, a gente fez a verificação de vazio em todas as funções
//ent fizemos a vazia() so que nas funções :DD

    //b) insere primeiro
    public void inserirPrimeiro(int informacao){
        Node no = new Node();
        no.setInformacao(informacao);
        no.setProximo(Lista);
        Lista=no;

    }

    //c) insereDepois
    public void insereDepois(int informacao, int posicao){
        Node no = new Node();
        if(Lista == null){
            Lista=no;
        }
        else{
            int i = 1;
            Node atual = Lista;
            while(i <  posicao){
                if(atual.getProximo() == null){
                    System.out.println("Posição inválida!");
                    return;
                }
                atual = atual.getProximo();
                System.out.println(i);
                i ++;
            }
            no.setProximo(atual.getProximo());
            no.setInformacao(informacao);
            atual.setProximo(no);
        }
    }

    //d) insereUltimo
    public void inserirUltimo(int informacao){
        //Declarando nosso novo nó
        Node no = new Node();
        no.setInformacao(informacao);
        if(Lista == null){
            Lista=no;
        }
        else{
            //Aqui se cria um apontador para a lista.
            Node atual =Lista;
            while(atual.getProximo()!=null){
                atual = atual.getProximo();
            }
            atual.setProximo(no);
            System.out.println("Nó atual no endereço" + atual);
        }
    }

    //e) insereOrdenado
    public void insereOrdenado(int informacao) {
        Node no = new Node();
        no.setInformacao(informacao);

        //lista vazia
        if (Lista == null) {
            Lista = no;
            return;
        }

        //se for o menor numero
        if (informacao < Lista.getInformacao()) {
            no.setProximo(Lista);
            Lista = no;
            return;
        }

        // percorre até achar o lugar certo
        Node atual = Lista;
        while (atual.getProximo() != null && atual.getProximo().getInformacao() < informacao) {
            atual = atual.getProximo();
        }

        // encaixa o novo nó entre "atual" e "atual.getProximo"
        no.setProximo(atual.getProximo());
        atual.setProximo(no);
    }

    //f) imprime
    public void imprime(){
        Node atual = Lista;
        while (atual != null) {
            System.out.print(atual.getInformacao()+ " -> ");
            atual= atual.getProximo();
        }
        System.out.println("Null");
    }

    //g) removePrimeiro
    public Node removePrimeiro() {
        if(Lista == null){
            System.out.println("Lista vazia");
            return null;
        }
        Node removido = Lista;
        Lista = Lista.getProximo();
        removido.setProximo(null);
        return removido;

    }

    //h) removeUltimo
    public void removeUltimo() {
        if (Lista == null) {
            System.out.println("Lista vazia, nada a remover.");
            return;
        }
        if (Lista.getProximo() == null) {
            Lista = null;
            return;
        }

        //penultimo
        Node atual = Lista;
        while (atual.getProximo().getProximo() != null) {
            atual = atual.getProximo();
        }
        //tira referencia do ultimo
        atual.setProximo(null);
    }

    //i) remove
    public void remove(int posicao){
        Node atual = Lista;
        Node anterior =  atual.getProximo();
        if(posicao == 0){
            Lista = anterior;
            atual.setProximo(null);
            atual.setInformacao(null);
        }
        else{
            int i = 0;
            while(i < posicao){
                anterior = atual;
                atual = atual.getProximo();
                i++;
            }
            anterior.setProximo(atual.getProximo());
            atual.setProximo(null);
            atual.setInformacao(null);
        }
    }

    public static void main(String[] args) {
        ListaEncadeada lista = new ListaEncadeada();

        System.out.println("inserir primeiro");
        lista.inserirPrimeiro(22);
        lista.imprime();

        System.out.println("inserir ultimo");
        lista.inserirUltimo(74);
        lista.imprime();

        System.out.println("inserir depois");
        lista.insereDepois(254, 1);
        lista.imprime();

        System.out.println("inserir ordenado");
        lista.insereOrdenado(25);
        lista.imprime();

        System.out.println("remove primeiro");
        lista.removePrimeiro();
        lista.imprime();

        System.out.println("remove ultimo");
        lista.removeUltimo();
        lista.imprime();

        System.out.println("remove");
        lista.remove(0);
        lista.imprime();

        System.out.println("remove em lista vazia");
        lista.removePrimeiro();
        lista.removeUltimo();
        lista.imprime();
    }
}