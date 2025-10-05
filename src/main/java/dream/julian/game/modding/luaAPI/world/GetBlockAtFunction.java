package dream.julian.game.modding.luaAPI.world;

import dream.julian.game.Block;
import dream.julian.game.Game;
import dream.julian.game.managers.BlockManager;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.TwoArgFunction;

public class GetBlockAtFunction extends TwoArgFunction {
    @Override
    public LuaValue call(LuaValue xPos, LuaValue yPos) {
        Block block = Game.world.getBlockAt(xPos.checkint(), yPos.checkint());

        return LuaValue.valueOf(BlockManager.getBlockNameAsBlockType(block.getType()));
    }
}
