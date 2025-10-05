package dream.julian.game.modding.luaAPI.debugging;

import dream.julian.lib.logUtils.LogLevel;
import dream.julian.lib.logUtils.Logger;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.TwoArgFunction;

public class LogFunction extends TwoArgFunction {
    @Override
    public LuaValue call(LuaValue type, LuaValue msg) {
        Logger.log(LogLevel.valueOf(type.tojstring().toUpperCase()), msg.tojstring());

        return null;
    }
}
