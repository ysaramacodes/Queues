package hw5;

public class TestTimes implements TestTimesInterface{
private final int size=10;
private long[] arr = new long [size];
private double [] memUsage = new double[size];
private int count =0;
private int memTimes =0;
private TimeUnits timeUnits;
private MemoryUnits memoryUnits;
public TestTimes() {
	timeUnits=TestTimesInterface.TimeUnits.NanoSeconds;
	memoryUnits=TestTimesInterface.MemoryUnits.Bytes;
}
@Override
public TimeUnits getTimeUnits() {
	return this.timeUnits;
	
}
@Override
public void setTimeUnits(TimeUnits timeUnits) {
	this.timeUnits=timeUnits;
	
}
@Override
public MemoryUnits getMemoryUnits() {
	// TODO Auto-generated method stub
	return memoryUnits;
}
@Override
public void setMemoryUnits(MemoryUnits memoryUnits) {
	// TODO Auto-generated method stub
	this.memoryUnits=memoryUnits;
	
}
@Override
public double getLastTestTime() {
	 if(arr[0]==0||arr[count-1]==0){
         return 0;
     }
	 
         return convertTime(arr[count-1]);
}
@Override
public double getLastMemoryUsage() {
	 if(memUsage[0]==0||memUsage[memTimes-1]==0){
         return 0;
     }
	 
         return convertMemory(memUsage[memTimes-1]);
}
@Override
public double[] getTestTimes() {
	double [] copy =new double[size];
	for(int i=0;i<this.arr.length;i++) {
		copy[i]=convertTime(arr[i]);
		
	}
	return copy;
}
@Override
public double[] getMemoryUsages() {
	double [] copy =new double[size];
	for(int i=0;i<this.memUsage.length;i++) {
		copy[i]=convertMemory(memUsage[i]);
		
	}
	return copy;
}
@Override
public void resetTestTimes() {
	 for(int i=0; i < arr.length;i++){
         arr[i]=0;
      }
	
}
@Override
public void addTestTime(long runTime) {
	
	   if(count<size){
		   arr[count] = runTime;
		   this.memUsage[memTimes] = this.memoryUsage();
		   memTimes++;
		     count++;
	   }else{

		    
		    for(int i=1; i < count; i++){
		        
		       arr[i-1]=arr[i];
		       this.memUsage[i-1]=this.memUsage[i];
		    }
		    arr[count-1]=runTime;
		    memUsage[memTimes-1]=this.memoryUsage();
		    
	   }
	   
	
}
@Override
public double getAverageTestTime() {
	if(arr[0]==0){
        return 0;
       }else{
        double sum =0;
        int count2=0;
          for(int i=0; i < count; i++){
        if(arr[i]!=0){
        
        sum +=convertTime(arr[i]);
        count2++;
        }
    }
    double avg = sum / count2;
    return avg;
    
}
}
@Override
public double getAverageMemoryUsage() {
if(this.memTimes==0) {
	return 0;
}
else{
    double sum =0;
    int count2=0;
      for(int i=0; i < memTimes; i++){
    if(memUsage[i]!=0){
    
    sum +=convertMemory(memUsage[i]);
    count2++;
    }
}
double avg = sum / count2;
return avg;

}



}
private double convertMemory(double num) {
	switch(memoryUnits) {
	case MegaBytes:
		return num/1048576.0;
		
	case KiloBytes:
		return num/1024.0;
	case Bytes:
		return num;
	}
	return 0;
}
private double convertTime(long time) {
	switch(timeUnits) {
	case Seconds:
		return time/1000000000.0;
		
	case MilliSeconds:
		return time/1000000.0;
	
	case MicroSeconds:
		return time/1000.0;

	case NanoSeconds:
		return time/1.0;
		
	}
	return 0;
}
private double memoryUsage() {
	Runtime rt = Runtime.getRuntime();
	double mem = rt.totalMemory()-rt.freeMemory();
	return mem;
}
}