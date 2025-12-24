package Utils;

import org.awaitility.core.ConditionTimeoutException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import static org.awaitility.Awaitility.given;

public class DbUtils {
    private static final Logger logger = LoggerFactory.getLogger(DbUtils.class);

    private final JdbcTemplate jdbc;

    public DbUtils(Map<String, Object> config) {
        String userName = (String) config.get("uname");
        String password = (String) config.get("pwd");
        String driver = (String) "oracle.jdbc.driver.OracleDriver";
        String connecUrl = (String) config.get("url");

        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setUsername(userName);
        dataSource.setPassword(password);
        dataSource.setDriverClassName(driver);
        dataSource.setUrl(connecUrl);

        jdbc = new JdbcTemplate(dataSource);
        logger.info("Initialize the JDBC template: {}", connecUrl);
    }

    public static String GetToken() {
        String Client_Secret = "";
//        Client_Secret = System.getenv("BEARER_TOKEN");

        if (System.getProperty("karate.env").equals("QA")) {
            Client_Secret = "eyJhbGciOiJSUzI1NiIsImtpZCI6InJzYWtleTQiLCJ4NXQiOiJhUnU1bkxlNUg4WURfdVhrakpoR296VUs4bnMiLCJwaS5hdG0iOiIxIn0.eyJzY29wZSI6W10sImNsaWVudF9pZCI6ImRmX2F1X2V4Y2hhbmdlIiwiaXNzIjoiaHR0cHM6Ly9mZWRzc29xYS5lcXVpZmF4LmNvbSIsImp0aSI6ImJIYjFVN0Jud2ZWTEVZTUoiLCJleHAiOjE3NjYxMTY0MDB9.MKfkbOHdW6oIwDqNH9dnrYfh_LcufQnVLg_VAVgAHOIpW04njgWTkLl-8bKqJ3YHYtoHYgRBjNJj0PNZjJ30bbXrge2nV_LSOQhPhkDO95nvuRurZVWMtJBVUIF4f1RFT-2QhVjA9Kk3-2u_wkGSrJiivlmfVHrWHD6l2pOsGoXRMoz1-jQQdXf0XniHG2JQclCjyNYplDPC92qKjvcKthPz1Em0EwEzZBCULONiPr9dlPGViHGICWDFlWkkev5Dx__5tba0Dg3khANqm63yz2ACrJfHNSVrxT_cYebaURlYGZaJEfrz5itekhVn5SnZTXFoWotfGymPJvoZUBLprA";
        } else if ((System.getProperty("karate.env").equals("UAT")) || (System.getProperty("karate.env").equals("PROD"))) {
            Client_Secret = "eyJhbGciOiJSUzI1NiIsImtpZCI6InJzYWtleTMiLCJ4NXQiOiJTdEN4T2RoTlFaNkJZbUpncHg2VGVia0JLNDAiLCJwaS5hdG0iOiIxIn0.eyJzY29wZSI6W10sImNsaWVudF9pZCI6ImRmX2F1X2V4Y2hhbmdlX3VhdCIsImlzcyI6Imh0dHBzOi8vZmVkc3NvLmVxdWlmYXguY29tIiwianRpIjoiRWlpQ2dUQzkxZ0c4NGh0ZyIsImV4cCI6MTc0NzMxMzU2OX0.R8SyS0QOpR3vJoYxduorgBZCdYqCVShHzYy5D26VvYyTT1JAIvlqw5LeKxOFPYFUgvYcZZRUAsgymhC_rUY-2UPhnQePPoLZGfyJtC5rVRqkvUDRG4mdKv0o3Jxiw-zdARC6WEtUKau85g4p4WmwJckJYkXMlKG9EvXjr6BdD_AjMQ40eOqJ0s24RkwDsnYda2DVarVtHU7jqWZSypUDJGG9l6z1dhgCCAhYTJewskOykkLIYK-yyt7qPN7MOOEUMxtnZ5xzhVDxqNAhnIT3zl7cP-79OdH_gnCIVjp2q1eZwV5PRdqTOD99qB6idO2OznJepeaYE9h3zYMGDRiDBA";
        } else {
            logger.info("Incorrect environment passed");
        }
        return Client_Secret;
    }

    public static String GetAccessToken(){
        String access_token = "";
        if (System.getProperty("karate.env").equals("PROD")) {
            access_token = "eyJhbGciOiJSUzI1NiIsImtpZCI6IjZZRlVsX0JSbWViM3JBY3Q0dGJxRlhlblBOMCJ9.eyJzdWIiOiJtbWMyMCIsImF1ZCI6ImRhdGFmYWJyaWNfdXNfcGxhdGZvcm1faWMiLCJqdGkiOiJmdmZWNmNRNGtEa2o2d0pmeVA3YU82IiwiaXNzIjoiaHR0cHM6Ly9mZWRzc28uZXF1aWZheC5jb20iLCJpYXQiOjE3NDEwNjc1MDYsImV4cCI6MTc0MTA2ODQwNiwiYWNyIjoidXJuOm9hc2lzOm5hbWVzOnRjOlNBTUw6Mi4wOmFjOmNsYXNzZXM6TW9iaWxlVHdvRmFjdG9yQ29udHJhY3QiLCJhdXRoX3RpbWUiOjE3NDEwNjc1MTEsImZpcnN0bmFtZSI6Ik1hbmlrYW5kYW4iLCJtYWlsIjoibWFuaWthbmRhbi5jaGFra2FyYXZhcnRoaUBlcXVpZmF4LmNvbSIsImdyb3VwcyI6WyJkZi1hdS1DT01NRVJDSUFMX0NSRURJVF9BVS1kb21haW4tdmlld2VyLW5wZS1jZXJ0IiwiZGYtYXUtcHVibGljX2F1LWRvbWFpbi12aWV3ZXItbnBlLWNlcnQiLCJkZi1hdS1hdWRpdF9hdS1kb21haW4tdmlld2VyLW5wZS1jZXJ0IiwiZGYtYXUtY29uc3VtZXJfY3JlZGl0X2F1LWRvbWFpbi12aWV3ZXItbnBlLWNlcnQiLCJkZi1hdS1DT01NRVJDSUFMX0NSRURJVF9BVS1kb21haW4tdmlld2VyLXBlLXByb2QiLCJkZi1hdS1DT01NRVJDSUFMX0NSRURJVF9BVS1jbnNtLXByb2ZpbGUtdmlld2VyLXBlLXByb2QiLCJkZi1hdS1DT01NRVJDSUFMX0NSRURJVF9BVS1jbnNtLWRvbWFpbi12aWV3ZXItcGUtcHJvZCIsImRmLWF1LUNPTU1FUkNJQUxfQ1JFRElUX0FVLXByb2ZpbGUtdmlld2VyLXBlLXByb2QiLCJkZi1hdS1jb25zdW1lcl9jcmVkaXRfYXUtY25zbS1kb21haW4tdmlld2VyLXBlLXVhdCIsImRmLWF1LWNvbnN1bWVyX2NyZWRpdF9hdS1jbnNtLWRvbWFpbi12aWV3ZXItcGUtcHJvZCIsImRmLWF1LWNvbnN1bWVyX2NyZWRpdF9hdS1jbnNtLXByb2ZpbGUtdmlld2VyLXBlLXVhdCIsImRmLWF1LWNvbnN1bWVyX2NyZWRpdF9hdS1kb21haW4tdmlld2VyLXBlLXVhdCIsImRmLWF1LWNvbnN1bWVyX2NyZWRpdF9hdS1wcm9maWxlLXZpZXdlci1wZS11YXQiLCJkZi1hdS1hdWRpdF9hdS1kb21haW4tdmlld2VyLXBlLXByb2QiLCJkZi1hdS1wdWJsaWNfYXUtY25zbS1wcm9maWxlLXZpZXdlci1wZS1wcm9kIiwiZGYtYXUtcHVibGljX2F1LWRvbWFpbi12aWV3ZXItcGUtcHJvZCIsImRmLWF1LWF1ZGl0X2F1LWNuc20tcHJvZmlsZS12aWV3ZXItcGUtdWF0IiwiZGYtYXUtcHVibGljX2F1LWNuc20tZG9tYWluLXZpZXdlci1wZS1wcm9kIiwiZGYtYXUtcHVibGljX2F1LXByb2ZpbGUtdmlld2VyLXBlLXByb2QiLCJkZi1hdS1hdWRpdF9hdS1kb21haW4tdmlld2VyLXBlLXVhdCIsImRmLWF1LWF1ZGl0X2F1LXByb2ZpbGUtdmlld2VyLXBlLXByb2QiLCJkZi1hdS1hdWRpdF9hdS1wcm9maWxlLXZpZXdlci1wZS11YXQiLCJkZi1hdS1hdWRpdF9hdS1jbnNtLWRvbWFpbi12aWV3ZXItcGUtdWF0IiwiZGYtYXUtYXVkaXRfYXUtY25zbS1kb21haW4tdmlld2VyLXBlLXByb2QiLCJkZi1hdS1hdWRpdF9hdS1jbnNtLXByb2ZpbGUtdmlld2VyLXBlLXByb2QiLCJkZi1hdS1jb25zdW1lcl9jcmVkaXRfYXUtY25zbS1wcm9maWxlLXZpZXdlci1wZS1wcm9kIiwiZGYtYXUtQ09NTUVSQ0lBTF9DUkVESVRfQVUtY25zbS1wcm9maWxlLXZpZXdlci1wZS11YXQiLCJkZi1hdS1wdWJsaWNfYXUtY25zbS1wcm9maWxlLXZpZXdlci1wZS11YXQiLCJkZi1hdS1jb25zdW1lcl9jcmVkaXRfYXUtZG9tYWluLXZpZXdlci1wZS1wcm9kIiwiZGYtYXUtcHVibGljX2F1LWNuc20tZG9tYWluLXZpZXdlci1wZS11YXQiLCJkZi1hdS1wdWJsaWNfYXUtZG9tYWluLXZpZXdlci1wZS11YXQiLCJkZi1hdS1jb25zdW1lcl9jcmVkaXRfYXUtcHJvZmlsZS12aWV3ZXItcGUtcHJvZCIsImRmLWF1LUNPTU1FUkNJQUxfQ1JFRElUX0FVLWNuc20tZG9tYWluLXZpZXdlci1wZS11YXQiLCJkZi1hdS1DT01NRVJDSUFMX0NSRURJVF9BVS1kb21haW4tdmlld2VyLXBlLXVhdCIsImRmLWF1LUNPTU1FUkNJQUxfQ1JFRElUX0FVLXByb2ZpbGUtdmlld2VyLXBlLXVhdCIsImRmLWF1LXB1YmxpY19hdS1wcm9maWxlLXZpZXdlci1wZS11YXQiLCJkZi1hdS1jb25zdW1lci1vcHMtdmlld2VyIiwiZGYtYXUtY29uc3VtZXItcHJvZmlsZS12aWV3ZXIiLCJkZi1hdS1jb25zdW1lci1kb21haW4tdmlld2VyIiwiZGYtYXUtc3VwcG9ydC1vcHMtYXV0aG9yLW5wZS1kZXYiLCJkZi1hdS1zdXBwb3J0LW9wcy1hdXRob3ItbnBlLWNlcnQiXSwibGFzdG5hbWUiOiJDaGFra2FyYXZhcnRoaSIsInBpLnNyaSI6IjBaX19LSEVyZm1MSFB0Wl9rUzdnQTNwSWJMRS5WUS54cFRwIiwibm9uY2UiOiJhZGsyMzQwOXNkZmtkZkRBRjIiLCJhdF9oYXNoIjoiQlQ0Z09CY3AwcHg1RUplb1lyQVdjQSJ9.hfCpMq_bx2StoHBALlBIYufqUV7YtPMWxX3btFcOXGZNTwHrwXAPvsPwe2HEM36QOZ0f08OJM4J_9Y66AFWLGuxRqdo8YFSjAAAH8yGwcL2gLLhZzj84-Ffi_v_jBJAnzAeT_andkd67txXcT9Ot-v8AENVoUkEhO7oFFVOcNBPoaPI4ONPzs0kRIe3mcJbf5YVeBALKdUHnBebYGIGXcTSSJ1jhxW7jkwtwimegAlCmbIjzvuIlBBYp3oB7RvoUEnjaUA_ZBOk1xpT7nLX6CiX4WYYbrLH6FNeksbQdlXqtZKIB1HIVwrjefo5t4R9CHmPTNESOzrrZMRPCc2mbIw";
        }
        return access_token;
    }

    public Object readValue(String query) {
        try {
            given().pollDelay(1, TimeUnit.SECONDS).pollInterval(10, TimeUnit.SECONDS).await().atMost(60, TimeUnit.SECONDS).until(
                    () -> {
                        return jdbc.queryForRowSet(query).isBeforeFirst();
                    }
            );
            return jdbc.queryForObject(query, Object.class);
        } catch (ConditionTimeoutException e) {
            logger.info("Database Query for a value did not return any results, and the following error occurred : " + e.getMessage());
            throw e;
        }
    }

    public Map<String, Object> readRow(String query) {
        try {
            given().pollDelay(1, TimeUnit.SECONDS).pollInterval(10, TimeUnit.SECONDS).await().atMost(60, TimeUnit.SECONDS).until(
                    () -> {
                        return jdbc.queryForRowSet(query).isBeforeFirst();
                    }
            );
            return jdbc.queryForMap(query);
        } catch (ConditionTimeoutException e) {
            logger.info("Database Query for a row did not return any results, and the following error occurred : " + e.getMessage());
            throw e;
        }
    }

    public List<Map<String, Object>> readRows(String query) {
        try {
            given().pollDelay(1, TimeUnit.SECONDS).pollInterval(10, TimeUnit.SECONDS).await().atMost(60, TimeUnit.SECONDS).until(
                    () -> {
                        return jdbc.queryForRowSet(query).isBeforeFirst();
                    }
            );
            return jdbc.queryForList(query);
        } catch (ConditionTimeoutException e) {
            logger.info("Database Query for a list of rows did not return any results, and the following error occurred : " + e.getMessage());
            throw e;
        }
    }
}