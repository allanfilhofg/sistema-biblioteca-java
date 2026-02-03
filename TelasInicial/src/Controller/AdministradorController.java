package Controller;

import Model.AdministradorModel;
import java.util.List;


public class AdministradorController {
    private AdministradorModel administradorModel;

    public AdministradorController() {
        this.administradorModel = new AdministradorModel();
    }


    public boolean autenticar(String matricula, String senha) {
        return administradorModel.autenticarAdministrador(matricula, senha);
    }

    public List<AdministradorModel> listarTodos() {
        return administradorModel.listarTodos();
    }
}
