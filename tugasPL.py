from typing import List, Tuple

MenuItem = Tuple[str, float]

menu: List[MenuItem] = [
    ("Burger", 5.99),
    ("Pizza", 8.99),
    ("Salad", 4.99)
]

def display_menu(menu: List[MenuItem]):
    """Display the menu to the user."""
    print("\nMenu:")
    for i, (name, price) in enumerate(menu, start=1):
        print(f"{i}. {name} ${price:.2f}")

def take_order(menu: List[MenuItem]) -> List[MenuItem]:
    """Take the user's order by selecting items from the menu."""
    orders = []
    while True:
        display_menu(menu)
        choice = input("Enter the number of the item to order (0 to finish): ")
        if choice == "0":
            break
        if choice.isdigit() and 0 < int(choice) <= len(menu):
            item = menu[int(choice)-1]
            orders.append(item)
            print(f"{item[0]} added to your order.")
        else:
            print("Invalid choice, please try again.")
    return orders

def calculate_total(orders: List[MenuItem]) -> float:
    """Calculate the total price of the orders."""
    return sum(price for _, price in orders)

def main():
    """Main function to run the ordering system."""
    print("Welcome to the Restaurant Ordering System!")
    orders = take_order(menu)
    total = calculate_total(orders)
    print("\nYour Order:")
    if orders:
        for name, _ in orders:
            print(name)
        print(f"Total: ${total:.2f}")
    else:
        print("No items ordered.")

# Correct the entry point
if __name__ == "__main__":
    main()