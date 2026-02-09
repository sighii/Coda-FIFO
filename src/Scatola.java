import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Semaphore;

public class Scatola {

    Semaphore semaforoP = new Semaphore(5);
    Semaphore semaforoC = new Semaphore(0);

    Queue<Integer> queue = new LinkedList<>();

    synchronized public void addBox(int n){
        queue.add(n);
    }


    synchronized public int removeBox(){
        return queue.remove();
    }
}