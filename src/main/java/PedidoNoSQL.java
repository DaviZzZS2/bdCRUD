import dev.morphia.annotations.Entity;
import dev.morphia.annotations.Id;
import dev.morphia.annotations.Reference;
import org.bson.types.ObjectId;

@Entity("pedido")
public class PedidoNoSQL {
    @Id
    private ObjectId id;

    @Reference
    private ClienteNoSQL cliente;

    @Reference
    private ProdutoNoSQL produto;

    private int quantidade;

    public PedidoNoSQL() {}

    public PedidoNoSQL(ClienteNoSQL cliente, ProdutoNoSQL produto, int quantidade) {
        this.cliente = cliente;
        this.produto = produto;
        this.quantidade = quantidade;
    }

    // Getters e Setters
    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public ClienteNoSQL getCliente() {
        return cliente;
    }

    public void setCliente(ClienteNoSQL cliente) {
        this.cliente = cliente;
    }

    public ProdutoNoSQL getProduto() {
        return produto;
    }

    public void setProduto(ProdutoNoSQL produto) {
        this.produto = produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
}
