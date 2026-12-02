package br.com.Juan_J0rge.mapper;

import com.github.dozermapper.core.DozerBeanMapperBuilder;
import com.github.dozermapper.core.Mapper;

import java.util.ArrayList;
import java.util.List;

public class ObjectMapper {

    //vai mapar entidade > DTO e vice-versa
    //mapper é a ferramente que realiza conversao entre objetos
    private static Mapper mapper = DozerBeanMapperBuilder.buildDefault();

    // duas generics: O representa obj original, D representa obj de destino.
    // o tipo D indica q o obj retorna destino
    //origin: objeto que queremos converter. Class<D> classe que queremos converter
    public static <O, D> D parseObject(O origin, Class<D> destination) {
        //faz a conversão
        return mapper.map(origin, destination);
    }

    public static <O, D> List<D> parseListObjects(List<O> origin, Class<D> destination) {
        //lista que armazena obj ja convertidos
        List<D> destinationObjects = new ArrayList<D>();

        //converte lista para DTO
        for (Object o : origin) {
            //adiciona tudo
            destinationObjects.add(mapper.map(o, destination));
        }

        return destinationObjects;
    }
}

