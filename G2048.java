import java.util.Scanner;
import java.util.Random;

public class G2048{
  public static void main(String[]Args){
    game();
    
  }
  public static void game(){
    int [][] tablero = new int [4][4];
    int estado[]= {0};
    int puntuacion=0;
    nuevoNumero(tablero);
    nuevoNumero(tablero);
    boolean [] meta = new boolean [1];
    do{
      mostrarTablero(tablero,puntuacion,estado);
      int [][] tableroAux = arraysAux(tablero);
      puntuacion+=movimiento(tablero,imput());
      if(!arraysIguales(tablero,tableroAux))
        nuevoNumero(tablero);
    }while((victoriaContinua(tablero,meta,estado)||!partidaTerminada(tablero))&&estado[0]!=1);
    if(partidaTerminada(tablero))
      estado[0]=-1;
    mostrarTablero(tablero,puntuacion,estado);
  }
  public static boolean victoriaContinua(int [][] tablero, boolean [] meta, int [] estado){
    for(int i=0;i<tablero.length;i++)
      for(int j=0;j<tablero[i].length;j++)
        if(tablero[i][j]>=2048 && !meta[0]){
          boolean invalido=false;
          do{
            for(int k = 0; k<40; k++)
              System.out.println();
            System.out.println("      HAS GANADO");
            System.out.println("     CONTINUAR (W)");
            System.out.println("     ABANDONAR (A)");
            switch(imput()){
              case "w":
                meta[0]=true;
                return true;
              case "a":
                estado[0]=1;
                return false;
              default:
                invalido=true;
              break;
            }
          }while(invalido);
        }
    return false;
  }

  public static int [][] arraysAux(int [][] tablero){
    int [][] tableroAux = new int [4][4];
    for(int i=0;i<tablero.length;i++)
      for(int j=0;j<tablero[i].length;j++)
        tableroAux[i][j]=tablero[i][j];
    return tableroAux;
  }

  public static boolean arraysIguales(int [][] tablero,int [][] tableroAux){
    for(int i=0;i<tablero.length;i++)
      for(int j=0;j<tablero[i].length;j++)
        if(tablero[i][j]!=tableroAux[i][j])
          return false;
    return true;
  }

  public static void girarTablero(int [][] tablero, int giros){
    if(giros<4 && giros>0)
      for(int i=0;i<giros;i++){
        int [][] tableroAux = arraysAux(tablero);
        for(int j=0;j<4;j++){
          for(int k=0;k<4;k++){
            tableroAux[j][4-(k+1)]=tablero[k][j];
          }
        }
        for(int j=0;j<tablero.length;j++)
          for(int k=0;k<tablero[i].length;k++)
            tablero[j][k]=tableroAux[j][k];
      }

  }
  public static int movimiento(int [][] tablero, String imput){
    int puntos=0;
    int giros=0;
    switch(imput){
      case "w":
       giros=0;
      break;
      case "a":
        giros=1;
      break;
      case "s":
        giros=2;
      break;
      case "d":
        giros=3;
      break;
    }
    girarTablero(tablero, giros);
      int aux;
      for(int i=0;i<4;i++){
        aux=0;
        for(int j=0;j<2;j++){
          boolean sumado=false;
          do{
            if(aux==3)
              sumado=true;
            else if(tablero[aux][i]==0){
              aux++;
            }else if(tablero[aux][i]==tablero[aux+1][i]){
              tablero[aux][i]=tablero[aux][i]*2;
              tablero[aux+1][i]=0;
              puntos+=tablero[aux][i];
              aux++;
              sumado=true;
            }else if(aux+2<=3&&tablero[aux+1][i]==0&&(tablero[aux][i]==tablero[aux+2][i])){
              tablero[aux][i]=tablero[aux][i]*2;
              tablero[aux+2][i]=0;
              puntos+=tablero[aux][i];
              aux++;
              sumado=true;
            }else if(aux+3<=3&&tablero[aux+1][i]==0&&tablero[aux+2][i]==0&&(tablero[aux][i]==tablero[aux+3][i])){
              tablero[aux][i]=tablero[aux][i]*2;
              tablero[aux+3][i]=0;
              puntos+=tablero[aux][i];
              aux++;
              sumado=true;
            }else
              aux++;
          }while(!sumado);
        }
        for(int j=0;j<4; j++){
          aux=j+1;
          while(tablero[j][i]==0 && aux<=3){
            if(tablero[aux][i]!=0){
              tablero[j][i]=tablero[aux][i];
              tablero[aux][i]=0;
            }else
              aux++;
          }
        }
      }
    girarTablero(tablero, (giros-4)*-1);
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
    if(movimiento(tableroAux,"w")!=0)
      return false;
    else if(movimiento(tableroAux,"a")!=0)
      return false;
    else if(movimiento(tableroAux,"s")!=0)
      return false;
    else if(movimiento(tableroAux,"d")!=0)
      return false;
    else
      return true;
  }
  public static void mostrarTablero(int [][] tablero, int puntuacion, int [] estado){
    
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
    System.out.println("            puntuacion: "+puntos);
    System.out.println();
    System.out.println(" ______  ______  ______  ______ ");
    System.out.println("|      ||      ||      ||      |");
    System.out.println("|"+tableroS[0][0]+"|"+"|"+tableroS[0][1]+"|"+"|"+tableroS[0][2]+"|"+"|"+tableroS[0][3]+"|");
    System.out.println("|______||______||______||______|");
    System.out.println(" ______  ______  ______  ______ ");
    System.out.println("|      ||      ||      ||      |");
    System.out.println("|"+tableroS[1][0]+"|"+"|"+tableroS[1][1]+"|"+"|"+tableroS[1][2]+"|"+"|"+tableroS[1][3]+"|");
    System.out.println("|______||______||______||______|");
    System.out.println(" ______  ______  ______  ______ ");
    System.out.println("|      ||      ||      ||      |");
    System.out.println("|"+tableroS[2][0]+"|"+"|"+tableroS[2][1]+"|"+"|"+tableroS[2][2]+"|"+"|"+tableroS[2][3]+"|");
    System.out.println("|______||______||______||______|");
    System.out.println(" ______  ______  ______  ______ ");
    System.out.println("|      ||      ||      ||      |");
    System.out.println("|"+tableroS[3][0]+"|"+"|"+tableroS[3][1]+"|"+"|"+tableroS[3][2]+"|"+"|"+tableroS[3][3]+"|");
    System.out.println("|______||______||______||______|");
    if(estado[0]==0){
      System.out.println("W,A,S,D para mover ENTER para confirmar");
    }else if(estado[0]==-1){
     System.out.println();
     System.out.println("         HAS PERDIDO");
    }else if(estado[0]==1){
     System.out.println();
     System.out.println("         HAS ABANDONADO");
    }  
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
              int v=ra.nextInt(10);
              if(v==0)
                tablero[i][j]=4;
              else
                tablero[i][j]=2;
            }
            contador--;
          }
  }
  public static String imput(){
    Scanner sc= new Scanner(System.in);
    String imp="";
    do{
      imp=sc.nextLine();
    }while(!imp.matches("[wasd]"));
    return imp;
  } 
}
