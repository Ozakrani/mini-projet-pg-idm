package generate;

public class Main {

    public static void main(String... argv) {

// Activité : init
int n = 6;


Logger log = new Logger();


int puiss = 3;


int x = 100;


Calcul calc = new Calcul();



// Activité : fact
int resFact;


resFact = calc.factorial(n);


// Activité : sqrt
int resSqrt;


resSqrt = calc.sqrt(resFact);


// Activité : pow
int resPower;


resPower = calc.power(resSqrt, puiss);


// Activité : div
int resDiv;


resDiv = calc.division(resPower, x);

log.printValue(resDiv);



    }
}
