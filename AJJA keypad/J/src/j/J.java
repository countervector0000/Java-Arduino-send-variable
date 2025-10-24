package j;

import arduino.*;

public class J{
   
 public static Arduino arduino;
 static public String message="Nukll"; 
    public static void de(int i) {
        
        try{Thread.sleep(i); }
        catch(Exception e){e.printStackTrace();}
        
    }
public static void main(String[] args) {
        
        //Thread t0=new Thread();
        //t0.start();
        //iii();
        Arduino arduino;
        arduino = new Arduino("COM3",9600); 
        
        if(arduino.openConnection()){ //Без этого не работает
        de(3000);
        arduino.serialWrite("Hello World");
        
      
        while(true){    
        message=arduino.serialRead();
        if(message.length()>0){
        
        System.out.println(message);
       // System.out.println("print ln");    
        
        }
        
        }
        }
}
          
}

