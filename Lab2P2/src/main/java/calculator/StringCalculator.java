package calculator;

public class StringCalculator {
    
    public int add(String numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return 0;
        }
        
        // Manejar delimitadores personalizados
        String delimiter = ",|\n";
        if (numbers.startsWith("//")) {
            int delimiterIndex = numbers.indexOf("\n");
            String customDelimiter = numbers.substring(2, delimiterIndex);
     
            delimiter = customDelimiter;
            if (delimiter.equals("|")) {
                delimiter = "\\|";
            }
            numbers = numbers.substring(delimiterIndex + 1);
        }
        
        // Dividir la cadena según el delimitador
        String[] numsArray = numbers.split(delimiter);
        int sum = 0;
        StringBuilder negativeNumbers = new StringBuilder();
        
        for (String numStr : numsArray) {
            // VERIFICAR que no sea cadena vacía
            if (numStr.trim().isEmpty()) {
                continue;
            }
            int num = Integer.parseInt(numStr.trim());
            if (num < 0) {
                if (negativeNumbers.length() > 0) {
                    negativeNumbers.append(", ");
                }
                negativeNumbers.append(num);
            } else {
                sum += num;
            }
        }
        
        if (negativeNumbers.length() > 0) {
            throw new IllegalArgumentException("Números negativos no permitidos: " + negativeNumbers.toString());
        }
        
        return sum;
    }
}