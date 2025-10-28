/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FabricaJuegos;

/**
 *
 * @author O26313
 */
public class FPSFactory extends GameFactory {
    @Override
    public Game createGame() {
        return new FPSGame();
    }
}
