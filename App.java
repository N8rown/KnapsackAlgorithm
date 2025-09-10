import java.util.Arrays;

public class App {
    public static int[] greedyChange(int n, int[] denom)
    {
        int s = 0;
        int[] change = new int[denom.length];
        int i = denom.length - 1;
        //Arrays.sort(denom);
        while (s < n)
        {
            if (i == -1 || denom[0] > n)
                {return change;}
            if((denom[i] + s) <= n)
            {
                change[i] = change[i] + 1;
                s += denom[i];
            }
            else 
                i--;
        }
        return change;
    }
    public static int[][] dynamicChange(int n, int[] denom)
    {
        int[][] change = new int[denom.length][n + 1];
        for(int i = 0; i < denom.length; i++)
        {
            for(int j = 0; j <= n; j++)
            {
                if (j == 0)
                    change[i][0] = 0;
                else if (i == 0 && j < denom[i])
                    change[i][j] = Integer.MAX_VALUE;
                else if (i == 0) // && j >= denom[i] implied
                    change[i][j] = 1 + change[0][j - denom[0]];
                else if (j < denom[i])
                    change[i][j] = change[i - 1][j];
                else // min
                    change[i][j] = Math.min(1 + change[i][j - denom[i]], change[i - 1][j]);
            }
        }
        return change;
    }
    public static int greedyKnapsack(int capacity, int[] weight, int[] value)
    {
        int n = weight.length;
        double[] vpw = new double[n];
        int minWeight = weight[0];
        for (int i = 0; i < n; i++)
        {
            vpw[i] = ((double)value[i] / weight[i]);
            if(weight[i] < minWeight)
                minWeight = weight[i];
        }
        int currentValue = 0;
        int currentWeight = 0;
        double bestItem = vpw[0];
        int bestIndex = 0;
        int itemsInBag = 0;
        while(currentWeight + minWeight <= capacity)
        {
            bestItem = 0;
            bestIndex = -1;
            minWeight = 100000; //arbitrary. Integer.Max_value causes overflow 
            for (int i = 0; i < n; i++)
            {
                if(vpw[i] > bestItem )
                {
                    bestItem = vpw[i];
                    bestIndex = i;
                }
                if(vpw[i] > 0 && weight[i] < minWeight)
                    minWeight = weight[i];

            }
            if (bestIndex == -1)
                break;
            if(capacity - currentWeight >= weight[bestIndex])
            {
                currentValue += value[bestIndex];
                currentWeight += weight[bestIndex];
            }
            vpw[bestIndex] = 0;
        }
        return currentValue;
    }

    public static int[][] dynKnapsack(int weightCapacity, int[] weight, int[] value)
    {
        int maxItems = weight.length;
        int[][] sack = new int[maxItems + 1][weightCapacity + 1];
        for(int i = 0; i < maxItems + 1; i++) //+1 to include weight[0]
        {
            for(int j = 0; j <= weightCapacity; j++)
            {
                if(i == 0 || j == 0)
                    sack[i][j] = 0;
                else if (weight[i - 1] > j) //weight[0] needs to be included
                    sack[i][j] = sack[i - 1][j];
                else
                    sack[i][j] = Math.max(sack[i - 1][j - weight[i - 1]] + value[i - 1], sack[i - 1][j]);
            }
        }
        return sack;
    }
    public static int[] generateArray(int size, int range)
    {
        int[] randArray = new int[size];
        for(int i = 0; i < size; i++)
        {
            randArray[i] = (int)(Math.random() * range + 1);
        }
        return randArray;
    }
    public static void main(String[] args) throws Exception {
        long startTime;
        long endTime;
        int n = 10;
        int[] denoms = {1 , 5, 10, 25};
        denoms[0] = 1;
        int change = (int)(Math.random() * 100 + 951);
        int[] weights = generateArray(n, 15);;
        int[] values = generateArray(n, 30);;
        int maxWeight = 15;
 
         System.out.print("Denoms: ");
        for (int denom: denoms)
            System.out.print(denom + " ");
        System.out.println("\nChange to make: " + change);

        startTime = System.nanoTime();
        int[] makeChange = greedyChange(change, denoms);
        endTime = System.nanoTime();
        int sum = 0;
        for (int changeCounts: makeChange)
            sum += changeCounts;
        System.out.println("Coin Count: " + sum + "\nGreedy change      " + (endTime - startTime) + " Nano seconds");

        startTime = System.nanoTime();
        int[][] dynChange = dynamicChange(change, denoms);
        endTime = System.nanoTime();
        System.out.println("Coin Count: " + dynChange[dynChange.length - 1][dynChange[0].length - 1] + "\nDynamic change        " + (endTime - startTime) + " nano seconds");

        System.out.print("\nWeights: ");
        for (int weight: weights)
            System.out.print(weight + " ");
        System.out.println();

        System.out.print("Values: ");
        for (int value: values)
            System.out.print(value + " ");
        System.out.println("\nMax Weight: " + maxWeight + "\n");

        startTime = System.nanoTime();
        int sackValue = greedyKnapsack(maxWeight, weights, values);
        endTime = System.nanoTime();
        System.out.println("Greedy Max Value: " + sackValue + "\nGreedy Knapsack       " + (endTime - startTime) + " Nano seconds");

        startTime = System.nanoTime();
        int[][] dynSack = dynKnapsack(maxWeight, weights, values);
        endTime = System.nanoTime();
        System.out.println("Dynamic Max Value: " + dynSack[dynSack.length - 1][dynSack[0].length - 1] + "\nDynamic knapsack     " + (endTime - startTime) + " Nano seconds");

    }
}
