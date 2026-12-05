package io.github.siqueiracaiooo.helpdesk.validators;

public class CpfValidator {

    private static int calculateFirstDigit(String cpf) { //calcula o valor numérico do primeiro dígito de validação do CPF
        int sum = 0;

        for (int i = 0; i < 9; i++) {
            int digit = Character.getNumericValue(cpf.charAt(i));
            sum += digit * (10 - i);
        }

        int remainder = sum % 11;
        if (remainder < 2) {
            return 0;
        }
        return 11 - remainder;
    }

    public static String normalizeCpf(String cpf) {
        if (cpf == null) {
            throw new IllegalArgumentException("CPF cannot be null");
        }
        return cpf.replaceAll("\\D", "");
    }

    private static int calculateSecondDigit(String cpf) { //calcula o valor numérico do segundo dígito de validação do CPF
        int sum = 0;
        for (int i = 0; i < 10; i++) {
            int digit = Character.getNumericValue(cpf.charAt(i));
            sum += digit * (11 - i);
        }

        int remainder = sum % 11;
        if (remainder < 2) {
            return 0;
        }
        return 11 - remainder;
    }

    private static boolean isValidNormalizedCpf(String cpf){
        if (cpf.length() != 11){
            return false;
        }

        if (cpf.chars().distinct().count() == 1){
            return false;
        }
        int firstDigit = calculateFirstDigit(cpf);

        if (firstDigit != Character.getNumericValue(cpf.charAt(9))){
            return false;
        }

        int secondDigit = calculateSecondDigit(cpf);
        if (secondDigit != Character.getNumericValue(cpf.charAt(10))){
            return false;
        }

        return true;
    }

    public static boolean isValidCpf(String cpf){
        String normalizedCpf = normalizeCpf(cpf);
        return isValidNormalizedCpf(normalizedCpf);
    }

    public static String validateAndNormalize(String cpf){
        String normalizedCpf = normalizeCpf(cpf);

        if (!isValidNormalizedCpf(normalizedCpf)){
            throw new IllegalArgumentException("Invalid CPF");
        }
        return normalizedCpf;
    }
}
