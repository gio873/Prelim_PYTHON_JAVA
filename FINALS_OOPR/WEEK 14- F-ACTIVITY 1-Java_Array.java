import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // tuloy-tuloy na magpapakita ang menu hanggang piliin ng user ang 0 para mag-exit
        while (true) {
            System.out.println("ACTIVITY 1: JAVA ARRAYS MENU");
            System.out.println("Program 1: Exam Score Statistics");
            System.out.println("Program 2: Store Stock Reorder Report");
            System.out.println("Program 3: Branch Sales Matrix");
            System.out.println("Program 4: Classroom Seat Booking");
            System.out.println("Program 5: Temperature Monitoring");
            System.out.println("Program 6: Shopping Cart and Checkout");
            System.out.println("Program 7: Warehouse Stock Transfers");
            System.out.println("Program 8: Student Performance Analyzer");
            System.out.println("Program 9: Consecutive Theater Reservations");
            System.out.println("Program 10: Weekly Inventory and Lost Sales");
            System.out.println("Enter '0' to Exit");

            int choice = readInt(scanner, "Select a program (0-10): ", 0, 10);
            if (choice == 0) {
                System.out.println("Exiting...");
                break;
            }

            System.out.println();
            switch (choice) {
                case 1: program1(scanner); break;
                case 2: program2(scanner); break;
                case 3: program3(scanner); break;
                case 4: program4(scanner); break;
                case 5: program5(scanner); break;
                case 6: program6(scanner); break;
                case 7: program7(scanner); break;
                case 8: program8(scanner); break;
                case 9: program9(scanner); break;
                case 10: program10(scanner); break;
            }
        }
    }

    public static int readInt(Scanner scanner, String prompt, int min, int max) {
        // uulitin ang paghingi ng input hanggang valid integer na pasok sa min at max ang maibigay
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int val = scanner.nextInt();
                if (val >= min && val <= max) {
                    return val;
                }
            } else {
                scanner.next();
            }
            System.out.println("invalid");
        }
    }

    public static void program1(Scanner scanner) {
        int n = readInt(scanner, "Enter number of students (1-50): ", 1, 50);

        int[] scores = new int[n];
        // kinukuha ang score ng bawat estudyante at nilalagay sa scores array
        for (int i = 0; i < n; i++) {
            scores[i] = readInt(scanner, "Enter score for student " + (i + 1) + " (0-100): ", 0, 100);
        }

        int sum = 0;
        int highest = scores[0];
        int lowest = scores[0];
        int passCount = 0;
        int failCount = 0;

        // kinukwenta ang kabuuang score, pinakamataas, pinakamababa, at bilang ng pumasa at bumagsak
        for (int i = 0; i < n; i++) {
            sum += scores[i];
            if (scores[i] > highest) highest = scores[i];
            if (scores[i] < lowest) lowest = scores[i];
            if (scores[i] >= 75) passCount++;
            else failCount++;
        }

        double average = (double) sum / n;

        System.out.printf("Average: %.2f\n", average);
        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);
        System.out.println("Passing scores: " + passCount);
        System.out.println("Failing scores: " + failCount);

        System.out.print("Student numbers with highest score: ");
        boolean first = true;
        // hinahanap at piniprint ang mga student number na may kapareho ng highest score
        for (int i = 0; i < n; i++) {
            if (scores[i] == highest) {
                if (!first) System.out.print(", ");
                System.out.print(i + 1);
                first = false;
            }
        }
        System.out.println();
    }

    public static void program2(Scanner scanner) {
        String[] names = {"Notebook", "Pen", "Folder", "USB"};
        int[] reorder = {5, 10, 5, 2};
        int[] target = {20, 30, 20, 10};
        int[] stock = new int[4];

        // kinukuha ang kasalukuyang stock para sa bawat item
        for (int i = 0; i < 4; i++) {
            stock[i] = readInt(scanner, "Enter stock for " + names[i] + " (0-10000): ", 0, 10000);
        }

        int totalStock = 0;
        int totalSuggested = 0;

        System.out.println("\n--- Reorder Report ---");
        // sinusuri ang bawat item kung kailangan nang i-reorder at kinukwenta ang suggested order
        for (int i = 0; i < 4; i++) {
            totalStock += stock[i];
            if (stock[i] <= reorder[i]) {
                int order = target[i] - stock[i];
                totalSuggested += order;
                System.out.println(names[i] + " [REORDER] - Stock: " + stock[i]
                        + ", Suggested Order: " + order + " (Target: " + target[i] + ")");
            } else {
                System.out.println(names[i] + " [OK] - Stock: " + stock[i]);
            }
        }
        System.out.println("Total units in stock: " + totalStock);
        System.out.println("Total suggested order: " + totalSuggested);
    }

    public static void program3(Scanner scanner) {
        int[][] sales = new int[3][5];

        // nilalagyan ng sales data ang bawat branch sa bawat araw
        for (int b = 0; b < 3; b++) {
            // kinukuha ang sales ng isang branch sa limang magkakasunod na araw
            for (int d = 0; d < 5; d++) {
                sales[b][d] = readInt(scanner,
                        "Enter sales for Branch " + (b + 1) + ", Day " + (d + 1) + " (0-1000000): ",
                        0, 1000000);
            }
        }

        int[] branchTotals = new int[3];
        int[] dayTotals = new int[5];
        int grandTotal = 0;

        // iniipon ang kabuuang benta bawat branch, bawat araw, at ang grand total
        for (int b = 0; b < 3; b++) {
            // dinadagdag ang benta sa araw na ito sa branch total, day total, at grand total
            for (int d = 0; d < 5; d++) {
                branchTotals[b] += sales[b][d];
                dayTotals[d] += sales[b][d];
                grandTotal += sales[b][d];
            }
        }

        int highestBranch = branchTotals[0];
        System.out.println("\n--- Branch Totals ---");
        // pinapakita ang total sales ng bawat branch at hinahanap ang pinakamataas na total
        for (int b = 0; b < 3; b++) {
            System.out.println("Branch " + (b + 1) + ": PHP " + branchTotals[b]);
            if (branchTotals[b] > highestBranch) highestBranch = branchTotals[b];
        }

        System.out.println("\n--- Day Totals ---");
        // pinapakita ang kabuuang benta sa bawat araw
        for (int d = 0; d < 5; d++) {
            System.out.println("Day " + (d + 1) + ": PHP " + dayTotals[d]);
        }

        System.out.println("\nGrand Total: PHP " + grandTotal);
        System.out.print("Highest Branch Total (PHP " + highestBranch + "): ");
        boolean first = true;
        // piniprint ang mga branch na may pinakamataas na branch total
        for (int b = 0; b < 3; b++) {
            if (branchTotals[b] == highestBranch) {
                if (!first) System.out.print(", ");
                System.out.print("Branch " + (b + 1));
                first = false;
            }
        }
        System.out.println();
    }

    public static void program4(Scanner scanner) {
        int[][] seats = new int[4][5];
        displaySeatsP4(seats);

        // tuloy-tuloy na nagpoproseso ng book, cancel, o display hanggang piliin ang 4 (exit)
        while (true) {
            System.out.println("\n1. Book  2. Cancel  3. Display  4. Exit");
            int op = readInt(scanner, "Choose operation (1-4): ", 1, 4);
            if (op == 4) break;

            if (op == 1) {
                int r = readInt(scanner, "Enter row (1-4): ", 1, 4) - 1;
                int c = readInt(scanner, "Enter column (1-5): ", 1, 5) - 1;
                if (seats[r][c] == 1) {
                    System.out.println("invalid: Seat already booked.");
                } else {
                    seats[r][c] = 1;
                    System.out.println("Seat booked.");
                }
                displaySeatsP4(seats);
            } else if (op == 2) {
                int r = readInt(scanner, "Enter row (1-4): ", 1, 4) - 1;
                int c = readInt(scanner, "Enter column (1-5): ", 1, 5) - 1;
                if (seats[r][c] == 0) {
                    System.out.println("invalid: Seat is already empty.");
                } else {
                    seats[r][c] = 0;
                    System.out.println("Booking cancelled.");
                }
                displaySeatsP4(seats);
            } else if (op == 3) {
                displaySeatsP4(seats);
            }
        }
    }

    private static void displaySeatsP4(int[][] seats) {
        int available = 0;
        System.out.println("\nSeat Matrix (0 = Available, 1 = Booked):");
        // nililibot ang bawat row ng upuan para i-display at bilangin ang available seats
        for (int r = 0; r < 4; r++) {
            // nililibot ang bawat column sa kasalukuyang row
            for (int c = 0; c < 5; c++) {
                System.out.print(seats[r][c] + " ");
                if (seats[r][c] == 0) available++;
            }
            System.out.println();
        }
        System.out.println("Available seats: " + available);
    }

    public static void program5(Scanner scanner) {
        int[][] temperatures = new int[3][4];

        // kinukuha ang temperature readings ng bawat sensor
        for (int s = 0; s < 3; s++) {
            // kinukuha ang temperature ng isang sensor sa apat na period
            for (int p = 0; p < 4; p++) {
                temperatures[s][p] = readInt(scanner,
                        "Enter temp for Sensor " + (s + 1) + ", Period " + (p + 1) + " (-20 to 60): ",
                        -20, 60);
            }
        }

        System.out.println("\n--- Sensor Averages ---");
        // kinukwenta at pinapakita ang average temperature ng bawat sensor
        for (int s = 0; s < 3; s++) {
            int sum = 0;
            // dinadagdag lahat ng period temperature ng kasalukuyang sensor
            for (int p = 0; p < 4; p++) sum += temperatures[s][p];
            System.out.printf("Sensor %d Average: %.2f C\n", (s + 1), (double) sum / 4);
        }

        int maxTemp = temperatures[0][0];
        System.out.println("\n--- Alerts (> 35 C) ---");
        boolean hasAlert = false;
        // chine-check kung may temperature na lampas sa 35 c at hinahanap ang pinakamataas na temp
        for (int s = 0; s < 3; s++) {
            // sinusuri ang bawat period ng kasalukuyang sensor
            for (int p = 0; p < 4; p++) {
                if (temperatures[s][p] > 35) {
                    System.out.println("Alert: " + temperatures[s][p] + " C at Sensor " + (s + 1) + ", Period " + (p + 1));
        hasAlert = true;
        }
        if (temperatures[s][p] > maxTemp) maxTemp = temperatures[s][p];
    }
}
    if (!hasAlert) System.out.println("None");
        System.out.println("\nMaximum Temperature: " + maxTemp + " C at:");
            // nililibot ang bawat sensor para hanapin kung saan naitala ang maximum temperature
            for (int s = 0; s < 3; s++) {
                // nililibot ang bawat period ng sensor para i-check kung kapareho ng maxTemp
                for (int p = 0; p < 4; p++) {
    if (temperatures[s][p] == maxTemp) {
        System.out.println("- Sensor " + (s + 1) + ", Period " + (p + 1));
            }
        }
    }
}
    public static void program6(Scanner scanner) {
        String[] names = {"USB", "Notebook", "Pen", "Folder"};
            int[] prices = {350, 200, 20, 15};
            int[] stock = {10, 10, 20, 20};
            int[] cart = new int[4];
    // tuloy-tuloy na nagpoproseso ng actions sa shop hanggang mag-bayad o mag-cancel
    while (true) {
        System.out.println("\n--- Shop Menu ---");
            // pinapakita ang listahan ng mga produkto, presyo, at natitirang available stock
            for (int i = 0; i < 4; i++) {
        System.out.println((i + 1) + ". " + names[i] + " - PHP " + prices[i]
        + " (Available: " + (stock[i] - cart[i]) + ")");
        }
        System.out.println("Actions: 1. Add  2. Remove  3. View Cart  4. Pay  5. Cancel");
        int action = readInt(scanner, "Choose action (1-5): ", 1, 5);
    if (action == 1) {
        int idx = readInt(scanner, "Select product (1-4): ", 1, 4) - 1;
        int available = stock[idx] - cart[idx];
            if (available == 0) {
        System.out.println("invalid: Out of stock.");
    continue;
    }
        int qty = readInt(scanner, "Enter quantity to add (1-" + available + "): ", 1, available);
            cart[idx] += qty;
                System.out.println("Added " + qty + " " + names[idx] + "(s).");
    } else if (action == 2) {
        int idx = readInt(scanner, "Select product to remove (1-4): ", 1, 4) - 1;
    if (cart[idx] == 0) {
        System.out.println("invalid: Item not in cart.");
    continue;
    }
        int qty = readInt(scanner, "Enter quantity to remove (1-" + cart[idx] + "): ", 1, cart[idx]);
            cart[idx] -= qty;
        System.out.println("Removed " + qty + " " + names[idx] + "(s).");
    } else if (action == 3) {
        int subtotal = 0;
    System.out.println("\n--- Cart ---");
// pinapakita ang laman ng cart at kinukwenta ang subtotal
for (int i = 0; i < 4; i++) {
    if (cart[i] > 0) {
        int lineTotal = cart[i] * prices[i];
        subtotal += lineTotal;
    System.out.println(names[i] + " x" + cart[i] + " = PHP " + lineTotal);
    }
}
    System.out.println("Subtotal: PHP " + subtotal);
    } else if (action == 4) {
        int subtotal = 0;
        // kinukwenta ang kabuuang subtotal ng mga item sa cart bago magbayad
        for (int i = 0; i < 4; i++) subtotal += cart[i] * prices[i];
    if (subtotal == 0) {
        System.out.println("invalid: Cart is empty.");
    continue;
    }
long subtotalCentavos = subtotal * 100L;
long discountCentavos = (subtotal >= 1000) ? ((subtotalCentavos * 10 + 50) / 100) : 0;
long finalCentavos = subtotalCentavos - discountCentavos;
    System.out.printf("Subtotal: PHP %.2f\n", subtotalCentavos / 100.0);
    System.out.printf("Discount: PHP %.2f\n", discountCentavos / 100.0);
    System.out.printf("Total Due: PHP %.2f\n", finalCentavos / 100.0);
        int cash = readInt(scanner, "Enter whole peso cash payment: ", 0, 1000000);
        long cashCentavos = cash * 100L;
    if (cashCentavos < finalCentavos) {
        System.out.println("invalid: Insufficient payment. Cart and stock unchanged.");
    continue;
}
    // binabawasan ang stock ng bawat produkto base sa nabili sa cart
    for (int i = 0; i < 4; i++) {
        stock[i] -= cart[i];
}
        System.out.println("\n=== RECEIPT ===");
    // piniprint sa resibo ang bawat item na may laman sa cart
    for (int i = 0; i < 4; i++) {
        if (cart[i] > 0) {
        System.out.println(names[i] + " x" + cart[i] + " = PHP " + (cart[i] * prices[i]));
    }
}
        
    System.out.printf("Subtotal: PHP %.2f\n", subtotalCentavos / 100.0);
    System.out.printf("Discount: PHP %.2f\n", discountCentavos / 100.0);
    System.out.printf("Total:    PHP %.2f\n", finalCentavos / 100.0);
    System.out.printf("Cash:     PHP %.2f\n", cashCentavos / 100.0);
    System.out.printf("Change:   PHP %.2f\n", (cashCentavos - finalCentavos) / 100.0);
    break;

    } else if (action == 5) {
        System.out.println("Sale cancelled. Stock unchanged.");
    break;
        }
    }
}
    public static void program7(Scanner scanner) {
    int[][] stock = {
    {20, 30, 40, 50},
    {15, 25, 35, 45},
    {10, 20, 30, 40}
};
    int[][] history = new int[50][4];
    int historyCount = 0;
    displayStockP7(stock);
        
    // tuloy-tuloy na tumatanggap ng transfer, display, o history operations hanggang mag-exit
    while (true) {
        System.out.println("\n1. Transfer  2. Display Stock  3. Show History  4. Exit");
    int op = readInt(scanner, "Choose operation (1-4): ", 1, 4);
    if (op == 4) break;
        if (op == 1) {
            if (historyCount >= 50) {
            System.out.println("invalid: History log is full (50 transfers max).");
    continue;
}
    int src = readInt(scanner, "Source warehouse (1-3): ", 1, 3) - 1;
    int dest = readInt(scanner, "Destination warehouse (1-3): ", 1, 3) - 1;
            
    if (src == dest) {
        System.out.println("invalid: Source and destination must differ.");
    continue;
}
            
    int prod = readInt(scanner, "Product (1-4): ", 1, 4) - 1;
    int qty = readInt(scanner, "Quantity to transfer: ", 1, 1000);
            
    if (qty > stock[src][prod]) {
        System.out.println("invalid: Insufficient source stock.");
    continue;
}

    if (stock[dest][prod] + qty > 1000) {
        System.out.println("invalid: Exceeds destination capacity of 1000.");
    continue;
}
            
    stock[src][prod] -= qty;
    stock[dest][prod] += qty;
    history[historyCount][0] = src + 1;
    history[historyCount][1] = dest + 1;
    history[historyCount][2] = prod + 1;
    history[historyCount][3] = qty;
    historyCount++;
        System.out.println("Transfer successful.");
        displayStockP7(stock);
    } else if (op == 2) {
        displayStockP7(stock);
    } else if (op == 3) {
        System.out.println("\n--- Transfer History ---");
    if (historyCount == 0) {
        System.out.println("No transfers recorded.");
} else {
    // pinapakita lahat ng naitalang transfers mula simula
    for (int i = 0; i < historyCount; i++) {
        System.out.println((i + 1) + ". Warehouse " + history[i][0] + " -> Warehouse " + history[i][1]
        + " | Product " + history[i][2] + " | Qty: " + history[i][3]);
                }
            }
        }
     }
}
    private static void displayStockP7(int[][] stock) {
    int[] prodTotals = new int[4];
        System.out.println("\n--- Warehouse Stock ---");
    // pinapakita ang stock ng bawat warehouse at iniipon ang total bawat produkto
    for (int w = 0; w < 3; w++) {
        System.out.print("Warehouse " + (w + 1) + ": ");
    // piniprint ang stock ng bawat produkto sa kasalukuyang warehouse
    for (int p = 0; p < 4; p++) {
        System.out.print(stock[w][p] + " ");
        prodTotals[p] += stock[w][p];
    }
        System.out.println();
}
        System.out.print("Product Totals: ");
    // piniprint ang kabuuang stock ng bawat produkto sa lahat ng warehouse
    for (int p = 0; p < 4; p++) {
        System.out.print("P" + (p + 1) + "=" + prodTotals[p] + " ");
    }
    System.out.println();
}
    public static void program8(Scanner scanner) {
        int n = readInt(scanner, "Enter number of students (2-10): ", 2, 10);
        int[][] marks = new int[n][4];
        int[] sums = new int[n];
        double[] average = new double[n];
        int[] order = new int[n];
    // kinukuha ang grades ng bawat estudyante sa apat na subject at kinukwenta ang average
    for (int i = 0; i < n; i++) {
        order[i] = i;
    // kinukuha ang score ng estudyante sa bawat subject at dinadagdag sa sum
    for (int s = 0; s < 4; s++) {
        marks[i][s] = readInt(scanner, "Student " + (i + 1) + ", Subject " + (s + 1) + " score (0-100): ", 0, 100);
        sums[i] += marks[i][s];
    }
        average[i] = (double) sums[i] / 4;
}
    // inaayos nang pababa (descending) ang ranking base sa kabuuang score gamit ang bubble sort
    for (int i = 0; i < n - 1; i++) {
    // kinukumpara ang magkatabing estudyante para ipagpalit kung mas mababa ang nasa unahan
    for (int j = 0; j < n - 1 - i; j++) {
    if (sums[order[j]] < sums[order[j + 1]]) {
        int temp = order[j];
        order[j] = order[j + 1];
        order[j + 1] = temp;
        }
    }
}
    System.out.println("\n--- Student Rankings ---");
        int rank = 1;
    // pinapakita ang rank, average, at qualification status ng bawat estudyante
    for (int i = 0; i < n; i++) {
    if (i > 0 && sums[order[i]] < sums[order[i - 1]]) {
        rank = i + 1;
    }
        int idx = order[i];
        boolean qualified = average[idx] >= 75.0;
    // chine-check kung may subject na mas mababa sa 60 para ma-disqualify
    for (int s = 0; s < 4; s++) {
    if (marks[idx][s] < 60) qualified = false;
}
        System.out.printf("Rank %d: Student %d | Avg: %.2f | %s\n", 
        rank, (idx + 1), average[idx], (qualified ? "Qualified" : "Not Qualified"));
}
    double[] subjAvg = new double[4];
    double lowestSubjAvg = 101.0;
        System.out.println("\n--- Subject Averages ---");
    // kinukwenta ang average ng bawat subject sa lahat ng estudyante
    for (int s = 0; s < 4; s++) {
        int subSum = 0;
    // dinadagdag ang score ng bawat estudyante sa kasalukuyang subject
    for (int i = 0; i < n; i++) subSum += marks[i][s];
        subjAvg[s] = (double) subSum / n;
        System.out.printf("Subject %d: %.2f\n", (s + 1), subjAvg[s]);
    if (subjAvg[s] < lowestSubjAvg) lowestSubjAvg = subjAvg[s];
}
        System.out.print("Lowest average subject(s): ");
        boolean first = true;
    // hinahanap at piniprint ang subject o mga subject na may pinakamababang average
    for (int s = 0; s < 4; s++) {
    if (Math.abs(subjAvg[s] - lowestSubjAvg) < 1e-9) {
    if (!first) System.out.print(", ");
        System.out.print("Subject " + (s + 1));
        first = false;
        }
    }
        System.out.println();
}
public static void program9(Scanner scanner) {
        int[][] seats = new int[5][8];
        int nextId = 1;
    // tuloy-tuloy na nagpoproseso ng group booking, cancellation, o display hanggang mag-exit
    while (true) {
        System.out.println("\n1. Book Group  2. Cancel by ID  3. Display  4. Exit");
        int op = readInt(scanner, "Choose operation (1-4): ", 1, 4);
    if (op == 4) break;
    if (op == 1) {
        int groupSize = readInt(scanner, "Enter group size (1-8): ", 1, 8);
        int foundRow = -1;
        int foundStartCol = -1;
    // hinahanap ang unang row na may sapat na magkakadikit na bakanteng upuan
    for (int r = 0; r < 5 && foundRow == -1; r++) {
        int consecutive = 0;
    // binibilang ang magkakasunod na bakanteng upuan (0) sa kasalukuyang row
    for (int c = 0; c < 8; c++) {
    if (seats[r][c] == 0) {
        consecutive++;
    if (consecutive == groupSize) {
        foundRow = r;
        foundStartCol = c - groupSize + 1;
    break;
    }
} else {
    consecutive = 0;
        }
    }
}
    if (foundRow == -1) {
        System.out.println("No contiguous block available for group of " + groupSize + ".");
} else {
    // nilalagyan ng booking id ang mga napiling magkakadikit na upuan
    for (int c = foundStartCol; c < foundStartCol + groupSize; c++) {
        seats[foundRow][c] = nextId;
    }
        System.out.println("Booked with ID " + nextId + " at Row " + (foundRow + 1)
        + ", Seats " + (foundStartCol + 1) + "-" + (foundStartCol + groupSize));
        nextId++;
    }
} else if (op == 2) {
        int cancelId = readInt(scanner, "Enter booking ID to cancel: ", 1, 100000);
        int freed = 0;
    // nililibot ang bawat row para hanapin at i-cancel ang mga upuan ng ibinigay na id
    for (int r = 0; r < 5; r++) {
    // nililibot ang bawat column sa row para i-check kung tugma sa cancelId
    for (int c = 0; c < 8; c++) {
    if (seats[r][c] == cancelId) {
        seats[r][c] = 0;
        freed++;
        }
    }
}
    if (freed == 0) {
        System.out.println("invalid: Unknown or already cancelled ID.");
    } else {
        System.out.println("Cancelled ID " + cancelId + " (" + freed + " seats freed).");
    }
        displaySeatsP9(seats);
    } else if (op == 3) {
        displaySeatsP9(seats);
        }
    }
}
    private static void displaySeatsP9(int[][] seats) {
        int available = 0;
            System.out.println("\nTheater Seats (0 = Available, >0 = Booking ID):");
    // nililibot ang bawat row ng sinehan para i-display ang seating chart
    for (int r = 0; r < 5; r++) {
    // piniprint ang status ng bawat upuan sa row at binibilang ang bakante
    for (int c = 0; c < 8; c++) {
            System.out.print(seats[r][c] + "\t");
    if (seats[r][c] == 0) available++;
        }
        System.out.println();
    }
        System.out.println("Available seats: " + available);
}
public static void program10(Scanner scanner) {
        int[][] received = new int[3][7];
        int[][] demand = new int[3][7];
        int[][] sold = new int[3][7];
        int[][] closing = new int[3][7];
        int[] openingStock = {10, 15, 20};
        int[] stock = {10, 15, 20};
        int[] reorder = {5, 5, 5};
        int[] price = {100, 50, 25};
    // nililibot ang pitong araw para i-record ang delivery, demand, benta, at closing stock
    for (int d = 0; d < 7; d++) {
        System.out.println("\n--- Day " + (d + 1) + " ---");
    // pinoproseso ang bawat produkto sa kasalukuyang araw
    for (int p = 0; p < 3; p++) {
        received[p][d] = readInt(scanner, "Product " + (p + 1) + " delivery (0-1000): ", 0, 1000);
        demand[p][d] = readInt(scanner, "Product " + (p + 1) + " demand (0-1000): ", 0, 1000);
        int available = stock[p] + received[p][d];
        int actualSold = (demand[p][d] < available) ? demand[p][d] : available;
            sold[p][d] = actualSold;
            stock[p] = available - actualSold;
            closing[p][d] = stock[p];
    }
}
        System.out.println("\n=== Product Summary ===");
    // kinukwenta ang kabuuang delivery, benta, lost sales, revenue, at stock verification bawat produkto
    for (int p = 0; p < 3; p++) {
        int totalDel = 0;
        int totalSold = 0;
        int totalLost = 0;
    // iniipon ang pitong-araw na total ng delivery, sold, at lost demand ng produkto
    for (int d = 0; d < 7; d++) {
        totalDel += received[p][d];
        totalSold += sold[p][d];
        totalLost += (demand[p][d] - sold[p][d]);
    }
        int revenue = totalSold * price[p];
        boolean verified = (openingStock[p] + totalDel - totalSold == stock[p]);
        String alert = (stock[p] <= reorder[p]) ? " [LOW STOCK ALERT]" : "";
            System.out.println("Product " + (p + 1) + ": Sold=" + totalSold + ", Lost=" + totalLost
            + ", Revenue=PHP " + revenue + ", Final Stock=" + stock[p] + alert
            + " | Verified=" + verified);
    }
        int[] dayRevenue = new int[7];
        int highestDayRev = 0;
            System.out.println("\n=== Daily Revenue ===");
    // kinukwenta ang kabuuang revenue sa bawat araw at hinahanap ang pinakamataas na daily revenue
    for (int d = 0; d < 7; d++) {
    // dinadagdag ang kita ng bawat produkto sa kasalukuyang araw
    for (int p = 0; p < 3; p++) {
        dayRevenue[d] += sold[p][d] * price[p];x
    }
        System.out.println("Day " + (d + 1) + ": PHP " + dayRevenue[d]);
    if (dayRevenue[d] > highestDayRev) highestDayRev = dayRevenue[d];
    }
        System.out.print("Highest revenue day(s) (PHP " + highestDayRev + "): ");
        boolean first = true;
    // hinahanap at piniprint ang araw o mga araw na may pinakamataas na revenue
    for (int d = 0; d < 7; d++) {
    if (dayRevenue[d] == highestDayRev) {
    if (!first) System.out.print(", ");
        System.out.print("Day " + (d + 1));
        first = false;
    }
}
        System.out.println();
     }
}
