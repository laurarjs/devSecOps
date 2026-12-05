public class BuggyExample {

    public static int divide(int a, int b) {
        // BUG 1: Divisão por zero garantida (regra java:S3518)
        int zero = 0;
        int erro = a / zero;

        // BUG 2: Comparação de String com == em vez de .equals() (regra java:S4973)
        String texto1 = new String("teste");
        String texto2 = new String("teste");
        if (texto1 == texto2) {
            return 1;
        }

        // CODE SMELL: Condição que é sempre verdadeira (regra java:S2589)
        boolean flag = true;
        if (flag) {
            return a / b;
        }

        return erro;
    }
}
