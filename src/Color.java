public class Color {
    private int rgb;
    public static final Color BLACK = new Color(0, 0, 0);
    public static final Color WHITE = new Color(255, 255, 255);
    public static final Color GRAY = new Color(128, 128, 128);
    public static final Color RED = new Color(255, 0, 0);
    public static final Color GREEN = new Color(0, 255, 0);
    public static final Color BLUE = new Color(0, 0, 255);

    public Color(int red, int green, int blue) {
        // Validierung rot
        if (red > 255) {
            System.err.println("Ungueltiger Rotwert (" + red + "). Setze auf " +
                    "255.");
            red = 255;
        } else if (red < 0) {
            System.err.println("Ungueltiger Rotwert (" + red + "). Setze auf " +
                    "0.");
            red = 0;
        }
        // Validierung gruen
        if (green > 255) {
            System.err.println("Ungueltiger Gruenwert (" + green + "). Setze " +
                    "auf 255.");
            green = 255;
        } else if (green < 0) {
            System.err.println("Ungueltiger Gruenwert (" + green + "). Setze " +
                    "auf 0.");
            green = 0;
        }
        // Validierung Blau
        if (blue > 255) {
            System.err.println("Ungueltiger Blauwert (" + blue + "). Setze " +
                    "auf 255.");
            blue = 255;
        } else if (blue < 0) {
            System.err.println("Ungueltiger Blauwert (" + blue + "). Setze " +
                    "auf 0.");
            blue = 0;
        }
        // Kombinieren der Werte zu einem int mittels Bit-Operationen
        this.rgb = (red << 16) | (green << 8) | blue;
    }
    public Color(String hex) {
        // Entferne das '#'
        String hexCode = hex.substring(1);
        // Wandle den restlichen String
        this.rgb = Integer.parseInt(hexCode, 16);
    }
    public Color(){
        this(0,0,0);
    }
    public Color(int rgb) {
        this.rgb = rgb;
    }
    public Color complementaryColor() {
        int r = 255 - this.getRed();
        int g = 255 - this.getGreen();
        int b = 255 - this.getBlue();
        //neues color objekt mit komplementaeren werten
        return new Color(r, g, b);
        //rueckgabe
    }
    public Color mixColor(Color color) {
        // (r1 + r2) /2
        int newRed = (this.getRed() + color.getRed()) / 2;
        int newGreen = (this.getGreen() + color.getGreen()) / 2;
        int newBlue = (this.getBlue() + color.getBlue()) / 2;
        //neues color objekt mit mixed values
        return new Color(newRed, newGreen, newBlue);
    }

    //Gibt den 32-Bit-Integer-Wert der Farbe zurueck
    public int getRgb() {
        return this.rgb;
    }

    // Schiebt die Rot-Bits (23-16) um 16 Stellen nach rechts
    public int getRed() {
        return (this.rgb >> 16) & 255;
    }
    // Schiebt die Gruen-Bits (15-8) um 8 Stellen nach rechts
    public int getGreen() {
        return (this.rgb >> 8) & 255;
    }
    // Die Blau-Bits (7-0) benoetigen keinen Shift, 255
    public int getBlue() {
        return this.rgb & 255;
    }
    // String.format wird verwendet, um den Integer als Hex (X)
    public String getHex() {
        // 6-stellig (6) mit fuehrenden Nullen (0) zu formatieren
        return String.format("#%06X", this.rgb);
    }
    // berschreibt die toString()-Methode, um die Hex-Darstellung zurueckzugeben
    public String toString() {
        return getHex();
    }

    public static void main(String[] args) {
        System.out.println("--- Test 1: Konstruktoren und statische Farben " +
                "---");
        Color black = Color.BLACK;
        Color white = new Color(255, 255, 255);
        Color redWithValidation = new Color(300, -10, 50);
        //test der validierung
        Color orangeHex = new Color("#FFA000");
        //test hexconstructor
        System.out.println("Schwarz (statisch): " + black.getHex() + " | RGB:" +
                " " +
                "(" + black.getRed() + "," + black.getGreen() + "," + black.getBlue() + ")");
        System.out.println("Weiss (RGB Konstr.): " + white.getHex() + " | RGB:" +
                " " +
                "(" + white.getRed() + "," + white.getGreen() + "," + white.getBlue() + ")");
        System.out.println("Validierung (RGB): " + redWithValidation.getHex() +
                " | RGB:" +
                " " +
                "(" + redWithValidation.getRed() + "," + redWithValidation.getGreen() + "," + redWithValidation.getBlue() + ")");
        System.out.println("Orange (Hex Konstr.)#FFA000 | RGB: (255,160,0)" + orangeHex +
                " | RGB:" +
                " " +
                "(" + orangeHex.getRed() + "," + orangeHex.getGreen() +
                "," + orangeHex.getBlue() + ")");
        //neue farben nach aufg 13 testen
        System.out.println("\n--- Test 2: Zusaetzliche Farben ---");
        Color gold = new Color("#FFD700");
        Color turquoise = new Color(64, 224, 208);
        Color darkGreen = new Color(0, 100, 0);
        Color peachPuff = new Color(255, 218, 185);
        //ausgabe der farben und zugehoerigen bezeichnungen
        System.out.println("Gold: " + gold);
        System.out.println("Tuerkis: " + turquoise);
        System.out.println("Dunkelgruen: " + darkGreen);
        System.out.println("Peachpuff: " + peachPuff);
        // test nach komplementaerfarben
        System.out.println("\n--- Test 3: Komplementaerfarbe ---");
        Color compTurquoise = turquoise.complementaryColor();
        System.out.println("Tuerkis " + turquoise + " | Komplementaerfarbe: " + compTurquoise);
        //farben mischen
        System.out.println("\n--- Test 4: Farben mischen ---");
        Color darkGreenMixWhite = darkGreen.mixColor(Color.WHITE);
        Color darkGreenMixBlack = darkGreen.mixColor(Color.BLACK);
        Color goldMixBlue = gold.mixColor(Color.BLUE);
        //ausgabe der hinfuerung beim vermischen
        System.out.println("Dunkelgruen (" + darkGreen + ") + Weiss (" + Color.WHITE + ") = " + darkGreenMixWhite);
        System.out.println("Dunkelgruen (" + darkGreen + ") + Schwarz (" + Color.BLACK + ") = " + darkGreenMixBlack);
        System.out.println("Gold (" + gold + ") + Blau (" + Color.BLUE + ") " +
                "= " + goldMixBlue);

        System.out.println("--- Test 5: Visualisierung starten ---");
        Color colorToVisualize = new Color(255, 218, 185);
        //beispiel peach puff
        ColorVisualizer visualizer = new ColorVisualizer(colorToVisualize);
        System.out.println("Visualisierung fuer die Farbe: " + colorToVisualize + " gestartet.");
    }
}
