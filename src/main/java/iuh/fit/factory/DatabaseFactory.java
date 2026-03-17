package iuh.fit.factory;


public class DatabaseFactory {

    public static Database createDatabase(String type){

        if(type.equalsIgnoreCase("mysql")){
            return new MySQLDatabase();
        }

        if(type.equalsIgnoreCase("postgres")){
            return new PostgresDatabase();
        }

        return null;
    }
}