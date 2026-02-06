package org.example;

public class ClaveMixtaCipher {
    private static final String ABC = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    public static String cifrar(String mensaje, String clave) {
        String alfabetoMezclado = construirAlfabetoMezclado(clave);
        StringBuilder out = new StringBuilder();

        for (int i = 0; i < mensaje.length(); i++) {
            char letra = mensaje.charAt(i);

            if (!Character.isLetter(letra)) {
                out.append(letra);
                continue;
            }

            boolean minuscula = Character.isLowerCase(letra);
            char mayuscula = Character.toUpperCase(letra);

            int indiceLetra = ABC.indexOf(mayuscula); //0 al 25
            char sustituta = alfabetoMezclado.charAt(indiceLetra);

            int numPosiciones = desplazamientoVariable(clave, i);
            char cifrado = desplazar(sustituta, numPosiciones);

            out.append(minuscula ? Character.toLowerCase(cifrado) : cifrado);
        }

        return out.toString();
    }

    //metodo para descifrar
    public static String descifrar(String cifrado, String clave) {
        String abecedarioMeclado = construirAlfabetoMezclado(clave);
        StringBuilder out = new StringBuilder();

        for (int i = 0; i < cifrado.length(); i++) {
            char letra = cifrado.charAt(i);

            if (!Character.isLetter(letra)) {
                out.append(letra);
                continue;
            }

            boolean minuscula = Character.isLowerCase(letra);
            char mayuscula = Character.toUpperCase(letra);

            int numPosiciones = desplazamientoVariable(clave, i);
            char desNumPosiciones = desplazar(mayuscula, 26 - (numPosiciones % 26)); //deshace

            int indicieEnMezclado = abecedarioMeclado.indexOf(desNumPosiciones);
            char original = ABC.charAt(indicieEnMezclado);

            out.append(minuscula ? Character.toLowerCase(original) : original);
        }

        return out.toString();
    }

    //metodo para mezclar
    private static String construirAlfabetoMezclado(String clave) {
        boolean[] usado = new boolean[26];
        StringBuilder sb = new StringBuilder();

        //letras unicas
        for (int i = 0; i < clave.length(); i++) {
            char letra = Character.toUpperCase(clave.charAt(i));
            if (letra < 'A' || letra > 'Z') continue;

            int indiceLetra = letra - 'A';
            if (!usado[indiceLetra]) {
                usado[indiceLetra] = true;
                sb.append(letra);
            }
        }

        //resto del abecedario
        for (int i = 0; i < 26; i++) {
            if (!usado[i]) {
                sb.append((char) ('A' + i));
            }
        }

        return sb.toString();
    }

    //metodo para desplazar/cifrar
    private static int desplazamientoVariable(String clave, int posicion) {
        if (clave.isEmpty()) return posicion % 26;

        char letraClave = Character.toUpperCase(clave.charAt(
                posicion % clave.length()
        ));
        int base = (letraClave >= 'A' && letraClave <= 'Z' ? (letraClave - 'A' + 1) : 7);

        //mezclamos
        return (base + (posicion * 3)) % 26;
    }

    private static char desplazar(char letra, int numPosiciones) {
        int indiceLetra = letra - 'A';
        int nuevo = (indiceLetra + numPosiciones) % 26;
        return (char) ('A' + nuevo);
    }

    //prueba
    public static void main(String[] args) {
        String mensaje = "Hola, soy Jordi, este cifrado no es cesar, es mixto segun lo que me han contado.";
        String clave = "SEGURIDAD";

        String cif = cifrar(mensaje, clave);
        String descif = descifrar(cif, clave);

        System.out.println("Clave: " + clave);
        System.out.println("Original: " + mensaje);
        System.out.println("Cifrado: " + cif);
        System.out.println("Descifrado: " + descif);
    }
}
