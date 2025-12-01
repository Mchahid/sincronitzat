package sincronitzacio;

public class Cola {
    private int [] _datos;
    private int _sigEnt, _sigSal, _ocupados, _tamaño;
    private int x;
    
    public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public Cola ( int tam ) {
        _datos = new int [ tam ];
        _tamaño = tam;
        _ocupados = 0;
        _sigEnt = 1;
        _sigSal = 1;
    }

    public int get_tamaño() {
		return _tamaño;
	}

	public synchronized void almacenar(){
        try {
            while ( _ocupados == _tamaño ) wait ();
            _datos [ _sigEnt ] = x;
            _sigEnt = ( _sigEnt + 1 ) % _tamaño;
            _ocupados++;
            notify();
        }
        catch ( InterruptedException e ) {
        }
    }

    public synchronized int extraer () {
        int x = 0;
        try {
            while ( _ocupados == 0 ) wait ();
            x = _datos [ _sigSal ];
            _sigSal = ( _sigSal + 1 ) % _tamaño;
            _ocupados--;
            notify();
        }
        catch ( InterruptedException e ) {}
        return x;
    }
}