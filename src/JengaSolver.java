import java.util.*;
import java.io.*;

public class JengaSolver {
    private static int N, M;
    private static int[][] grid;
    private static boolean[][] visited;
    private static int target;
    private static int[] dr = {-1, 1, 0, 0};
    private static int[] dc = {0, 0, -1, 1};

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read dimensions
        String[] dimensions = sc.nextLine().split("\\s+");
        N = Integer.parseInt(dimensions[0]);
        M = Integer.parseInt(dimensions[1]);

        // Read grid
        grid = new int[N][M];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                grid[i][j] = sc.nextInt();
            }
        }

        // Read target piece
        target = sc.nextInt();

        // Try all four sides and find minimum cost
        int minCost = Integer.MAX_VALUE;
        String bestSide = "";

        // Try DOWN side (remove from bottom)
        int downCost = calculateCostForSide("down");
        if (downCost < minCost) {
            minCost = downCost;
            bestSide = "down";
        }

        // Try UP side (remove from top)
        int upCost = calculateCostForSide("up");
        if (upCost < minCost) {
            minCost = upCost;
            bestSide = "up";
        }

        // Try LEFT side
        int leftCost = calculateCostForSide("left");
        if (leftCost < minCost) {
            minCost = leftCost;
            bestSide = "left";
        }

        // Try RIGHT side
        int rightCost = calculateCostForSide("right");
        if (rightCost < minCost) {
            minCost = rightCost;
            bestSide = "right";
        }

        System.out.println(minCost + " via " + bestSide);
    }

    private static int calculateCostForSide(String side) {
        // Create a copy of the grid to simulate removals
        int[][] tempGrid = new int[N][M];
        for (int i = 0; i < N; i++) {
            System.arraycopy(grid[i], 0, tempGrid[i], 0, M);
        }

        Set<Integer> removedPieces = new HashSet<>();
        boolean targetRemoved = false;

        switch (side) {
            case "down":
                // Remove from bottom row upwards
                for (int row = N - 1; row >= 0 && !targetRemoved; row--) {
                    for (int col = 0; col < M && !targetRemoved; col++) {
                        if (tempGrid[row][col] != 0) {
                            int piece = tempGrid[row][col];
                            if (piece == target) {
                                targetRemoved = true;
                            }
                            if (!removedPieces.contains(piece)) {
                                removedPieces.add(piece);
                                removePiece(tempGrid, piece);
                                // After removal, apply gravity and check for unsupported pieces
                                applyGravityAndRemoveUnsupported(tempGrid, removedPieces);
                            }
                        }
                    }
                }
                break;

            case "up":
                // Remove from top row downwards
                for (int row = 0; row < N && !targetRemoved; row++) {
                    for (int col = 0; col < M && !targetRemoved; col++) {
                        if (tempGrid[row][col] != 0) {
                            int piece = tempGrid[row][col];
                            if (piece == target) {
                                targetRemoved = true;
                            }
                            if (!removedPieces.contains(piece)) {
                                removedPieces.add(piece);
                                removePiece(tempGrid, piece);
                                applyGravityAndRemoveUnsupported(tempGrid, removedPieces);
                            }
                        }
                    }
                }
                break;

            case "left":
                // Remove from leftmost column to right
                for (int col = 0; col < M && !targetRemoved; col++) {
                    for (int row = 0; row < N && !targetRemoved; row++) {
                        if (tempGrid[row][col] != 0) {
                            int piece = tempGrid[row][col];
                            if (piece == target) {
                                targetRemoved = true;
                            }
                            if (!removedPieces.contains(piece)) {
                                removedPieces.add(piece);
                                removePiece(tempGrid, piece);
                                applyGravityAndRemoveUnsupported(tempGrid, removedPieces);
                            }
                        }
                    }
                }
                break;

            case "right":
                // Remove from rightmost column to left
                for (int col = M - 1; col >= 0 && !targetRemoved; col--) {
                    for (int row = 0; row < N && !targetRemoved; row++) {
                        if (tempGrid[row][col] != 0) {
                            int piece = tempGrid[row][col];
                            if (piece == target) {
                                targetRemoved = true;
                            }
                            if (!removedPieces.contains(piece)) {
                                removedPieces.add(piece);
                                removePiece(tempGrid, piece);
                                applyGravityAndRemoveUnsupported(tempGrid, removedPieces);
                            }
                        }
                    }
                }
                break;
        }

        // Calculate total cost
        int totalCost = 0;
        for (int piece : removedPieces) {
            totalCost += piece;
        }
        return totalCost;
    }

    private static void removePiece(int[][] grid, int pieceValue) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (grid[i][j] == pieceValue) {
                    grid[i][j] = 0;
                }
            }
        }
    }

    private static void applyGravityAndRemoveUnsupported(int[][] grid, Set<Integer> removedPieces) {
        boolean changed;
        do {
            changed = false;
            // Apply gravity - pieces fall down
            for (int col = 0; col < M; col++) {
                for (int row = N - 2; row >= 0; row--) {
                    if (grid[row][col] != 0 && grid[row + 1][col] == 0) {
                        grid[row + 1][col] = grid[row][col];
                        grid[row][col] = 0;
                        changed = true;
                    }
                }
            }

            // Check for unsupported pieces (pieces with no support from bottom)
            for (int row = N - 2; row >= 0; row--) {
                for (int col = 0; col < M; col++) {
                    if (grid[row][col] != 0 && grid[row + 1][col] == 0) {
                        // This piece is unsupported, remove it
                        int piece = grid[row][col];
                        if (!removedPieces.contains(piece)) {
                            removedPieces.add(piece);
                            removePiece(grid, piece);
                            changed = true;
                        }
                    }
                }
            }
        } while (changed);
    }
}