package monedas.api.controladores;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import monedas.api.dominio.Moneda;
import monedas.api.servicios.MonedaServicio;

@RestController
@RequestMapping("/api/monedas")
public class MonedaControlador {

    @Autowired
    private MonedaServicio servicio;

    @RequestMapping(value = "/listar", method = RequestMethod.GET)
    public List<Moneda> listar() {
        return servicio.listar();
    }

    @RequestMapping(value = "/agregar", method = RequestMethod.POST)
    public Moneda agregar(@RequestBody Moneda moneda) {
        return servicio.agregar(moneda);
    }

    @RequestMapping(value = "/modificar", method = RequestMethod.PUT)
    public Moneda modificar(@RequestBody Moneda moneda) {
        return servicio.modificar(moneda);
    }

    @RequestMapping(value = "/eliminar/{id}", method = RequestMethod.DELETE)
    public boolean eliminar(@PathVariable int id) {
        return servicio.eliminar(id);
    }

}
