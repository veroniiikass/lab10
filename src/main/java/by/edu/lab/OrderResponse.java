package by.edu.lab;
import java.math.BigDecimal;import java.util.List;
public record OrderResponse(long id,String status,BigDecimal total,List<OrderLine> items){}