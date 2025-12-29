// Problem Statement: Given an array of N integers, write a program to implement the Selection sorting algorithm.
Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int[] arr = new int[n];
		for(int i=0; i<n; i++){
		    arr[i] = sc.nextInt();
		}
		
		for(int i=0; i<n-1; i++){
		    int smallesIdx = i;
		    for(int j=i+1; j<n; j++){
		        if(arr[j]<arr[smallesIdx]){
		            smallesIdx = j;
		        }
		    }
		    int temp = arr[i];
		    arr[i] = arr[smallesIdx];
		    arr[smallesIdx] = temp;
		    
		}
		
		for(int i=0; i<n; i++){
		    System.out.print(arr[i] + " ");
		}