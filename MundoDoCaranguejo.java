import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;

/**
 * Escreva aqui uma descrição da classe MundoDoCarganguejo.
 * 
 * @author (seu nome) 
 * @version (um número de versão ou uma data)
 */
public class MundoDoCaranguejo extends World
{
    private boolean jogoTerminou;
    private int pontos;

    /**
     * Construtor para objetos da classe MundoDoCaranguejo.
     * 
     */
    public MundoDoCaranguejo()
    {    
        super(560, 560, 1); 
        prepare();
        showText("Jogo o caranguejo", 250, 20);
        jogoTerminou = false;
    }
    
    public void act(){
        if(! jogoTerminou){
            List<Larva> larvas = getObjects(Larva.class);
            if(larvas.size() == 0){
                showText("Voce Venceu", 300, 300);
                jogoTerminou = true;
            }
            List<Caranguejo> caranguejo = getObjects(Caranguejo.class);
            if(caranguejo.size() == 0){
                showText("Game OVER !!!", 300, 300);
                jogoTerminou = true;
            }
        }
        
        
            
    }
    
    public void contarPontos()
    {
        pontos = pontos + 10;
        showText("Placar: " + pontos + " pontos", 200, 50);
    }
    
    public Larva buscarUmaLarva() 
    {
        List<Larva> larvas = getObjects(Larva.class);
        if (larvas.size() > 0) {
            int posicao = Greenfoot.getRandomNumber(larvas.size());        
            return larvas.get(posicao);
        }
        return null;
    }
    
    /**
     * Prepara o mundo para o início do programa.
     * Ou seja: criar os objetos iniciais e adicioná-los ao mundo.
     */
    private void prepare()
    {
        Caranguejo caranguejo = new Caranguejo();
        addObject(caranguejo,91,86);
        Caranguejo caranguejo2 = new Caranguejo();
        addObject(caranguejo2,104,497);
        Larva larva = new Larva();
        addObject(larva,293,82);
        Larva larva2 = new Larva();
        addObject(larva2,376,139);
        Larva larva3 = new Larva();
        addObject(larva3,268,166);
        Larva larva4 = new Larva();
        addObject(larva4,453,291);
        Larva larva5 = new Larva();
        addObject(larva5,221,306);
        Larva larva6 = new Larva();
        addObject(larva6,396,447);
        Larva larva7 = new Larva();
        addObject(larva7,489,475);
        Larva larva8 = new Larva();
        addObject(larva8,440,156);
        Larva larva9 = new Larva();
        addObject(larva9,475,83);
        Larva larva10 = new Larva();
        addObject(larva10,240,135);
        Larva larva11 = new Larva();
        addObject(larva11,137,228);
        Larva larva12 = new Larva();
        addObject(larva12,132,311);
        Lagosta lagosta = new Lagosta();
        addObject(lagosta,367,99);
        Lagosta lagosta2 = new Lagosta();
        addObject(lagosta2,372,367);
        Lagosta lagosta3 = new Lagosta();
        addObject(lagosta3,165,294);
        Lagosta lagosta4 = new Lagosta();
        addObject(lagosta4,73,196);
        removeObject(larva12);
        removeObject(larva5);
        removeObject(lagosta2);
        removeObject(lagosta4);
        removeObject(caranguejo2);
        removeObject(lagosta3);
        Aranha aranha = new Aranha();
        addObject(aranha,115,427);
    }
}
