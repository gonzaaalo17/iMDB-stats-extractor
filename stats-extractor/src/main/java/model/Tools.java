package model;

// this class contains all the methods that could have helped us
// they couldn't be in movie or in any other class,so we created
// one only for them.
class Tools {
    public static Integer safeParseInt(String string) {
        if (string.isEmpty()) {
            return null;
        }
        try {
            return Integer.parseInt(string.replace(",", "")); // This is in case it has commas like on gross
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static Float safeParseFloat(String string) {
        if (string.isEmpty()) {
            return null;
        }
        try {
            return Float.parseFloat(string);
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
