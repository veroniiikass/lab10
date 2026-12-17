package by.edu.lab;
import java.math.BigDecimal;import java.util.List;
public class OrderCalculator {public BigDecimal total(List<OrderLine> lines){return lines.stream().map(l->l.unitPrice().multiply(BigDecimal.valueOf(l.quantity()))).reduce(BigDecimal.ZERO,BigDecimal::add);}}