package Arrays_examples;

public class ArrayPractice {
    public static void main(String[] args) {
        int a[] ={12,32,32,45,121,5,55,14,67,87};

        for(int i= 0;i< a.length;i++){
            System.out.print( " " +a[i] );
        }
        System.out.println();

        //find Max Number
        int max= a[0];
        for(int j=0;j<a.length;j++){
            if(a[j]>max){
                max=a[j];
            }
        }
        System.out.println("Max Number is "+max);

    //Find Minimum Number
        int min=a[0];
        for(int k =0;k<a.length;k++){
            if(a[k]<min){
                min=a[k];
            }
        }
        System.out.println("Minimum Number is" + min);


    // Count even o
    }
}
