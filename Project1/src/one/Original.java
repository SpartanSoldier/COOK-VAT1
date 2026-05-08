package one;
/**
 * @author workexperience1
 */
import java.util.Scanner ;
public class Original {

	public static void main(String[] args) {
		
		// Declare Variables
		float fChickenPie = 3.5f;
		float fIceCream = 4f;
		float fNappies = 10f;
		float fBiscuits = 3.8f;
		float fVAT = 1.2f;
		float fTotal;
		float fSubTotal1; float fSubTotal2; float fSubTotal3; float fSubTotal4;
		int iItemNum1 = 0; int iItemNum2 = 0; int iItemNum3 = 0; int iItemNum4 = 0;
		Character cQuestion1 ;
		Character cQuestion2 ;
		
		// Declare scanner types
		Scanner fKeyboard = new Scanner(System.in);
		Scanner iKeyboard = new Scanner(System.in);
		Scanner cKeyboard = new Scanner(System.in);
		
		// Add VAT to prices
		fSubTotal1 = fChickenPie * fVAT ;
		fSubTotal2 = fIceCream * fVAT ;
		fSubTotal3 = fNappies * fVAT ;
		fSubTotal4 = fBiscuits * fVAT ;
		
		// Ask user how many items
		System.out.println("How many chicken pies would you like?");
		iItemNum1 = iKeyboard.nextInt();
		System.out.println("How many ice creams would you like?");
		iItemNum2 = iKeyboard.nextInt();
		System.out.println("How many nappies would you like?");
		iItemNum3 = iKeyboard.nextInt();
		System.out.println("How many biscuits would you like?");
		iItemNum4 = iKeyboard.nextInt();
		
		// Create subtotals after number of items is declared
		fSubTotal1 = fSubTotal1 * iItemNum1 ;
		fSubTotal2 = fSubTotal2 * iItemNum2 ;
		fSubTotal3 = fSubTotal3 * iItemNum3 ;
		fSubTotal4 = fSubTotal4 * iItemNum4 ;
		
		// Create final total
		fTotal = fSubTotal1 + fSubTotal2 + fSubTotal3 + fSubTotal4;
		
		// Print final price
		System.out.printf("Here is the total after VAT : £%.2f%n", fTotal);
		
		// Ask user if they would like subtotals
		System.out.println("Would You like the subtotals? (Please answer Y/N)");
		cQuestion1 = cKeyboard.next().charAt(0);
        
        // Yes output
        if (cQuestion1 == 'Y' || cQuestion1 == 'y') {
        	 System.out.printf("Subtotal 1 (Chicken Pie): £%.2f%n", fSubTotal1);
        	 System.out.printf("Subtotal 2 (Ice Cream):   £%.2f%n", fSubTotal2);
        	 System.out.printf("Subtotal 3 (Nappies):     £%.2f%n", fSubTotal3);
        	 System.out.printf("Subtotal 4 (Biscuits):    £%.2f%n", fSubTotal4);
            
        // No output
        } else if (cQuestion1 == 'N' || cQuestion1 == 'n') {
        	System.out.println("No problem, Goodbye.");
        }
        
        //
        System.out.println("Would You like the VAT subtotals? (Please answer Y/N)");
        cQuestion2 = cKeyboard.next().charAt(0);

        if (cQuestion2 == 'Y' || cQuestion2 == 'y') {
            // Calculate just the VAT 
            float fVatOnly1 = fSubTotal1 - (fChickenPie * iItemNum1);
            float fVatOnly2 = fSubTotal2 - (fIceCream * iItemNum2);
            float fVatOnly3 = fSubTotal3 - (fNappies * iItemNum3);
            float fVatOnly4 = fSubTotal4 - (fBiscuits * iItemNum4);
            
            // Yes response
            System.out.printf("VAT on Chicken Pies: £%.2f%n", fVatOnly1);
            System.out.printf("VAT on Ice Creams:   £%.2f%n", fVatOnly2);
            System.out.printf("VAT on Nappies:      £%.2f%n", fVatOnly3);
            System.out.printf("VAT on Biscuits:     £%.2f%n", fVatOnly4);
            System.out.printf("Total VAT paid:      £%.2f%n", (fVatOnly1 + fVatOnly2 + fVatOnly3 + fVatOnly4));
            
        } else if (cQuestion2 == 'N' || cQuestion2 == 'n') {
        	
        	// No Response
            System.out.println("No problem, Goodbye.");
        }
	            
		// Close scanners
		fKeyboard.close();
		iKeyboard.close();
		cKeyboard.close();
	} 

}

