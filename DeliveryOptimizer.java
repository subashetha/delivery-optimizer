import java.util.*;
import java.io.*;

public class DeliveryOptimizer {

    static class Delivery {
        String orderId;
        double distance;
        String priority;
        String category;

        Delivery(String orderId, double distance, String category) {
            this.orderId = orderId;
            this.distance = distance;
            this.category = category;
            this.priority = assignPriority(category);
        }
    }

    // Haversine Formula
    static double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                 + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                 * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c;
    }

    static String assignPriority(String category) {
        switch (category) {
            case "Snacks":
                return "Ultra-High";
            case "Grocery":
            case "Sports":
            case "Outdoors":
            case "Cosmetics":
            case "Pet Supplies":
            case "Skincare":
                return "High";
            case "Electronics":
            case "Jewelry":
            case "Books":
            case "Apparel":
            case "Clothing":
            case "Shoes":
            case "Toys":
            case "Home":
            case "Kitchen":
                return "Low";
            default:
                return "Medium";
        }
    }

    // Intha method-ai assignPriority kulla irundhu veliya kondu vandhachu
    static int priorityRank(String priority) {
        switch (priority) {
            case "Ultra-High": return 1;
            case "High":       return 2;
            case "Medium":     return 3;
            case "Low":        return 4;
            default:           return 5;
        }
    }

    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("amazon_delivery.csv"));
            String line;
            List<Delivery> deliveries = new ArrayList<>();
            br.readLine(); 

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                // CSV columns check (at least 16 columns)
                if (parts.length >= 16) {
                    String orderId    = parts[0].trim();
                    double storeLat   = Double.parseDouble(parts[3].trim());
                    double storeLon   = Double.parseDouble(parts[4].trim());
                    double dropLat    = Double.parseDouble(parts[5].trim());
                    double dropLon    = Double.parseDouble(parts[6].trim());
                    String category   = parts[15].trim();

                    double distance = calculateDistance(storeLat, storeLon, dropLat, dropLon);
                    deliveries.add(new Delivery(orderId, distance, category));
                }
            }
            br.close();

// STEP 1 - Sort pannuvom
deliveries.sort((a, b) -> {
    int pa = priorityRank(a.priority);
    int pb = priorityRank(b.priority);
    if (pa != pb) return Integer.compare(pa, pb);
    return Double.compare(a.distance, b.distance);
});

// STEP 2 - Top 5 print pannuvom
System.out.println("\nTop 5 after sorting:");
int limit = Math.min(5, deliveries.size());
for (int i = 0; i < limit; i++) {
    Delivery d = deliveries.get(i);
    System.out.println(d.orderId + " | " + d.category + " | " + d.priority + " | " + String.format("%.2f", d.distance) + " km");
}

// STEP 3 - Agent assign pannuvom
List<List<Delivery>> agents = new ArrayList<>();
for (int i = 0; i < 3; i++) {
    agents.add(new ArrayList<>());
}
double[] totals = new double[3];

for (Delivery d : deliveries) {
    int minAgent = 0;
    for (int i = 1; i < 3; i++) {
        if (totals[i] < totals[minAgent]) minAgent = i;
    }
    agents.get(minAgent).add(d);
    totals[minAgent] += d.distance;
}
PrintWriter pw = new PrintWriter(new FileWriter("delivery_plan.txt"));
pw.println(" DELIVERY OPTIMIZATION PLAN \n");

for (int i = 0; i < 3; i++) {
    pw.println("Agent " + (i + 1) + ":");
    pw.println("Total Deliveries: " + agents.get(i).size());
    pw.printf("Total Distance: %.2f km%n", totals[i]);
    pw.println();
    for (Delivery d : agents.get(i)) {
        pw.println(d.orderId + " | " + d.category + " | " + d.priority + " | " + String.format("%.2f", d.distance) + " km");
    }
    
}

pw.println("\nTotal Deliveries: " + deliveries.size());
pw.close();
System.out.println("\n delivery_plan.txt saved!");


System.out.println("\n Delivery Plan ");
for (int i = 0; i < 3; i++) {
    System.out.println("\nAgent " + (i + 1) + ":");
    System.out.println("Total Deliveries: " + agents.get(i).size());
    System.out.printf("Total Distance: %.2f km%n", totals[i]);
}
System.out.println("\nTotal deliveries loaded: " + deliveries.size());

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("CSV Format Error: " + e.getMessage());
        }
    }
}