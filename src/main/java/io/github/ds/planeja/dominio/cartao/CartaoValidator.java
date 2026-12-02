package io.github.ds.planeja.dominio.cartao;
import io.github.ds.planeja.common.validation.CampoInvalido;
import io.github.ds.planeja.common.validation.ValidationResult;
import io.github.ds.planeja.dominio.cartao.dto.CartaoForm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.View;

@Component
public class CartaoValidator {

   // injetando no banco de dados, para ver se ter cartão igual

    @Autowired
    private CartaoRepository repository;
    @Autowired
    private View error;


    //vai adicionando os campos conforme vai tendo erro.

    public ValidationResult validar(CartaoForm form) {
         var result = ValidationResult.novo();

         //repository é o a classe instanciada, acessando os metodos da classe
        //Cartao repository esta ali em cima.

         if(repository.findByNome(form.nome()).isPresent()){

             result.add(new CampoInvalido( "nome",  "Ja Cadastradp."));
        }

         return result;


    }
}
