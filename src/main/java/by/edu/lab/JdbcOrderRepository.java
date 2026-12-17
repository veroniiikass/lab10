package by.edu.lab;
import java.math.BigDecimal;import java.sql.Statement;import java.util.*;
import org.springframework.jdbc.core.JdbcTemplate;import org.springframework.jdbc.support.GeneratedKeyHolder;import org.springframework.stereotype.Repository;
@Repository public class JdbcOrderRepository implements OrderRepository {
 private final JdbcTemplate jdbc;public JdbcOrderRepository(JdbcTemplate jdbc){this.jdbc=jdbc;}
 public long insert(BigDecimal total){var keys=new GeneratedKeyHolder();jdbc.update(c->{var s=c.prepareStatement("INSERT INTO customer_orders(status,total) VALUES('CONFIRMED',?)",Statement.RETURN_GENERATED_KEYS);s.setBigDecimal(1,total);return s;},keys);return Objects.requireNonNull(keys.getKey()).longValue();}
 public void insertLine(long id,OrderLine l){jdbc.update("INSERT INTO order_items(order_id,product_id,sku,name,unit_price,quantity) VALUES(?,?,?,?,?,?)",id,l.productId(),l.sku(),l.name(),l.unitPrice(),l.quantity());}
 public boolean markCancelled(long id){return jdbc.update("UPDATE customer_orders SET status='CANCELLED' WHERE id=? AND status='CONFIRMED'",id)==1;}
 public Optional<OrderResponse> findById(long id){return jdbc.query("SELECT id,status,total FROM customer_orders WHERE id=?",(rs,n)->new OrderResponse(rs.getLong("id"),rs.getString("status"),rs.getBigDecimal("total"),List.of()),id).stream().findFirst().map(o->new OrderResponse(o.id(),o.status(),o.total(),jdbc.query("SELECT product_id,sku,name,unit_price,quantity FROM order_items WHERE order_id=? ORDER BY product_id",(rs,n)->new OrderLine(rs.getLong("product_id"),rs.getString("sku"),rs.getString("name"),rs.getBigDecimal("unit_price"),rs.getInt("quantity")),id)));}
}