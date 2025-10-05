package dream.julian.game.modding.luaAPI.inventory;

import dream.julian.game.managers.BlockManager;
import dream.julian.game.managers.InventoryManager;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.OneArgFunction;

public class AddItemFunction extends OneArgFunction {
    @Override
    public LuaValue call(LuaValue itemName) {
        InventoryManager.addItemToInventory(BlockManager.getBlockTypeAsName(itemName.checkjstring()));

        return null;
    }
}
