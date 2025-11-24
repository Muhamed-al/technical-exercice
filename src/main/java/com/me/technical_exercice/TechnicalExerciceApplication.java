package com.me.technical_exercice;

import com.me.technical_exercice.model.*;
import com.me.technical_exercice.service.PricingService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TechnicalExerciceApplication {

	public static void main(String[] args) {
		SpringApplication.run(TechnicalExerciceApplication.class, args);
		IndividualClient client = new IndividualClient("IND001", "John", "Doe");
		ShoppingCart cart = new ShoppingCart(client);
		cart.addItem(new CartItem(Product.HIGH_END_PHONE, 2));
		cart.addItem(new CartItem(Product.LAPTOP, 1));

		PricingService pricingService = new PricingService();
		long total = pricingService.calculateTotal(cart);
		// Total: (2 * 1500) + (1 * 1200) = 4200

		// Professional client example (high revenue)
		ProfessionalClient proClient = new ProfessionalClient("PRO001", "Tech Corp",
				"FR12345678901", "RCS123456", 15_000_000);
		ShoppingCart proCart = new ShoppingCart(proClient);
		proCart.addItem(new CartItem(Product.HIGH_END_PHONE, 5));
		proCart.addItem(new CartItem(Product.MID_RANGE_PHONE, 10));

		PricingService service = new PricingService();
		long proTotal = service.calculateTotal(proCart);
		// Total: (5 * 1000) + (10 * 550) = 10500
		System.out.println("Total: " + proTotal);
	}

}
