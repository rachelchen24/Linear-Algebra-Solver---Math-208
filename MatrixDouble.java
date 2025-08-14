/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.matrixfunctions;

import java.util.Scanner;

/**
 *
 * @author rache
 */
public class MatrixDouble {
    private double[][] mat;
    private int height;
    private int width;
    
    public MatrixDouble(String matString) {
        //some kind of for loop
        //so the matrix will be entered [3 3 3][3 3 3][3 3 3]
        //first count n so you can make the matrix, assume it is square
        Scanner scan = new Scanner(matString);
        int ht = 0;
        while (scan.hasNext()) {
            String n = scan.next();
            if (n.contains("[")) {
                ht++;
            }
        } // find a new way to calculate wd
        
        
        matString = matString.replaceAll("[\\[\\]]", " ");
        Scanner scan3 = new Scanner(matString);
        int wd = 0;
        while (scan3.hasNextDouble()) {
            scan3.nextDouble();
            wd ++;
        }
        height = ht;
        width = wd / ht;
        mat = new double[height][width];
        Scanner scan2 = new Scanner(matString);
        // now the string is clean and we can scan next int
        int addRow = 0;
        while (scan2.hasNextDouble()) {
            int addCol = 0;
            while (addCol < width && scan2.hasNextDouble()) {
                double num = scan2.nextDouble();
                mat[addRow][addCol] = num;
                addCol ++;
            }
            addRow ++;
        }
    }
    
    public MatrixDouble(double[][] values, int h, int w) {
        this.mat = values;
        this.height = h;
        this.width = w;
    }
    
    // default constructor
    public MatrixDouble(int h, int w) {
        this.height = h;
        this.width = w;
        double[][] fill = new double[h][w];
        for (int r = 0; r < width; r ++) {
            for (int c = 0; c < height; c ++) {
                fill[r][c] = 0;
            }
        }
    }
    
    public MatrixDouble(double[] line) {
        // constructor for decoding, constructs a single-line matrix out of a int[] array
        this.height = 1;
        this.width = line.length;
        this.mat = new double[1][width];
        for (int i = 0; i < width; i++) {
            mat[0][i] = line[i];
        }
    }
    
    public MatrixDouble gaussianElimination() {
        double[][] fill = new double[height][width];
        // fill the first row 
        double factorRow1 = mat[0][0];
        for (int i = 0; i < width; i ++) {
            fill[0][i] = mat[0][i] / factorRow1;
        }
        for (int j = 1; j < height; j ++) {
            for (int k = 0; k < width; k ++) {
                fill[j][k] = mat[j][k];
            }
        }
        int referenceRow = 0;
        int startIndex = 0;
        while (referenceRow < height) {
            for (int r = referenceRow + 1; r < height; r ++) {
                double factor = fill[r][startIndex];
                for (int c = startIndex; c < width; c ++) {
                    double replace = fill[r][c] - factor * fill[referenceRow][c];
                    fill[r][c] = replace;
                }
            }

            referenceRow ++;
            startIndex ++;
        }
        // yay now i did all the row echeloning now i just need to simplify
        simplify(fill);
        return new MatrixDouble(fill, height, width);
    }
    
    public MatrixDouble gaussJordanElimination() {
        MatrixDouble step1 = gaussianElimination();
        double[][] array = step1.mat;
        int limiting = Math.min(height, width);
        // as of now, we have the stair-step with every diag starting with 1 
        int referenceRow = 1;
        int referenceCol = 1;
        System.out.println("Starting array: ");
        printArray(array);
        while (referenceRow < limiting) {
            for (int row = 0; row < height - 1; row ++) {
                if (row == referenceRow && (row + 1) < height) {
                    // we can skip the whole row
                    row ++;
                }
                System.out.println("row is " + row + " and referenceCol is " + referenceCol);
                double factor = array[row][referenceCol];
                for (int col = referenceCol; col < width; col ++) {
                    array[row][col] = array[row][col] - factor * array[referenceRow][col];
                    printArray(array);
                    System.out.println();
                }
            }
        referenceRow ++;
        referenceCol ++;
        }
        return new MatrixDouble(array, height, width);
    }
    
    public MatrixDouble truncatedMatrix(MatrixDouble m, int index) {
        // index is the column of the one we are excluding
        // limitation: only works for square matrices
        int length = m.height - 1;
        double[][] fill = new double[length][length];
        // we have created it, now fill it with the other values
        for (int r = 1; r < m.height; r++) {
            int addCol = 0;
            for (int c = 0; c < m.height; c++) {
                if (c == index) {
                    // skip over
                    // the for loop will do this for us
                } else {
                    fill[r - 1][addCol] = m.mat[r][c];
                    addCol ++;
                }   
            }
        }
        return new MatrixDouble(fill, length, length);
    }
    
    public double Determinant() {
        if (this.height == 2) {
            return ((double)this.mat[0][0]*this.mat[1][1] - (double)this.mat[0][1]*this.mat[1][0]);
        }
        else {
            // iterate through columns in row 0
            double sum = 0;
            for (int i = 0; i < height; i++) {
                double num = mat[0][i];
                if (i % 2 == 0) {
                    sum = sum + (num * truncatedMatrix(this, i).Determinant());
                }
                else {
                    sum = sum + (-1 * num * truncatedMatrix(this, i).Determinant());
                }
            }
            return sum;
        }
    }
    
    public MatrixDouble multiply(MatrixDouble m2) {
        int h = this.height;
        int w = m2.width;
        //int limiting = Math.min(this.height, m2.height);
        int i = 0;
        int j = 0;
        int fillRow = 0;
        int fillCol = 0;
        double[][] fill = new double[h][w];
        while (i < h) {
            while (j < w) {
                int sum = 0;
                for (int k = 0; k < this.width; k++) {
                    sum += this.mat[i][k]*m2.mat[k][j];
                }
                fill[fillRow][fillCol] = sum;
                j ++;
                fillCol ++;
            }
            i ++;
            j = 0;
            fillCol = 0;
            if (h > 1) {
                fillRow ++;
            }
        }
        return new MatrixDouble(fill, w, h);
    }
    
    public String decode(String code) {
        // we need to use the width, somehow turn it into a 3x1 matrix
        String answer = "";
        int index = 0;
        Scanner scan = new Scanner(code);
        double[] nums = new double[width];
        while (index < code.length() && scan.hasNextInt()) {
            for (int j = 0; j < width; j++) {
                int n = scan.nextInt();
                nums[j] = n;
            }
            MatrixDouble set = new MatrixDouble(nums);
            MatrixDouble response = set.multiply(this);
            for (int k = 0; k < width; k ++) {
                answer += getLetter((int)response.mat[0][k]); //i cast this to an int whatever
            }
            index += 3;
        }
        return answer;
    }
    
    public void simplify(double[][] array) {
        // factor will be the smallest in the row so search for that first
        for (int row = 1; row < array.length; row ++) {
            // start searching through each row
            double factor = Double.MAX_VALUE;
            for (int i = 1; i < array[row].length; i ++) {
                double num = array[row][i];
                num = Math.abs(num);
                if (num < factor && num != 0) {
                    factor = array[row][i];
                }
            } // now we're done finding the factor if it exists
            factor = Math.abs(factor);
            for (int k = 0; k < array[row].length; k ++) {
                array[row][k] = array[row][k] / factor;
            }
        }
        // check if every [i][i] starts with a 1, if not make it so
        int limiting = Math.min(height, width);
        for (int i = 1 ; i < limiting; i ++) {
            if (array[i][i] != 1 && array[i][i] != 0) {
                double factor = array[i][i];
                for (int j = 0; j < width; j ++) {
                    array[i][j] = array[i][j] / factor;
                }
            }
        }
    }

    private String getLetter(int n) {
        return " " + (char) ('A' + n - 1);
    }
    public void printMat() {
        for (double[] r : mat) {
            for (double c : r) {
                System.out.print(c + " ");
            }
            System.out.println();
        }
    }
    
    public String toString() {
        String s = "";
        for (double[] r : mat) {
            for (double c : r) {
                s += c + " ";
            }
            s += "\n";
        }
        return s;
    }
    
    private void printArray(double[][] arr) {
        for (double[] r : arr) {
            for (double c : r) {
                System.out.print(c + " ");
            }
            System.out.println();
        }
    }
}
