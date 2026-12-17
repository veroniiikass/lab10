package by.edu.lab;
import java.math.BigDecimal;import java.util.Optional;
public interface OrderRepository {long insert(BigDecimal total);void insertLine(long id,OrderLine line);Optional<OrderResponse> findById(long id);boolean markCancelled(long id);}