package alpinisti;


public class Alpinisti {

    
    public static void main(String[] args) 
    {
       int fine;
       String nome;
       int min=12221;
       String nMin="";
       Scalata a1=new Scalata();
       nome=a1.nome();
       a1.potenza();
       a1.montagna();
       fine=a1.salita();
       if(fine<min && fine!=0)
       {
           min=fine;
           nMin=nome;
       }
       Scalata a12=new Scalata();
       nome=a1.nome();
       a1.potenza();
       a1.montagna();
       fine=a1.salita();
       if(fine<min&& fine!=0)
       {
           min=fine;
           nMin=nome;
       }
       Scalata a2=new Scalata();
       nome=a1.nome();
       a1.potenza();
       a1.montagna();
       fine=a1.salita();
       if(fine<min&& fine!=0)
       {
           min=fine;
           nMin=nome;
       }
       System.out.println("il piu' veloce è stato l'alpinista "+nMin+" in "+min+" passi");
    }
    
}

