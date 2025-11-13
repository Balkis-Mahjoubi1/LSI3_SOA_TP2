package service;

public class CalculatriceService {

    // Retourne simplement une instance locale de l'implémentation
    public ICalculatrice getCalculatricePort() {
        return new Calculatrice();
    }
}

