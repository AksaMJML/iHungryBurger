import java.util.*;
class iHungryBurgerShop{
	public static Scanner input = new Scanner(System.in);
	public final static double unitPrice = 500;
	
	public final static int PREPARING = 0;
	public final static int DELIVERED = 1;
	public final static int CANCELLED = 2;
	
	public static String[] orderIDArray  = new String[0]; //{"B0001","B0002","B0003","B0004"};
	public static String[] customerIDArray = new String[0];//{"0771234567","0711234567","0721234567","0751234567"};
	public static String[] customerNameArray = new String[0];//{"Amal","Karthik","John","Aleena"};
	public static int[] burgerQuantityArray = new int[0];//{6,7,3,5};
	public static double[] totalValueArray = new double[0];//{3000,3500,1500,2500};
	public static int[] orderStatusArray = new int[0];//{0,0,0,0};
	
	
	public static void placeOrder(){
		Scanner input = new Scanner(System.in);
		String confirm = "";
		L1: do{
				clearConsole();
				System.out.printf("+------------------------------------------------------------------------------------------+\n");
				System.out.printf("|                                          PLACE ORDER                                     |\n");
				System.out.printf("+------------------------------------------------------------------------------------------+\n");
				System.out.printf("\n\n");
			L3: do{
					String orderId = generateOrderID();
					System.out.printf("ORDER ID - %s\n",orderId);
					System.out.printf("================");
					System.out.printf("\n\n");
					String customerID ="";
					do{
					System.out.printf("Enter Customer ID (phone no) : ");
					 customerID = input.next();
					if(!isValidCustomerId(customerID)){
								System.out.println("Invalid Customer ID");
							}
					}while(!isValidCustomerId(customerID));
					
					int index = indexOfCustomerId(customerID);
					String customerName = "";
					if(index!=-1){
						customerName = customerNameArray[index];
						System.out.printf("Enter Customer Name : %s\n",customerName);
					}else{
						do{
							System.out.printf("Enter Customer Name : ");
							customerName = input.next();
							if(!isValidCustomerName(customerName)){
								System.out.println("Invalid Customer ID");
							}
						}while(!isValidCustomerName(customerName));
					}
					
					System.out.printf("Enter Burger Quantity : ");
					int burgerQuantity = input.nextInt();
					if(!isValidBurgerQuantity(burgerQuantity)){
					L2: do{
							System.out.printf("Invalid Input\n");
							System.out.print("Do you want goto home page (Y/N) : ");
							char op = input.next().charAt(0);
							if(op == 'Y' || op == 'y'){
								break L1; 
							}else if(op == 'N' || op == 'n'){
								continue L1;
							}else{
								System.out.println("Invalid Input.. Try Again");
								break ;
							}
						}while(true);
					}
					index = indexOfCustomerId(customerID);
					double totalValue = 0;
						 totalValue = unitPrice * burgerQuantity;
						System.out.printf("\n\tTotal Value is %.2f\n",totalValue);
				
						System.out.print("\nAre you confirm order??? (Y/N) :");
						confirm = input.next();
						if(confirm.equalsIgnoreCase("y")){
							extendArrays();
							int lastIndex = orderIDArray.length-1;
							orderIDArray[lastIndex] =orderId;
							customerIDArray[lastIndex] = customerID;
							customerNameArray[lastIndex] = customerName;
							burgerQuantityArray[lastIndex] = burgerQuantity;
							totalValueArray[lastIndex] = totalValue;
							System.out.print("\n\t\tYour order is enter to the system successfully....\n");
							System.out.print("\n");

							System.out.print("Do you want to place another order (Y/N) :");
							confirm = input.next();
							System.out.print("\n\n");
							if(confirm.equalsIgnoreCase("y")){
									continue L3;
								}else if(confirm.equalsIgnoreCase("n")){
									break L1;
								}else{
									System.out.println("Invalid input try again");
									input.nextLine();
									break L1;
								}
							
						}else if(confirm.equalsIgnoreCase("n")){
							break L1;
						}else{
							System.out.println("Invalid input try again");
							input.nextLine();
							continue L1;
						}
					}while(true);
		}while(true);
		
	}
	
	public static void searchBestCustomer(){
		Scanner input = new Scanner(System.in);
		String confirm = "";
		double totalValue = 0;
		L1: do{
				clearConsole();
				
				
				String[] dupRemovedCustomerIdArray = new String[0];
				for (int i = 0; i < customerIDArray.length; i++)
				{
					if(!searchCustomerID(dupRemovedCustomerIdArray,customerIDArray[i])){
						String[] tempCustIdArray = new String[dupRemovedCustomerIdArray.length+1];
						for (int j = 0; j < dupRemovedCustomerIdArray.length; j++)
						{
							tempCustIdArray[j] = dupRemovedCustomerIdArray[j];
						}
						tempCustIdArray[tempCustIdArray.length-1] = customerIDArray[i];
						dupRemovedCustomerIdArray = tempCustIdArray;
				}
			}
			
			String[] dupRemovedCustomerName = new String[0];
			for (int i = 0; i < customerNameArray.length; i++)
			{
				if(!search(dupRemovedCustomerName,customerNameArray[i])){
					String[] tempCusNameArray = new String[dupRemovedCustomerName.length+1];
					for (int j = 0; j < dupRemovedCustomerName.length; j++)
					{
						tempCusNameArray[j] = dupRemovedCustomerName[j];
					}
					tempCusNameArray[tempCusNameArray.length-1] = customerNameArray[i];
					dupRemovedCustomerName = tempCusNameArray;
				}
			}
				
			double[] totalAmountArray = new double[dupRemovedCustomerIdArray.length];
			for (int i = 0; i < dupRemovedCustomerIdArray.length; i++)
			{
				int total = 0;
				for (int j = 0; j < customerIDArray.length; j++)
				{
					if(dupRemovedCustomerIdArray[i].equalsIgnoreCase(customerIDArray[j])) {
						total+=burgerQuantityArray[j];
					}
				}
				totalAmountArray[i] = total*unitPrice;
			}
			//Soring arrays in bubble sort method-------
			int length = dupRemovedCustomerIdArray.length;
			for (int i = length-1; i > 0; i--)
			{
				for (int j = 0; j < i; j++)
				{
					if(totalAmountArray[j]<totalAmountArray[j+1]){
					double tempTotal = totalAmountArray[j];
					totalAmountArray[j] = totalAmountArray[j+1];
					totalAmountArray[j+1] = tempTotal;
					
					String tempId = dupRemovedCustomerIdArray[j];
					dupRemovedCustomerIdArray[j] = dupRemovedCustomerIdArray[j+1];
					dupRemovedCustomerIdArray[j+1] = tempId;
					
					String tempName = dupRemovedCustomerName[j];
					dupRemovedCustomerName[j] = dupRemovedCustomerName[j+1];
					dupRemovedCustomerName[j+1] = tempName;
				}	
			}
		}
			System.out.printf("+------------------------------------------------------------------------------------------+\n");
			System.out.printf("|                                            BEST CUSTOMER                                 |\n");
			System.out.printf("+------------------------------------------------------------------------------------------+\n");
			System.out.printf("\n\n");
			System.out.printf("-----------------------------------------------\n");
			System.out.printf("| %-15s  %-12s  %-12s |\n", "Customer ID", "Name", "Total");
			System.out.printf("-----------------------------------------------\n");
			for (int i = 0; i < dupRemovedCustomerIdArray.length; i++)
			{	
				System.out.printf("| %-15s  %-12s  %-12.2f |\n", dupRemovedCustomerIdArray[i], dupRemovedCustomerName[i], totalAmountArray[i]);
				System.out.printf("-----------------------------------------------\n");
			}
			System.out.printf("\tDo you want to go back to main menu (Y/N) > ");
			confirm = input.next();
			if(confirm.equalsIgnoreCase("y")){
				break L1;
			}else{
				searchBestCustomer();
			}

			}while(true);
	}
	
	public static void searchOrder(){
		Scanner input = new Scanner(System.in);
		String confirm = "";
		L1: do{
				clearConsole();
				System.out.printf("+------------------------------------------------------------------------------------------+\n");
				System.out.printf("|                                    SEARCH ORDER DETAILS                                  |\n");
				System.out.printf("+------------------------------------------------------------------------------------------+\n");
				System.out.printf("\n\n");
			L2:do{
					System.out.print("Enter Order ID : ");
					String orderId = input.next();
					input.nextLine();
					
					System.out.printf("\n\n");
					int index = indexOfOrderId(orderId);
					if(index!=-1) {

						 String temp="";
								if(orderStatusArray[index]==0){
									temp="Preparing";
								}else if(orderStatusArray[index]==1){
									temp="Delivered";
								}else{
									temp="Canceled";
								}


						System.out.printf("----------------------------------------------------------------------------------\n");
						System.out.printf("| %-10s | %-12s | %-10s | %-8s | %-11s | %-12s |\n", 
										  "Order ID", "Customer ID", "Name", "Quantity", "Order Value", "Order Status");
						System.out.printf("----------------------------------------------------------------------------------\n");
						System.out.printf("| %-10s | %-12s | %-10s | %-8d | %-11.2f | %-12s |\n",
										  orderIDArray[index], customerIDArray[index], customerNameArray[index],
										  burgerQuantityArray[index], totalValueArray[index], temp);
						System.out.printf("----------------------------------------------------------------------------------\n");

						System.out.printf("\n\n");
						System.out.print("Do you want to search another order details (Y/N) :");
						confirm = input.next();
							
							if(confirm.equalsIgnoreCase("y")){
								continue L2;
							}else if(confirm.equalsIgnoreCase("n")){
								break L1;
							}else{
								System.out.println("Invalid Input.. Try again");
								break L1;
							}
					} else {
						System.out.println("Invalid Order ID. Do you want to enter again? (Y/N) : ");
							confirm = input.next();
							if(confirm.equalsIgnoreCase("y")){
								continue L1;
							}else if(confirm.equalsIgnoreCase("n")){
								break L1;
							}else{
								System.out.println("Invalid Input.. Try again");
								continue L1;
							}
					}
				}while(true);	
			}while(true);
	}
	
	public static void searchCustomer(){
			String confirm = "";
		L1: do{
				clearConsole();
				System.out.printf("+------------------------------------------------------------------------------------------+\n");
				System.out.printf("|                                    SEARCH CUSTOMER DETAILS                               |\n");
				System.out.printf("+------------------------------------------------------------------------------------------+\n");
				System.out.printf("\n\n");
				System.out.print("Enter Customer ID : ");
				String CustomerId = input.next();
				
				int index = indexOfCustomerId(CustomerId);
				String customerName="";
				System.out.printf("\n\n");
		
				if(index != -1){
					CustomerId = customerIDArray[index];
					customerName = customerNameArray[index];
					System.out.printf("Customer ID : %s \n",customerIDArray[index]);
					System.out.printf("Customer Name : %s \n",customerNameArray[index]);
					System.out.printf("\n\n");
					
					CustomerId = customerIDArray[index];
					
					System.out.printf("Customer Order Details \n");
					System.out.printf("======================\n");
					System.out.printf("\n\n");
					System.out.printf("-------------------------------------------------------\n");
					System.out.printf("| %-10s | %-20s | %-15s |\n", "Order_ID", "Order_Quantity", "Total_Value");
					System.out.printf("-------------------------------------------------------\n");
					for(int i = 0; i < customerIDArray.length; i++){
						if(customerIDArray[i].equalsIgnoreCase(CustomerId)){
							index = i;
							System.out.printf("| %-10s | %-20d | %-15.2f |\n", orderIDArray[i], burgerQuantityArray[i], totalValueArray[i]);
						}
					}
					System.out.printf("-------------------------------------------------------");
					System.out.printf("\n\n");
				}else{
					System.out.printf("\tThis Customer Id is not added yet...");
					System.out.printf("\n\n");
				}
					
					System.out.print("Do you want to search another customer detail (Y/N) : ");
					confirm = input.next();
					if(confirm.equalsIgnoreCase("y")){
						continue L1;
					}else if(confirm.equalsIgnoreCase("n")){
						break L1;
					}else{
						System.out.println("Invalid Input.. Try Again");
					}	
				
			}while(true);
				
		}
	
		public static void viewOrders(){
		Scanner input = new Scanner(System.in);
		L1:do{
			clearConsole();
				System.out.printf("+------------------------------------------------------------------------------------------+\n");
				System.out.printf("|                                           VIEW ORDER LIST                                |\n");
				System.out.printf("+------------------------------------------------------------------------------------------+\n");
				System.out.printf("\n\n");
				System.out.printf("\t[01] Delivered Order\n");
				System.out.printf("\t[02] Preparing Order\n");
				System.out.printf("\t[03] Cancel Order\n\n");
				System.out.printf("Enter an option to continue : ");
				int option = input.nextInt();
				if(option == 1){
					deliveredOrder();
				}else if(option == 2){
					preparingOrder();
				}else if(option == 3){
					cancelOrder();
				}else{
					System.out.print("Wrong Option.. try again\n\n");
					continue L1;
				}
				
		}while(true);
			
	}	
	
		public static void updateOrderDetails(){
			L1:do{
					String confirm = "";
					clearConsole();
					System.out.printf("+------------------------------------------------------------------------------------------+\n");
					System.out.printf("|                                    UPDATE ORDER DETAILS                                  |\n");
					System.out.printf("+------------------------------------------------------------------------------------------+\n");
					System.out.printf("\n\n");
					L2:do{
						System.out.print("Enter Order ID : ");
						String OrderId = input.next();
						System.out.printf("\n\n");
						int index = indexOfOrderId(OrderId);
						
						if(index != -1){
							String temp = "";
							if(orderStatusArray[index] == 0){
								temp = "Preparing";
								System.out.printf("Order ID        :%s\n",orderIDArray[index]);
								System.out.printf("Customer ID     :%s\n",customerIDArray[index]);
								System.out.printf("Customer Name   :%s \n",customerNameArray[index]);
								System.out.printf("Quantity        :%d\n",burgerQuantityArray[index]);
								System.out.printf("Order Value     :%.2f\n",totalValueArray[index]);
								System.out.printf("Order Status    :%s\n",temp);
								System.out.printf("\n\n");
								L3: do{
									System.out.printf("\tWhat do you want to update ?\n");
									System.out.printf("\t\t(01) Quantity\n ");
									System.out.printf("\t\t(02) Status\n ");
									System.out.printf("\n");
									System.out.printf("\tEnter Your option : ");
									int option = input.nextInt();
									System.out.printf("\n\n");
									if(option == 1){
										//quantityUpdate();
										System.out.printf("Quantity Update\n");
										System.out.printf("==========\n\n");
										
										System.out.printf("Order ID        :%s\n",orderIDArray[index]);
										System.out.printf("Customer ID     :%s\n",customerIDArray[index]);
										System.out.printf("Customer Name   :%s \n",customerNameArray[index]);
										System.out.printf("\n");
										System.out.printf("Enter Your quantity update Value : ");
										int newBurgerQuantity = input.nextInt();
										System.out.printf("\n");
										System.out.printf("\t\tUpdate Order Successfully....\n");
										System.out.printf("\n");
										
										burgerQuantityArray[index] = newBurgerQuantity;
										double totalValue = newBurgerQuantity * unitPrice;
										totalValueArray[index] = totalValue ;
										
										System.out.printf("New Order Quantity : %d\n",burgerQuantityArray[index]);
										System.out.printf("New Order Value : %.2f\n",totalValueArray[index]);
										System.out.printf("\n");
										System.out.printf("Do you want to update again (Y/N) :");
										confirm = input.next();
										if(confirm.equalsIgnoreCase("y")){
											continue L3;
										}else if(confirm.equalsIgnoreCase("n")){
											break L1;
										}else{
											System.out.println("Invalid Input.. try again..");
											break L1;
										}
										
										
									}else if(option == 2){
										//statusUpdate();
										System.out.printf("Status Update\n");
										System.out.printf("=============\n");
										System.out.printf("\n");
										System.out.printf("Order ID        :%s\n",orderIDArray[index]);
										System.out.printf("Customer ID     :%s\n",customerIDArray[index]);
										System.out.printf("Customer Name   :%s \n",customerNameArray[index]);
										System.out.printf("\n");
										System.out.printf("\t(0) Preparing\n");
										System.out.printf("\t(1) Delivered\n");
										System.out.printf("\t(2) Canceled\n");
										System.out.printf("\n");
										System.out.printf("Enter new order status : ");
										int status = input.nextInt();
										temp = "";
										if(status == 0){
											temp = "Preparing";
											orderStatusArray[index] = PREPARING;
										}else if(status == 1){
											temp = "Delivered";
											orderStatusArray[index] = DELIVERED;
										}else if(status == 2){
											temp = "Canceled";
											orderStatusArray[index] = CANCELLED;
										}else{
											System.out.printf("Invalid input..");
											exit();
										}
										System.out.printf("\n");
										System.out.printf("\tUpdate order status successfully...\n");
										System.out.printf("\n");
										System.out.printf("New order Status : %s",temp);
										System.out.printf("\n");
					
										System.out.printf("Do you want to update again (Y/N) :");
										confirm = input.next();
										System.out.printf("\n");
										if(confirm.equalsIgnoreCase("y")){
											continue L3;
										}else if(confirm.equalsIgnoreCase("n")){
											break L1;
										}else{
											System.out.println("Invalid option..  try again");
											continue L1;
										}
									}else{
										System.out.println("Invalid option..  try again");
										continue L3;
									}
								}while(true);
								}else if(orderStatusArray[index] == 1){
									temp = "Delivered";
									System.out.printf("\tYou can not Update. The order is Already "+temp);
									System.out.printf("\n"); 
								}else if(orderStatusArray[index] == 2){
									temp = "Canceled";
									System.out.printf("\tYou can not Update. The order is Already "+temp);
									System.out.printf("\n");
								}else{
									System.out.printf("Invalid Input..\n ");
									System.out.printf("\n");
								}
								System.out.printf("\n");
								System.out.printf("Do you want to update another order details (Y/N) :");
										confirm = input.next();
										if(confirm.equalsIgnoreCase("y")){
											continue L2;
										}else if(confirm.equalsIgnoreCase("n")){
											break L1;
										}else{
											System.out.println("Invalid Input.. try again..");
											break L1;
										}
						}
				}while(true);
			}while(true);
			
	}
	
	//--------Home Page-------------
	public static void homePage(){
		Scanner input = new Scanner(System.in);
		String confirm = "";
		L1:do{
			clearConsole();
			System.out.printf("+------------------------------------------------------------------------------------------+\n");
			System.out.printf("|                                        iHungry Burger Shop                               |\n");
			System.out.printf("+------------------------------------------------------------------------------------------+\n");
			System.out.printf("\n\n");
			System.out.printf("[1] Place Order \t\t\t\t[2] Search Best Customer\n");
			System.out.printf("[3] Search Order \t\t\t\t[4] Search  Customer\n");
			System.out.printf("[5] View Orders \t\t\t\t[6] Update Order Details\n");
			System.out.printf("[7] Exit");
			System.out.printf("\n\n");
			System.out.printf("Enter an option to continue > ");
			int option = input.nextInt();
			if(option==1){
				placeOrder();
				System.out.println("Do you want to place another order (Y/N) :");
				if(confirm.equalsIgnoreCase("y")){
					placeOrder();
				}else if(confirm.equalsIgnoreCase("n")){
					continue L1;
				}else{
					System.out.println("Invalid input try again");
				}
			}else if(option==2){
				searchBestCustomer();
			}else if(option==3){
				searchOrder();
			}else if(option==4){
				searchCustomer();
			}else if(option==5){
				viewOrders();
			}else if(option==6){
				updateOrderDetails();
			}else if(option==7){
				System.out.println("Exited...");
				exit();
			}else{
				System.out.println("Wrong Input");
				return;
			}
		}while(true);
	}
	public static void main(String args[]){
			homePage();
	}

	//---------------Delivered Order----------------------------
	public static void deliveredOrder(){
	L1:	do{
		clearConsole();
		System.out.printf("--------------------------------------------------------------------------------------------------------\n");
		System.out.printf("|                                            DELIVERED ORDER                                           |\n");
		System.out.printf("--------------------------------------------------------------------------------------------------------\n");
		System.out.printf("\n\n");
		System.out.printf("------------------------------------------------------------------------\n");
		System.out.printf("| %-10s | %-12s | %-15s | %-8s | %-11s |\n", "Order ID", "Customer ID", "Name", "Quantity", "Order Value");
		System.out.printf("------------------------------------------------------------------------\n");
		for (int i = 0; i < orderStatusArray.length; i++)
		{
			if(orderStatusArray[i] == DELIVERED){
				System.out.printf("| %-10s | %-12s | %-15s | %-8d | %-11.2f |\n", orderIDArray[i], customerIDArray[i], customerNameArray[i], burgerQuantityArray[i], totalValueArray[i]);
				System.out.printf("------------------------------------------------------------------------\n");
			}
			}
			System.out.print("Do you want goto home page (Y/N) : ");
							char op = input.next().charAt(0);
							if(op == 'Y' || op == 'y'){
								homePage(); 
							}else if(op == 'N' || op == 'n'){
								viewOrders();
							}else{
								System.out.println("Invalid Input.. Try Again");
								break L1 ;
							}
		}while(true);
	}
	
	//---------------Preparing Order----------------------------
	public static void preparingOrder(){
	L1:do{
		clearConsole();
		System.out.printf("--------------------------------------------------------------------------------------------------------\n");
		System.out.printf("|                                            PREPARING ORDER                                           |\n");
		System.out.printf("--------------------------------------------------------------------------------------------------------\n");
		System.out.printf("\n\n");
		System.out.printf("------------------------------------------------------------------------\n");
		System.out.printf("| %-10s | %-12s | %-15s | %-8s | %-11s |\n", "Order ID", "Customer ID", "Name", "Quantity", "Order Value");
		System.out.printf("------------------------------------------------------------------------\n");
		for (int i = 0; i < orderStatusArray.length; i++)
		{
			if(orderStatusArray[i] == PREPARING){
				System.out.printf("| %-10s | %-12s | %-15s | %-8d | %-11.2f |\n", orderIDArray[i], customerIDArray[i], customerNameArray[i], burgerQuantityArray[i], totalValueArray[i]);
				System.out.printf("------------------------------------------------------------------------\n");
			}
			}
			System.out.print("Do you want goto home page (Y/N) : ");
							char op = input.next().charAt(0);
							if(op == 'Y' || op == 'y'){
								homePage(); 
							}else if(op == 'N' || op == 'n'){
								viewOrders();
							}else{
								System.out.println("Invalid Input.. Try Again");
								break L1 ;
							}
		}while(true);
		
	}
	
	//---------------Canceled Order----------------------------
	public static void cancelOrder(){
	L1: do{
		clearConsole();
		System.out.printf("--------------------------------------------------------------------------------------------------------\n");
		System.out.printf("|                                               CANCEL ORDER                                           |\n");
		System.out.printf("--------------------------------------------------------------------------------------------------------\n");
		System.out.printf("\n\n");
		System.out.printf("------------------------------------------------------------------------\n");
		System.out.printf("| %-10s | %-12s | %-15s | %-8s | %-11s |\n", "Order ID", "Customer ID", "Name", "Quantity", "Order Value");
		System.out.printf("------------------------------------------------------------------------\n");
		for (int i = 0; i < orderStatusArray.length; i++)
		{
			if(orderStatusArray[i] == CANCELLED){
				System.out.printf("| %-10s | %-12s | %-15s | %-8d | %-11.2f |\n", orderIDArray[i], customerIDArray[i], customerNameArray[i], burgerQuantityArray[i], totalValueArray[i]);
				System.out.printf("------------------------------------------------------------------------\n");
			}
			}
			System.out.print("Do you want goto home page (Y/N) : ");
							char op = input.next().charAt(0);
							if(op == 'Y' || op == 'y'){
								homePage(); 
							}else if(op == 'N' || op == 'n'){
								viewOrders();
							}else{
								System.out.println("Invalid Input.. Try Again");
								break L1 ;
							}
		}while(true);
		
	}
	
	//---------------Index of OrderId----------------------------
	public static int indexOfOrderId(String orderId){
		int index=-1;
		for (int i = 0; i < orderIDArray.length; i++)
		{
			if (orderIDArray[i].equalsIgnoreCase(orderId)) {
				index=i;
				break;
			}
		}
		return index;
		
	}
	
	//---------------Search CustomerID----------------------------
	public static boolean searchCustomerID(String[] custIdArray, String custId){
		for (int i = 0; i < custIdArray.length; i++)
		{
			if(custIdArray[i].equalsIgnoreCase(custId)){
				return true;
			}
		}
		return false;
	}
	
	//-----------------Search customer name-------------
	public static boolean search(String[] ar, String cusName){
		for (int i = 0; i < ar.length; i++){
			if(ar[i].equalsIgnoreCase(cusName)){
				return true;
			}
		}
		return false;	
	}
	
	//---------------Extend Array----------------------------
	public static void extendArrays(){
		int size = customerIDArray.length;
		String[] temporderIDArray = new String[size+1];
		String[]  tempcustomerIDArray = new String[size+1];
		String[] tempcustomerNameArray = new String[size+1];
		int[] tempburgerQuantityArray = new int[size+1];
		double[] temptotalValueArray = new double[size+1];
		int[] temporderStatusArray = new int[size+1];
		
		for (int i = 0; i < size; i++)
		{
			temporderIDArray[i] = orderIDArray[i];
			tempcustomerIDArray[i] = customerIDArray[i];
			tempcustomerNameArray[i] = customerNameArray[i];
			tempburgerQuantityArray[i] = burgerQuantityArray[i];
			temptotalValueArray[i] = totalValueArray[i];
			temporderStatusArray[i] = orderStatusArray[i];
		}
		
		orderIDArray = temporderIDArray;
		customerIDArray = tempcustomerIDArray;
		customerNameArray = tempcustomerNameArray;
		burgerQuantityArray = tempburgerQuantityArray;
		totalValueArray = temptotalValueArray;
		orderStatusArray = temporderStatusArray;
	}
	
	//---------------isValidBurgerQuantity-----------------------------
	public static boolean isValidBurgerQuantity(int burgerQuantity){
		if(burgerQuantity <= 0){
				return false;
		}
		return true;
	}
	
	
	//---------------INDEX OF CUSTOMER ID-----------------------------
	public static int indexOfCustomerId(String CustomerID){
		for (int i = 0; i < customerIDArray.length; i++)
		{
			if(customerIDArray[i].equalsIgnoreCase(CustomerID)){
				return i;
			}
		}
		return -1;
	}
	
	//---------------Customer Name Validation-----------------------------
	public static boolean isValidCustomerName(String customerName){
		for(int i=0; i<customerName.length(); i++){
			if((customerName.charAt(i) >= 65 && customerName.charAt(i) <= 90) || (customerName.charAt(i) >= 97   &&  customerName.charAt(i) <= 122)){
				return true;
			}
		}
			return false; 
	}
	
	//---------------Customer ID Validation-----------------------------
	public static boolean isValidCustomerId(String customerID){
		if(customerID.length()!=10){
			return false;
		}
		if(customerID.charAt(0)!='0'){
			return false;
		}
		for (int i = 1; i < customerID.length(); i++)
		{
			if(customerID.charAt(i)<48 || customerID.charAt(i)>57){
				return false;
			}
		}
		return true;
	}
	
	//---------------ORDER ID GENERATE-----------------------------
	public static String generateOrderID(){
		if(orderIDArray.length<=0){
			return "B0001";
		}
		String lastOrderId = orderIDArray[orderIDArray.length-1];
		int orderIdNumber = Integer.parseInt(lastOrderId.substring(1));
		String newOrderId = String.format("B%04d",orderIdNumber+1);
		return newOrderId;
	}
	
	//---------------CLEAR CONSOLE------------------------------------
	public static void clearConsole(){
		final String os = System.getProperty("os.name"); 
		try{
			if(os.contains("Windows")){
				new ProcessBuilder("cmd","/c","cls").inheritIO().start().waitFor();
			}else{
				System.out.print("\033[H\033[2J");
				System.out.flush();
			}
		}catch(final Exception e){
			e.printStackTrace();
			//Handle any exceptions.
		}
	}
	//---------------Exit From Programe-----------------------------------
	public static void exit(){
		clearConsole();
		System.out.println("\n\t\tYou left the programme...\n");
		System.exit(0);
	}
		
}
