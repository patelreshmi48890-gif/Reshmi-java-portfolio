            try {
                double amount = Double.parseDouble(INPUT.nextLine().trim());
                if (Double.isFinite(amount) && amount > 0) return amount;
            } catch (NumberFormatException ignored) {
                // Show the same friendly validation message below.
            }
            System.out.println("Enter a valid amount greater than zero.");
        }
    }

    private static LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = INPUT.nextLine().trim();
            if (value.isEmpty()) return LocalDate.now();
            try {
                return LocalDate.parse(value);
            } catch (DateTimeParseException exception) {
                System.out.println("Use the format YYYY-MM-DD (example: 2026-12-24).");
            }
        }
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = INPUT.nextLine().trim();
            if (!value.isEmpty() && !value.contains(",") && !value.contains("\n")) {
                return value;
            }
            System.out.println("Please enter a non-empty value without commas.");
        }
    }

    private static String capitalize(String value) {
        if (value.isEmpty()) return value;
        return value.substring(0, 1).toUpperCase(Locale.ROOT) + value.substring(1);
    }
