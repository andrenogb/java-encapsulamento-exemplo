package br.com.alura.idadepessoa;

public class IdadePessoa {

     private String nome;
     private int idade;

     public void verificaIdade(){
          if (this.idade >= 18){
               System.out.println("A pessoa tem mais de 18 anos");
          } else {
               System.out.println("A pessoa tem menos de 18 anos");
          }
     }

     public int getIdade() {
          return idade;
     }

     public void setIdade(int idade) {
          this.idade = idade;
     }

     public String getNome() {
          return nome;
     }

     public void setNome(String nome) {
          this.nome = nome;
     }
}
