package Singelton;

/*

public enum DbConnection {
	
	INSTANCE;
	
	public void something() {
		System.out.println("This is a connection");
	}
	
}

*/


/*

public class DbConnection {
	
	private DbConnection() {
		System.out.println("Created the DB connection");
	}
	
	public static class Initializer{
		public static DbConnection obj = new DbConnection();
	}
	
}

*/

/*

public class DbConnection {
	
	private static volatile DbConnection obj;
	
	
	private DbConnection() {
		System.out.println("Created Db connection");
	}
	
	static DbConnection createConnection() {
			if(obj==null) {
				synchronized(DbConnection.class) {
					if(obj==null) {
						obj = new DbConnection();
					}
				}
			}
			return obj;
	}
	
}

*/
