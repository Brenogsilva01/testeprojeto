package Cadastros;

public class ValidadorPlaca {

    public static boolean isValid(String placa) {
        if (placa == null) return false;
        String p = placa.replaceAll("[\\s-]", "").toUpperCase();
        if (p.length() != 7) return false;

        boolean antiga = Character.isLetter(p.charAt(0)) &&
                Character.isLetter(p.charAt(1)) &&
                Character.isLetter(p.charAt(2)) &&
                Character.isDigit(p.charAt(3)) &&
                Character.isDigit(p.charAt(4)) &&
                Character.isDigit(p.charAt(5)) &&
                Character.isDigit(p.charAt(6));

        boolean mercosul = Character.isLetter(p.charAt(0)) &&
                Character.isLetter(p.charAt(1)) &&
                Character.isLetter(p.charAt(2)) &&
                Character.isDigit(p.charAt(3)) &&
                Character.isLetter(p.charAt(4)) &&
                Character.isDigit(p.charAt(5)) &&
                Character.isDigit(p.charAt(6));

        return antiga || mercosul;
    }
}