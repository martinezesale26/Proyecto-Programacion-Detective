package datos;
import java.util.Arrays;
import model.Sospechoso;
public class Datos_Sospechoso {
	private Sospechoso []  listaSospechoso= new Sospechoso [10]; 
	private int numSospechoso;
	
	
	public Sospechoso[] getListaSospechoso() {
		return listaSospechoso;
	}
	public void setListaSospechoso(Sospechoso[] listaSospechoso) {
		this.listaSospechoso = listaSospechoso;
	}
	public int getNumSospechoso() {
		return numSospechoso;
	}
	public void setNumSospechoso(int numSospechoso) {
		this.numSospechoso = numSospechoso;
	}
	@Override
	public String toString() {
		return "Datos_Sospechoso [listaSospechoso=" + Arrays.toString(listaSospechoso) + ", numSospechoso="
				+ numSospechoso + "]";
	}
	
	public Datos_Sospechoso() {
		//CASO 1
		listaSospechoso[0]=new Sospechoso(1,"Ana", "Patio", false, true, 1, "Ana: Salí un momento al patio a coger aire... no vi ningún portátil ni a nadie más."); 
		listaSospechoso[1]=new Sospechoso(2, "Luis", "Biblioteca", true, false, 1,"Luis: Estuve toda la hora estudiando en la biblioteca, el bibliotecario puede confirmarlo." );
		listaSospechoso[2]=new Sospechoso(3, "Marta", "Patio", true, false, 1, "Marta: Estuve en el patio hablando con mi tutora durante todo el recreo. ");
		//CASO 2
		listaSospechoso[3]=new Sospechoso(4, "Carlos", "Cafetería", false, false, 2, "Carlos: Me tomé un bocadillo solo en la cafetería, pero no salí de allí. "); 
		listaSospechoso[4] = new Sospechoso(5, "Lucía", "Patio", false, true, 2, "Lucía: Crucé por el patio para ir al baño... no sé nada del examen. ");
	    listaSospechoso[5] = new Sospechoso(6, "Pedro", "Biblioteca", false, false, 2, "Pedro: Fui a la biblioteca a devolver un libro y no vi nada raro. ");
	    //CASO 3
	    listaSospechoso[6]=new Sospechoso(7, "Sofia", "Laboratorio", false, true, 3, "Sofía: Solo entré un segundo al laboratorio a por mi cargador y salí enseguida. "); 
	    listaSospechoso[7]=new Sospechoso(8,"Elena", "Cafetería", false, false, 3, "Elena: Me quedé en la cafetería escuchando música mientras tomaba un café."); 
	    listaSospechoso[8]=new Sospechoso(9, "Javier","Laboratorio", false, false, 3, "Javier: Estuve recogiendo mis apuntes en el fondo del laboratorio y no toqué el ordenador. "); 
	    numSospechoso=9;
	}
	

}
