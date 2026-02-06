package Patterns;

public class PatternGeneratorImpl implements PatternGenerator{

    @Override
    public void square(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    @Override
    public void triangle(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i+1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    @Override
    public void triangleHorizontalNumber(int n) {
        for (int i = 1; i < n+1; i++) {
            for (int j = 1; j < i+1; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
    @Override
    public void triangleVerticalNumber(int n) {
        for (int i = 1; i < n+1; i++) {
            for (int j = 1; j < i+1; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }
    @Override
    public void reverseTriangle(int n) {
        for (int i = n; i>0;i--) {
            for (int j = 0;j<i;j++) {
                System.out.print(j+1);
            }
            System.out.println();
        }
    }
    @Override
    public void properTriangle(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n-i; j++) {
                System.out.print(" ");
            }
            for (int j = n; j >= n-i; j--) {
                System.out.print("*");
            }
            for (int j = 0; j<i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    @Override
    public void reverseProperTriangle(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < n-i; j++) {
                System.out.print("*");
            }

            for (int j = 1; j<n-i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    @Override
    public void full2in1Triangle(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n-i; j++) {
                System.out.print(" ");
            }
            for (int j = n; j >= n-i; j--) {
                System.out.print("*");
            }
            for (int j = 0; j<i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i+1; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < n-i; j++) {
                System.out.print("*");
            }

            for (int j = 1; j<n-i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    @Override
    public void full2in1HorizontalTriangle(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j<i+1 ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (int i = 1; i < n; i++) {
            for (int j = n; j >i; j--) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    @Override
    public void rightAngleTriangle(int n){
        for(int i=1; i<=n;i++){
            for(int j=1;j<=i;j++){
                if(i%2==0){
                    if(j%2==0) System.out.print(1);
                    else System.out.print(0);
                } else{
                    if(j%2==0) System.out.print(0);
                    else System.out.print(1);
                }
            }
            System.out.println();
        }
    }
    @Override
    public void pyramidNumbers(int n){
        for (int i = 1; i <=n; i++) {
            for (int j = 1; j <=i; j++) {
                System.out.print(j);
            }
            for (int j = i; j <n; j++) {
                System.out.print("  ");
            }
            for (int j = i; j >=1; j--) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
    @Override
    public void contiNumberPyramid(int n){
        int count=1;
        for (int i=1; i<=n;i++){
            for (int j = 1; j <=i; j++) {
                System.out.print(count++ +" ");
            }
            System.out.println();
        }
    }
    @Override
    public void alphabetPyramid(int n){
        for (int i=1; i<=n;i++){
            for (int j=65;j<65+i;j++){
                System.out.print((char) j + " ");
            }
            System.out.println();
        }
    }
    @Override
    public void reverseAlphabetPyramid(int n){
        for (int i=n; i>=1;i--){
            for (int j=65;j<65+i;j++){
                System.out.print((char) j + " ");
            }
            System.out.println();
        }
    }
    @Override
    public void squareStar(int n){
        for(int i=0; i<n;i++){
            if(i==0 || i==n-1){
                for (int j=0;j<n;j++){
                    System.out.print('*');
                }
            } else{
                for (int j=0;j<n;j++){
                    if(j==0 || j==n-1)
                        System.out.print('*');
                    else System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    @Override
    public void multiTriangle(int n){
        for(int i=0;i<n;i++){
            for (int j = n; j >i; j--) {
                System.out.print('*');
            }
            for (int j = 0;j<i;j++){
                System.out.print("  ");
            }
            for (int j =n; j >i; j--) {
                System.out.print('*');
            }
            System.out.println();
        }
        for(int i=0;i<n;i++){
            for (int j = 0; j <=i; j++) {
                System.out.print('*');
            }
            for (int j = i;j<n-1;j++){
                System.out.print("  ");
            }
            for (int j =0; j <i+1; j++) {
                System.out.print('*');
            }
            System.out.println();
        }
    }
}
