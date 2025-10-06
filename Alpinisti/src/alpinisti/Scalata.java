package alpinisti;
import java.util.Random;
import java.util.Scanner;
public class Scalata 
{
    Random rdn=new Random();
    Scanner lettore=new Scanner(System.in);
    String alpinista;
    int potenza,arrivo;
    int attuale=0;
    public String nome()
    {
        System.out.println("Dimmi il nome dell'alpinista");
        alpinista=lettore.next();
        return alpinista;
    }
    public void potenza()
    {
        System.out.println("Dimmi la potenza dell'alpinista (da 0 a 4)");
        potenza=lettore.nextInt();
        this.potenza=potenza;
    }
    public void montagna()
    {
        System.out.println("Dimmi l'altezza della montagna");
        int alt=lettore.nextInt();
        this.arrivo=alt;
    }
    public int salita()
    {
        boolean fine=false;
        int azione=0;
        int passi=0;
        while(fine==false)
        {
            passi++;
            azione=rdn.nextInt(11);
            int caduta=rdn.nextInt(8);
            azione+=potenza;
            System.out.println(azione);
            System.out.println(caduta);
            azione-=caduta;
            if(azione==0)
            {
                fine=true;
                System.out.println("è morto");
                return attuale=0;
            }
            else if(azione>5)
            {
                if(potenza>2)
                {
                    attuale+=3;
                    System.out.println("Sei salito di 3 passi");
                }
                else
                {
                    attuale+=2;
                    System.out.println("Sei salito di 2 passi");
                }
            }  
            else
            {
                if(potenza>2)
                {
                    attuale-=3;
                    System.out.println("Sei sceso di 3 passi");
                }
                else
                {
                    attuale-=2;
                    System.out.println("Sei sceso di 2 passi");
                }
                if(attuale<0)
                {
                    attuale=0;
                }
            }
            System.out.println("ti trovi all'altezza: "+attuale);
            if(attuale>=arrivo)
            {
                fine=true;
            }
        }
        return passi;
    }
}

