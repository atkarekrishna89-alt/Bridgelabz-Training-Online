public class RepeatingElement {
    public static void main(String [] args){
        int [] arr= {4, 7, 2, 7, 9, 2, 5};

        boolean [] visited = new boolean[10];

        for( int i=0;i<arr.length;i++){

            if(visited[arr[i]]){
                System.out.print("First Repeat found: "+arr[i]+" (at position: "+(i+1)+" )");
                break;
            }else{
                visited[arr[i]]=true;
            }


        }
    }
}