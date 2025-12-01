package sincronitzacio;

public class Productor implements Runnable {
  private Cola _buffer;
  private String nom;
  public Productor (Cola c, String nom) {
      _buffer = c;
      this.nom = nom;
  }
  
  public void run() {
 
      while (true) {
          _buffer.almacenar();
          _buffer.setX(_buffer.getX() + 1);
          System.out.println(nom + _buffer.getX());
      }
  }
}