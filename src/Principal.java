import br.com.alura.screenmatch.calculos.CalculadoraDeTempo;
import br.com.alura.screenmatch.calculos.FiltroRecomendacao;
import br.com.alura.screenmatch.modelos.Episodio;
import br.com.alura.screenmatch.modelos.Filme;
import br.com.alura.screenmatch.modelos.Serie;

public class Principal {
    public static void main(String[]args){
        Filme meuFilme = new Filme();
        meuFilme.setNome("O poderoso chefão");
        meuFilme.setDataLancamento(1970);
        meuFilme.setDuracaoEmMinutos(180);
//        System.out.println("Duração do filme " + meuFilme.getDuracaoEmMinutos());

        meuFilme.exibeStatus();
        meuFilme.avalia(8);
        meuFilme.avalia(10);
        meuFilme.avalia(7);

        System.out.println(meuFilme.getNome());
        System.out.println("Total de avaliações = " + meuFilme.getTotalAvaliacoes());
        System.out.println(meuFilme.fazMedia());

//        meuFilme.somaDasAvaliacoes = 10;
//        meuFilme.getTotalAvaliacoes();
//        System.out.println(meuFilme.fazMedia());

        Serie lost = new Serie();
        lost.setNome("Lost");
        lost.setDataLancamento(2000);
        lost.exibeStatus();
        lost.setTemporadas(10);
        lost.setEpisodiosPorTemporada(10);
        lost.setMinutosPorEpisodio(50);
        System.out.println("Duração para maratonar a série: " + lost.getDuracaoEmMinutos() + " minutos");

        Filme outroFilme = new Filme();
        outroFilme.setNome("Avatar");
        outroFilme.setDataLancamento(2023);
        outroFilme.setDuracaoEmMinutos(200);

        CalculadoraDeTempo calculadoraDeTempo = new CalculadoraDeTempo();
        calculadoraDeTempo.inclui(meuFilme);
        calculadoraDeTempo.inclui(outroFilme);
        calculadoraDeTempo.inclui(lost);
        System.out.println(calculadoraDeTempo.getTempoTotal());

        System.out.println("-------------------------------");

        Filme favorito = new Filme();
        favorito.setNome("Herbie: se meu Fusca Falasse");
        favorito.setDataLancamento(2010);
        favorito.setDuracaoEmMinutos(150);
        favorito.setIncluidoNoPlano(true);

        Serie legal = new Serie();
        legal.setNome("Hora de Aventura");
        legal.setDataLancamento(2016);
        legal.setTemporadas(10);
        legal.setEpisodiosPorTemporada(12);
        legal.setMinutosPorEpisodio(25);
        legal.setIncluidoNoPlano(true);

        calculadoraDeTempo.inclui(favorito);
        calculadoraDeTempo.inclui(legal);
        System.out.println("tempo Total : " + calculadoraDeTempo.getTempoTotal());

        FiltroRecomendacao filtro = new FiltroRecomendacao();
//        filtro.Filtra(favorito);

        Episodio episodio = new Episodio();
        episodio.setNumero(1);
        episodio.setSerie(legal);
        episodio.setTotalVisualizacoes(1000);
        filtro.Filtra(episodio);

        Episodio episodio1 = new Episodio();
        episodio1.setNumero(1);
        episodio1.setSerie(lost);
        episodio1.setTotalVisualizacoes(100);
        filtro.Filtra(episodio1);

        Filme filmeDoSamuel = new Filme();


    }
}