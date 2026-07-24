package com.azure.cosmos.sample;

public class TestMain {

    public static void main(String[] args) {
            String uri = "https://checkout-local-local-azure-cosmosdb.com:8081/".toLowerCase();
            String[] tokens = uri.split("\\.");

            if (tokens.length > 0) {
                String[] tokens1 = tokens[0].split("\\/\\/");

                if (tokens1.length > 1) {
                    String token2 = tokens1[1].replace("-azure-cosmosdb", "");
                    if (token2 != null) {
                        int i = token2.lastIndexOf("-");
                        if (i + 1 < token2.length()) {
                            System.out.println("Hello");
                        }
                    }
                }
            }
        }
}
