import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;
import org.bson.types.ObjectId;

@Entity("cliente")
public class ClienteNoSQL {
    @Id
    private ObjectId id;
    private String nome;
    private String email;

    public ClienteNoSQL() {}

    public ClienteNoSQL(String nome, String email) {
        this.nome = nome;
        this.email = email;
    }

    // Getters e Setters
    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
