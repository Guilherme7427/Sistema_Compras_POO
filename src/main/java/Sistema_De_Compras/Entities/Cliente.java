package Sistema_De_Compras.Entities;

public class Cliente {
    private String nomes;
    private String cpfs;
    private String enderecos;
    private boolean cartaoAprovado;

    public Cliente(boolean cartaoAprovado, String cpfs, String enderecos, String nomes) {
        this.cartaoAprovado = cartaoAprovado;
        this.cpfs = cpfs;
        this.enderecos = enderecos;
        this.nomes = nomes;
    }
    public Cliente() {

    }

    public static Cliente[] clientes = {
            new Cliente(true, "123", "Rua A", "João"),
            new Cliente(false, "456", "Rua B", "Maria")
    };

    public String getCpfs() {
        return cpfs;
    }

    public void setCpfs(String cpfs) {
        this.cpfs = cpfs;
    }

    public String getEnderecos() {
        return enderecos;
    }

    public void setEnderecos(String enderecos) {
        this.enderecos = enderecos;
    }

    public String getNomes() {
        return nomes;
    }

    public void setNomes(String nomes) {
        this.nomes = nomes;
    }
    public static Cliente verificarCliente(String cpf) {
        boolean temCliente = false;
        for (int i = 0; i < clientes.length; i++) {
            if (clientes[i].getCpfs().equals(cpf)) {
                return clientes[i];
            }
        }
        return null;
    }

    public boolean PagamentoAutorizado() {
        return this.cartaoAprovado;
    }

}

