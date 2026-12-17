package by.edu.lab;
import java.math.BigDecimal;
public record OrderLine(long productId,String sku,String name,BigDecimal unitPrice,int quantity) {}