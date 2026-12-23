
 import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Stream;
 class  ArrayDefine{

    ArrayDefine(){
      System.out.println("constructor");   
    }

     List<Integer> list = new ArrayList<Integer>(Arrays.asList(1, 24, 40, 23));
    List<Integer> list1 = List.of(10, 20, 30, 40);  
    
    
        void streamLine1(){
       List<Integer> result = list1.stream()
                                .filter(a -> a > 20)
                                .toList();
                                 System.out.println(result);
        }

        void streamLine(){
            // Stream stream= new Stream();
            Stream<Integer> stream = list.stream();

            System.out.println(stream);
        }
      void printList (){
     System.out.println(list);

      }

 }




public class NewArrayList {

    public static void main (String [] args){

        System.out.println("kkf");
        ArrayDefine obj1= new ArrayDefine();

        obj1.printList();
        obj1.streamLine();
        obj1.streamLine1();
    }

}
