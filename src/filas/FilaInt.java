package filas;

public class FilaInt {
    final int N = 3;
    int dados[] = new int[N];
    int cont, ini, fim;

    // iniciar
    public void init() {
        ini = fim = cont = 0;
    }

    // ve se esta vazia
    public boolean isEmpty() {
        return (cont == 0);
    }

    // ve se ta cheia
    public boolean isFull() {
        return (cont == N);
    }

    // COLOCAR
    public void enqueue(int elem) {
        if (isFull()) {
            System.out.println("Fila cheia!");
        } else {
            dados[fim] = elem;
            fim = (fim+1) % N;
            /*
            fim++;
            if(fim==N){
                fim = 0;
            }
            */
            cont++;
        }

    }

    // tira
    public int dequeue(){
        int elem = dados[ini];
        cont--;
        /*
        ini++;
        if (ini==N){
            ini = 0;
        }
        */
         ini = (ini+1) % N;
         return elem;
    }

    // mostrar o primeiro processo

    public int first (){
        return dados[ini];
    }


}
