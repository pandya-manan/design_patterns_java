package iterator;

public class MainApp {
	
	public static void main(String[] args)
	{
		CourseCatalog courseCatalog=new CourseCatalog();
		courseCatalog.addCourse(new Course("Web Services and Service Oriented Architecture"));
		courseCatalog.addCourse(new Course("Human Behaviour Management"));
		courseCatalog.addCourse(new Course("Software Design and Testing"));
		courseCatalog.addCourse(new Course("Web and Mobile Development"));
		courseCatalog.addCourse(new Course("Advanced Algorithms"));
		
		PatternIterator<Course> courseIterator=courseCatalog.iterator();
		
		System.out.println("-----------------COURSES---------------------");
		while(courseIterator.hasNext())
		{
			Course tempCourse=courseIterator.next();
			System.out.println(tempCourse.getName());
		}
	}

}
