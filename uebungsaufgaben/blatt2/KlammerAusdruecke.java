public class KlammerAusdruecke {
     public static void main(String[] args) {
          // String einlesen
          String wort = IO.readln("Bitte geben Sie einen String ein:");

          // Prüfen ob String in G3 
          if (istKlammerAusdruck(wort)){
               IO.println("Ja"); 
          } else {
               IO.println("Nein");
               System.exit(1);
          }
     }

     // Prüft ob der String ab Index 0 erfolgreich geparst werden kann
     static boolean istKlammerAusdruck(String wort) { // Prüfung auf KlammerAusdruck
          if (wort == null){
               return false;
          }
          int endIndex = leseAusdruck(wort, 0); 
          return endIndex == wort.length(); 
     }

     // Parst rekursiv die Grammatikregeln für G3
     private static int leseAusdruck(String ausdruck, int i){
          int n = ausdruck.length(); 
          int index = i; 

          while (index < n){
               char c = ausdruck.charAt(index); 

               if (c == '(' || c == '[' || c == '<'){
                    char closing = (c == '(') ? ')' : (c == '[') ? ']' : '>'; 
                    int innerEnd = leseAusdruck(ausdruck, index +1);

                    if (innerEnd == -1 || innerEnd >= n || ausdruck.charAt(innerEnd) != closing){
                         return -1;
                    }

                    index = innerEnd +1;
               } else {
                    break;
               }
          }
          return index;

     }
}