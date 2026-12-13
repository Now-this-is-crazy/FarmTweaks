package dev.powercyphe.farmtweaks.event;

import dev.powercyphe.farmtweaks.util.FarmTweaksUtil;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.dispenser.PlaceBlockDispenseBehavior;
import net.minecraft.world.item.Item;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DispenseBehaviorEvent implements DefaultItemComponentEvents.ModifyCallback {
    @Override
    public void modify(DefaultItemComponentEvents.ModifyContext context) {
        for (Item item : FarmTweaksUtil.getDispensableItems()) {
            context.modify(item, builder -> {
                List<DispenseBehavior> behaviors = new ArrayList<>(Optional.ofNullable(builder.get(DataComponents.DISPENSE_BEHAVIOR))
                        .map(Holder::value).orElse(List.of()));
                behaviors.addFirst(PlaceBlockDispenseBehavior.INSTANCE);
                builder.set(DataComponents.DISPENSE_BEHAVIOR, Holder.direct(behaviors));
            });
        }
    }
}
