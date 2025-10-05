package dream.julian.game.screens;

import dream.julian.Main;
import dream.julian.game.Game;
import dream.julian.game.LevelSO;
import dream.julian.game.listeners.KeyListener;
import dream.julian.game.listeners.MouseListener;
import dream.julian.game.listeners.MouseWheelListener;
import dream.julian.game.managers.InventoryManager;
import dream.julian.game.managers.ModManager;
import dream.julian.game.modding.luaAPI.event.EventVal;
import dream.julian.lib.logUtils.LogLevel;
import dream.julian.lib.logUtils.Logger;

import javax.swing.*;

public class GameScreen{
    private JFrame frame = new JFrame();

    public GameScreen() {
        Logger.log(LogLevel.INFO, "Opening world.");
        LevelSO.loadLevel("level0");
        Logger.log(LogLevel.OK, "World successfully loaded.");

        Main m = new Main();

        Game.init(m);
        InventoryManager.init();

        ModManager.setupAll();

        Logger.log(LogLevel.INFO, "Opening GUI.");
        frame.getContentPane().add(m);
        frame.setTitle(Game.FULL_NAME);
        frame.setSize(Game.SCREEN_WIDTH - 3, (Game.SCREEN_HEIGHT + Game.INVENTORY_HEIGHT));
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.addKeyListener(new KeyListener());
        frame.addMouseListener(new MouseListener());

        frame.addMouseListener(new EventVal());

        frame.addMouseWheelListener(new MouseWheelListener());
        Logger.log(LogLevel.OK, "GUI opened, game has been started.");

        frame.setVisible(true);
    }
}
