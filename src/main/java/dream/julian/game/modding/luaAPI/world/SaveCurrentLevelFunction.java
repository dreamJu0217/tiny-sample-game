package dream.julian.game.modding.luaAPI.world;

import dream.julian.game.Game;
import dream.julian.game.LevelSO;
import dream.julian.game.managers.LevelManager;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.ZeroArgFunction;

public class SaveCurrentLevelFunction extends ZeroArgFunction {
    @Override
    public LuaValue call() {
        LevelSO.loadLevel("level" + LevelManager.levelPointer);

        return null;
    }
}
