import java.util.Scanner;
import java.util.Arrays;

/**
 * This program is designed to operate integer arrays
 * This class has methods to count elements, compute the sum and average
 * find the max value and the index of it, find last index of a target, find
 * all indexes, copy and reverse the array
 *
 * @author Yurii Shyba
 * @version 1.0
 * @since 10/31/2025
 */
public class ArrayMethods
{
    private int[] myArray = {7,8,8,3,4,9,8,7};
    
    /**
     * Method to count the number of elements in the array
     * 
     * @return the count of elements in the array
     */
    public int count()
    {
        int count = 0;
        for (int i : myArray)
        {
            count++;
        }
        return count;
    }
    
    /**
     * Calculates the sum of all values in array
     * 
     * @return the sum of elements
     */
    public int sum ()
    {
        int sum = 0;
        for (int value : myArray)
        {
            sum += value;
        }
        return sum;
    }
    
    /**
     * Calculates the average value of the elements in array
     * 
     * @return the average value of the elements in array
     */
    public double average()
    {
        return (double) sum() / count();
    }
    
    /**
     * Finds the max value in the array
     * 
     * @return the max integer
     */
    public int findMax()
    {
        int max = myArray[0];
        for(int value : myArray)
        {
            if (value > max)
            {
                max = value;
            }
        }
        return max;
    }
    
    /**
     * Finds the index of the max value in the array
     * 
     * @return the index of the max value
     */
    public int findIndexOfMax()
    {
        int max = findMax();
        int index = 0;
        for (int value : myArray)
        {
            if (value == max)
            {
                return index;
            }
            index++;
        }
        return index;
    }
    
    /**
     * Prints array, nicely formatted
     * 
     * @param inArray int array to print
     */
    public void print(int[] inArray)
    {
        System.out.print("{");
        int i;
        // print elements before the last, separated by commas
        for (i = 0; i < inArray.length - 1; i++)
            System.out.print(inArray[i] + ", ");
        // print last element. Careful here to handle length 0
        if (inArray.length > 0)
            System.out.print(inArray[i]);
        System.out.println("}");
    }
    
    /**
     * Finds the index of the last occurence of the value
     * 
     * @param key the value to search
     * @return the last index of key value
     */
    public int findLast (int key)
    {
        for (int i = myArray.length - 1; i >= 0; i--)
        {
            if (myArray[i] == key)
            {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Finds all indexes of a target key value in array
     * An empty array is returned if none found
     * 
     * @param key the value to searxh
     * @return a new array with the indexes of key value
     */
    public int[] findAll(int key)
    {
        int occurences = 0;
        for (int value : myArray)
        {
            if (value == key)
            {
                occurences++;
            }
        }
        if (occurences == 0)
        {
            return new int[0];
        }
        int[] indexesArr = new int[occurences];
        int pos = 0;
        for (int i = 0; i < myArray.length; i++)
        {
            if (myArray[i] == key)
            {
                indexesArr[pos] = i;
                pos++;
            }
        }
        return indexesArr;
    }
    
    /**
     * Gets an array
     * 
     * @return the array
     */
    public int[] getArray()
    {
        return myArray;
    }
    
    /**
     * Copies an array
     * 
     * @return a new copy of array, containing the same elements
     */
    public int[] copyArray()
    {
        return Arrays.copyOf(myArray, myArray.length);
    }
    
    /**
     * Reverses the order of elements in array
     * 
     * @param inArray the array to reverse
     * @return reversed array
     */
    public int[] reverseArray (int[] inArray)
    {
        int left = 0;
        int right = inArray.length - 1;
        while (left < right)
        {
            int temp = inArray[left];
            inArray[left] = inArray[right];
            inArray[right] = temp;
            left++;
            right--;
        }
        return inArray;
    }
}