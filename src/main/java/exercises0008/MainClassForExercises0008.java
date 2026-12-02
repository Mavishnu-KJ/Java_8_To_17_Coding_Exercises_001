package exercises0008;

import java.util.*;
import java.util.stream.Collectors;

public class MainClassForExercises0008 {

    public static int[][] mergeOverlap(int[][] intervals2DArray){

        //Edge cases
        if(intervals2DArray == null || intervals2DArray.length <=1){
            return intervals2DArray;
        }

        //Sort the intervals2DArray from start
        Arrays.sort(intervals2DArray, (a,b) -> Integer.compare(a[0], b[0]));

        //Overlap logic
        List<int[]> listOfInteger1DArray = new ArrayList<>();

        int[] current1DArray = intervals2DArray[0];

        //int[][] intervals2DArray = {{1,3}, {2,6}, {8,10}, {15,18}, {9,11}};

        for(int i=1; i<intervals2DArray.length; i++){

            //next1DArray
            int[] next1DArray = intervals2DArray[i];

            //if current1DArray end overlaps with next1DArray
            if(current1DArray[1] >= next1DArray[0]){
                current1DArray[1] = Math.max(current1DArray[1], next1DArray[1]);
            }else{
                listOfInteger1DArray.add(current1DArray);
                current1DArray = next1DArray;
            }

        }

        //Add the last current1DArray in the list
        listOfInteger1DArray.add(current1DArray);

        //Convert the listOf1DArray into 2DArray and then return
        return listOfInteger1DArray.toArray(new int [listOfInteger1DArray.size()][]);

    }

    //For practice purpose : These are created for ready to use. In actual interview, you need to create - START
    public static record Employee(
            int id,
            String name,
            String department,
            Double salary
    ){

    }

    public static record Item(
            String itemName
    ){

    }

    public static record Order(
            List<Item> itemList
    ){

    }

    public static record Transaction(
            String transactionId,
            Double amount
    ){

    }
    //For practice purpose : These are created for ready to use. In actual interview, you need to create - END

    //Template class
    public static void main(String[] args){

        /*
        01. Group and Aggregate Data: Given a list of Employee objects (with fields: id, name, department, salary),
        write a stream pipeline to find the highest-paid employee in each department.

            => Highest paid employee
            => Highest paid employee using Collectors.reducing
            => Second highest paid employee
        */

        List<Employee> employeeList = Arrays.asList(
                new Employee(7, "Dhoni", "WK Plus Batting", 777777.0),
                new Employee(10, "Sachin", "Cricket", 888888.0),
                new Employee(18, "Virat Kohli", "Batting", 666666.0),
                new Employee(7, "Dhawan", "Batting", 444444.0),
                new Employee(7, "Yuvraj", "All Rounder", 777777.0),
                new Employee(7, "KL Rahul", "WK Plus Batting", 555555.0),
                new Employee(7, "Jadeja", "All Rounder", 444444.0)
        );

        //Highest paid employee
        Map<String, Employee> highestPaidEmployeeMap = employeeList.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.maxBy(Comparator.comparingDouble(Employee::salary))
                )).entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue().orElse(null)
                ));

        System.out.println("=".repeat(50));
        System.out.println("Highest paid employee department wise : ");
        highestPaidEmployeeMap.forEach((dept, emp) -> {
            System.out.println(dept+" - "+emp);
        });

        //


        /*
        02. Frequency Count: Given a string, find the frequency of each character,
        and filter out the top 3 most frequent elements using Streams.

            => Using Set
            => Using Map (Show with frequency)

        03. Frequency Count: Given a list of words, find the frequency of each word,
        and filter out the top 3 most frequent elements using Streams.

        04. Flattening Nested Collections: Given a list of Order objects,
        where each order contains a list of Item objects, extract a distinct,
        sorted list of all item names across all orders using flatMap.

        05. Partitioning Data: Given a list of transactions,
        partition them into two groups (e.g., transactions above ₹50,000 and below) and
        calculate the average transaction amount for each group simultaneously.

        06. Custom String Joining: Given a list of strings, filter out empty strings, convert them to uppercase,
        and join them with a comma separator enclosed in square brackets like [A, B, C].

        07. Data Aggregation: Given a collection of complex Employee,
        use Streams to sort them dynamically by department name first, and then by salary descending.

        08. Find the number which is repeated the same number of times.
        Given List : [12,13,2,2,3,5,4,4,4,4], Can you guess the output?
        Output {2,4}

        09. Return the consecutive two numbers 2 peer. Output will be List<List>.
        Given list [1,2,4,5,7,8,9], Output {{1,2}, {4,5}, {7,8}, {8,9}}

        10. Print non-repeating first character. Consider any String. your wish.

        11. Binary Grouping: Take a number in binary form and count the groups of isolated 0s individually before a 1 appears.
        (e.g., Input: 0011000 → Output: groups of size 2 and 3).

        Note : Time Complexity Explanation:
                O(n) — String split and stream operations process each character linearly.
                Space Complexity Explanation:
                O(n) — For storing the resulting list of group sizes.

        12. Merge Overlapping Intervals: Given a collection of intervals (e.g., [1,3], [2,6], [8,10]),
        merge all overlapping intervals to output [1,6], [8,10]. (Tests sorting and custom collection logic).
*/
        //For practice purpose : These are created for ready to use. In actual interview, you need to create - START



        String str = "aaabbbbbbcccdddd";

        List<String> wordList = Arrays.asList(
                "banana", "banana", "apple", "orange", "banana",
                "banana", "orange", "banana", "apple", "orange"
        );

        List<Order> orderList = List.of(
                new Order(List.of(new Item("Keyboard"), new Item("Mouse"))),
                new Order(List.of(new Item("Laptop"), new Item("Bag"))),
                new Order(List.of(new Item("Keyboard"), new Item("Mobile"))),
                new Order(List.of(new Item("Tab"), new Item("Mouse"))),
                new Order(List.of(new Item("Pen")))
        );

        List<Transaction> transactionList = List.of(
                new Transaction("10", 80000.0),
                new Transaction("18", 60000.0),
                new Transaction("7", 70000.0),
                new Transaction("3", 40000.0),
                new Transaction("1", 45000.0),
                new Transaction("15", 20000.0)
        );

        List<String> stringList = Arrays.asList(
                "Sachin", "Shewag", "Gambhir", "Virat", "", "Yuvraj", null, "Dhoni", "   ", "Raina"
        );

        List<Integer> integerList = List.of(12,13,2,2,3,5,4,4,4,4);

        List<Integer> integerList1 = List.of(1,2,4,5,7,8,9);

        String s1 = "aabbcddxxyyza";

        String binaryNumber = "0011000";

        int[][] intervals2DArray = {{1,3}, {2,6}, {8,10}, {15,18}, {9,11}};
        int[][] merged2DArray = mergeOverlap(intervals2DArray);
        System.out.println("merged2DArray : "+Arrays.deepToString(merged2DArray));
        //For practice purpose : These are created for ready to use. In actual interview, you need to create - END

        //Start Coding from here


    }

}
