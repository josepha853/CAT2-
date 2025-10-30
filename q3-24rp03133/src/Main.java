public class Main {
    public static void main(String[] args) {
        // Create some soil analysis records
        SoilAnalysis[] analyses = new SoilAnalysis[] {
                new SoilAnalysis("F001", "Gasabo", 45.5, 60.2, 75.8, "Maize"),
                new SoilAnalysis("F002", "Kicukiro", 15.3, 25.1, 80.5, "Beans"),
                new SoilAnalysis("F003", "Nyarugenge", 85.0, 120.5, 65.2, "Rice"),
                new SoilAnalysis("F004", "Rubavu", 10.8, 150.2, 18.5, "Potatoes"),
                new SoilAnalysis("F005", "Musanze", 20.0, 100.0, 50.0, "Wheat")
        };

        // Display analysis results
        for (SoilAnalysis sa : analyses) {
            System.out.println("=== Analysis Result ===");
            System.out.println(sa);
            System.out.println("Balanced: " + sa.isBalanced());
            System.out.println("Recommendation: " + sa.calculateFertilizerNeeded());
            System.out.println();
        }

        // Test invalid nutrient reading
        System.out.println("=== Testing Invalid Nutrient Reading ===");
        try {
            SoilAnalysis invalid = new SoilAnalysis("F006", "Nyamagabe", 0, 50, 60, "Cassava");
            System.out.println(invalid.calculateFertilizerNeeded());
        } catch (IllegalArgumentException ex) {
            System.out.println("Caught expected exception: " + ex.getMessage());
        }
    }
}
