
package Metodo;


public class Metodo {
    public Metodo(){super();}
    
   public int VerificaDigito(int numero,int digito){
       // se numero for igual a 0 significa que ja percoreu todo numero até zerar
    if(numero == 0)return 0;
    // pega o resto da divisao do numero por 10, guardando esse resto em uma variavel
    //sempre pega da direita para esquerda
    int resto = numero % 10;
    // compara se o valor que sobrou  é igual ao numero que foi requisitado como digito de busca
    if(digito == resto){
        //caso sim, retorna 1 + a função recursiva / 10 para seguir  com o numero
        return 1 + VerificaDigito(numero /10,digito);
        //caso nao, apenas retorna a função / 10 sem a soma para o numero de busca
    }else return VerificaDigito(numero/10,digito);   
   }
}
