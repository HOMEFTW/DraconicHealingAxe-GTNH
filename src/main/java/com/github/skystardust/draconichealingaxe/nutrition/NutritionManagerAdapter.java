package com.github.skystardust.draconichealingaxe.nutrition;

import java.util.HashMap;
import java.util.Map;

import net.minecraft.entity.player.EntityPlayer;

import ca.wescook.nutrition.api.INutritionManager;
import ca.wescook.nutrition.api.NutritionManager;
import ca.wescook.nutrition.nutrients.Nutrient;
import ca.wescook.nutrition.nutrients.NutrientList;

public class NutritionManagerAdapter implements NutritionAdapter {

    private final NutritionBalanceService balanceService;

    public NutritionManagerAdapter(NutritionBalanceService balanceService) {
        this.balanceService = balanceService;
    }

    @Override
    public void balance(EntityPlayer player) {
        if (player == null || player.worldObj.isRemote) {
            return;
        }

        INutritionManager manager = NutritionManager.instance();
        Map<Nutrient, Float> nutrients = new HashMap<>();
        for (Nutrient nutrient : NutrientList.get()) {
            nutrients.put(nutrient, manager.get(player, nutrient));
        }
        if (balanceService.balance(nutrients)) {
            manager.setAll(player, nutrients, true);
        }
    }
}
