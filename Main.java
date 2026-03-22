public class Main {

    public static void main(String[] args){

        Produto  pao = new Produto ();
        pao.setNome("Pao");
        pao.setQuantidade(3);
        pao.setPreco(2.50);
        System.out.println("Nome: " + pao.getNome());
        System.out.println("quantidade: " + pao.getQuantidade());
        System.out.println("preco: " + pao.getPreco());

        Produto  bolo = new Produto ();

        bolo.setNome("Bolo");
        bolo.setQuantidade(2);
        bolo.setPreco(55.00);
        System.out.println("Nome: " + bolo.getNome());
        System.out.println("quantidade: " + bolo.getQuantidade());
        System.out.println("preco: " + bolo.getPreco());


        Caixa caixa = new Caixa();
        caixa.setTotalvenda(pao.getPreco()*pao.getQuantidade () + bolo.getPreco() * bolo.getQuantidade());
        System.out.println("Total da venda: " + caixa.getTotalvenda());

    }
}
class Produto{
   private  String nome;
  private   int quantidade;
   private   double preco;

    public String getNome (){
        return nome;
    }
    public int getQuantidade (){
        return quantidade;
    }
    public double getPreco (){
        return preco;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
    public void setPreco(double preco) {
        this.preco = preco;
    }


}
class Caixa{
    private double totalvenda;

    public double getTotalvenda(){
        return totalvenda;
    }

    public void setTotalvenda(double totalvenda){
        this.totalvenda = totalvenda;
    }
}
