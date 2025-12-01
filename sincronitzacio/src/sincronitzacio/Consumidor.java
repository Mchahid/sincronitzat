package sincronitzacio;

public class Consumidor implements Runnable{
	private Cola _buffer;
	private String nom;
	  public Consumidor (Cola c, String nom) {
	      _buffer = c;
	      this.nom = nom;
	  }
	  public void run() {
	      int dato = 0;
	      while (true) {
	          dato = _buffer.extraer();
	          System.out.println(nom + dato);
	      }
	  }
}
