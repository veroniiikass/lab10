package by.edu.lab;
import java.net.URI;import java.nio.charset.StandardCharsets;import jakarta.validation.Valid;import org.springframework.http.*;import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/orders") public class OrderController {
 private final OrderService service;public OrderController(OrderService service){this.service=service;}
 @PostMapping public ResponseEntity<OrderResponse> place(@Valid @RequestBody OrderRequest request){var result=service.place(request);return ResponseEntity.created(URI.create("/api/orders/"+result.id())).body(result);}
 @GetMapping("/{id}") public OrderResponse get(@PathVariable long id){return service.get(id);}
 @PostMapping("/{id}/cancel") public OrderResponse cancel(@PathVariable long id){return service.cancel(id);}
 @GetMapping("/{id}/export") public ResponseEntity<String> export(@PathVariable long id){String csv=new OrderCsvExporter().export(service.get(id));return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=order-"+id+".csv").contentType(new MediaType("text","csv",StandardCharsets.UTF_8)).body(csv);}
}