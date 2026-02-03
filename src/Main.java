//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main(){
    Scatola scatola = new Scatola();

    Producer producer = new Producer(scatola);
    Consumer consumer = new Consumer(scatola);

    producer.start();
    consumer.start();

}
