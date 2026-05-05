/**
 * Write a description of class Fan here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Fan
{
    private int VelocidadVentilador;
    private boolean Estado;
    private float temperatura;
    private int VelMax;
    private int VelMin;
    private int TemMin;
    private int TemMax;

    public Fan(float TempInicial)
    {
        assert TempInicial >= 16 && TempInicial <= 32 : "Temperatura inválida";

        temperatura = TempInicial;
        VelocidadVentilador = 0;
        Estado = false;    

        VelMax = 100;
        VelMin = 10;
        TemMax = 32;
        TemMin = 16;
    }

    public void botonDeEncendido(){
        Estado = true;
        VelocidadVentilador = VelMin;
    }
    
    public void botonDeApagado(){
        Estado = false;
        VelocidadVentilador = 0;
    }
 
    public void subirVelocidad(int subir){
        assert Estado : "El ventilador debe estar encendido";
        assert subir > 0 : "El incremento debe ser positivo";

        if (VelocidadVentilador + subir <= VelMax){
            VelocidadVentilador += subir;
        } else {
            VelocidadVentilador = VelMax;
        }
    }
    
    public void bajarVelocidad(int bajar){
        assert Estado : "El ventilador debe estar encendido";
        assert bajar > 0 : "El decremento debe ser positivo";
        
        if (VelocidadVentilador - bajar >= VelMin){
            VelocidadVentilador -= bajar;
        } else {
            VelocidadVentilador = VelMin;
        }
    }
    
    public void subirTemperatura(int subir){
        assert subir > 0 : "Valor inválido";
        
        if (temperatura + subir <= TemMax){
            temperatura += subir;
        } else {
            temperatura = TemMax;
        }
    }
    
    public void bajarTemperatura(int bajar){
        assert bajar > 0 : "Valor inválido";
        
        if (temperatura - bajar >= TemMin){
            temperatura -= bajar;
        } else {
            temperatura = TemMin;
        }
    }
    
    public void getStatus (){
        String estadoTexto;

        if (Estado) {
            estadoTexto = "ON";
        } else {
            estadoTexto = "OFF";
        }
        
        System.out.println("Fan " + estadoTexto);
        System.out.println("Speed: " + VelocidadVentilador);
        System.out.println("Temp: " + temperatura + "°C");
    }
    
    public float getTemperatura(){
        return temperatura;
    }
    
    public boolean isEncendido(){
        return Estado;
    }

    public int getVelocidad(){
        return VelocidadVentilador;
    }
}
    
    