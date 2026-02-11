package service;

import java.util.List;

public class DashboardService {
    
    public List<String> getLlamadasPorArea() {
        // Aquí iría la lógica para consultar la base de datos y obtener las llamadas por área
        // Por ahora, devolvemos datos simulados
        return List.of(
            "Ventas: 120 llamadas",
            "Marketing: 80 llamadas",
            "Desarrollo: 50 llamadas"
        );
    }
}
