import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class ConnectionBBDD {
    // MONGODB la conexión y la base de datos
    private static final String URL_MONGO = "mongodb://localhost:27017";
    private static final String DB_NAME = "Clase";

    private static final String COLLECTION_ALUMNOS = "Clase";

    public static MongoDatabase getConnectionMongo() {
        try{
            MongoClient client = MongoClients.create(URL_MONGO);
            return client.getDatabase(DB_NAME);
        } catch (Exception e) {
            throw new RuntimeException("Error conectando a MongoDB", e);
        }
    }

    public static MongoCollection<Document> getCollectionAlumnos() {
        return getConnectionMongo().getCollection(COLLECTION_ALUMNOS);
    }
}