public class Relogio {
            public int horas;
            public int minutos;
            public int segundos;

            public void mostrarHorario(){

                System.out.printf("%d:%d:%d",
                        horas, minutos, segundos);
            }
            public int totalizarSegundos(){
                int totsegundos=0;
                return totsegundos += (segundos+(minutos*60)+(horas*3600));
            }
}
