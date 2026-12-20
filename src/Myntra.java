import java.util.Scanner;

public class Myntra {

    void start() {

        Scanner sc = new Scanner(System.in);

        initializeApplication(sc);

        sc.close();
    }

    void initializeApplication(Scanner sc) {

        // Product creation
        Product[] products = createProducts();

        // Creating objects
        Search search = new Search(products);
        Filter filter = new Filter(products);
        Sort sort = new Sort(products);
        Cart cart = new Cart();

        // Running the application
        runApplication(sc, search, filter, sort, cart, products);
    }

    void runApplication(Scanner sc, Search search, Filter filter,
                        Sort sort, Cart cart, Product[] products) {

        int choice;

        do {

            displayMainMenu();

            if (sc.hasNextInt()) {
                choice = sc.nextInt();
            } else {
                System.out.println("Invalid input! Please enter a number.");
                sc.next();
                choice = 0;
            }

            switch (choice) {

                case 1:
                    handleSearch(sc, search);
                    break;

                case 2:
                    handleFilter(sc, filter);
                    break;

                case 3:
                    handleSort(sc, sort);
                    break;

                case 4:
                    handleCart(sc, cart, products);
                    break;

                case 5:
                    System.out.println("Thank you for visiting Myntra!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 5);
    }

    void displayMainMenu() {

        System.out.println("\n================================");
        System.out.println("       WELCOME TO MYNTRA");
        System.out.println("================================");

        System.out.println("1. Search Product");
        System.out.println("2. Filter Products");
        System.out.println("3. Sort Products");
        System.out.println("4. Shopping Cart");
        System.out.println("5. Exit");

        System.out.print("\nEnter your choice: ");
    }

    void displaySearchMenu() {

        System.out.println("\n========== SEARCH PRODUCTS ==========");
        System.out.println("1. Search by Product ID");
        System.out.println("2. Search by Product Name");
        System.out.println("3. Search by Brand and Category");
        System.out.println("4. Search by Keyword");
        System.out.println("5. Back to Main Menu");
    }

    void displayFilterMenu() {

        System.out.println("\n========== FILTER PRODUCTS ==========");
        System.out.println("1. Filter by Maximum Price");
        System.out.println("2. Filter by Price Range");
        System.out.println("3. Filter by Brand");
        System.out.println("4. Filter by Category");
        System.out.println("5. Filter by Size");
        System.out.println("6. Filter by Color");
        System.out.println("7. Back to Main Menu");
    }

    void displaySortMenu() {

        System.out.println("\n========== SORT PRODUCTS ==========");
        System.out.println("1. Price: Low to High");
        System.out.println("2. Price: High to Low");
        System.out.println("3. Rating: High to Low");
        System.out.println("4. Discount: High to Low");
        System.out.println("5. Back to Main Menu");
    }

    void displayCartMenu() {

        System.out.println("\n========== SHOPPING CART ==========");
        System.out.println("1. Add Product to Cart");
        System.out.println("2. Remove Product from Cart");
        System.out.println("3. View Cart");
        System.out.println("4. Update Product Quantity");
        System.out.println("5. Checkout");
        System.out.println("6. Back to Main Menu");
    }

    void displayProducts(Product[] products) {

        for (Product product : products) {
            product.display();
        }
    }

    void handleSearch(Scanner sc, Search search) {

        int searchChoice;

        displaySearchMenu();

        System.out.print("\nEnter your choice: ");

        if (sc.hasNextInt()) {
            searchChoice = sc.nextInt();
        } else {
            System.out.println("Invalid input! Please enter a number.");
            sc.next();
            return;
        }

        switch (searchChoice) {

            case 1:
                System.out.print("Enter Product ID: ");
                String productId = sc.next();

                Product[] foundProducts = search.searchByProductId(productId);

                if (foundProducts.length == 0) {
                    System.out.println("No product found.");
                } else {
                    displayProducts(foundProducts);
                }
                break;

            case 2:
                sc.nextLine();

                System.out.print("Enter Product Name: ");
                String productName = sc.nextLine();

                Product[] nameResults = search.searchByProductName(productName);

                if (nameResults.length == 0) {
                    System.out.println("No product found.");
                } else {
                    displayProducts(nameResults);
                }
                break;

            case 3:
                sc.nextLine();

                System.out.print("Enter Brand: ");
                String brandInput = sc.nextLine();

                System.out.print("Enter Category: ");
                String categoryInput = sc.nextLine();

                try {
                    Brand brand = Brand.valueOf(brandInput.trim().toUpperCase());
                    Category category = Category.valueOf(categoryInput.trim().toUpperCase());

                    Product[] results = search.searchByBrandAndCategory(brand, category);

                    if (results.length == 0) {
                        System.out.println("No products found for this brand and category.");
                    } else {
                        displayProducts(results);
                    }

                } catch (IllegalArgumentException e) {
                    System.out.println("Invalid Brand or Category!");
                }
                break;

            case 4:
                sc.nextLine();

                System.out.print("Enter Keyword: ");
                String keyword = sc.nextLine();

                Product[] keywordResults = search.searchByKeyword(keyword);

                if (keywordResults.length == 0) {
                    System.out.println("No product found.");
                } else {
                    displayProducts(keywordResults);
                }
                break;

            case 5:
                System.out.println("Returning to Main Menu...");
                break;

            default:
                System.out.println("Invalid search choice.");
        }
    }

    void handleFilter(Scanner sc, Filter filter) {

        int filterChoice;

        displayFilterMenu();

        System.out.print("\nEnter your choice: ");

        if (sc.hasNextInt()) {
            filterChoice = sc.nextInt();
        } else {
            System.out.println("Invalid input! Please enter a number.");
            sc.next();
            return;
        }

        switch (filterChoice) {

            case 1:
                System.out.print("Enter Maximum Price: ");

                if (sc.hasNextDouble()) {
                    double maxPrice = sc.nextDouble();

                    Product[] results = filter.filter(maxPrice);

                    if (results.length == 0) {
                        System.out.println("No products found within this price.");
                    } else {
                        displayProducts(results);
                    }

                } else {
                    System.out.println("Invalid input! Please enter a valid price.");
                    sc.next();
                }
                break;

            case 2:
                System.out.print("Enter Minimum Price: ");

                if (sc.hasNextInt()) {
                    int minPrice = sc.nextInt();

                    System.out.print("Enter Maximum Price: ");

                    if (sc.hasNextInt()) {
                        int maxPrice = sc.nextInt();

                        if (minPrice <= maxPrice) {

                            Product[] results = filter.filter(minPrice, maxPrice);

                            if (results.length == 0) {
                                System.out.println("No products found in this price range.");
                            } else {
                                displayProducts(results);
                            }

                        } else {
                            System.out.println("Minimum price cannot be greater than maximum price.");
                        }

                    } else {
                        System.out.println("Invalid maximum price! Enter a number.");
                        sc.next();
                    }

                } else {
                    System.out.println("Invalid minimum price! Enter a number.");
                    sc.next();
                }
                break;

            case 3:
                sc.nextLine();

                System.out.print("Enter Brand: ");
                String brandInput = sc.nextLine();

                try {
                    Brand brand = Brand.valueOf(brandInput.trim().toUpperCase());

                    Product[] results = filter.filterByBrand(brand);

                    if (results.length == 0) {
                        System.out.println("No products found for this brand.");
                    } else {
                        displayProducts(results);
                    }

                } catch (IllegalArgumentException e) {
                    System.out.println("Invalid Brand! Please enter a valid brand.");
                }
                break;

            case 4:
                sc.nextLine();

                System.out.print("Enter Category: ");
                String categoryInput = sc.nextLine();

                try {
                    Category category = Category.valueOf(categoryInput.trim().toUpperCase());

                    Product[] results = filter.filterByCategory(category);

                    if (results.length == 0) {
                        System.out.println("No products found in this category.");
                    } else {
                        displayProducts(results);
                    }

                } catch (IllegalArgumentException e) {
                    System.out.println("Invalid Category! Please enter a valid category.");
                }
                break;

            case 5:
                sc.nextLine();

                System.out.print("Enter Size: ");
                String sizeInput = sc.nextLine();

                try {
                    Size size = Size.valueOf(sizeInput.trim().toUpperCase());

                    Product[] results = filter.filterBySize(size);

                    if (results.length == 0) {
                        System.out.println("No products found for this size.");
                    } else {
                        displayProducts(results);
                    }

                } catch (IllegalArgumentException e) {
                    System.out.println("Invalid Size! Please enter a valid size.");
                }
                break;

            case 6:
                sc.nextLine();

                System.out.print("Enter Color: ");
                String color = sc.nextLine();

                Product[] results = filter.filterByColor(color);

                if (results.length == 0) {
                    System.out.println("No products found for this color.");
                } else {
                    displayProducts(results);
                }
                break;

            case 7:
                System.out.println("Returning to Main Menu...");
                break;

            default:
                System.out.println("Invalid filter choice.");
        }
    }


    void handleSort(Scanner sc, Sort sort) {

        int sortChoice;

        do {
            displaySortMenu();

            System.out.print("Enter your choice: ");

            if (sc.hasNextInt()) {
                sortChoice = sc.nextInt();
            } else {
                System.out.println("Invalid input! Please enter a number.");
                sc.next();
                sortChoice = 0;
            }

            switch (sortChoice) {

                case 1:
                    displayProducts(sort.sortByPriceLowToHigh());
                    break;

                case 2:
                    displayProducts(sort.sortByPriceHighToLow());
                    break;

                case 3:
                    displayProducts(sort.sortByRatingHighToLow());
                    break;

                case 4:
                    displayProducts(sort.sortByDiscountHighToLow());
                    break;

                case 5:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid sorting choice.");
            }

        } while (sortChoice != 5);
    }


    void handleCart(Scanner sc, Cart cart, Product[] products) {

        int cartChoice;

        do {
            displayCartMenu();

            cartChoice = readInt(sc, "\nEnter your choice: ");

            switch (cartChoice) {

                case 1: {
                    System.out.println("\n========== ADD PRODUCT TO CART ==========");

                    System.out.print("Enter Product ID: ");
                    String productId = sc.next();

                    Product selectedProduct = findProductById(productId, products);

                    if (selectedProduct == null) {
                        System.out.println("Product not found.");
                    } else {
                        selectedProduct.display();

                        int quantity = readInt(sc, "Enter Quantity: ");

                        cart.addToCart(selectedProduct, quantity);
                    }
                    break;
                }

                case 2:
                    System.out.println("\n========== REMOVE PRODUCT FROM CART ==========");

                    System.out.print("Enter Product ID: ");
                    String removeId = sc.next();

                    cart.removeFromCart(removeId);
                    break;

                case 3:
                    System.out.println("\n========== VIEW SHOPPING CART ==========");

                    cart.viewCart();
                    break;

                case 4:
                    System.out.println("\n========== UPDATE PRODUCT QUANTITY ==========");

                    System.out.print("Enter Product ID: ");
                    String updateId = sc.next();

                    int newQuantity = readInt(sc, "Enter New Quantity: ");

                    cart.updateQuantity(updateId, newQuantity);
                    break;

                case 5:
                    cart.checkout(sc);
                    break;

                case 6:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid cart choice.");
            }

        } while (cartChoice != 6);
    }

    private int readInt(Scanner sc, String prompt) {

        while (true) {

            System.out.print(prompt);

            if (sc.hasNextInt()) {
                return sc.nextInt();
            }

            System.out.println("Invalid input! Please enter a number.");
            sc.next();
        }
    }


    Product[] createProducts(){

        Product[] products  ={

                // Western Wear
                new Product("PRD-100101", "Classic Denim Jacket", "Blue regular fit denim jacket for men", Brand.ROUDSTER, Category.WESTERN_WEAR, 2499, Size.L, "Blue", 20, 4.5f, 25),

                new Product("PRD-100102", "Casual Cotton Shirt", "Slim fit casual cotton shirt", Brand.MAST_AND_HARBOUR, Category.WESTERN_WEAR, 1499, Size.M, "White", 15, 4.2f, 40),

                new Product("PRD-100103", "Printed Oversized T-Shirt", "Comfortable oversized graphic t-shirt", Brand.THE_SOUL_STORE, Category.WESTERN_WEAR, 999, Size.XL, "Black", 10, 4.6f, 60),

                new Product("PRD-100104", "Slim Fit Jeans", "Stretchable slim fit denim jeans", Brand.LEEVY, Category.WESTERN_WEAR, 1999, Size.M, "Dark Blue", 25, 4.3f, 30),

                new Product("PRD-100105", "Formal Trousers", "Regular fit formal trousers for office wear", Brand.PETER_INGLAND, Category.WESTERN_WEAR, 1799, Size.L, "Black", 20, 4.1f, 18),

                new Product("PRD-100106", "Hooded Sweatshirt", "Fleece lined hooded sweatshirt", Brand.HIGHLANDERZ, Category.WESTERN_WEAR, 1599, Size.XL, "Grey", 30, 4.4f, 35),

                new Product("PRD-100107", "Floral Summer Top", "Lightweight floral printed summer top", Brand.VERO_MODA, Category.WESTERN_WEAR, 1299, Size.S, "Pink", 15, 4.3f, 22),

                new Product("PRD-100108", "Casual Polo T-Shirt", "Regular fit polo t-shirt with collar", Brand.US_POLO_ASS, Category.WESTERN_WEAR, 1199, Size.M, "Navy Blue", 10, 4.0f, 50),

                new Product("PRD-100109", "Cargo Pants", "Multi-pocket relaxed fit cargo pants", Brand.LOCOMOTIVE_X, Category.WESTERN_WEAR, 2199, Size.L, "Olive", 20, 4.5f, 28),

                new Product("PRD-100110", "Party Wear Dress", "Elegant knee length party wear dress", Brand.FOREVER_NEW, Category.WESTERN_WEAR, 2999, Size.M, "Red", 25, 4.7f, 12),


                // Ethnic Wear
                new Product("PRD-100111", "Printed Kurta", "Cotton printed straight fit kurta", Brand.ANOUKK, Category.ETHNIC_WEAR, 1599, Size.M, "Yellow", 20, 4.4f, 32),

                new Product("PRD-100112", "Embroidered Kurti", "Traditional embroidered kurti for women", Brand.BEEBA, Category.ETHNIC_WEAR, 1899, Size.S, "Pink", 15, 4.5f, 20),

                new Product("PRD-100113", "Men's Ethnic Jacket", "Sleeveless ethnic Nehru jacket", Brand.MANYAWAR, Category.ETHNIC_WEAR, 2499, Size.L, "Maroon", 10, 4.6f, 15),

                new Product("PRD-100114", "Festive Anarkali", "Flared festive Anarkali suit", Brand.AURELIAA, Category.ETHNIC_WEAR, 3499, Size.M, "Green", 25, 4.7f, 10),

                new Product("PRD-100115", "Cotton Saree", "Lightweight printed cotton saree", Brand.FABINDIAA, Category.ETHNIC_WEAR, 2799, Size.FREE_SIZE, "Blue", 20, 4.3f, 14),

                new Product("PRD-100116", "Kurta Pajama Set", "Traditional cotton kurta pajama set", Brand.HOUSE_OF_PATAUDI_X, Category.ETHNIC_WEAR, 2299, Size.XL, "Cream", 15, 4.2f, 19),

                new Product("PRD-100117", "Embroidered Dupatta", "Decorative embroidered ethnic dupatta", Brand.KISAHH, Category.ETHNIC_WEAR, 899, Size.FREE_SIZE, "Orange", 10, 4.1f, 45),

                new Product("PRD-100118", "Printed Palazzo", "Comfortable printed palazzo pants", Brand.LIBASS, Category.ETHNIC_WEAR, 1199, Size.L, "White", 20, 4.0f, 26),

                new Product("PRD-100119", "Wedding Sherwani", "Premium embroidered wedding sherwani", Brand.SOJANNYA, Category.ETHNIC_WEAR, 6999, Size.XL, "Gold", 15, 4.8f, 5),

                new Product("PRD-100120", "Ethnic Co-ord Set", "Printed ethnic two piece co-ord set", Brand.SANGRIAA, Category.ETHNIC_WEAR, 1999, Size.M, "Purple", 25, 4.4f, 16),


                // Sportswear and Footwear
                new Product("PRD-100121", "Running T-Shirt", "Quick dry breathable running t-shirt", Brand.HRXTRA, Category.SPORTSWEAR, 899, Size.L, "Black", 10, 4.3f, 55),

                new Product("PRD-100122", "Training Track Pants", "Stretchable sports track pants", Brand.PUNA, Category.SPORTSWEAR, 1499, Size.M, "Grey", 20, 4.2f, 38),

                new Product("PRD-100123", "Gym Training Shorts", "Lightweight gym training shorts", Brand.NIKI, Category.SPORTSWEAR, 799, Size.XL, "Blue", 15, 4.1f, 42),

                new Product("PRD-100124", "Sports Hoodie", "Comfortable training hoodie", Brand.ABIBAS, Category.SPORTSWEAR, 2199, Size.L, "Black", 25, 4.6f, 21),

                new Product("PRD-100125", "Performance Leggings", "Flexible high waist workout leggings", Brand.CULTSPOR, Category.SPORTSWEAR, 1299, Size.M, "Purple", 10, 4.4f, 29),

                new Product("PRD-100126", "Running Shoes", "Lightweight cushioned running shoes", Brand.SKETCHERS, Category.FOOTWEAR, 3999, Size.UK_8, "White", 20, 4.5f, 18),

                new Product("PRD-100127", "Casual Sneakers", "Everyday casual lace up sneakers", Brand.CONVERZE, Category.FOOTWEAR, 2499, Size.UK_9, "Black", 15, 4.3f, 24),

                new Product("PRD-100128", "Sports Shoes", "Breathable sports shoes with rubber sole", Brand.REEBUK, Category.FOOTWEAR, 3299, Size.UK_7, "Grey", 25, 4.4f, 20),

                new Product("PRD-100129", "Leather Formal Shoes", "Classic lace up formal leather shoes", Brand.BAATA, Category.FOOTWEAR, 2999, Size.UK_10, "Brown", 10, 4.2f, 14),

                new Product("PRD-100130", "Casual Flip Flops", "Lightweight everyday flip flops", Brand.METROO, Category.FOOTWEAR, 599, Size.UK_8, "Blue", 5, 3.9f, 65),


                // Accessories, Watches and Beauty
                new Product("PRD-100131", "Leather Wallet", "Compact everyday leather wallet", Brand.PARK_AVENUE_X, Category.ACCESSORIES, 999, Size.FREE_SIZE, "Brown", 15, 4.2f, 30),

                new Product("PRD-100132", "Aviator Sunglasses", "UV protected aviator sunglasses", Brand.FOZZIL, Category.ACCESSORIES, 1499, Size.FREE_SIZE, "Black", 20, 4.4f, 25),

                new Product("PRD-100133", "Canvas Belt", "Adjustable casual canvas belt", Brand.ARROWZ, Category.ACCESSORIES, 699, Size.FREE_SIZE, "Black", 10, 4.0f, 40),

                new Product("PRD-100134", "Classic Analog Watch", "Minimal analog wrist watch", Brand.TITANN, Category.WATCHES_AND_WEARABLES, 2499, Size.FREE_SIZE, "Silver", 15, 4.5f, 17),

                new Product("PRD-100135", "Digital Sports Watch", "Water resistant digital sports watch", Brand.FASTRAK, Category.WATCHES_AND_WEARABLES, 1999, Size.FREE_SIZE, "Black", 20, 4.3f, 22),

                new Product("PRD-100136", "Smart Fitness Band", "Fitness band with activity tracking", Brand.BOATT, Category.WATCHES_AND_WEARABLES, 2999, Size.FREE_SIZE, "Black", 25, 4.1f, 13),

                new Product("PRD-100137", "Matte Lipstick", "Long lasting matte finish lipstick", Brand.MAYBELLINEE, Category.BEAUTY_AND_PERSONAL_CARE, 599, Size.FREE_SIZE, "Red", 10, 4.4f, 50),

                new Product("PRD-100138", "Face Moisturizer", "Daily hydrating face moisturizer", Brand.PLUMM, Category.BEAUTY_AND_PERSONAL_CARE, 449, Size.FREE_SIZE, "White", 15, 4.2f, 35),

                new Product("PRD-100139", "Vitamin C Serum", "Lightweight vitamin C face serum", Brand.MINIMALIST_X, Category.BEAUTY_AND_PERSONAL_CARE, 699, Size.FREE_SIZE, "Transparent", 10, 4.6f, 27),

                new Product("PRD-100140", "Sunscreen Lotion", "Daily SPF sunscreen lotion", Brand.LAKMEY, Category.BEAUTY_AND_PERSONAL_CARE, 399, Size.FREE_SIZE, "White", 5, 4.0f, 0),


                // Kids Wear and Bags
                new Product("PRD-100141", "Kids Printed T-Shirt", "Cotton printed t-shirt for kids", Brand.GINI_AND_JONI, Category.KIDS_WEAR, 499, Size.S, "Yellow", 10, 4.2f, 35),

                new Product("PRD-100142", "Kids Denim Jeans", "Comfortable denim jeans for children", Brand.MOTHERCARE_PLUS, Category.KIDS_WEAR, 899, Size.M, "Blue", 15, 4.1f, 22),

                new Product("PRD-100143", "Kids Party Dress", "Floral party wear dress for girls", Brand.MAAX, Category.KIDS_WEAR, 1299, Size.S, "Pink", 20, 4.5f, 16),

                new Product("PRD-100144", "Kids Hoodie", "Warm fleece hoodie for children", Brand.WEE, Category.KIDS_WEAR, 999, Size.L, "Red", 10, 4.3f, 19),

                new Product("PRD-100145", "School Backpack", "Spacious school backpack with multiple compartments", Brand.WILDKRAFT, Category.BAGS_AND_LUGGAGE, 1499, Size.FREE_SIZE, "Navy Blue", 20, 4.4f, 30),

                new Product("PRD-100146", "Travel Duffel Bag", "Lightweight travel duffel bag", Brand.SKYBAGZ, Category.BAGS_AND_LUGGAGE, 1799, Size.FREE_SIZE, "Black", 15, 4.2f, 20),

                new Product("PRD-100147", "Laptop Backpack", "Padded laptop backpack for everyday use", Brand.AMERICAN_TOURISTER_X, Category.BAGS_AND_LUGGAGE, 2499, Size.FREE_SIZE, "Grey", 25, 4.6f, 12),

                new Product("PRD-100148", "Women's Sling Bag", "Compact everyday sling bag", Brand.LAVII, Category.BAGS_AND_LUGGAGE, 1199, Size.FREE_SIZE, "Beige", 10, 4.3f, 26),

                new Product("PRD-100149", "Leather Handbag", "Structured handbag with shoulder strap", Brand.BAGGITT, Category.BAGS_AND_LUGGAGE, 2199, Size.FREE_SIZE, "Brown", 20, 4.5f, 15),

                new Product("PRD-100150", "Premium Cabin Trolley", "Hard shell cabin size travel trolley", Brand.CAPREZZE, Category.BAGS_AND_LUGGAGE, 4999, Size.FREE_SIZE, "Black", 15, 4.7f, 8)

        };
        return products;
    }

    Product findProductById(String productId, Product[] products) {

        for (Product product : products) {

            if (product.getProductId().equalsIgnoreCase(productId)) {
                return product;
            }
        }

        return null;
    }

}
