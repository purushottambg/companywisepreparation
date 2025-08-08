package NonStopIO;

import java.util.Scanner;

public class MergeSortedArray{
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        System.out.print("Enter first array size and then elements:");
        int index1 = scan.nextInt();
        int[] arr1 = new int[index1];
        for (int i=0; i<index1; i++){
            arr1[i]=scan.nextInt();
        }

        System.out.print("Enter first array size and then elements:");
        index1 = scan.nextInt();
        int[] arr2 = new int[index1];
        for (int i=0; i<index1; i++){
            arr2[i]=scan.nextInt();
        }

        System.out.println("Merged Array is:");
        int [] finalArray = mergedArray(arr1, arr2);
        for (int i: finalArray){
            System.out.print(i+" ");
        }
    }

    public static int[] mergedArray(int[] arr1, int[] arr2){
        int len1 = arr1.length;
        int len2 = arr2.length;
        int len3 = (len1+len2);
        int[] finalArray = new int[len3];

        int lenItr = 0;
        int tempL1 = 0;
        int tempL2=0;
        while (tempL1<len1 && tempL2<len2){
            if(arr2[tempL2]>arr1[tempL1]){
                finalArray[lenItr]=arr1[tempL1];
                tempL1+=1;
            }else {
                finalArray[lenItr]=arr2[tempL2];
                tempL2+=1;
            }
            lenItr+=1;
        }
        while (tempL1<len1){
            finalArray[lenItr++]=arr1[tempL1++];
        }
        while (tempL2<len2){
            finalArray[lenItr++]=arr2[tempL2++];
        }

        return finalArray;
    }

}