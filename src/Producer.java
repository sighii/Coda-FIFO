import java.util.Random;
import java.util.concurrent.Semaphore;

public class Producer extends Thread{


    Scatola scatola = new Scatola();
    Random random = new Random();

    public Producer(Scatola scatola) {
        this.scatola=scatola;
    }

    @Override
    public void run() {

        for (int i = 0; i < 20; i++) {

            try {
                scatola.semaforoP.acquire();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            scatola.queue.add(random.nextInt(100));

            scatola.semaforoC.release();

            try {
                sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
