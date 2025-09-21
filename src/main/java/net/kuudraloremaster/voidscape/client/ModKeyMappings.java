package net.kuudraloremaster.voidscape.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.neoforge.client.settings.KeyMappingLookup;

public class ModKeyMappings {
    public static KeyMapping rocketLaunch;

    public static void register() {
        rocketLaunch = new KeyMapping("key.voidscape.launch",
                InputConstants.KEY_SPACE,
                "key.categories.movement"
        );

    }
}
