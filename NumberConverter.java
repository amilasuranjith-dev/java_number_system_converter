import java.util.*;
class NumberConverter{
	//---isValidDecimalNumber
	public static boolean isValidDecimalNumber(String strNum){
		for(int i=0; i<strNum.length(); i++){
			if(!(strNum.charAt(i)>=48 && strNum.charAt(i)<=57)){
				return false;
			}
		}
		return true;		
	}
	
	//---isValidBinaryNumber
	public static boolean isValidBinaryNumber(String binaryString){
		for(int i=0; i<binaryString.length(); i++){
			if(!(binaryString.charAt(i)=='0' || binaryString.charAt(i)=='1')){
				return false;
			}
		}
		return true;
	}
	
	//---isValidOctalNumber
	public static boolean isValidOctalNumber(String octalSring){
		for(int i=0; i<octalSring.length(); i++){
			if(!(octalSring.charAt(i)>=48 && octalSring.charAt(i)<=55)){
				return false;
			}
		}
		return true;
	}
	
	//---isValidHexadecimalNumber
	public static boolean isValidHexadecimalNumber(String hexadecimalStr){
		for(int i=0; i<hexadecimalStr.length(); i++){
			char ch = hexadecimalStr.charAt(i);
			if(!((ch>=48&&ch<=57)||(ch>=65&&ch<=70)||(ch>=97&&ch<=102))){
				return false;						
			}
		}
		return true;
	}
	
	//---decimalStringToDecimal (DecimalString --> Decimal)
	public static int decimalStringToDecimal(String strNum){
		int decimalNum = Integer.parseInt(strNum);
		return decimalNum;
	}
	
	//---binaryStringToDecimal (BinaryString --> Decimal)
	public static int binaryStringToDecimal(String binaryString){
		int dec=0;
		for(int i=binaryString.length()-1,j=0; i>=0; i--,j++){
			int num = binaryString.charAt(i)-48;
			dec += Math.pow(2,j)*num; 
		}
		return dec;
	}
	
	//----octalStringToDecimal (OctalString --> Decimal)
	public static int octalStringToDecimal(String octalString){
		int dec=0;
		for(int i=octalString.length()-1,j=0; i>=0; i--,j++){
			int num = octalString.charAt(i)-48;
			dec += Math.pow(8,j)*num; 
		}
		return dec;
	}
	
	//---hexadecimalStringToDecimal (HexadecimalString --> Decimal)
	public static int hexadecimalStringToDecimal(String hexadecimalStr){
		int dec=0;
		for(int i=hexadecimalStr.length()-1,j=0; i>=0; i--,j++){
			char ch = hexadecimalStr.charAt(i);
			int num = 0;
			if(ch>=48&&ch<=57){
				num = ch-48;
			}else if(ch>=65&&ch<=70){
				num = ch-55;
			}else{
				num = ch-87;
			}
			dec += Math.pow(16,j)*num;
		}
		return dec;
	}
	//---toBinaryString (Decimal --> BinaryString)
	public static String toBinaryString(int num){
		String binaryString = "";
		do{
			binaryString = num%2+binaryString;
			num/=2;			
		}while(num!=0);
		return binaryString;
	}
	
	//---toOctalString (Decimal --> OctalString)
	public static String toOctalString(int num){
		String octalString="";
		do{
			octalString = num%8+octalString;
			num/=8;
		}while(num!=0);
		return octalString;
	}
	
	//---toHexadecimalString (Decimal --> HexadecimalString)
	public static String toHexadecimalString(int num){
		String hexaDecimalNumber = "";
		do{
			if(num%16<10){
				hexaDecimalNumber = num%16+hexaDecimalNumber;
			}else{
				hexaDecimalNumber = (char)(num%16+55)+hexaDecimalNumber;
			}
			num/=16;
		}while(num!=0);
		return hexaDecimalNumber;
	}
	
	//---[01] decimalConverter
	public static void decimalConverter(){
		Scanner input = new Scanner(System.in);
		L1:do{
			clearScreen();
			System.out.println("+----------------------------------------------+");
			System.out.println("|             Decimal Converter                |");
			System.out.println("+----------------------------------------------+");
			System.out.println();
			System.out.print("Enter an Decimal number : ");
			String strNum = input.next();
			
			//--validation	
			if(!isValidDecimalNumber(strNum)){
				L2:do{							
					System.out.println("\tInvalid input...\n");
					System.out.print("Do you want to input number again (Y/N) -> ");
					char yesNo = input.next().charAt(0);
					if(yesNo=='Y' || yesNo=='y'){
						continue L1;
					}else if(yesNo=='N' || yesNo=='n'){
						break L1;
					}else{
						continue L2;
					}
				}while(true);						
			}else{	
				int decimalNum = decimalStringToDecimal(strNum);						
				String binaryNum = toBinaryString(decimalNum);
				String octalNum = toOctalString(decimalNum);							
				String hexaDeciNum = toHexadecimalString(decimalNum);

				System.out.println("\t Binary number      : "+binaryNum);
				System.out.println("\t Octal number       : "+octalNum);
				System.out.println("\t Hexadecimal number : "+hexaDeciNum);
				System.out.println();
				L2:do{
					System.out.print("Do you want to go to Homepage? (Y/N) -> ");
					char yesNo = input.next().charAt(0);
					if(yesNo=='Y' || yesNo=='y'){
						break L1;
					}else if(yesNo=='N' || yesNo=='n'){
						continue L1;
					}else{
						System.out.println("\tInvalid input...");
					}
				}while(true);							
			}
		}while(true);
	}
	
	//---[02] binaryConverter
	public static void binaryConverter(){
		Scanner input = new Scanner(System.in);
		L1:do{
			clearScreen();
			System.out.println("+----------------------------------------------+");
			System.out.println("|             Binary Converter                 |");
			System.out.println("+----------------------------------------------+");
			System.out.println();
			System.out.print("Enter a Binary number : ");
			String binaryString = input.next();
			
			//--validation						
			if(!isValidBinaryNumber(binaryString)){
				L2:do{
					System.out.println("\tInvalid input...");
					System.out.print("Do you want to input number again (Y/N) -> ");
						char yesNo = input.next().charAt(0);
						if(yesNo=='Y' || yesNo=='y'){
							continue L1;
						}else if(yesNo=='N' || yesNo=='n'){
							break L1;
						}else{
							continue L2;
						}
					}while(true);
			}else{
				int decimalNum = binaryStringToDecimal(binaryString);
				String octalNum = toOctalString(decimalNum);
				String hexaDeciNum = toHexadecimalString(decimalNum);
				
				System.out.println("\t Decimal number     : "+decimalNum);
				System.out.println("\t Octal number       : "+octalNum);
				System.out.println("\t Hexadecimal number : "+hexaDeciNum);
				System.out.println();
				L2:do{
					System.out.print("Do you want to go to Homepage? (Y/N) -> ");
					char yesNo = input.next().charAt(0);
					if(yesNo=='Y' || yesNo=='y'){
						break L1;
					}else if(yesNo=='N' || yesNo=='n'){
						continue L1;
					}else{
						System.out.println("\tInvalid input...");
					}
				}while(true);
			}
		}while(true);
	}
	
	//---[03] octalConverter
	public static void octalConverter(){
		Scanner input = new Scanner(System.in);
		L1:do{
			clearScreen();
			System.out.println("+----------------------------------------------+");
			System.out.println("|             Octal Converter                  |");
			System.out.println("+----------------------------------------------+");
			System.out.println();
			System.out.print("Enter an Octal number : ");
			String octalSring = input.next();
			
			//--validation				
			if(!isValidOctalNumber(octalSring)){
				L2:do{
					System.out.println("\tInvalid input...");
					System.out.print("Do you want to input number again (Y/N) -> ");
					char yesNo = input.next().charAt(0);
						if(yesNo=='Y' || yesNo=='y'){
							continue L1;
						}else if(yesNo=='N' || yesNo=='n'){
							break L1;
						}else{
							continue L2;
						}
					}while(true);
			}else{
				int decimalNum = octalStringToDecimal(octalSring);							
				String binaryNum = toBinaryString(decimalNum);
				String hexaDeciNum = toHexadecimalString(decimalNum);

				System.out.println("\t Decimal number     : "+decimalNum);
				System.out.println("\t binary number      : "+binaryNum);
				System.out.println("\t Hexadecimal number : "+hexaDeciNum);
				System.out.println();
				L2:do{
					System.out.print("Do you want to go to Homepage? (Y/N) -> ");
					char yesNo = input.next().charAt(0);
					if(yesNo=='Y' || yesNo=='y'){
						break L1;
					}else if(yesNo=='N' || yesNo=='n'){
						continue L1;
					}else{
						System.out.println("\tInvalid input...");
					}
				}while(true);							
			}
		}while(true);		
		
	}
	
	//---[04] hexadecimalConverter
	public static void hexadecimalConverter(){
		Scanner input = new Scanner(System.in);
		L1:do{
			clearScreen();
			System.out.println("+----------------------------------------------+");
			System.out.println("|             Hexadecimal Converter            |");
			System.out.println("+----------------------------------------------+");
			System.out.println();
			System.out.print("Enter a Hexadecimal number : ");
			String hexadecimalStr = input.next();
			
			//--validation	
			if(!isValidHexadecimalNumber(hexadecimalStr)){
				L2:do{
					System.out.println("\tInvalid input...");
					System.out.print("Do you want to input number again (Y/N) -> ");
					char yesNo = input.next().charAt(0);
					if(yesNo=='Y' || yesNo=='y'){
						continue L1;
					}else if(yesNo=='N' || yesNo=='n'){
						break L1;
					}else{
						continue L2;
					}
				}while(true);					
			}else{
				int decimalNum = hexadecimalStringToDecimal(hexadecimalStr);				
				String binaryNum = toBinaryString(decimalNum);
				String octalNum = toOctalString(decimalNum);
				
				System.out.println("\t Decimal number  : "+decimalNum);
				System.out.println("\t Binary number   : "+binaryNum);
				System.out.println("\t Octal number    : "+octalNum);
				System.out.println();
				L2:do{
					System.out.print("Do you want to go to Homepage? (Y/N) -> ");
					char yesNo = input.next().charAt(0);
					if(yesNo=='Y' || yesNo=='y'){
						break L1;
					}else if(yesNo=='N' || yesNo=='n'){
						continue L1;
					}else{
						System.out.println("\tInvalid input...");
					}
				}while(true);
			}
		}while(true);
	}
	
	//--- MAIN METHOD ----
	public static void main(String args[]){
		L1:do{
			clearScreen();
			Scanner input = new Scanner(System.in);
			homePage();
			
			System.out.print("Enter an option -> ");
			int option = input.nextInt();
			System.out.println();
			
			switch(option){
				case 1:
					decimalConverter();
					break;
				case 2:
					binaryConverter();
					break;
				case 3:
					octalConverter();						
					break;
				case 4:
					hexadecimalConverter();
					break;
				case 5:
					clearScreen();
					System.out.println("Exit the program...");
					break L1;
				default:
					System.out.println("Invalid selection...Try again");
			}
		}while(true);
	}
	
	//---HomePage banner
	public static void homePage(){
		String iCalc = "\r\n" + " __   ______        " + "     __           \r" + "\n" + "|  \\ /      \\     " +  "      |  \\         " + " \r\n" + " \\$$|  $$$$$$\\  __" + "____  | $$  _______ " + "\r\n" + "|  \\| $$   \\$$ |  " + "    \\ | $$ /       " + "\\\r\n" + "| $$| $$        \\$$" + "$$$$\\| $$|  $$$$$$$" + "\r\n" + "| $$| $$   __  /    " + "  $$| $$| $$      \r" + "\n" + "| $$| $$__/  \\|  $$" + "$$$$$| $$| $$_____ " + "\r\n" + "| $$ \\$$    $$ \\$$" + "    $$| $$ \\$$     " +  "\\\r\n" + " \\$$  \\$$$$$$   \\" + "$$$$$$$ \\$$  \\$$$$" + "$$$";
		String numConverter = "\r\n" + "  _   _             " + "    _               " + "   _____            " + "              _     " + "       \r\n" + " | \\ | |           " + "    | |             " + "   / ____|          " + "              | |   " + "        \r\n" + " |  \\| |_   _ _ __ " + "___ | |__   ___ _ __" + "  | |     ___  _ ___" + "_   _____ _ __| |_ _" + "__ _ __ \r\n" + " | . ` | | | | \'_ `" + " _ \\| \'_ \\ / _ \\" + " \'__| | |    / _ \\" + "| \'_ \\ \\ / / _ \\" + " \'__| __/ _ \\ \'__" + "|\r\n" + " | |\\  | |_| | | | " + "| | | |_) |  __/ |  " + "  | |___| (_) | | | " + "\\ V /  __/ |  | || " + " __/ |   \r\n" + " |_| \\_|\\__,_|_| |" + "_| |_|_.__/ \\___|_|" + "     \\_____\\___/|_" +  "| |_|\\_/ \\___|_|  " + " \\__\\___|_|      " + "\r\n"; 
				
		System.out.println(iCalc);	
		System.out.println(numConverter+"\n");		
		System.out.println("========================================================================================\n");	
		
		System.out.println("\t[01] Decimal Converter");
		System.out.println("\t[02] Binary Converter");
		System.out.println("\t[03] Octal Converter");
		System.out.println("\t[04] Hexadecimal Converter");
		System.out.println("\t[05] Exit the program...\n");
	}
	
	//--- clearScreen
	public static void clearScreen(){
		try {
			final String os = System.getProperty("os.name");
			if (os.contains("Windows")) {
				new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
			}else{
				System.out.print("\033[2J\033[H");
				System.out.flush();
			}
		}catch (final Exception e){
			e.printStackTrace();
			// Handle any exceptions.
		}
    }
}
