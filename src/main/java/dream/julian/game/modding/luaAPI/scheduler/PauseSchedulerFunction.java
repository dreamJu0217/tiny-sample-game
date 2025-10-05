package dream.julian.game.modding.luaAPI.scheduler;

import dream.julian.game.modding.luaAPI.SchedulerAPI;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.OneArgFunction;

public class PauseSchedulerFunction extends OneArgFunction {
    @Override
    public LuaValue call(LuaValue schedulerName) {
        SchedulerAPI.pauseScheduler(schedulerName.checkjstring());

        return null;
    }
}
