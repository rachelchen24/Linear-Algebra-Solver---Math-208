/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.matrixfunctions;

import java.util.Scanner;

/**
 *
 * @author rache
 */
public class MatrixFunctions {

    public static void main(String[] args) {
        //findProduct();
        //findProduct();
        findDeterminant();
        findDeterminant();
        //decodeValues();
        //solveREF();
        
    }

    public static void findDeterminant() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter matrix: ");
        String matString = input.nextLine();
        Matrix mat = new Matrix(matString);
        System.out.println("det: " + mat.Determinant());
        mat.printMat();
    }
    
    public static void findProduct() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter matrix A: ");
        String str = input.nextLine();
        Matrix mat1 = new Matrix(str);
        System.out.println("Enter matrix B: ");
        str = input.nextLine();
        Matrix mat2 = new Matrix(str);
        Matrix prod = mat1.multiply(mat2);
        prod.printMat();
    }
    
    public static void decodeValues() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter decoding matrix: ");
        String str = input.nextLine();
        Matrix decoder = new Matrix(str);
        System.out.println("Enter code: ");
        String code = input.nextLine();
        String answer = decoder.decode(code);
        System.out.println(answer);
    }
    
    public static void solveREF() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter matrix: ");
        String str = input.nextLine();
        Matrix matr = new Matrix(str);
        Matrix answer = matr.gaussianElimination();
        System.out.println(answer);
    }
    
    public static void solveRREF() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter matrix: ");
        String str = input.nextLine();
        Matrix matr = new Matrix(str);
        Matrix answer = matr.gaussJordanElimination();
        System.out.println(answer);
    }
}