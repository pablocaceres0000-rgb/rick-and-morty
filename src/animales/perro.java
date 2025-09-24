
package animales;

public class perro extends animal
 String raza;

    public perro(String raza){
this.raza = raza;
    }

public perro (String raza,String nombre,int edad){
super(nombre, edad);

}
   public void ladrar(){
        System.out.println("el perro esta ladrando");
}

