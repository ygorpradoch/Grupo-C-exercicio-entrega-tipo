package feiralivre;

import feiralivre.controller.FeiraCLIController;
import feiralivre.repository.BarracaRepository;
import feiralivre.repository.BarracaRepositoryJson;
import feiralivre.repository.TipoBarracaRepository;
import feiralivre.repository.TipoBarracaRepositoryJson;
import feiralivre.service.BarracaService;
import feiralivre.service.TipoBarracaService;

public class Main {
    public static void main(String[] args) {
        TipoBarracaRepository tipoBarracaRepository = new TipoBarracaRepositoryJson();
        BarracaRepository barracaRepository = new BarracaRepositoryJson();

        TipoBarracaService tipoBarracaService = new TipoBarracaService(tipoBarracaRepository);
        BarracaService barracaService = new BarracaService(barracaRepository, tipoBarracaRepository);

        FeiraCLIController controller = new FeiraCLIController(barracaService, tipoBarracaService);
        controller.iniciar();
    }
}
