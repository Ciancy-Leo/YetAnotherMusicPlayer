// Source - https://stackoverflow.com/a/38165077
// Posted by Davut Gürbüz, modified by community. See post 'Timeline' for change history
// Retrieved 2026-12-02, License - CC BY-SA 4.0

public class JSONUtils {
    public static String convertToJSON(Object object) {
        ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
        String json;
        try {
            json = ow.writeValueAsString(object);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
            return convertToJSON(e);
        }
        return json;
    }
    
    
    public static <T> T convertToObject(Class<T> clazz, String jsonString) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            return (T) mapper.readValue(jsonString, clazz);
        } catch(Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
