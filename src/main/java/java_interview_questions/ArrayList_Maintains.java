package java_interview_questions;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.xwpf.extractor.XWPFWordExtractor;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.testng.annotations.Test;

import static java.util.Arrays.*;

public class ArrayList_Maintains {

	/*
	 * When to use ArrayList and LinkedList in Java
	 * 
	 * Array list use internally dynamic array. Dynamic array work based on index so
	 * it is fast for search operation. ArrayList provides constant time for search
	 * operation, so it is better to use ArrayList if searching is more frequent
	 * operation than add and remove operation.
	 * 
	 * Linked list use internally double array. Double array perform add and remove
	 * operation very fast due to it will add and remove element in both directions
	 * forward and backed word direction. The LinkedList provides constant time for
	 * add and remove operations. So it is better to use LinkedList for
	 * manipulation. ArrayList is better to access data whereas LinkedList is better
	 * to manipulate data
	 * 
	 * A linked list is a collection of multiple nodes where each node stores a reference to a data, as well as a reference to 
	 * the next node of the list
	 */
	// @Test
	public void remove_Duplicate_elemnts_in_an_arraylist() {
		
		List<String> al = new ArrayList<String>();
		al.add("khaja");
		al.add("hussain");
		al.add("khaja");
		al.add("hussain");

		Set<String> s = new HashSet<String>(al);

		System.out.println(s);
	}

	// @Test  //Array: 2 4 3 5 7 8 2
	//       //Target: 7 print pair of digit and no duplicates in java
	public void print_pair_of_digit_and_no_duplicates() {
		//Array: 2 4 3 5 7 8 2
		//Target: 7
		int a[]={2, 4, 3, 5, 7, 8, 2};
		for(int i=1; i<a.length; i++)
		{
			for(int j=i+1; j<a.length; j++)
			{
				if(a[i]+a[j]==7)
				{
					System.out.println(a[i]+", "+a[j]);

				}
			}
		}
	}

	// @Test
	public void remove_Duplicate_sub_Strings_in_String() {
		public static String logDumpGetUnique () {

			// do not modify this variable or data
			String logDump =
					"name=John Trust, username=john3, email=john3@gmail.com, id=4344;"
							+ "name=Sarah Connor, username=sconnor, email=sconnor@gmail.com, id=1234;"
							+ "name=John Doe, username=john3, email=johndoe@gmail.com, id=5678";

			Set<String> seenUsernames = new HashSet<>();
			List<String> uniqueItems = new ArrayList<>();

			String rawItems[] = logDump.split(";");
			for (String rawItem : rawItems) {
				String trimmedItem = rawItem.trim();
				if (trimmedItem.isEmpty()) {
					continue;
				}

				String[] fields = trimmedItem.split(",");
				String username = null;
				List<String> filteredFields = new ArrayList<>();

				for (String field : fields) {

					String trimmedField = field.trim();
					String[] parts = trimmedField.split("=", 2);

					if (parts.length == 2) {
						String key = parts[0].trim();
						String value = parts[1].trim();

						if ("username".equals(key)) {
							username = value;
						}

						// Remove the id=<NUM> property and value
						if ("id".equals(key)) {
							continue;
						}
					}

					filteredFields.add(trimmedField);
				}

				// Keep only the first occurrence of each username
				if (username != null) {
					if (seenUsernames.contains(username)) {
						continue;
					}
					seenUsernames.add(username);
				}

				uniqueItems.add(String.join(", ", filteredFields));
			}

			return String.join(";", uniqueItems);
		}

		public static void main (String[]args){
			System.out.println(logDumpGetUnique());
		}

	}
	//input int[] {4, 5, 1, 4, 5, 4, 1} and get output:- 1,4 and arry empty o/p:- YES
	//int[] {6, 2, 2, 6, 5, 14, 14, 1} and get o/p;- 5,14,14,1

	//@Test
	public void print_output_based_on_above_input()
	{
		public static String ArrayCouples(int[] arr) {
		int n = arr.length;
		boolean[] matched = new boolean[n / 2];

		for (int i = 0; i < n / 2; i++) {
			int first = arr[2 * i];
			int second = arr[2 * i + 1];

			for (int j = 0; j < n / 2; j++) {
				if (i == j) {
					continue;
				}
				if (arr[2 * j] == second && arr[2 * j + 1] == first) {
					matched[i] = true;
					break;
				}
			}
		}

		List<String> unmatched = new ArrayList<>();
		for (int i = 0; i < n / 2; i++) {
			if (!matched[i]) {
				unmatched.add(String.valueOf(arr[2 * i]));
				unmatched.add(String.valueOf(arr[2 * i + 1]));
			}
		}

		if (unmatched.isEmpty()) {
			return "yes";
		}

		return String.join(",", unmatched);
	}


		public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println(ArrayCouples(new int[] {4, 5, 1, 4, 5, 4, 1})); // yes
		System.out.println(ArrayCouples(new int[] {6, 2, 2, 6, 5, 14, 14, 1})); // 5,14,14,1


	}
	}


		//@Test
	public void print_duplecate_strings_in_ArrayList1() {
		List<String> al = new ArrayList<>();
		al.add("hello");
		al.add("World");
		al.add("Khaja");
		al.add("World");
		al.add("Khaja");
		al.add("Hussain");

		Set<String> uniq=new HashSet<>();
		Set<String> duplicate=new HashSet<>();

		for(String s: al)
		{
			if(!uniq.add(s))
			{
				duplicate.add(s);
			}
		}

		for(String i: duplicate)
		{
			System.out.println(i+"-->"+Collections.frequency(al, i));
		}
	}
	//@Test not working properly
	public void print_duplecate_strings_in_ArrayList2() {
		String str="automationa";
		String s[]=str.split("");
		List<String> al = Arrays.asList(s);
		Set<String> unique= new HashSet<>();
		for(String a: al)
		{
			if(!unique.add(a))
			{
				System.out.println(a);
			}
		}
	}

	//@Test
	public void count_duplecate_strings_in_ArrayList() {
		
		ArrayList<String> al = new ArrayList<String>();
		al.add("khaja");
		al.add("hussain");
		al.add("khaja");
		al.add("poola");
		al.add("poola");

		HashSet<String> hs = new HashSet<String>(al);

		for (String s : hs) {
			System.out.println(Collections.frequency(al, s) + "-->" + s);
		}
	}
	
	//@Test
	public void read_word_documents() throws InvalidFormatException, IOException
	{
		 FileInputStream fis = new FileInputStream("C:\\Users\\khaja.h\\Desktop\\khajahussain.docx");
		   XWPFDocument xdoc = new XWPFDocument(OPCPackage.open(fis));
		   XWPFWordExtractor extractor = new XWPFWordExtractor(xdoc);
		   System.out.println(extractor.getText());
	}

	/*
	To convert decimal 12 to binary:
	12 ÷ 2 = 6, remainder 0
	6 ÷ 2 = 3, remainder 0
	3 ÷ 2 = 1, remainder 1
	1 ÷ 2 = 0, remainder 1

	Read the remainders from bottom to top:
	12₁₀ = 1100₂
	✅ Answer: 1100
	*/

	//@Test
	public void convert_decimal_to_binary()
	{
		int decimal = 12;
		StringBuilder binary = new StringBuilder();
		while(decimal>0)
		{
			int remainder = decimal%2;
			binary.append(remainder);
			decimal=decimal/2;
		}
		System.out.println(binary.reverse().toString());
	}

	//Test
	public static void BinaryToDecimal() {
		String binary = "1100";
		int decimal = Integer.parseInt(binary, 2);
		System.out.println("Decimal: " + decimal);
	}

	//@Test
	public void move_charecter_from_first_to_last()
	{
		String str = "Mahatma Gandhi";
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("Press Enter to shift:");
			sc.nextLine();

			str = Arrays.stream(str.split(" "))
					.map(Main::shiftDigit)
					.collect(Collectors.joining(" "));

			System.out.println(str);
		}

	}
	public static String shiftDigit(String str) {
		return str.substring(1) + str.substring(0, 1);
	}

	//print character only remove special characters and numarics
	//@Test
	public void print_only_characters_remove_remaining_method1() throws IOException
	{
		String str = "Wlcome@123#Java2026";
		String result=str.replaceAll("[^a-zA-Z]", "");
		System.out.println(result);
	}

	//@Test
	public void print_only_characters_remove_remaining_method2() throws IOException
	{
		String str = "Welcome@123#Java2026";

		//print only special character remove remaining
		//if(!Character.isLetterOrDigit(ch))

		//print only digit and remove remaining
		//if(Character.isDigit(ch))

		for(char ch: str.toCharArray())
		{
			if(Character.isLetter(ch))
			{
				System.out.print(ch);
			}
		}
	}

	//@Test
	public void print_only_characters_remove_remaining_method3() throws IOException
	{
		String str = "Welcome@123#Java2026";
		StringBuilder result= new StringBuilder();

		for(char ch: str.toCharArray())
		{
			if(Character.isLetter(ch))
			{
				result.append(ch);
			}
		}
		System.out.print(result);
	}
	
	//@Test
	public void Count_repeated_Words_in_word_documents() throws IOException {

		String line = "";

		List<String> words = new ArrayList<String>();

		// Opens file in read mode
		FileReader file = new FileReader(System.getProperty("user.dir") + "/src/test/source/khajahussain1.txt");
		BufferedReader br = new BufferedReader(file);

		// Reads each line
		while ((line = br.readLine()) != null) {
			String str[] = line.toLowerCase().split(" ");

			for (String s : str) {
				words.add(s);
			}
		}

		Set<String> hs = new HashSet<String>(words);

		for (String s : hs) {
			System.out.println(Collections.frequency(words, s) + "-->" + s);
		}
		br.close();
	}

	// @Test
	public void BufferedReader() throws IOException {
	String line = "";
	Map<String, Integer> hm = new HashMap<>();
	BufferedReader br=new BufferedReader(new FileReader("file path"));
	while((line = br.readLine())!=null)
	{
		String a[]=line.split(" ");
		for(String s: a)
		{
			hm.put(s, hm.getOrDefault(s, 0) + 1);
		}
	}

	for(Map.Entry<String, Integer> entry: hm.entrySet())
	{
		System.out.println(entry);
	}
	br.close();
	}


	// @Test
	public void reverse_an_ArrayList() {
		
		List<Integer> al = new ArrayList<Integer>();
		al.add(10);
		al.add(20);
		al.add(30);
		
		Iterator<Integer> it = al.iterator();

		Collections.reverse(al);
		List<Integer> rev = new ArrayList<Integer>();
		
		while (it.hasNext()) {
			
			//System.out.println(it.next());
			rev.add(it.next());
		}
		System.out.println(rev);
		
		

	}
	
	//@Test
	public void count_no_of_duplicate_charectors_or_words_in_String_method1() {

		String s = "khajahussain";
		
		ArrayList<String> words= new ArrayList<String>();
		
		String str[]=s.split("");
		
		for(String st : str)
		{
			words.add(st);
			
		}
		
		Set<String> hs = new HashSet<String>(words);

		for (String ss : hs) {
			System.out.println(Collections.frequency(words, ss) + "-->" + ss);
		}
	}

	//@Test
	public void count_no_of_duplicate_charectors_or_words_in_String_method2() {
		String s = "khajahussain";

		//String str[] = s.split("");
		int dis = 0;

		for (int i = 0; i < s.length(); i++) {
			for (int j = 0; j < s.length(); j++) {
				if (s.charAt(i) == s.charAt(j)) {
					dis++;
				}

			}

			System.out.println(s.charAt(i) + " -->" + dis);
			String d = Character.toString(s.charAt(i)).trim();
			 //String d= String.valueOf(s.charAt(i)).trim();
			s = s.replaceAll(d, "");
			dis = 0;
		}

	}
	
	@Test
	public void count_no_of_duplicate_words_in_String() {
		
		String s = "khajahussain";
		
		//String s = "Welcome to Java khaja hussain Session Session khaja Session khaja hussain";

		String[] a = s.split(""); 
		
		int dis = 1; 

		for (int i = 0; i < a.length; i++) 
		{
			for (int j = i + 1; j < a.length; j++) 
			{

				if (a[i].equals(a[j])) // Checking for both strings are equal
				{
					//dis++;
					 dis = dis + 1; // if equal increment the count
					a[j] = "0"; // Replace repeated words by zero
				}
			}
			if (a[i] != "0") {
		      System.out.println(a[i] + "-->" + dis); // Printing the word along with count
			dis = 1;
			}

		}
	}
		


}
