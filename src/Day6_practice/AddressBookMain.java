package day6;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

class Contact {
    private String firstName;
    private String lastName;
    private String address;
    private String city;
    private String state;
    private String zip;
    private String phoneNumber;
    private String email;

    public Contact(String firstName, String lastName, String address, String city,
                   String state, String zip, String phoneNumber, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setZip(String zip) {
        this.zip = zip;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Name: " + firstName + " " + lastName +
                ", Address: " + address +
                ", City: " + city +
                ", State: " + state +
                ", Zip: " + zip +
                ", Phone: " + phoneNumber +
                ", Email: " + email;
    }
}

class AddressBook {
    private final List<Contact> contacts = new ArrayList<>();

    public void addContact(Scanner scanner) {
        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine();
        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine();
        System.out.print("Enter Address: ");
        String address = scanner.nextLine();
        System.out.print("Enter City: ");
        String city = scanner.nextLine();
        System.out.print("Enter State: ");
        String state = scanner.nextLine();
        System.out.print("Enter Zip: ");
        String zip = scanner.nextLine();
        System.out.print("Enter Phone Number: ");
        String phone = scanner.nextLine();
        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        contacts.add(new Contact(firstName, lastName, address, city, state, zip, phone, email));
        System.out.println("Contact added successfully.");
    }

    public void editContact(Scanner scanner) {
        System.out.print("Enter First Name of contact to edit: ");
        String name = scanner.nextLine();

        for (Contact contact : contacts) {
            if (contact.getFirstName().equalsIgnoreCase(name)) {
                System.out.print("Enter New Address: ");
                contact.setAddress(scanner.nextLine());
                System.out.print("Enter New City: ");
                contact.setCity(scanner.nextLine());
                System.out.print("Enter New State: ");
                contact.setState(scanner.nextLine());
                System.out.print("Enter New Zip: ");
                contact.setZip(scanner.nextLine());
                System.out.print("Enter New Phone Number: ");
                contact.setPhoneNumber(scanner.nextLine());
                System.out.print("Enter New Email: ");
                contact.setEmail(scanner.nextLine());
                System.out.println("Contact updated successfully.");
                return;
            }
        }
        System.out.println("Contact not found.");
    }

    public void deleteContact(Scanner scanner) {
        System.out.print("Enter First Name of contact to delete: ");
        String name = scanner.nextLine();

        for (int i = 0; i < contacts.size(); i++) {
            if (contacts.get(i).getFirstName().equalsIgnoreCase(name)) {
                contacts.remove(i);
                System.out.println("Contact deleted successfully.");
                return;
            }
        }
        System.out.println("Contact not found.");
    }

    public void displayContacts() {
        if (contacts.isEmpty()) {
            System.out.println("Address Book is empty.");
            return;
        }
        for (Contact contact : contacts) {
            System.out.println(contact);
        }
    }
}

public class AddressBookMain {
    private static final Map<String, AddressBook> addressBooks = new HashMap<>();

    public static void main(String[] args) {
        System.out.println("Welcome to Address Book Program");
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Create New Address Book\n2. Select Address Book\n3. List Address Books\n4. Exit");
            System.out.print("Choose an option: ");
            int mainChoice = scanner.nextInt();
            scanner.nextLine();

            switch (mainChoice) {
                case 1:
                    System.out.print("Enter unique Address Book name: ");
                    String newName = scanner.nextLine();
                    if (addressBooks.containsKey(newName)) {
                        System.out.println("Address Book already exists.");
                    } else {
                        addressBooks.put(newName, new AddressBook());
                        System.out.println("Address Book '" + newName + "' created.");
                    }
                    break;
                case 2:
                    System.out.print("Enter Address Book name to open: ");
                    String bookName = scanner.nextLine();
                    AddressBook selectedBook = addressBooks.get(bookName);
                    if (selectedBook == null) {
                        System.out.println("Address Book not found.");
                    } else {
                        manageAddressBook(scanner, bookName, selectedBook);
                    }
                    break;
                case 3:
                    if (addressBooks.isEmpty()) {
                        System.out.println("No Address Books available.");
                    } else {
                        System.out.println("Address Books: " + addressBooks.keySet());
                    }
                    break;
                case 4:
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private static void manageAddressBook(Scanner scanner, String bookName, AddressBook addressBook) {
        while (true) {
            System.out.println("\n--- " + bookName + " ---");
            System.out.println("1. Add Contact\n2. Edit Contact\n3. Delete Contact\n4. Display Contacts\n5. Back");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addressBook.addContact(scanner);
                    break;
                case 2:
                    addressBook.editContact(scanner);
                    break;
                case 3:
                    addressBook.deleteContact(scanner);
                    break;
                case 4:
                    addressBook.displayContacts();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
