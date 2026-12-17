package by.edu.lab;
import java.util.*;import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;
@Service @Transactional public class OrderService {
 private final ProductRepository products;private final OrderRepository orders;private final OrderCalculator calculator=new OrderCalculator();
 public OrderService(ProductRepository products,OrderRepository orders){this.products=products;this.orders=orders;}
 public OrderResponse get(long id){return orders.findById(id).orElseThrow(()->new NotFoundException("Заказ не найден: "+id));}
 public OrderResponse place(OrderRequest request){Set<Long> seen=new HashSet<>();List<OrderLine> lines=new ArrayList<>();for(var item:request.items()){if(!seen.add(item.productId()))throw new ConflictException("Повтор товара");Product p=products.findById(item.productId()).orElseThrow(()->new NotFoundException("Товар не найден: "+item.productId()));lines.add(new OrderLine(p.id(),p.sku(),p.name(),p.price(),item.quantity()));}long id=orders.insert(calculator.total(lines));for(var l:lines){if(!products.changeStock(l.productId(),-l.quantity()))throw new ConflictException("Недостаточно товара");orders.insertLine(id,l);}return get(id);}
 public OrderResponse cancel(long id){OrderResponse order=get(id);if(!orders.markCancelled(id))throw new ConflictException("Заказ уже отменён");for(var l:order.items()){if(!products.changeStock(l.productId(),l.quantity()))throw new ConflictException("Невозможно вернуть товар");}return get(id);}
}