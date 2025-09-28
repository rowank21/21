public class TrafficReport {

    public static void main(String[] args) {
        // Declaration and Population of Two-Dimensional Array
        int[][] trafficData = {
            {2450, 2510, 2480, 2600}, // FACEBOOK
            {1800, 1950, 2100, 2250}, // INSTAGRAM
            {1200, 1180, 1150, 1250}  // TWITTER
        };
        
        String[] platforms = {"FACEBOOK", "INSTAGRAM", "TWITTER"};
        String[] quarters = {"Q1", "Q2", "Q3", "Q4"};

        // Printing the report header
        System.out.println("**************************************");
        System.out.println("     WEBSITE TRAFFIC REPORT");
        System.out.println("**************************************");
        
        // Printing the column headers (quarters)
        System.out.print("          ");
        for (String quarter : quarters) {
            System.out.print(quarter + "  ");
        }
        System.out.println();
        
        // Printing the rows and columns of traffic data
        for (int i = 0; i < trafficData.length; i++) {
            System.out.print(platforms[i] + "  ");
            for (int j = 0; j < trafficData[i].length; j++) {
                System.out.print(trafficData[i][j] + "  ");
            }
            System.out.println();
        }

        // Calculating statistics
        int total = 0;
        int highest = trafficData[0][0];
        int lowest = trafficData[0][0];
        
        for (int i = 0; i < trafficData.length; i++) {
            for (int j = 0; j < trafficData[i].length; j++) {
                total += trafficData[i][j];
                
                if (trafficData[i][j] > highest) {
                    highest = trafficData[i][j];
                }
                
                if (trafficData[i][j] < lowest) {
                    lowest = trafficData[i][j];
                }
            }
        }

        // Printing the statistics
        System.out.println("**************************************");
        System.out.println("     TRAFFIC STATISTICS");
        System.out.println("**************************************");
        System.out.println("Total Yearly Traffic (all platforms): " + total);
        System.out.println("Highest Quarterly Traffic: " + highest);
        System.out.println("Lowest Quarterly Traffic: " + lowest);
        System.out.println("**************************************");
    }
}