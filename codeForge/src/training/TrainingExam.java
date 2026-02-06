package training;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class TrainingExam {
	public static void main(String[] args) {
		List<List<String>> logs = new ArrayList<>();
		logs.add(Arrays.asList("05-02-2024","09:15","Error","disk failure"));
		logs.add(Arrays.asList("12-03-2023","18:45","Critical","server crash"));
		logs.add(Arrays.asList("25-12-2022","23:59","Error","connection lost"));
		logs.add(Arrays.asList("01-01-2025","00:10","Error","startup failed"));
		logs.add(Arrays.asList("14-07-2023","11:30","Critical","memory overflow"));

		logs.add(Arrays.asList("09-08-2021","16:20","Error","timeout occurred"));
		logs.add(Arrays.asList("30-09-2024","07:05","Error","authentication failed"));
		logs.add(Arrays.asList("18-10-2022","13:50","Critical","database down"));
		logs.add(Arrays.asList("02-11-2023","19:40","Error","file not found"));
		logs.add(Arrays.asList("21-11-2024","21:10","Critical","network unreachable"));

		logs.add(Arrays.asList("06-12-2020","05:55","Error","invalid input"));
		logs.add(Arrays.asList("15-01-2023","14:25","Critical","CPU overheating"));
		logs.add(Arrays.asList("27-02-2022","10:10","Error","permission denied"));
		logs.add(Arrays.asList("08-03-2024","12:00","Error","service stopped"));
		logs.add(Arrays.asList("19-04-2021","17:35","Critical","kernel panic"));

		logs.add(Arrays.asList("03-05-2023","08:45","Error","failed update"));
		logs.add(Arrays.asList("22-06-2022","20:15","Critical","system reboot"));
		logs.add(Arrays.asList("11-07-2024","15:55","Error","API failure"));
		logs.add(Arrays.asList("29-08-2023","09:30","Critical","storage full"));
		logs.add(Arrays.asList("17-09-2021","22:50","Error","unknown exception"));

		logs.add(Arrays.asList("04-10-2025","06:40","Error","backup failed"));
		logs.add(Arrays.asList("13-11-2022","18:05","Critical","power failure"));
		logs.add(Arrays.asList("26-12-2023","23:20","Error","login failed"));
		logs.add(Arrays.asList("07-01-2024","01:15","Critical","service unavailable"));
		logs.add(Arrays.asList("16-02-2025","13:00","Error","disk read error"));

		logs.add(Arrays.asList("28-03-2023","04:25","Error","packet loss"));
		logs.add(Arrays.asList("09-04-2022","11:45","Critical","firewall breach"));
		logs.add(Arrays.asList("20-05-2021","16:00","Error","resource missing"));
		logs.add(Arrays.asList("31-06-2024","19:15","Critical","application crash"));
		logs.add(Arrays.asList("10-07-2023","07:30","Error","session expired"));

		logs.add(Arrays.asList("05-08-2022","22:10","Error","data corruption"));
		logs.add(Arrays.asList("14-09-2025","09:50","Critical","hardware failure"));
		logs.add(Arrays.asList("23-10-2024","12:35","Error","configuration error"));
		logs.add(Arrays.asList("01-11-2021","17:25","Critical","DNS failure"));
		logs.add(Arrays.asList("12-12-2023","20:00","Error","unknown bug"));
		logs.add(Arrays.asList("12-12-2023","23:50","Error","unknown bug"));
		logs.add(Arrays.asList("12-12-2023","16:00","Error","unknown bug"));
		
		logs.add(Arrays.asList("28-03-2023","04:25","Success","packet loss"));
		logs.add(Arrays.asList("09-04-2022","11:45","Success","firewall breach"));
		logs.add(Arrays.asList("20-05-2021","16:00","Success","resource missing"));
		logs.add(Arrays.asList("31-06-2024","19:15","Success","application crash"));
		logs.add(Arrays.asList("10-07-2023","07:30","Success","session expired"));

//		Stream Way
//        logs.stream()
//        		.filter((list) -> (list.get(2).contains("Error") || list.get(2).contains("Critical")))
//        		.sorted((list1, list2) -> comp(list1.get(0), list2.get(0), list1.get(1), list2.get(1)))
//        		.forEach(System.out :: println);
        
		
//		Iterative Way
        int count = 0;
        List<List<String>> newLogs = new ArrayList<List<String>>();
        
        for(int i=0 ; i<logs.size() ; i++) {
	        	List<String> list = logs.get(i);
	        	
	        	if(list.get(2).contains("Error") || list.get(2).contains("Critical")) {
	        		newLogs.add(list);
	        	}
        }
        Collections.sort(newLogs, (list1, list2) -> comp(list1.get(0), list2.get(0), list1.get(1), list2.get(1)));
        newLogs.forEach(System.out :: println);
        
		
	}
	
//	To compare Date and Time
	public static int comp(String date1, String date2, String time1, String time2) {
		date1 = swapDate(date1);
		date2 = swapDate(date2);
		
		
		if(date1.equals(date2)) {
			return time1.compareTo(time2);
		}
		return date1.compareTo(date2);
	}
	
//	To Order the Date
	public static String swapDate(String str) {
		String arr[] = str.split("-");
		
		
		return arr[2]+arr[1]+arr[0];
	}
}


//List<List<String>> filtederLogs = logs.stream()
//.filter((list) -> (list.get(2).contains("Error") || list.get(2).contains("Critical")))
//.sorted((list1, list2) -> {
//	if(list1.get(0).equals(list2.get(0))) {
//		return list1.get(1).compareTo(list2.get(1));
//	}
//	return list1.get(0).compareTo(list2.get(0));
//}).toList();