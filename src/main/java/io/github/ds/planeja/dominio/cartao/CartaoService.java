package io.github.ds.planeja.dominio.cartao;


import io.github.ds.planeja.common.exceptions.ValidationException;
import io.github.ds.planeja.dominio.cartao.dto.CartaoDetalhes;
import io.github.ds.planeja.dominio.cartao.dto.CartaoForm;
import io.github.ds.planeja.dominio.cartao.mapper.CartaoMapper;
import io.github.ds.planeja.dominio.cartao.model.CartaoEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CartaoService {

    //usa o mapper pois tem classes enormes, para organizar, isolando a logica

    @Autowired
    private CartaoValidator validator;
    @Autowired
    private CartaoRepository repository;
    @Autowired
    private CartaoMapper mapper;

    // entity sao os dados passando pelas classes corretas por segurança.

    public CartaoDetalhes criar(CartaoForm form){

        var result = validator.validar(form);

        //ValidationResult não tem a responsabilidade de lançar o erro , mas de capturar
        //o erro, quem lança é outra classe, exception.

        if(result.isInvalido()){
            throw new ValidationException(result.getCampoInvalidos());
        }

        CartaoEntity entity = mapper.toEntity(form);
        repository.save(entity);
        return mapper.toDetalhes(entity);
    }

}
