#include <iostream>
#include <vector>
#include <string>
using namespace std;

struct MenuItem {
    string name;
    double price;
};

void displayMenu(const vector<MenuItem>& menu) {
    cout << "\nMenu:\n";
    for (size_t i = 0; i < menu.size(); ++i) {
        cout << i + 1 << ". " << menu[i].name << " $" << menu[i].price << "\n";
    }
}

int main() {
    vector<MenuItem> menu = {
        {"Burger", 5.99},
        {"Pizza", 8.99},
        {"Salad", 4.99}
    };

    vector<int> orders;
    int choice;
    double total = 0.0;

    while (true) {
        displayMenu(menu);
        cout << "Enter the number of the item to order (0 to finish): ";
        cin >> choice;
        if (choice == 0) break;

        if (choice > 0 && choice <= menu.size()) {
            orders.push_back(choice - 1);
            total += menu[choice - 1].price;
            cout << menu[choice - 1].name << " added to your order.\n";
        } else {
            cout << "Invalid choice, try again.\n";
        }
    }

    cout << "\nYour Order:\n";
    for (int order : orders) {
        cout << menu[order].name << "\n";
    }
    cout << "Total: $" << total << "\n";

    return 0;
}