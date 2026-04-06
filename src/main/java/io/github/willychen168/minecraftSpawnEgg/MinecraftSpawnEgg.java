package io.github.willychen168.minecraftSpawnEgg; // 確保這行跟你的資料夾路徑一致

import org.bukkit.Material;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener; // 必須有這行
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;

// 關鍵點：一定要寫 implements Listener
public final class MinecraftSpawnEgg extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        // 註冊事件
        getServer().getPluginManager().registerEvents(this, this);
        getLogger().info("生怪蛋插件已成功加載！");
    }

    @EventHandler
    public void onEntityDeath(EntityDeathEvent event) {
        LivingEntity victim = event.getEntity();

        if (victim.getKiller() != null) {
            ItemStack itemInHand = victim.getKiller().getInventory().getItemInMainHand();

            if (itemInHand.getType() == Material.DIAMOND_HOE) {
                String eggName = victim.getType().name() + "_SPAWN_EGG";
                Material eggMaterial = Material.getMaterial(eggName);

                if (eggMaterial != null) {
                    victim.getWorld().dropItemNaturally(victim.getLocation(), new ItemStack(eggMaterial));
                }
            }
        }
    }
}