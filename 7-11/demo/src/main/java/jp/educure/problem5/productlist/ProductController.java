
package jp.educure.problem5.productlist;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class ProductController {

    private final List<Product> products = List.of(
        new Product(
            1,
            "商品1",
            1000.0,
            "商品1の詳細説明"
        ),
        new Product(
            2,
            "商品2",
            2000.0,
            "商品2の詳細説明"
        ),
        new Product(
            3,
            "商品3",
            3000.0,
            "商品3の詳細説明"
        )
    );

    @GetMapping("/product")
    public String showProductList(Model model) {

        model.addAttribute("products", products);

        return "productList";
    }

    @GetMapping("/product/{id}")
    public String showProductDetail(
            @PathVariable("id") int id,
            Model model) {

        for (Product product : products) {

            if (product.getId() == id) {

                model.addAttribute("product", product);

                return "productDetail";
            }
        }

        return "productNotFound";
    }
}
