package me.felek;

import dream.julian.game.Game;
import dream.julian.game.lang.LangHandler;
import dream.julian.game.lang.Language;
import dream.julian.game.managers.ModManager;
import dream.julian.game.screens.MainMenu;
import dream.julian.lib.logUtils.LogLevel;
import dream.julian.lib.logUtils.Logger;

import javax.swing.*;
import java.awt.*;

public class Main extends JPanel{
    public static final JFrame frame = new JFrame();

    public Main(){
        setBackground(Color.CYAN);
    }

    public static void main(String[] args) {
        Logger.log(LogLevel.INFO, "Setting up language.");
        LangHandler.loadLanguage(Language.en_US);
        Logger.log(LogLevel.OK, "Language loaded.");
        ModManager.initModManager();
        ModManager.loadMods();
        new MainMenu();
    }

    public void paint(Graphics g){
        super.paintComponents(g);

        Game.world.renderWorld(g);

        Game.overlay.draw(g);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 15));
        g.drawString("@by " + Game.AUTHOR, 1140,670);
        g.drawString(Game.FULL_NAME, 10, 15);
    }

    public void redraw(){
        repaint();
    }
}