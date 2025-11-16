package config;
import java.util.HashMap;
import java.util.Map;

public class AppConfig {
    public static volatile AppConfig instance=null;
    private Map<String,String> config= new HashMap<>();

    private AppConfig(){
        config.put("app.name","FoodOrderApp");
        config.put("db.url","jdbc:mysql://localhost:3000/dbName");
        config.put("payment.gateway","stripe");
        config.put("tax.rate","0.08");
    }

    public String getConfig(String key){
        return this.config.get(key);
    }
    public void setConfig(String key,String value){
        this.config.put(key,value);
    }

    public static AppConfig getInstance(){
        if(instance==null){
            synchronized(AppConfig.class){
                if(instance==null) instance=new AppConfig();
            }
        }
        return instance;
    }

}
