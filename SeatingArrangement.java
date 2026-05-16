import java.util.*;

public class SeatingArrangement {

public static void main(String[] args) {

Scanner sc = new Scanner(System.in);

System.out.print("Enter number of rows: ");

int rows = sc.nextInt();

System.out.print("Enter number of columns: ");

int cols = sc.nextInt();

System.out.print("Enter number of branches: ");

int branchCount = sc.nextInt();

if (branchCount < 2) {

System.out.println("Invalid: At least two branches required.");

return;
}

String[] branches = new String[branchCount];

System.out.println("Enter branch names:");

for (int i = 0; i < branchCount; i++) {

branches[i] = sc.next();

}

String[][] seating = new String[rows][cols];

int branchIndex = 0;

for (int i = 0; i < rows; i++) {

for (int j = 0; j < cols; j++) {

boolean placed = false;

for (int k = 0; k < branchCount; k++) {

String candidate = branches[(branchIndex + k) % branchCount];

if (isValid(seating, i, j, candidate)) {

seating[i][j] = candidate;

branchIndex = (branchIndex + k + 1) % branchCount;

placed = true;

break;

}

}

if (!placed) {

System.out.println("Unable to place students without violating constraints.");

return;

}

}

}

System.out.println("\nGenerated Seating Arrangement:");

for (int i = 0; i < rows; i++) {

for (int j = 0; j < cols; j++) {

System.out.print(seating[i][j] + "\t");

}

System.out.println();

}

}

private static boolean isValid(String[][] seating, int i, int j, String branch) {

int[] dx = {-1, 0, 1, 0};

int[] dy = {0, -1, 0, 1};

for (int d = 0; d < 4; d++) {

int ni = i + dx[d];
int nj = j + dy[d];

if (ni >= 0 && ni < seating.length && nj >= 0 && nj < seating[0].length) {

if (branch.equals(seating[ni][nj])) return false;

}

}

return true;

}

}

