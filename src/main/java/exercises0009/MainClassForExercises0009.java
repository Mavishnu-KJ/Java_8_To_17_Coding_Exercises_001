package exercises0009;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MainClassForExercises0009 {

    public static int[][] mergeOverlap(int[][] intervals2DArray){

        //Edge cases
        if(intervals2DArray == null || intervals2DArray.length <= 1){
            return intervals2DArray;
        }

        //int[][] intervals2DArray = {{1,3}, {2,6}, {8,10}, {15,18}, {9,11}};

        //Sort from starting
        Arrays.sort(intervals2DArray, (a,b) -> Integer.compare(a[0], b[0]));

        //Merge overlap logic
        List<int[]> listOf1DResultArray = new ArrayList<>();

        int[] current1DArray = intervals2DArray[0];

        for(int i=1; i< intervals2DArray.length; i++){

            //next1DArray
            int[] next1DArray = intervals2DArray[i];

            //If the current1DArray end overlaps with next1DArray
            if(current1DArray[1] >= next1DArray[0]){
                current1DArray[1] = Math.max(current1DArray[1], next1DArray[1]);
            }else{
                listOf1DResultArray.add(current1DArray);
                current1DArray = next1DArray;
            }



        }

        //Add the last current1DArray in the list
        listOf1DResultArray.add(current1DArray);

        //Convert List of 1D Array into 2D Array and then return
        return listOf1DResultArray.toArray(new int[listOf1DResultArray.size()][]);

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
                .filter(Objects::nonNull)
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.maxBy(Comparator.comparingDouble(Employee::salary))
                )).entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue().orElse(null)
                ));

        System.out.println("=".repeat(50));
        System.out.println("Highest paid employee");
        highestPaidEmployeeMap.forEach((dept, emp) -> {
            System.out.println(dept+" - "+emp);
        });

        //Highest paid employee using Collectors.reducing
        Map<String, Employee> highestPaidEmployeeMap1 = employeeList.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.reducing((e1, e2) -> e1.salary() > e2.salary() ? e1 : e2)
                )).entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue().orElse(null)
                ));

        System.out.println("=".repeat(50));
        System.out.println("Highest paid employee using Collectors.reducing");
        highestPaidEmployeeMap1.forEach((dept, emp) -> {
            System.out.println(dept+" - "+emp);
        });

        //Second highest paid employee
        Map<String, Employee> secondHighestPaidEmployee = employeeList.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> {
                                    if(list.size() < 2){
                                        return null;
                                    }

                                    list.sort((e1, e2) -> Double.compare(e2.salary(), e1.salary()));
                                    return list.get(1);

                                }
                        )
                ));

        System.out.println("=".repeat(50));
        System.out.println("Second highest paid employee using Collectors.reducing");
        secondHighestPaidEmployee.forEach((dept, emp) -> {
            System.out.println(dept+" - "+emp);
        });

        /*
        02. Frequency Count: Given a string, find the frequency of each character,
        and filter out the top 3 most frequent elements using Streams.

            => Using Set
            => Using Map (Show with frequency)
        */

        String str = "aaabbbbbbcccdddd";

        //Using Set
        Set<Character> top3MostFrequentElementSet = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        c -> c,
                        Collectors.counting()
                )).entrySet().stream()
                .sorted((e1, e2) -> Long.compare(e2.getValue(), e1.getValue()))
                .limit(3)
                .map(entry -> entry.getKey())
                .collect(Collectors.toCollection(
                        LinkedHashSet::new
                ));

        System.out.println("=".repeat(50));
        System.out.println("Top 3 most frequent element using Set");
        top3MostFrequentElementSet.forEach(element -> {
            System.out.println(element);
        });

        //Using Map (Show with frequency)
        Map<Character, Integer> top3MostFrequentElementMap = str.chars()
                .mapToObj(c -> (char) c )
                .collect(Collectors.groupingBy(
                        c -> c,
                        Collectors.counting()
                )).entrySet().stream()
                .sorted((e1, e2) -> Long.compare(e2.getValue(), e1.getValue()))
                .limit(3)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue().intValue(),
                        (existing, duplicate) -> existing,
                        LinkedHashMap::new
                ));

        System.out.println("=".repeat(50));
        System.out.println("Top 3 most frequent element using Map (show with frequency) ");
        top3MostFrequentElementMap.forEach((c, freq) -> {
            System.out.println(c+" repeated "+freq+" times");
        });

        /*
        03. Frequency Count: Given a list of words, find the frequency of each word,
        and filter out the top 3 most frequent elements using Streams.
        */

        List<String> wordList = Arrays.asList(
                "banana", "banana", "apple", "orange", "banana",
                "banana", "orange", "banana", "apple", "orange"
        );

        Map<String, Integer> top3MostFrequentWordMap = wordList.stream()
                .filter(s -> s!=null && !s.isBlank())
                .collect(Collectors.groupingBy(
                        s -> s,
                        Collectors.counting()
                )).entrySet().stream()
                .sorted((e1, e2) -> Long.compare(e2.getValue(), e1.getValue()))
                .limit(3)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue().intValue(),
                        (existing, duplicate) -> existing,
                        LinkedHashMap::new
                ));

        System.out.println("=".repeat(50));
        System.out.println("Top 3 most frequent word using Map (show with frequency) ");
        top3MostFrequentWordMap.forEach((word, freq) -> {
            System.out.println(word+" repeated "+freq+" times");
        });

        /*
        04. Flattening Nested Collections: Given a list of Order objects,
        where each order contains a list of Item objects, extract a distinct,
        sorted list of all item names desc across all orders using flatMap.
        */

        List<Order> orderList = List.of(
                new Order(List.of(new Item("Keyboard"), new Item("Mouse"))),
                new Order(List.of(new Item("Laptop"), new Item("Bag"))),
                new Order(List.of(new Item("Keyboard"), new Item("Mobile"))),
                new Order(List.of(new Item("Tab"), new Item("Mouse"))),
                new Order(List.of(new Item("Pen")))
        );

        Set<String> distinctItemNamesListSortedDescSet = orderList.stream()
                .flatMap(order -> order.itemList().stream())
                .map(item -> item.itemName())
                .collect(Collectors.toCollection(
                        () -> new TreeSet<>(Collections.reverseOrder())
                ));

        System.out.println("distinctItemNamesListSortedDescSet : "+distinctItemNamesListSortedDescSet);

        /*
        05. Partitioning Data: Given a list of transactions,
        partition them into two groups (e.g., transactions above ₹50,000 and below) and
        calculate the average transaction amount for each group simultaneously.
        */

        List<Transaction> transactionList = List.of(
                new Transaction("10", 80000.0),
                new Transaction("18", 60000.0),
                new Transaction("7", 70000.0),
                new Transaction("3", 40000.0),
                new Transaction("1", 45000.0),
                new Transaction("15", 20000.0)
        );

        Map<Boolean, Double> partitionedByTheCutOffMap = transactionList.stream()
                .collect(Collectors.partitioningBy(
                        transaction -> transaction.amount() > 50000,
                        Collectors.averagingDouble(Transaction::amount)
                ));

        System.out.println("Average transaction amount above 50000 is "+partitionedByTheCutOffMap.get(true));
        System.out.println("Average transaction amount below 50000 is "+partitionedByTheCutOffMap.get(false));

        /*
        06. Custom String Joining: Given a list of strings, filter out empty strings, convert them to uppercase,
        and join them with a comma separator enclosed in square brackets like [A, B, C].
        */

        List<String> stringList = Arrays.asList(
                "Sachin", "Shewag", "Gambhir", "Virat", "", "Yuvraj", null, "Dhoni", "   ", "Raina"
        );

        String customJoinedString = stringList.stream()
                .filter(s -> s!=null && !s.isBlank())
                .map(String::toUpperCase)
                .collect(Collectors.joining(",","[","]"));

        System.out.println("customJoinedString : "+customJoinedString);

        /*
        07. Data Aggregation: Given a collection of complex Employee,
        use Streams to sort them dynamically by department name desc first, and then by salary ascending.
        */

        Map<String, List<Employee>> employeeSortByDepartmentNameDescSalaryAscMap = employeeList.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        () -> new TreeMap<>(Collections.reverseOrder()),
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> {
                                    if(list.isEmpty()){
                                        return null;
                                    }

                                    //list.sort((e1, e2) -> Double.compare(e1.salary(), e2.salary()));
                                    return list;

                                }
                        )
                ));

        System.out.println("employeeSortByDepartmentNameDescSalaryAscMap : "+employeeSortByDepartmentNameDescSalaryAscMap);


        /*
        08. Find the number which is repeated the same number of times.
        Given List : [12,13,2,2,3,5,4,4,4,4], Can you guess the output?
        Output {2,4}
        */

        List<Integer> integerList = List.of(12,13,2,2,3,5,4,4,4,4);

        List<Integer> outputList = integerList.stream()
                .collect(Collectors.groupingBy(
                        num -> num,
                        LinkedHashMap::new,
                        Collectors.counting()
                )).entrySet().stream()
                .filter(entry -> entry.getKey() == entry.getValue().intValue())
                .map(entry -> entry.getKey())
                .toList();

        System.out.println("outputList : "+outputList);

        /*
        09. Return the consecutive two numbers 2 peer. Output will be List<List>.
        Given list [1,2,4,5,7,8,9], Output {{1,2}, {4,5}, {7,8}, {8,9}}
        */

        List<Integer> integerList1 = List.of(1,2,4,5,7,8,9);

        List<List<Integer>> outputList1 = IntStream.range(0, integerList1.size()-1)
                .filter(i -> integerList1.get(i+1).equals(integerList1.get(i)+1))
                .mapToObj(i -> List.of(integerList1.get(i), integerList1.get(i+1)))
                .toList();

        System.out.println("outputList1 : "+outputList1);

        /*
        10. Print non-repeating first character. Consider any String. your wish.
        */

        String s1 = "aabbcddxxyyza";

        Character nonRepeatingFirstCharacter = s1.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        c -> c,
                        LinkedHashMap::new,
                        Collectors.counting()
                )).entrySet().stream()
                .filter(entry -> entry.getValue() == 1)
                .map(entry -> entry.getKey())
                .findFirst()
                .orElse(null);

        System.out.println("nonRepeatingFirstCharacter : "+nonRepeatingFirstCharacter);

        /*
        11. Binary Grouping: Take a number in binary form and count the groups of isolated 0s individually before a 1 appears.
        (e.g., Input: 0011000 → Output: groups of size 2 and 3).

        Note : Time Complexity Explanation:
                O(n) — String split and stream operations process each character linearly.
                Space Complexity Explanation:
                O(n) — For storing the resulting list of group sizes.
        */

        String binaryNumber = "0011000";

        List<Integer> zeroGroupsIntegerList = Arrays.stream(binaryNumber.split("1+"))
                .map(String::length)
                .toList();

        System.out.println("zeroGroupsIntegerList : "+zeroGroupsIntegerList);

        /*
        12. Merge Overlapping Intervals: Given a collection of intervals (e.g., [1,3], [2,6], [8,10]),
        merge all overlapping intervals to output [1,6], [8,10]. (Tests sorting and custom collection logic).
        */

        int[][] intervals2DArray = {{1,3}, {2,6}, {8,10}, {15,18}, {9,11}};

        int[][] result2DArray = mergeOverlap(intervals2DArray);

        System.out.println("result2DArray : "+Arrays.deepToString(result2DArray));
        //Time Complexity : O(n log n), Space Complexity : O(n)



        //For practice purpose : These are created for ready to use. In actual interview, you need to create - START























        //For practice purpose : These are created for ready to use. In actual interview, you need to create - END

        //Start Coding from here


    }

}
