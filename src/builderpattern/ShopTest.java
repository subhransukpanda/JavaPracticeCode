package builderpattern;

public class ShopTest {

	public static void main(String[] args) {
		
		Shopping shop = new Shopping();
		
		//1
		shop.login("subhransu@gmail.com", "subh123")
			  .search("neckband")
			    .addToCart("neckband")
			        .doPayment("1234@jhdc") 
			            .generateOrder()
			               .logout();
		
		System.out.println("-------------");
		
		//2
		shop.login("subhransu@gmail.com", "subh123")
		       .search("camera", 1000)
		          .addToCart("camera")
		             .logout();
		
		System.out.println("----------");
		
		//3.
		
		shop.login("subhransu@gmail.com", "subh123")
	       .search("shoes", 5000)
	          .search("Tshirt", 1000)
	              .search("wallet", 500)
	                  .addToCart("wallet")
	                     .logout();
		
		System.out.println("----------");
		
		//4.
		
		shop.login("subhransu@gmail.com", "subh123")
		      .logout();
		      
		
		
		
	}

}
