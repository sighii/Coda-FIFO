public class Consumer extends Thread{

    Scatola scatola = new Scatola();

    public Consumer(Scatola scatola) {
        this.scatola=scatola;
    }

    @Override
    public void run() {

        for(int i=0; i<20; i++){
            try {
                scatola.semaforoC.acquire();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            System.out.println(scatola.removeBox());

            scatola.semaforoP.release();
        }
    }
}
