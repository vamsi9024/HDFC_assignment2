public class ArrayTask {

    public void oneDArray()
    {
        int[] arr={78,90,67,82,85};
        System.out.print("Scores: ");
        int sum=0;
        int max=arr[0];
        int min=arr[0];
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            System.out.print(arr[i]+" ");
            if(max<arr[i]){
                max=arr[i];
            }
            if(min>arr[i]){
                min=arr[i];
            }
        }
        System.out.println();
        float avg=(float)sum/arr.length;
        System.out.println("Average: "+avg+" | Max: "+max+" | Min: "+min);
        System.out.println();
    }

    public void twoDArray(){
        int sum=0;
        int[][] arr={{1,2,3},{2,4,6},{3,6,9}};
        System.out.println("Multiplication Table: ");
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                System.out.println(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
    }

    public void sumArgs(String[] args){
        int sum=0;
        for(String arg:args){
            sum += Integer.parseInt(arg);
        }
        System.out.println("Sum from args: "+sum);
    }


    }





