package hw5;

//import Arrayhw1.TestTimes;
//import hw4.TestTimesInterface;

public class QueueDriver implements QueueDriverInterface{

//	private static final int queueTestType = 0;
//	private static final int Enqueue = 0;
//	private static final int TimeUnits = 0;

	@Override
	public QueueInterface<String> createQueue(QueueType queueType, TestType testType) {
		QueueInterface<String> diff; 
		if(queueType==QueueDriverInterface.QueueType.ArrayBasedQueue) {
			diff= new ArrayBasedQueue<String>();
		}else if(queueType ==QueueDriverInterface.QueueType.LinkedQueue) {
			diff= new LinkedQueue<String>();
		}else {
			diff= new LinkedQueue<String>();
		}
		if(testType == QueueDriverInterface.TestType.Dequeue) {
			for(int i=1; i <= 10000;i++) {
				diff.enqueue("String " + i);
			}
			}else if(testType == QueueDriverInterface.TestType.DequeueRandom) {
				for(int i=1; i <= 10000;i++) {
					diff.enqueue("String " + i);
				}
			}else {
				for(int i=1; i <= 10000;i++) {
					diff.enqueue("String " + i);
					diff.dequeue();
				}
			}
		return diff;
		
	}

	@Override
	public Object[] runTestCase(QueueType queueType, TestType queueTestType, int numberOfTimes) {
		TestTimes myTest = new TestTimes();
		Object [] arr = new Object[numberOfTimes*2+1];
		QueueInterface<String> a;


		switch(queueTestType) {
		case Enqueue:
			for(int i=0; i < numberOfTimes;i++) {
				a=createQueue(queueType,queueTestType);
				QueueInterface<String> arrCopy =a.copy();
				long startTime =System.nanoTime();
				for(int j=1; j <=10000; j++) {
					a.enqueue("String " + i);
				}
				long endTime = System.nanoTime();
				long time = endTime-startTime;
				QueueInterface<String> copy2 =  a.copy();

				myTest.addTestTime(time);
				arr[2*i]=arrCopy;
				arr[2*i+1]=copy2;
			}
			break;
			
			case Dequeue:
				for(int i=0; i < numberOfTimes;i++) {
					a=createQueue(queueType,queueTestType);
					QueueInterface<String> arrCopy =a.copy();
					long startTime =System.nanoTime();
					for(int j=1; j <=10000; j++) {
						a.dequeue();
					}
					long endTime = System.nanoTime();
					long time = endTime-startTime;
					QueueInterface<String> copy2 =  a.copy();

					myTest.addTestTime(time);
					arr[2*i]=arrCopy;
					arr[2*i+1]=copy2;
				}
				break;
				

			
				case DequeueRandom:
					for(int i=0; i < numberOfTimes;i++) {
						a=createQueue(queueType,queueTestType);
						QueueInterface<String> arrCopy =a.copy();
						long startTime =System.nanoTime();
						for(int j=1; j <=10000; j++) {
							a.dequeue();
						}
						long endTime = System.nanoTime();
						long time = endTime-startTime;
						QueueInterface<String> copy2 =  a.copy();

						myTest.addTestTime(time);
						arr[2*i]=arrCopy;
						arr[2*i+1]=copy2;
					}
					break;
		default:
			break;
		}
		arr[numberOfTimes*2]=myTest;
		return arr;
	}

	public static void main(String [] args) {
		LinkedQueue<String> linkQueue = new LinkedQueue<String>();
		ArrayBasedQueue<String> arrQueue = new ArrayBasedQueue<String>();
		QueueDriver sD = new QueueDriver();
		TestTimes myTest = new TestTimes();
		Object [] arr;
		double sec = 0;
		double avg=0;
		double memUsed=0;
		
		sD.createQueue(QueueType.LinkedQueue, TestType.Enqueue);
		for(int i=0; i < 1000;i++) {
			linkQueue.enqueue("String " + i+1);
		}
		arr=sD.runTestCase(QueueType.LinkedQueue, TestType.Enqueue, 10);
		TestTimes obj = (TestTimes)arr[arr.length-1];
		obj.setTimeUnits(TestTimesInterface.TimeUnits.MicroSeconds);
		for(int i=0; i <obj.getTestTimes().length; i++) {
			sec =(double)obj.getTestTimes()[i];
			avg +=(double)obj.getTestTimes()[i];
			String secRounded =String.format("%.3f", sec);
			//int a = i+1;
			//System.out.print( "Run      " + a);
			
			System.out.print(secRounded + "   ");
		}
		String testTimesAvg =String.format("%.3f", obj.getAverageTestTime());
		System.out.println(testTimesAvg + " (TIME, TIME AVG)");
		obj.setMemoryUnits(TestTimesInterface.MemoryUnits.KiloBytes);
		for(int i=0; i <obj.getMemoryUsages().length; i++) {
			sec =(double)obj.getMemoryUsages()[i];
			avg +=(double)obj.getMemoryUsages()[i];
			String secRounded =String.format("%.3f", sec);
			int a = i+1;
			System.out.print(secRounded+ "   ");
			
		}
		//System.out.print("(Time)");
		//System.out.println(obj.getAverageTestTime());
		String memoryAvg =String.format("%.3f", obj.getAverageMemoryUsage());
		System.out.println(memoryAvg + " (MEMORY, MEMORY AVG)") ;
		System.out.println();
		
		sD.createQueue(QueueType.ArrayBasedQueue, TestType.Enqueue);
		for(int i=0; i < 1000;i++) {
			linkQueue.enqueue("String " + i+1);
		}
		arr=sD.runTestCase(QueueType.ArrayBasedQueue, TestType.Enqueue, 10);
		 obj = (TestTimes)arr[arr.length-1];
		obj.setTimeUnits(TestTimesInterface.TimeUnits.MicroSeconds);
		for(int i=0; i <obj.getTestTimes().length; i++) {
			sec =(double)obj.getTestTimes()[i];
			avg +=(double)obj.getTestTimes()[i];
			String secRounded =String.format("%.3f", sec);
			//int a = i+1;
			//System.out.print( "Run      " + a);
			
			System.out.print(secRounded + "   ");
		}
		 testTimesAvg =String.format("%.3f", obj.getAverageTestTime());
		System.out.println(testTimesAvg + " (TIME, TIME AVG)");
		obj.setMemoryUnits(TestTimesInterface.MemoryUnits.KiloBytes);
		for(int i=0; i <obj.getMemoryUsages().length; i++) {
			sec =(double)obj.getMemoryUsages()[i];
			avg +=(double)obj.getMemoryUsages()[i];
			String secRounded =String.format("%.3f", sec);
			int a = i+1;
			System.out.print(secRounded+ "   ");
			
		}
		//System.out.print("(Time)");
		//System.out.println(obj.getAverageTestTime());
		 memoryAvg =String.format("%.3f", obj.getAverageMemoryUsage());
		System.out.println(memoryAvg + " (MEMORY, MEMORY AVG)") ;
		System.out.println();
	//
		
		////
		///
		///
		///
		///
		///
		///
		///
		///
		///
		///
		///
		///
		///
		sD.createQueue(QueueType.LinkedQueue, TestType.Dequeue);
		for(int i=0; i < 1000;i++) {
			linkQueue.enqueue("String " + i+1);
		}
		arr=sD.runTestCase(QueueType.LinkedQueue, TestType.Dequeue, 10);
		obj = (TestTimes)arr[arr.length-1];
		obj.setTimeUnits(TestTimesInterface.TimeUnits.MicroSeconds);
		for(int i=0; i <obj.getTestTimes().length; i++) {
			sec =(double)obj.getTestTimes()[i];
			avg +=(double)obj.getTestTimes()[i];
			String secRounded =String.format("%.3f", sec);
			//int a = i+1;
			//System.out.print( "Run      " + a);
			
			System.out.print(secRounded + "   ");
		}
		 testTimesAvg =String.format("%.3f", obj.getAverageTestTime());
		System.out.println(testTimesAvg + " (TIME, TIME AVG)");
		obj.setMemoryUnits(TestTimesInterface.MemoryUnits.KiloBytes);
		for(int i=0; i <obj.getMemoryUsages().length; i++) {
			sec =(double)obj.getMemoryUsages()[i];
			avg +=(double)obj.getMemoryUsages()[i];
			String secRounded =String.format("%.3f", sec);
			int a = i+1;
			System.out.print(secRounded+ "   ");
			
		}
		//System.out.print("(Time)");
		//System.out.println(obj.getAverageTestTime());
		 memoryAvg =String.format("%.3f", obj.getAverageMemoryUsage());
		System.out.println(memoryAvg + " (MEMORY, MEMORY AVG)") ;
		System.out.println();
		
		sD.createQueue(QueueType.ArrayBasedQueue, TestType.Dequeue);
		for(int i=0; i < 1000;i++) {
			linkQueue.enqueue("String " + i+1);
		}
		arr=sD.runTestCase(QueueType.ArrayBasedQueue, TestType.Dequeue, 10);
		 obj = (TestTimes)arr[arr.length-1];
		obj.setTimeUnits(TestTimesInterface.TimeUnits.MicroSeconds);
		for(int i=0; i <obj.getTestTimes().length; i++) {
			sec =(double)obj.getTestTimes()[i];
			avg +=(double)obj.getTestTimes()[i];
			String secRounded =String.format("%.3f", sec);
			//int a = i+1;
			//System.out.print( "Run      " + a);
			
			System.out.print(secRounded + "   ");
		}
		 testTimesAvg =String.format("%.3f", obj.getAverageTestTime());
		System.out.println(testTimesAvg + " (TIME, TIME AVG)");
		obj.setMemoryUnits(TestTimesInterface.MemoryUnits.KiloBytes);
		for(int i=0; i <obj.getMemoryUsages().length; i++) {
			sec =(double)obj.getMemoryUsages()[i];
			avg +=(double)obj.getMemoryUsages()[i];
			String secRounded =String.format("%.3f", sec);
			int a = i+1;
			System.out.print(secRounded+ "   ");
			
		}
		//System.out.print("(Time)");
		//System.out.println(obj.getAverageTestTime());
		 memoryAvg =String.format("%.3f", obj.getAverageMemoryUsage());
		System.out.println(memoryAvg + " (MEMORY, MEMORY AVG)") ;
		System.out.println();
		
		
		///
		///
		///
		///
		///
		///
		///
		///
		///
		///
		///
		///
		//
		
		
		
		
		
		
		sD.createQueue(QueueType.LinkedQueue, TestType.DequeueRandom);
		for(int i=0; i < 1000;i++) {
			linkQueue.enqueue("String " + i+1);
		}
		arr=sD.runTestCase(QueueType.LinkedQueue, TestType.DequeueRandom, 10);
		 obj = (TestTimes)arr[arr.length-1];
		obj.setTimeUnits(TestTimesInterface.TimeUnits.MicroSeconds);
		for(int i=0; i <obj.getTestTimes().length; i++) {
			sec =(double)obj.getTestTimes()[i];
			avg +=(double)obj.getTestTimes()[i];
			String secRounded =String.format("%.3f", sec);
			//int a = i+1;
			//System.out.print( "Run      " + a);
			
			System.out.print(secRounded + "   ");
		}
		 testTimesAvg =String.format("%.3f", obj.getAverageTestTime());
		System.out.println(testTimesAvg + " (TIME, TIME AVG)");
		obj.setMemoryUnits(TestTimesInterface.MemoryUnits.KiloBytes);
		for(int i=0; i <obj.getMemoryUsages().length; i++) {
			sec =(double)obj.getMemoryUsages()[i];
			avg +=(double)obj.getMemoryUsages()[i];
			String secRounded =String.format("%.3f", sec);
			int a = i+1;
			System.out.print(secRounded+ "   ");
			
		}
		//System.out.print("(Time)");
		//System.out.println(obj.getAverageTestTime());
		 memoryAvg =String.format("%.3f", obj.getAverageMemoryUsage());
		System.out.println(memoryAvg + " (MEMORY, MEMORY AVG)") ;
		System.out.println();
		
		sD.createQueue(QueueType.ArrayBasedQueue, TestType.DequeueRandom);
		for(int i=0; i < 1000;i++) {
			linkQueue.enqueue("String " + i+1);
		}
		arr=sD.runTestCase(QueueType.ArrayBasedQueue, TestType.DequeueRandom, 10);
		 obj = (TestTimes)arr[arr.length-1];
		obj.setTimeUnits(TestTimesInterface.TimeUnits.MicroSeconds);
		for(int i=0; i <obj.getTestTimes().length; i++) {
			sec =(double)obj.getTestTimes()[i];
			avg +=(double)obj.getTestTimes()[i];
			String secRounded =String.format("%.3f", sec);
			//int a = i+1;
			//System.out.print( "Run      " + a);
			
			System.out.print(secRounded + "   ");
		}
		 testTimesAvg =String.format("%.3f", obj.getAverageTestTime());
		System.out.println(testTimesAvg + " (TIME, TIME AVG)");
		obj.setMemoryUnits(TestTimesInterface.MemoryUnits.KiloBytes);
		for(int i=0; i <obj.getMemoryUsages().length; i++) {
			sec =(double)obj.getMemoryUsages()[i];
			avg +=(double)obj.getMemoryUsages()[i];
			String secRounded =String.format("%.3f", sec);
			int a = i+1;
			System.out.print(secRounded+ "   ");
			
		}
		//System.out.print("(Time)");
		//System.out.println(obj.getAverageTestTime());
		 memoryAvg =String.format("%.3f", obj.getAverageMemoryUsage());
		System.out.println(memoryAvg + " (MEMORY, MEMORY AVG)") ;
		System.out.println();
		
		
		
		
		
		
		
		
		
		
		
		
		
//		sD.createQueue(QueueType.LinkedQueue, TestType.Enqueue);
//		for(int i=0; i < 1000;i++) {
//			linkQueue.enqueue("String " + i+1);
//		}
//		arr=sD.runTestCase(QueueType.LinkedQueue, TestType.Enqueue, 10);
//		 obj = (TestTimes)arr[arr.length-1];
//		obj.setTimeUnits(TestTimesInterface.TimeUnits.MilliSeconds);
//		for(int i=0; i <obj.getTestTimes().length; i++) {
//			sec =(double)obj.getTestTimes()[i];
//			avg +=(double)obj.getTestTimes()[i];
//			String secRounded =String.format("%.3f", sec);
//			//int a = i+1;
//			//System.out.print( "Run      " + a);
//			
//			System.out.print(secRounded + "   ");
//		}
//		 testTimesAvg =String.format("%.3f", obj.getAverageTestTime());
//		System.out.println(testTimesAvg + " (TIME, TIME AVG)");
//		obj.setMemoryUnits(TestTimesInterface.MemoryUnits.KiloBytes);
//		for(int i=0; i <obj.getMemoryUsages().length; i++) {
//			sec =(double)obj.getMemoryUsages()[i];
//			avg +=(double)obj.getMemoryUsages()[i];
//			String secRounded =String.format("%.3f", sec);
//			int a = i+1;
//			System.out.print(secRounded+ "   ");
//			
//		}
//		//System.out.print("(Time)");
//		//System.out.println(obj.getAverageTestTime());
//		 memoryAvg =String.format("%.3f", obj.getAverageMemoryUsage());
//		System.out.println(memoryAvg + " (MEMORY, MEMORY AVG)") ;
//		System.out.println();
//		
//		sD.createQueue(QueueType.ArrayBasedQueue, TestType.Enqueue);
//		for(int i=0; i < 1000;i++) {
//			linkQueue.enqueue("String " + i+1);
//		}
//		arr=sD.runTestCase(QueueType.ArrayBasedQueue, TestType.Enqueue, 10);
//		 obj = (TestTimes)arr[arr.length-1];
//		obj.setTimeUnits(TestTimesInterface.TimeUnits.MilliSeconds);
//		for(int i=0; i <obj.getTestTimes().length; i++) {
//			sec =(double)obj.getTestTimes()[i];
//			avg +=(double)obj.getTestTimes()[i];
//			String secRounded =String.format("%.3f", sec);
//			//int a = i+1;
//			//System.out.print( "Run      " + a);
//			
//			System.out.print(secRounded + "   ");
//		}
//		 testTimesAvg =String.format("%.3f", obj.getAverageTestTime());
//		System.out.println(testTimesAvg + " (TIME, TIME AVG)");
//		obj.setMemoryUnits(TestTimesInterface.MemoryUnits.KiloBytes);
//		for(int i=0; i <obj.getMemoryUsages().length; i++) {
//			sec =(double)obj.getMemoryUsages()[i];
//			avg +=(double)obj.getMemoryUsages()[i];
//			String secRounded =String.format("%.3f", sec);
//			int a = i+1;
//			System.out.print(secRounded+ "   ");
//			
//		}
//		//System.out.print("(Time)");
//		//System.out.println(obj.getAverageTestTime());
//		 memoryAvg =String.format("%.3f", obj.getAverageMemoryUsage());
//		System.out.println(memoryAvg + " (MEMORY, MEMORY AVG)") ;
//		System.out.println();
//	//
//		//
//		//
//		//
//		
//		//
//		
//		
//		
//		sD.createQueue(QueueType.LinkedQueue, TestType.Enqueue);
//		for(int i=0; i < 1000;i++) {
//			linkQueue.enqueue("String " + i+1);
//		}
//		arr=sD.runTestCase(QueueType.LinkedQueue, TestType.Enqueue, 10);
//		 obj = (TestTimes)arr[arr.length-1];
//		obj.setTimeUnits(TestTimesInterface.TimeUnits.NanoSeconds);
//		for(int i=0; i <obj.getTestTimes().length; i++) {
//			sec =(double)obj.getTestTimes()[i];
//			avg +=(double)obj.getTestTimes()[i];
//			String secRounded =String.format("%.3f", sec);
//			//int a = i+1;
//			//System.out.print( "Run      " + a);
//			
//			System.out.print(secRounded + "   ");
//		}
//		testTimesAvg =String.format("%.3f", obj.getAverageTestTime());
//		System.out.println(testTimesAvg + " (TIME, TIME AVG)");
//		obj.setMemoryUnits(TestTimesInterface.MemoryUnits.KiloBytes);
//		for(int i=0; i <obj.getMemoryUsages().length; i++) {
//			sec =(double)obj.getMemoryUsages()[i];
//			avg +=(double)obj.getMemoryUsages()[i];
//			String secRounded =String.format("%.3f", sec);
//			int a = i+1;
//			System.out.print(secRounded+ "   ");
//			
//		}
//		//System.out.print("(Time)");
//		//System.out.println(obj.getAverageTestTime());
//		 memoryAvg =String.format("%.3f", obj.getAverageMemoryUsage());
//		System.out.println(memoryAvg + " (MEMORY, MEMORY AVG)") ;
//		System.out.println();
//		
//		sD.createQueue(QueueType.ArrayBasedQueue, TestType.Enqueue);
//		for(int i=0; i < 1000;i++) {
//			linkQueue.enqueue("String " + i+1);
//		}
//		arr=sD.runTestCase(QueueType.ArrayBasedQueue, TestType.Enqueue, 10);
//		 obj = (TestTimes)arr[arr.length-1];
//		obj.setTimeUnits(TestTimesInterface.TimeUnits.NanoSeconds);
//		for(int i=0; i <obj.getTestTimes().length; i++) {
//			sec =(double)obj.getTestTimes()[i];
//			avg +=(double)obj.getTestTimes()[i];
//			String secRounded =String.format("%.3f", sec);
//			//int a = i+1;
//			//System.out.print( "Run      " + a);
//			
//			System.out.print(secRounded + "   ");
//		}
//		 testTimesAvg =String.format("%.3f", obj.getAverageTestTime());
//		System.out.println(testTimesAvg + " (TIME, TIME AVG)");
//		obj.setMemoryUnits(TestTimesInterface.MemoryUnits.KiloBytes);
//		for(int i=0; i <obj.getMemoryUsages().length; i++) {
//			sec =(double)obj.getMemoryUsages()[i];
//			avg +=(double)obj.getMemoryUsages()[i];
//			String secRounded =String.format("%.3f", sec);
//			int a = i+1;
//			System.out.print(secRounded+ "   ");
//			
//		}
//		//System.out.print("(Time)");
//		//System.out.println(obj.getAverageTestTime());
//		 memoryAvg =String.format("%.3f", obj.getAverageMemoryUsage());
//		System.out.println(memoryAvg + " (MEMORY, MEMORY AVG)") ;
//		System.out.println();
//	
//		
		
	}
}
