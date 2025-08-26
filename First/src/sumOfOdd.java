public class sumOfOdd {
    public static void main(String[] args){
        int count=0;
        int sum=0;
        for(int i=2;i<100;i++){
            if(i%2!=0){
                count++;
                sum+=i;
            }
        }
        System.out.println("Number of odd numbers between 1 to 100 is "+count);
        System.out.println("Sum of odd numbers betweem 1 to 100 is "+sum);
    }
}
