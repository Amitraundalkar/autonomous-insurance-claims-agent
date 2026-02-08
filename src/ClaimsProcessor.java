import java.util.*;

public class ClaimsProcessor {

    public static void main(String[] args) {

        // Dummy FNOL input data
        Map<String, String> fnolData = new HashMap<>();
        fnolData.put("policyNumber", "POL123456");
        fnolData.put("policyholderName", "Rahul Sharma");
        fnolData.put("policyEffectiveDates", "01-01-2025 to 31-12-2025");
        fnolData.put("incidentDate", "05-02-2026");
        fnolData.put("incidentTime", "14:30");
        fnolData.put("incidentLocation", "Bangalore, Karnataka");
        fnolData.put("incidentDescription", "Rear-end collision at traffic signal");
        fnolData.put("assetType", "Automobile");
        fnolData.put("assetId", "KA01AB1234");
        fnolData.put("estimatedDamage", "18000");
        fnolData.put("claimType", "Automobile Loss");
        fnolData.put("initialEstimate", "18000");

        List<String> missingFields = findMissingFields(fnolData);
        String route = determineRoute(fnolData, missingFields);
        String reasoning = generateReasoning(route);

        printOutput(fnolData, missingFields, route, reasoning);
    }

    private static List<String> findMissingFields(Map<String, String> data) {
        List<String> missing = new ArrayList<>();
        for (Map.Entry<String, String> entry : data.entrySet()) {
            if (entry.getValue() == null || entry.getValue().isEmpty()) {
                missing.add(formatFieldName(entry.getKey()));
            }
        }
        return missing;
    }

    private static String determineRoute(Map<String, String> data, List<String> missingFields) {

        if (!missingFields.isEmpty()) {
            return "Manual Review";
        }

        String description = data.get("incidentDescription");
        if (description != null) {
            String desc = description.toLowerCase();
            if (desc.contains("fraud") || desc.contains("inconsistent") || desc.contains("staged")) {
                return "Investigation Flag";
            }
        }

        if ("Injury".equalsIgnoreCase(data.get("claimType"))) {
            return "Specialist Queue";
        }

        String damage = data.get("estimatedDamage");
        if (damage != null) {
            int amount = Integer.parseInt(damage);
            if (amount < 25000) {
                return "Fast-track";
            }
        }

        return "Manual Review";
    }

    private static String generateReasoning(String route) {
        switch (route) {
            case "Fast-track":
                return "The estimated damage is below 25,000 and all mandatory fields are present, making the claim eligible for fast-track processing.";
            case "Investigation Flag":
                return "The incident description contains keywords that indicate potential fraud.";
            case "Specialist Queue":
                return "The claim involves injury and requires specialist handling.";
            default:
                return "Mandatory claim information is missing, requiring manual review.";
        }
    }

    private static void printOutput(Map<String, String> extractedFields,
                                    List<String> missingFields,
                                    String route,
                                    String reasoning) {

        System.out.println("{");
        System.out.println("  \"extractedFields\": " + extractedFields + ",");
        System.out.println("  \"missingFields\": " + missingFields + ",");
        System.out.println("  \"recommendedRoute\": \"" + route + "\",");
        System.out.println("  \"reasoning\": \"" + reasoning + "\"");
        System.out.println("}");
    }

    private static String formatFieldName(String field) {
        return field.replaceAll("([A-Z])", " $1").trim();
    }
}

response:

{
  "extractedFields": {policyEffectiveDates=01-01-2025 to 31-12-2025, incidentDate=05-02-2026, incidentLocation=Bangalore, Karnataka, incidentTime=14:30, assetId=KA01AB1234, policyNumber=POL123456, incidentDescription=Rear-end collision at traffic signal, claimType=Automobile Loss, initialEstimate=18000, policyholderName=Rahul Sharma, assetType=Automobile, estimatedDamage=18000},
  "missingFields": [],
  "recommendedRoute": "Fast-track",
  "reasoning": "The estimated damage is below 25,000 and all mandatory fields are present, making the claim eligible for fast-track processing."
}
