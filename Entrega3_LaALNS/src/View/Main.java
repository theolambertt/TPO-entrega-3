package View;

import Controller.*;
import LogicaDeNegocio.*;
import Persistencia.*;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Los repos ahora cargan y guardan datos en disco automáticamente
        RepoPaciente repoPac = new RepoPaciente();
        RepoOdonto repoOdo = new RepoOdonto();
        RepoTurno repoTur = new RepoTurno();

        ServicioPaciente servPac = new ServicioPaciente(repoPac);
        ServicioOdonto servOdo = new ServicioOdonto(repoOdo);
        ServicioTurno servTur = new ServicioTurno(repoTur, repoPac, repoOdo);

        PacienteController pc = new PacienteController(servPac, teclado);
        OdontologoController oc = new OdontologoController(servOdo, teclado);
        TurnoController tc = new TurnoController(servTur, servPac, servOdo, teclado);

        int op;

        do {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Pacientes");
            System.out.println("2. Odontólogos");
            System.out.println("3. Turnos");
            System.out.println("0. Salir");

            try {
                op = teclado.nextInt();
                teclado.nextLine();
            } catch (InputMismatchException e) {
                teclado.nextLine();
                System.out.println("✗ Opción inválida. Ingrese un número.");
                op = -1;
                continue;
            }

            switch (op) {
                case 1: pc.menu(); break;
                case 2: oc.menu(); break;
                case 3: tc.menu(); break;
                case 0: break;
                default: System.out.println("✗ Opción no reconocida.");
            }

        } while (op != 0);

        System.out.println("¡Hasta luego! Los datos fueron guardados.");
        teclado.close();
    }
}
