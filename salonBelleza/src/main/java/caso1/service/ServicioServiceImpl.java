/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package caso1.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import caso1.domain.Servicio;
import caso1.repository.ServicioRepository;
import caso1.service.ServicioService;

@Service
public class ServicioServiceImpl implements ServicioService {

    @Autowired
    private ServicioRepository servicioRepository;

    @Override
    public List<Servicio> listar() {
        return servicioRepository.findAll();
    }

    @Override
    public void guardar(Servicio s) {
        servicioRepository.save(s);
    }

    @Override
    public void eliminar(int id) {
        servicioRepository.deleteById(id);
    }

    @Override
    public Servicio buscar(int id) {
        return servicioRepository.findById(id).orElse(null);
    }
}