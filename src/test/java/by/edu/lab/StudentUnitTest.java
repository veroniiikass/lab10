package by.edu.lab;
import org.junit.jupiter.api.Test;import java.math.BigDecimal;import java.util.List;import static org.junit.jupiter.api.Assertions.*;
class StudentUnitTest {
 @Test void totalIncludesQuantity(){var lines=List.of(new OrderLine(1,"PEN","Ручка",new BigDecimal("2.50"),3),new OrderLine(2,"BOOK","Блокнот",new BigDecimal("7.90"),2));assertEquals(0,new BigDecimal("23.30").compareTo(new OrderCalculator().total(lines)));}
 @Test void csvEscapesSpecialCharacters(){var line=new OrderLine(1,"SKU","A, \"B\"\nC",new BigDecimal("2.50"),2);var order=new OrderResponse(7,"CONFIRMED",new BigDecimal("5.00"),List.of(line));assertEquals("orderId,status,productId,sku,name,unitPrice,quantity,lineTotal\r\n7,CONFIRMED,1,SKU,\"A, \"\"B\"\"\nC\",2.50,2,5.00\r\n",new OrderCsvExporter().export(order));}
}