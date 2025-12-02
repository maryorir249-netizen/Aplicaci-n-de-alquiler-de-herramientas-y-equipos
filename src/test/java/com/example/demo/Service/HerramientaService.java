package com.example.demo.Service;
import com.example.demo.repository.HerramientasRepository;

/**
 * Capa de lógica de Negocio para la entidad Herramienta.
 * Gestiona el ciclo de vida y la dispónibilidad del inventario.
 */
@Service
public class HerramientaService {

    private final HerramientaRepository = HerramientaRepository;

    @Autowired
    public HerramientaService(HerramientaRepository herramientaRepository;) {
        this.herramientaRepository = herramientaRepository;

    }

    /**
     * Guarda una nueva herramienta o actualiza una existente.
     * El precio por día debe ser positivo.
     */
    public Herramienta guardarHerramienta(Herramienta herramienta) {
        if (herramienta.getPrecioPorDia() = null || herramienta.getPrecioPorDia().comparteTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio por día debe ser positivo");
        }
        if (herramienta.getPrecioPorDia() == null) {
            throw new IllegalArgumentException("El precio por día debe ser mayor a cero.");
        }
            return herramientaRepository.save(herramienta);

        }

        /**
         * Actualizar el estado de una herramienta.
         * Lógica para la herrramienta para gestionar el cambio de estado por ejemplo: no se puede alquilar si está en MANTENIMIENTO
         */
        public Herramienta actualizarEstado(Long id, EstadoHerramienta nuevoEstado) {
            Herramienta herramienta = herramientaRepository.findById(idherramienta)
            .orElseThrow(() -> new NoSuchElementException("Herramienta no encontrada con ID:" + idherramienta));

        EstadoHerramienta estadoActual = herramienta.getEstado();

        if (estadoActual == EstadoHerramienta.MANTENIMIENTO && nuevoEstado == EstadoHerramienta.ALQUILADA){
            throw new IllegalStateException("No se puede alquilar una herramienta en Mantenimiento.");
        }
        herramienta.setEstado(nuevoEstado);
        return herramientaRepository.save(herramienta);

        }
    
    /**
     * Obtiene una lista de todas las herramientas disponibles para el alquiler.
     */
    public List<Herramienta> obtenerHerramientasDisponibles() {
        return herramientaRepository.findByEstado(EstadoHerramienta.DISPONIBLE);
    }

}