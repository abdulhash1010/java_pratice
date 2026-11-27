public class arry {
    public static void main(String[] args) {
         
        /*int [] marks =  new int[5];
        marks[0]= 89;
        marks[1]= 90;
        marks[2]= 78;
        marks[3]= 67;
        marks[4]= 79;
         

        System.out.println(marks[4]);*/


        // int [] marks = {89 ,90 ,89 , 78 , 67};
       // System.out.println(marks.length);
        //System.out.println(marks[3]);

          int [] marks = {89 ,90 ,89 , 78 , 67};
        //  for(int i=0; i<marks.length;i++ ){
        //     System.out.println(marks[i]);
        //  }


        for (int element : marks){
            System.out.println(element);
        }
    }
}
