package ud3.ejercicios.arrays;

import java.time.Duration;
import java.time.LocalTime;
import java.util.Arrays;

/** @author Flecha */
public class HorarioSemanal {
    public static void main(String[] args) {
        LocalTime[][] horario = {
            //horas de entrada
            {
                LocalTime.of(9,0),
                LocalTime.of(9,0),
                LocalTime.of(9,0),
                LocalTime.of(9,0),
                LocalTime.of(9,0)
            },
            //horas de salida
            {
                LocalTime.of(20,0),
                LocalTime.of(18,0),
                LocalTime.of(18,0),
                LocalTime.of(15,0),
                LocalTime.of(18,0)
            }
        };

        informeHorarioSemanal(horario);

    }

    static void informeHorarioSemanal(LocalTime[][] horario) {
        int totalSegundosTrabajados = 0;
        long maxSegundosTrabajadas = -1;
        int diaMasTrabajado = -1;
        LocalTime horaSalidaMasTarde = LocalTime.of(0, 0, 0);
        int diaSalidaMasTarde = -1;


        for (int i = 0; i < horario[0].length; i++) {
            LocalTime horaEntrada = horario[0][i] ;
            LocalTime horaSalida = horario[1][i];
            Duration duracion = Duration.between(horaEntrada, horaSalida);

            long segundosTrabajados = duracion.getSeconds();

            totalSegundosTrabajados += segundosTrabajados;
            if (segundosTrabajados > maxSegundosTrabajadas) {
                maxSegundosTrabajadas = segundosTrabajados;
                diaMasTrabajado = i;
            }
            if (horaSalida.isAfter(horaSalidaMasTarde) || horaSalida.equals(horaSalidaMasTarde)) {
                horaSalidaMasTarde = horaSalida;
                diaSalidaMasTarde = i;
            }
            System.out.println("Segundos trabajados día " + i + ": " + duracion);
        }

        System.out.println("Total de segundos trabajados esta semana: " + totalSegundosTrabajados);
        System.out.println("Día que más ha trabajado: " + diaMasTrabajado + "(" + maxSegundosTrabajadas + " segundos)");
        System.out.println("Día que ha salido más tarde: " + diaSalidaMasTarde + "(" + horaSalidaMasTarde + ")");

    }
}
