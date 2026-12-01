import java.util.Scanner;
public class A4{
	public static void main(String[] args) {
		Scanner data = new Scanner(System.in);
		int numDataPoints = Integer.parseInt(data.nextLine());
		int[] birthYear = new int[numDataPoints];
		int[] phoneNumber = new int[numDataPoints];
		double[] salary = new double[numDataPoints];
		
		System.out.println("begin: " + numDataPoints);
		readData(data, birthYear, phoneNumber, salary, numDataPoints);
		System.out.println("Done");
		drawHistogram(birthYear);
		drawScatterPlot(salary);
	}

	public static void readData(Scanner data, int[] birthYear, int[] phoneNumber, double[] salary, int numDataPoints) {
		String currLine = data.nextLine();
		int secondDelimPos = currLine.indexOf(" ", currLine.indexOf(" ") + 1) + 1;
		int firstDelimPos = currLine.indexOf(" ") + 1;

		for (int i = 0; i < numDataPoints; i++) {
			birthYear[i] = Integer.parseInt(currLine.substring(0, currLine.indexOf("-")));
			phoneNumber[i] = Integer.parseInt(currLine.substring(firstDelimPos, secondDelimPos - 1));
			salary[i] = Double.parseDouble(currLine.substring(secondDelimPos, currLine.length()));
			System.out.println("Salary[ "+ salary[i] +"] index  [ " +i+"] ");
			if (data.hasNextLine())
				currLine = data.nextLine();
		}
		data.close();
	}

	public static int [] SortByBirthYear(int [] birthYear){
		int swap = 0;
		for(int l=0; l<birthYear.length;l++){
		
			for(int j=0,k=0; j<birthYear.length;j++,k++){
				
				if(k<birthYear.length && birthYear[j]>birthYear[k]){
					swap = birthYear[j];
					birthYear[j]= birthYear[k];
					birthYear[k]= swap;	
				}
			}
			//System.out.println(birthYear[j]);
			//freq[j][0] = birthYear[j];
		}
		return birthYear;
	}

	public static void printIntArray(int [] array){
		for(int i =0; i< array.length;i++){
			System.out.println("Array value: " + array[i]);
			//Anropa denna metod för att se.	
		}
	}
	public static int[][] getBirthYearFreq(int[] birthYear){
		int[][] freq = new int[birthYear.length][2];
		System.out.println("Length: "+ birthYear.length);
		//int counter =0;
		
		birthYear = SortByBirthYear(birthYear);


		//int [] tempArray = new int [birthYear.length];
		int temp = 0;

		for(int row = 0; row<freq.length;row++){
			//temp = freq[row][colum];

			for(int colum = 0,k=1; colum<freq[row].length-1;colum++){
				temp = freq[row][k];
				if(temp == freq[row][0]){
					System.out.println("Entered if statement:");
					freq[row][1]+=1;
					System.out.println("Year: "+freq[row][0]+" Frequency: "+freq[row][1]);
				}

				System.out.println("Value from int[] birthYear: [ "+row+" ] [ "+colum +" ] = "+freq[row][colum]);
			}
			//System.out.println("New row: ");
		}

		//int colum = 0;
		/*
		for(int row = 0; row<freq.length;row++){
			//temp = freq[row][colum];

			for(int colum = 0; colum<freq[row].length-1;colum++){
				temp = freq[row][colum];
				if(temp == freq[row][colum]){
					freq[row][1]++;
				}

				System.out.println("Value from int[] birthYear: [ "+row+" ] [ "+colum +" ] = "+freq[row][colum]);
			}
			System.out.println("New row: ");
		}	
		*/
		// Your code here

	
				
		return freq;
	}
	
	public static void drawHistogram(int[] birthYear){
		StdDraw.setXscale(0,100);
    	StdDraw.setYscale(0,100);
		StdDraw.show();

		int[][] freq = getBirthYearFreq(birthYear);
		int x = 5;
		
		// Your code here

	}

	public static void drawScatterPlot(double [] salary){
		int min = (int) NumericalArrays.min(salary);
		int max = (int) NumericalArrays.max(salary);
		int padding = 10000;
		StdDraw.setXscale(min-padding,max+padding);
    	StdDraw.setYscale(min-padding,max+padding);
		StdDraw.show();
		
		// Your code here

		StdDraw.setPenColor(StdDraw.RED);
		StdDraw.filledRectangle(min, NumericalArrays.average(salary), max, 100);
		StdDraw.setPenColor(StdDraw.BLACK);
		StdDraw.filledRectangle(min, NumericalArrays.median(salary), max, 100);

	}
}
