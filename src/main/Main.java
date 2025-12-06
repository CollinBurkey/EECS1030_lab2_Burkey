/**
 * Programmer:	Collin Burkey
 * Date:	12/5/2025
 */
package main;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) 
	{
		Scanner scnr = new Scanner(System.in);
        
        boolean[] chptList = new boolean[17]; // Valid chapters are 1-15. 1 means include, 0 exclude. Element 0 unused. 
        int includeChpt;
        int i, j,start= 0,end = 0;
        boolean valid = false;
        chptList[16] = false;
        
        // Get the chapter selections
        for (i = 1; i <= 15; ++i) {
            includeChpt = scnr.nextInt(); 
            if (includeChpt==1) {
                chptList[i] = true;
            }
            else {
                chptList[i] = false;
            }
        }
        
        for (i = 1; i <= 15; i++)
        {
            if(chptList[i] == true)
            {
                for(j = 0; j < 16; j++)
                {
                    start = i;
                    if(chptList[i+j] == true)
                    {
                        continue;
                    }
                    else
                    {
                        end = i + j-1;
                        break;
                    }
                }
                if(start == end)
                {
                    System.out.print(i + " ");
                } else if (end -1 == start)
                {
                    System.out.print(start + " " + end + " ");
                    i = end;
                }
                else {
                    System.out.print(start + "-" + end + " ");
                    i = end+1;
                }
                valid = true;
            }
            
        }
        if(!valid)
        {
            System.out.println("None ");
        }else {
            System.out.println();
        }
	}

}
