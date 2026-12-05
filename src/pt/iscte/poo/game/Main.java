package pt.iscte.poo.game;

import pt.iscte.poo.gui.ImageGUI;

public class Main {

	// Ponto de entrada do jogo
	public static void main(String[] args) {
		ImageGUI gui = ImageGUI.getInstance(); // cria a janela (e arranca as threads das teclas e dos ticks)
		gui.setStatusMessage("Good luck!"); // mensagem inicial
		gui.registerObserver(GameEngine.getInstance()); // o GameEngine passa a ser avisado das teclas e dos ticks
		gui.go(); // torna a janela visivel
	}
	
}
