import java.util.*;

/*
CO3: Lists and Abstract Data Types (ADTs)
Product class represents product data.
ArrayList will store multiple Product objects dynamically.
*/
class Product {
    int id;
    String name;
    String category;
    int price;
    double rating;

    Product(int id,String name,String category,int price,double rating){
        this.id=id;
        this.name=name;
        this.category=category;
        this.price=price;
        this.rating=rating;
    }
}

public class Main {

    // CO3: Using ArrayList (List ADT) to store product objects
    static ArrayList<Product> products = new ArrayList<>();

    // CO5: HashMap used for cart (Hashing & Data Organization)
    // Key = product ID, Value = quantity
    static HashMap<Integer,Integer> cart = new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    /*
    CO3: Adding products to ArrayList
    Demonstrates dynamic list storage
    */
    static void addProducts(){

        products.add(new Product(1,"Samsung Galaxy S24","Electronics",74999,4.8));
        products.add(new Product(2,"Boat Airdopes","Electronics",999,4.3));
        products.add(new Product(3,"Allen Solly Shirt","Clothing",1299,4.2));
        products.add(new Product(4,"Atomic Habits","Books",299,4.9));
        products.add(new Product(5,"Nike Shoes","Sports",4999,4.5));

        products.add(new Product(6,"Apple iPhone 15","Electronics",79999,4.9));
        products.add(new Product(7,"OnePlus Nord CE 3","Electronics",26999,4.5));
        products.add(new Product(8,"Sony Headphones","Electronics",12999,4.7));

        products.add(new Product(9,"Levis Jeans","Clothing",2999,4.6));
        products.add(new Product(10,"Adidas T-Shirt","Clothing",1499,4.3));
        products.add(new Product(11,"Puma Jacket","Clothing",3499,4.4));

        products.add(new Product(12,"Rich Dad Poor Dad","Books",199,4.7));
        products.add(new Product(13,"The Alchemist","Books",249,4.8));
        products.add(new Product(14,"Zero to One","Books",349,4.6));

        products.add(new Product(15,"Football","Sports",799,4.4));
        products.add(new Product(16,"Cricket Bat","Sports",2499,4.5));
        products.add(new Product(17,"Yoga Mat","Sports",599,4.2));

        products.add(new Product(18,"Dell Laptop","Electronics",55999,4.6));
        products.add(new Product(19,"HP Keyboard","Electronics",999,4.1));
        products.add(new Product(20,"Logitech Mouse","Electronics",799,4.3));
    }

    /*
    CO3: Traversing a List
    Loop used to display all products stored in ArrayList
    */
    static void showProducts(){

        System.out.println("\n------ PRODUCT LIST ------");

        for(Product p : products){
            System.out.println(
                p.id + " | " +
                p.name + " | " +
                p.category + " | Rs " +
                p.price + " | Rating " +
                p.rating
            );
        }
    }

    /*
    CO2: Searching Algorithm
    Linear Search is used to find products by name
    */
    static void searchProduct(){

        System.out.print("Enter product name: ");
        String key = sc.nextLine().toLowerCase();

        boolean found = false;

        for(Product p : products){

            if(p.name.toLowerCase().contains(key)){
                System.out.println(p.id+" "+p.name+" Rs "+p.price);
                found = true;
            }
        }

        if(!found){
            System.out.println("Product not found");
        }
    }

    /*
    CO5: Hashing
    HashMap stores cart items with product ID and quantity
    */
    static void addToCart(){

        System.out.print("Enter product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        cart.put(id, cart.getOrDefault(id,0)+1);

        System.out.println("Product added to cart");
    }

    /*
    CO5: HashMap traversal
    Displays items stored in cart and calculates total cost
    */
    static void viewCart(){

        int total = 0;

        System.out.println("\n------ CART ------");

        if(cart.isEmpty()){
            System.out.println("Cart is empty");
            return;
        }

        for(int id : cart.keySet()){

            int qty = cart.get(id);

            for(Product p : products){

                if(p.id == id){

                    int price = p.price * qty;

                    System.out.println(p.name+" x"+qty+" = Rs "+price);

                    total += price;
                }
            }
        }

        System.out.println("Total = Rs "+total);
    }

    /*
    CO2: Sorting Algorithm
    Products sorted by price using Collections.sort() and Comparator
    */
    static void sortByPrice(){

        Collections.sort(products, new Comparator<Product>(){

            public int compare(Product a, Product b){
                return a.price - b.price;
            }
        });

        System.out.println("\nProducts sorted by price\n");

        showProducts();
    }

    /*
    CO4: Queue-like Sequential Processing
    Menu driven system processes user operations one by one
    */
    public static void main(String[] args){

        addProducts();

        while(true){

            System.out.println("\n===== SMARTSHOP MENU =====");

            System.out.println("1 View Products");
            System.out.println("2 Search Product");
            System.out.println("3 Add to Cart");
            System.out.println("4 View Cart");
            System.out.println("5 Sort Products by Price");
            System.out.println("6 Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:
                    showProducts();
                    break;

                case 2:
                    searchProduct();
                    break;

                case 3:
                    addToCart();
                    break;

                case 4:
                    viewCart();
                    break;

                case 5:
                    sortByPrice();
                    break;

                case 6:
                    System.out.println("Thank you for using SmartShop");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}