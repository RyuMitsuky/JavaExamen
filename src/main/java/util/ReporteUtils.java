
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ReporteUtils {

    public List<ventas> listar() throws SQLException {
        List<ventas> ventas = new ArrayList<>();
        String sql = "SELECT * FROM ventas";

        try {
            while (rs.next()) {
                ventas c = new ventas(
                        rs.getInt("id"),
                        rs.getString("id_cliente"),
                        rs.getString("fecha"),
                        rs.getString("total"),
                );
                ventas.add(c);
            }

            Map<String, List<ventas> agruparpormarcas = ventas.stream().collect(Collectors.groupingBy(ventas::getMarca))
                    
                  agruparpormarcas.forEach((marca, ListaVentas)) -> {
            System.out.println("marca:" marca);
            listaVentas.forEach(System.out::prinln);
        
            }  

        } catch (Exception e) {
            System.out.println("No existen ventas");
        }

    }
    return ventas ;
}
}
