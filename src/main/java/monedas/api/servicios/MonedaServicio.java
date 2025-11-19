package monedas.api.servicios;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import monedas.api.dominio.Moneda;
import monedas.api.repositorios.MonedaRepositorio;

@Service
public class MonedaServicio {
    @Autowired
    private MonedaRepositorio repositorio;

    public List <Moneda> listar(){
        return repositorio.findAll();
    }
    public Moneda agregar(Moneda moneda){
        moneda.setId(0);
        return repositorio.save(moneda);
    }
    public Moneda modificar(Moneda moneda){
        if(repositorio.findById(moneda.getId()).isPresent()){
            return repositorio.save(moneda);
        }
        else{
            return null;
        }
    }
    public boolean eliminar(int id){
        try{
            repositorio.deleteById(id);
            return true;
        }catch (Exception ex){
            return false;
        }
    }
}
