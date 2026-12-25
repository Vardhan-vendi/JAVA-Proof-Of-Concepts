package projects;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Item {
	String itemName;
	int price;
	int quantity;
}

public class RestaurantCaseStudy {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<Item> selectedItems = new ArrayList<Item>();
		double vegBill = 0;
		double nonVegBill = 0;
		restaurantLoop:
		do {
			System.out.println("""
					======== FOOD CATEGORIES ========
					1. VEG
					2. NON-VEG
					3. EXIT
					=================================
					CHOOSE THE CATEGORY:
					""");
			int category = sc.nextInt();

			switch (category) {
			case 1 -> {
				while (true) {
					System.out.println("""
							========== VEG MENU ==========
							1. Veg Fried Rice       - Rs. 120
							2. Veg Biryani          - Rs. 150
							3. Paneer Butter Masala - Rs. 180
							4. Veg Noodles          - Rs. 130
							5. Gobi Manchurian      - Rs. 140
							0. Exit
							==============================
							CHOOSE THE ITEMS FROM THE MENU:
							""");
					int itemOption = sc.nextInt();
					Item item = new Item();
					switch (itemOption) {
					case 1 -> {
						item.itemName = " Veg Fried Rice ";
						item.price = 120;
						System.out.println("Enter the Quantity : ");
						item.quantity = sc.nextInt();
						if (item.quantity >= 1) {
							selectedItems.add(item);
							vegBill = nonVegBill + (item.quantity * item.price);
						} else {
							System.out.println("please enter the valid quantity. ");
						}

					}
					/// CASE 1 END -->VEG
					case 2 -> {
						item.itemName = "Veg Biryani";
						item.price = 150;
						System.out.println("Enter the Quantity : ");
						item.quantity = sc.nextInt();
						if (item.quantity >= 1) {
							selectedItems.add(item);
							vegBill = nonVegBill + (item.quantity * item.price);
						} else {
							System.out.println("please enter the valid quantity. ");
						}

					}
					/// CASE 2 END -->VEG
					case 3 -> {
						item.itemName = "Paneer Butter Masala";
						item.price = 180;
						System.out.println("Enter the Quantity : ");
						item.quantity = sc.nextInt();
						if (item.quantity >= 1) {
							selectedItems.add(item);
							vegBill = nonVegBill + (item.quantity * item.price);
						} else {
							System.out.println("please enter the valid quantity. ");
						}

					}
					/// CASE 3 END -->VEG
					case 4 -> {
						item.itemName = "Veg Noodles";
						item.price = 130;
						System.out.println("Enter the Quantity : ");
						item.quantity = sc.nextInt();
						if (item.quantity >= 1) {
							selectedItems.add(item);
							vegBill = nonVegBill + (item.quantity * item.price);
						} else {
							System.out.println("please enter the valid quantity. ");
						}

					}
					/// CASE 4 END -->VEG
					case 5 -> {
						item.itemName = "Gobi Manchurian";
						item.price = 140;
						System.out.println("Enter the Quantity : ");
						item.quantity = sc.nextInt();
						if (item.quantity >= 1) {
							selectedItems.add(item);
							vegBill = nonVegBill + (item.quantity * item.price);
						} else {
							System.out.println("please enter the valid quantity. ");
						}

					}
					/// CASE 5 END -->VEG
					case 0 -> {
						break;
					}
					default -> {
						System.out.println("please enter the valid input");
						continue;
					}

					}
					/// items-switch ended
					/// 
					if (selectedItems.size() != 0) {
						System.out.println("Do you wanna see the current Selected items and current  bill : ");
						System.out.print("Type 'Y'  for yes or 'N' for 'No' : ");
						if (sc.next().equalsIgnoreCase("y")) {
							showItems(selectedItems);
						}
					}

					System.out.println("Do you wanna order more in veg category : ");
					System.out.print("Type 'Y'  for yes or 'N' for 'No' : ");
					if (!sc.next().equalsIgnoreCase("y")) {
						break;
					}
				}

				// veg
			}
			case 2 -> {

				while (true) {
					System.out.println("""
							========== NON-VEG MENU ==========

							1. Chicken Biryani       - Rs. 180

							2. Chicken Fried Rice    - Rs. 160

							3. Chicken 65            - Rs. 200

							4. Mutton Biryani        - Rs. 250

							5. Fish Fry              - Rs. 180

							0. Exit

							================================
							CHOOSE THE ITEMS FROM THE MENU:
							""");
					int itemOption = sc.nextInt();
					Item item = new Item();
					switch (itemOption) {
					case 1 -> {
						item.itemName = "Chicken Biryani ";
						item.price = 120;
						System.out.println("Enter the Quantity : ");
						item.quantity = sc.nextInt();
						if (item.quantity >= 1) {
							selectedItems.add(item);
							vegBill = vegBill + (item.quantity * item.price);
						} else {
							System.out.println("please enter the valid quantity. ");
						}

					}
					/// CASE 1 END -->VEG
					case 2 -> {
						item.itemName = "Chicken Fried Rice";
						item.price = 150;
						System.out.println("Enter the Quantity : ");
						item.quantity = sc.nextInt();
						if (item.quantity >= 1) {
							selectedItems.add(item);
							vegBill = vegBill + (item.quantity * item.price);
						} else {
							System.out.println("please enter the valid quantity. ");
						}

					}
					/// CASE 2 END -->VEG
					case 3 -> {
						item.itemName = "Chicken 65";
						item.price = 180;
						System.out.println("Enter the Quantity : ");
						item.quantity = sc.nextInt();
						if (item.quantity >= 1) {
							selectedItems.add(item);
							vegBill = vegBill + (item.quantity * item.price);
						} else {
							System.out.println("please enter the valid quantity. ");
						}

					}
					/// CASE 3 END -->VEG
					case 4 -> {
						item.itemName = "Mutton Biryani";
						item.price = 130;
						System.out.println("Enter the Quantity : ");
						item.quantity = sc.nextInt();
						if (item.quantity >= 1) {
							selectedItems.add(item);
							vegBill = vegBill + (item.quantity * item.price);
						} else {
							System.out.println("please enter the valid quantity. ");
						}

					}
					/// CASE 4 END -->VEG
					case 5 -> {
						item.itemName = "Fish Fry";
						item.price = 140;
						System.out.println("Enter the Quantity : ");
						item.quantity = sc.nextInt();
						if (item.quantity >= 1) {
							selectedItems.add(item);
							vegBill = vegBill + (item.quantity * item.price);
						} else {
							System.out.println("please enter the valid quantity. ");
						}

					}
					/// CASE 5 END -->VEG
					case 0 -> {
						break;
					}
					default -> {
						System.out.println("please enter the valid input");
						continue;
					}

					}
					/// items-switch ended
					/// 
					if (selectedItems.size() != 0) {
						System.out.println("Do you wanna see the current Selected items and current  bill : ");
						System.out.print("Type 'Y'  for yes or 'N' for 'No' : ");
						if (sc.next().equalsIgnoreCase("y")) {
							showItems(selectedItems);
						}
					}

					System.out.println("Do you wanna order more in non-veg category : ");
					System.out.print("Type 'Y'  for yes or 'N' for 'No' : ");
					if (!sc.next().equalsIgnoreCase("y")) {
						break;
					}
				}

			}
			case 3 -> {
				break restaurantLoop;
			}

			default -> {
				System.out.println("please enter the valid input");
				continue;
			}
			}
			/// SWITCH END -- CATEGORY
			
			System.out.println("Do you wanna order more from other categray : ");
			System.out.print("Type 'Y'  for yes or 'N' for 'No' : ");
			if (!sc.next().equalsIgnoreCase("y")) {
				break;
			}
		} while (true);
		
		if (selectedItems.size() != 0) {
			System.out.println("YOUR FINAL BILL : ");
			showItems(selectedItems);
		}

		System.out.println("""
				=========================================================
				               *** THANK YOU ***
				=========================================================
				""");
	}

	static void showItems(List<Item> items) {

		double totalCurrentBill = 0;

		System.out.println("""
				=========================================================
				                  ORDER SUMMARY
				=========================================================
				""");

		System.out.printf("%-25s %12s %10s %12s%n", "ITEM NAME", "PRICE", "QUANTITY", "AMOUNT");

		System.out.println("---------------------------------------------------------");

		for (Item item : items) {

			int itemTotal = item.price * item.quantity;

			System.out.printf("%-25s %12d %10d %12d%n", item.itemName, item.price, item.quantity, itemTotal);

			totalCurrentBill += itemTotal;
		}

		double gstAmount = totalCurrentBill * 0.18;
		double finalBill = totalCurrentBill + gstAmount;

		System.out.println("---------------------------------------------------------");

		System.out.printf("%-40s Rs. %10.2f%n", "SUBTOTAL:", totalCurrentBill);
		System.out.printf("%-40s Rs. %10.2f%n", "GST (18%):", gstAmount);

		System.out.println("=========================================================");
		System.out.printf("%-40s Rs. %10.2f%n", "TOTAL BILL:", finalBill);
		System.out.println("=========================================================");
	}

}
