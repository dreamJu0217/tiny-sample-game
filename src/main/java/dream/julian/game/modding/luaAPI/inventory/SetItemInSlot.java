package dream.julian.game.modding.luaAPI.inventory;

import dream.julian.game.managers.BlockManager;
import dream.julian.game.managers.InventoryManager;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.lib.TwoArgFunction;

public class SetItemInSlot extends TwoArgFunction {
    @Override
    public LuaValue call(LuaValue slotNumber, LuaValue itemName) {
        InventoryManager.setItemInPos(slotNumber.toint(), BlockManager.getBlockTypeAsName(itemName.checkjstring()));

        return null;
    }
}
