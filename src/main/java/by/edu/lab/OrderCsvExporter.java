package by.edu.lab;
public class OrderCsvExporter {
 private String escape(String s){if(s.contains(",")||s.contains("\"")||s.contains("\n")||s.contains("\r"))return "\""+s.replace("\"","\"\"")+"\"";return s;}
 public String export(OrderResponse order){StringBuilder out=new StringBuilder("orderId,status,productId,sku,name,unitPrice,quantity,lineTotal\r\n");for(OrderLine l:order.items())out.append(order.id()).append(',').append(escape(order.status())).append(',').append(l.productId()).append(',').append(escape(l.sku())).append(',').append(escape(l.name())).append(',').append(l.unitPrice().toPlainString()).append(',').append(l.quantity()).append(',').append(l.unitPrice().multiply(java.math.BigDecimal.valueOf(l.quantity())).toPlainString()).append("\r\n");return out.toString();}
}