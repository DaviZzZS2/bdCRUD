import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.bson.types.ObjectId;
import dev.morphia.Datastore;
import dev.morphia.Morphia;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

import java.io.InputStream;
import java.util.Properties;

public class Main {
    public static void main(String[] args) throws Exception {

        //Conexão NoSQL MongoDB
        Properties prop = new Properties();
        try (InputStream input = Main.class.getClassLoader().getResourceAsStream("application.properties")) {
            if (input == null) throw new RuntimeException("Arquivo application.properties não encontrado!");
            prop.load(input);
        }

        String mongoUri = prop.getProperty("mongodb.uri");
        String mongoDbName = prop.getProperty("mongodb.database");

        MongoClient mongoClient = MongoClients.create(mongoUri);
        Datastore datastore = Morphia.createDatastore(mongoClient, mongoDbName);
        datastore.getMapper().map(ClienteNoSQL.class);
        datastore.getMapper().map(ProdutoNoSQL.class);
        datastore.getMapper().map(PedidoNoSQL.class);

        datastore.ensureIndexes();


        //Conexão SQL
        SessionFactory sessionFactory = new Configuration()
                .configure()
                .addAnnotatedClass(Cliente.class)
                .addAnnotatedClass(Produto.class)
                .addAnnotatedClass(Pedido.class)
                .buildSessionFactory();

        Session sqlSession = sessionFactory.openSession();

        //SQL INSERT
//        sqlSession.beginTransaction();
//        Cliente c1 = new Cliente("sla1", "sla1@email.com");
//        Cliente c2 = new Cliente("sla2", "sla2@email.com");
//        sqlSession.persist(c1);
//        sqlSession.persist(c2);
//
//        Produto p1 = new Produto("Notebook", 3500.0);
//        Produto p2 = new Produto("Mouse", 80.0);
//        sqlSession.persist(p1);
//        sqlSession.persist(p2);
//
//        Pedido ped1 = new Pedido(c1, p1, 1);
//        Pedido ped2 = new Pedido(c2, p2, 2);
//        sqlSession.persist(ped1);
//        sqlSession.persist(ped2);
//        sqlSession.getTransaction().commit();
//
//        //NoSQL INSERT
//        ClienteNoSQL nc1 = new ClienteNoSQL("D", "d@email.com");
//        ClienteNoSQL nc2 = new ClienteNoSQL("O", "o@email.com");
//        datastore.save(nc1);
//        datastore.save(nc2);
//
//        ProdutoNoSQL np1 = new ProdutoNoSQL("Notebook", 3500.0);
//        ProdutoNoSQL np2 = new ProdutoNoSQL("Mouse", 80.0);
//        datastore.save(np1);
//        datastore.save(np2);
//
//        PedidoNoSQL nped1 = new PedidoNoSQL(nc1, np1, 1);
//        PedidoNoSQL nped2 = new PedidoNoSQL(nc2, np2, 2);
//        datastore.save(nped1);
//        datastore.save(nped2);
//
//        //SELECT
//        System.out.println("=== SQL Clientes ===");
//        sqlSession.createQuery("from Cliente", Cliente.class)
//                .getResultList()
//                .forEach(c -> System.out.println(c.getId() + " - " + c.getNome() + " - " + c.getEmail()));
//
//        System.out.println("=== NoSQL Clientes ===");
//        datastore.find(ClienteNoSQL.class)
//                .forEach(c -> System.out.println(c.getId() + " - " + c.getNome() + " - " + c.getEmail()));

       //UPDATE

        sqlSession.beginTransaction();
        Cliente cliente = sqlSession.get(Cliente.class, 33); // ID = 1
        if (cliente != null) {
            cliente.setEmail("novoemail@email.com");
            sqlSession.merge(cliente);
        }
        sqlSession.getTransaction().commit();

        ClienteNoSQL clienteNoSQL = datastore.find(ClienteNoSQL.class)
                .filter("_id", new ObjectId("68b45b6d83e89a021350a97d")) // filtro pelo id
                .first();
        if (clienteNoSQL != null) {
            clienteNoSQL.setEmail("novoemail@mongo.com");
            datastore.save(clienteNoSQL); // salva de novo
        }


        //DELETE

        sqlSession.beginTransaction();

        Pedido pedido = sqlSession.get(Pedido.class, 23);
        if (pedido != null) {
            sqlSession.remove(pedido);
        }

        sqlSession.getTransaction().commit();

        datastore.find(ClienteNoSQL.class)
                .filter("_id", new ObjectId("68b45b6e83e89a021350a97e"))
                .delete();



        sqlSession.close();
        sessionFactory.close();
        mongoClient.close();

        System.out.println("CRUD SQL + NoSQL concluído com sucesso!");
    }
}
