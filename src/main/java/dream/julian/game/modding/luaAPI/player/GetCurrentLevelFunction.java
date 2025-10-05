package dream.julian.game.modding.luaAPI.player;

import dream.julian.game.Game;
import dream.julian.game.managers.LevelManager;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.ZeroArgFunction;

public class GetCurrentLevelFunction extends ZeroArgFunction {
    @Override
    public LuaValue call() {
        return LuaValue.valueOf(LevelManager.levelPointer);
    }
}
