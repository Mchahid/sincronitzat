package sincronitzacio;
//Ejemplo: Tareas accediendo al buffer (3)
//El PROGRAMA que maneja el buffer y las tareas

public class programaConHilos {
    public static void main(String[] args) {
        Cola el_buffer;           
        Productor[] productores;  
        Consumidor[] consumidores; 
        Thread[] hilosProductores;
        Thread[] hilosConsumidores;
        
        final int NUM_PRODUCTORES = 3;  
        final int NUM_CONSUMIDORES = 0; 
        
        // Crear el buffer compartido
        el_buffer = new Cola(100);
        
        // Inicializar arrays
        productores = new Productor[NUM_PRODUCTORES];
        consumidores = new Consumidor[NUM_CONSUMIDORES];
        hilosProductores = new Thread[NUM_PRODUCTORES];
        hilosConsumidores = new Thread[NUM_CONSUMIDORES];

        // Crear y ejecutar los productores
        System.out.println("Iniciando " + NUM_PRODUCTORES + " productores...");
        for (int i = 0; i < NUM_PRODUCTORES; i++) {
            productores[i] = new Productor(el_buffer, "Productor " + i + " : ");
            hilosProductores[i] = new Thread(productores[i]);
            hilosProductores[i].start();
        }

        // Crear y ejecutar los consumidores
        System.out.println("Iniciando " + NUM_CONSUMIDORES + " consumidores...");
        for (int i = 0; i < NUM_CONSUMIDORES; i++) {
            consumidores[i] = new Consumidor(el_buffer, "Consumidor " + i + " : ");
            hilosConsumidores[i] = new Thread(consumidores[i]);
            hilosConsumidores[i].start();
        }

        System.out.println("\nPrograma en ejecución con:");
        System.out.println("- " + NUM_PRODUCTORES + " hilos productores");
        System.out.println("- " + NUM_CONSUMIDORES + " hilos consumidores");
        System.out.println("\nTotal de hilos concurrentes: " + (NUM_PRODUCTORES + NUM_CONSUMIDORES + 1));
    }
}