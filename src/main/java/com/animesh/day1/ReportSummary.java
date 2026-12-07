package com.animesh.day1;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReportSummary {


    public static void main(String[] args){
        List<SalesRow> rows = List.of(
                new SalesRow("APAC", "Animesh", 500),
                new SalesRow("EMEA", "Priya", 300),
                new SalesRow("APAC", "Rahul", null),
                new SalesRow("APAC", "Animesh", 200),
                new SalesRow("AMER", "John", 700),
                new SalesRow("EMEA", "Priya", 100)
        );

        long uniqueRows = rows.stream().map(SalesRow::owner).distinct().count();
        long missingRows = rows.stream().map(SalesRow::amount).filter(amount -> amount == null).count();
        List<SalesRow> apacRows = rows.stream().filter(row -> "APAC".equals(row.region())).toList();

        Map<String,Integer> totalAmountPerRegions = CalculateTotalAmountPerRegion(rows);

       WriteOutput(totalAmountPerRegions,uniqueRows,missingRows,apacRows);

    }


    static private Map<String,Integer> CalculateTotalAmountPerRegion(List<SalesRow> rows){
        double total = 0;
         Map<String, Integer> amountPerRegion = rows.stream().
                                                     collect(Collectors.groupingBy(SalesRow::region,
                                                             Collectors.summingInt(row-> row.amount() == null ? 0 : row.amount())));
       return amountPerRegion;
    }

   static private void WriteOutput(Map<String,Integer> totalsByRegion,long uniqueRows,long missingAmountRows,List<SalesRow> apacRows){
       StringBuilder sb = new StringBuilder();

       sb.append("=== Sales Summary ===").append("\n");

       sb.append("Totals by region: ").append(totalsByRegion).append("\n");
       sb.append("Unique Owners: ").append(uniqueRows).append("\n");
       sb.append("Rows missing amount: ").append(missingAmountRows).append("\n");
       sb.append("APAC rows: ").append("\n");

       for (SalesRow row : apacRows) {
           sb.append("  ").append(row).append("\n");
       }
       System.out.println(sb);

   }
}
