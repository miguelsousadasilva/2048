import java.util.Scanner;
import java.util.Random;

public class G2048{
  public static void main(String[]Args){
    game();
  }
  public static void game(){
    int [][] tablero = new int [4][4];
    nuevoNumero(tablero);
    nuevoNumero(tablero);
    int puntuacion=0;
    do{
    mostrarTablero(tablero,puntuacion);
    movimiento(tablero,imput);
    }(partidaTerminada(tablero));
  }
  public static int movimiento(int [][] tablero, String imput){
    int puntos=0;
     switch(imput){
      case "w":
         for(int i = 0; i < tablero.length;i++)
           
           
      break;
      case "s":
         
      break;
      case "a":
         
      break;
      case "d":
         
      break;
    
    return puntos;
  }
  public static boolean partidaTerminada(int [][] tablero){
    int [][] tableroAux = new int [4][4];
    for(int i=0;i<tablero.length;i++)
      for(int j=0;j<tablero[i].length;j++)
        if(tablero[i][j]==0)
          return false;
        else
          tableroAux[i][j]=tablero[i][j];
    if(movimiento(tableroAux,"w")==0)
      return true;
    else if(movimiento(tableroAux,"a")==0)
      return true;
    else if(movimiento(tableroAux,"s")==0)
      return true;
    else if(movimiento(tableroAux,"d")==0)
      return true;
    else
      return false;
  }
  public static void mostrarTablero(int [][] tablero, int puntuacion){
    
    String puntos = String.format("%07d", puntuacion);
    String [][] tableroS = new String[4][4];
    for(int i=0;i<tableroS.length;i++){
      for(int j=0;j<tableroS[i].length;j++)
        if(tablero[i][j]==0)
          tableroS[i][j]="      ";
        else if(tablero[i][j]<10)
          tableroS[i][j]="   "+tablero[i][j]+"  ";
        else if(tablero[i][j]<100)
          tableroS[i][j]="  "+tablero[i][j]+"  ";
        else if(tablero[i][j]<1000)
          tableroS[i][j]="  "+tablero[i][j]+" ";
        else if(tablero[i][j]<10000)
          tableroS[i][j]=" "+tablero[i][j]+" ";
    }
    for(int i = 0; i<40; i++)
      System.out.println();
    System.out.println("                  puntuacion: "+puntos);
    System.out.println();
    System.out.println("["+tableroS[0][0]+"]"+"["+tableroS[0][1]+"]"+"["+tableroS[0][2]+"]"+"["+tableroS[0][3]+"]");
    System.out.println("["+tableroS[1][0]+"]"+"["+tableroS[1][1]+"]"+"["+tableroS[1][2]+"]"+"["+tableroS[1][3]+"]");
    System.out.println("["+tableroS[2][0]+"]"+"["+tableroS[2][1]+"]"+"["+tableroS[2][2]+"]"+"["+tableroS[2][3]+"]");
    System.out.println("["+tableroS[3][0]+"]"+"["+tableroS[3][1]+"]"+"["+tableroS[3][2]+"]"+"["+tableroS[3][3]+"]");
    System.out.println("W,A,S,D para mover ENTER para confirmar");
  }
  public static void nuevoNumero(int [][] tablero){
    Random ra= new Random();
    int contador=0;
    for(int i=0;i<tablero.length;i++)
      for(int j=0;j<tablero[i].length;j++)
        if(tablero[i][j]==0)
          contador++;
    if(contador>0)
      contador=ra.nextInt(contador);
      for(int i=0;i<tablero.length;i++)
        for(int j=0;j<tablero[i].length;j++)
          if(tablero[i][j]==0){
            if(contador==0){
              int v=ra.nexInt(10);
              if(v==0)
                tablero[x][y]=4;
              else
                tablero[x][y]=2;
            }
            contador--;
          }
  }
  public static String imput(){
    Scanner sc= new Scanner(System.in);
    do{
      imp=sc.nextLine();
    }while(!imp.matches("[WASD]"));
    return imp;
  } 
}
