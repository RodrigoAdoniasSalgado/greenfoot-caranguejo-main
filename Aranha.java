import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Aranha here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Aranha extends Actor
{
    
    private Larva larvaAlvo;
    /**
     * Act - do whatever the Aranha wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
        public void act()
    {
        move(2);
        tentarComer();

        // se já tem uma larva definida como alvo
        if (larvaAlvo != null) {
            // e ela ainda não foi devorada
            if (larvaAlvo.getWorld() != null) {
                // a aranha se vira na direção dela
                turnTowards(larvaAlvo.getX(), larvaAlvo.getY());
            }
            else { // se a larva já foi devorada
                // reinicializamos o atributo para definir um novo alvo
                larvaAlvo = null;
            }
        }
        // se NÃO tem uma larva definida com o alvo
        if (larvaAlvo == null) {
            // definimos uma obtendo-a do mundo
            MundoDoCaranguejo mundoCaranguejo = getWorldOfType(MundoDoCaranguejo.class);
            larvaAlvo = mundoCaranguejo.buscarUmaLarva();
        }
    }
    
    private void tentarComer(){
        Actor larva = getOneIntersectingObject(Larva.class);
        if(larva != null){
            World mundo = getWorld();
            mundo.removeObject(larva);
            Greenfoot.playSound("comendo.wav");
        }
    }
}
