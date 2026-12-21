package vic.infraestructura;

public class MedicinaRepositorioDB implements MedicinaRepositorio{
    // Atributos
    
    public MedicinaRepositorioDB (Configuracion config){
        Connection conn = ConnectManager.getConnection(config.getURL);
        
    }
    
}