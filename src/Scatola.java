import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Semaphore;

public class Scatola {

    Semaphore semaforoP = new Semaphore(5);
    Semaphore semaforoC = new Semaphore(0);

    Queue<Integer> queue = new LinkedList<>();
}
