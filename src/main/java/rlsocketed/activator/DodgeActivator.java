package rlsocketed.activator;

import com.elenai.elenaidodge.api.DodgeEvent;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import rlsocketed.callback.DodgeCallback;
import socketed.api.common.effectscache.EffectsCacheHandler;
import socketed.api.common.effectscache.IEffectsCache;
import socketed.api.socket.gem.effect.activatable.ActivatableGemEffect;
import socketed.api.socket.gem.effect.activatable.activator.GenericActivator;
import socketed.api.socket.gem.effect.activatable.callback.IEffectCallback;
import socketed.api.socket.gem.effect.activatable.condition.GenericCondition;

import javax.annotation.Nullable;

public class DodgeActivator extends GenericActivator {
    public static final String TYPE_NAME = "Dodge";

    public DodgeActivator(@Nullable GenericCondition condition) {
        super(condition);
    }

    @Override
    public ITextComponent getTooltipComponent() {
        return new TextComponentTranslation("rlsocketed.tooltip.activator.dodge");
    }

    @Override
    public String getTypeName() {
        return TYPE_NAME;
    }

    @Override
    public boolean validate() {
        return true;
    }

    public void attemptDodgeActivation(ActivatableGemEffect effect, IEffectCallback callback, EntityPlayer player) {
        if(this.testCondition(callback, player, player))
            effect.affectTargets(callback, player, player);
    }

    public static class EventHandler {

        /**
         * Event handling for DodgeActivators
         */
        @SubscribeEvent(priority = EventPriority.LOWEST)
        public static void onDodge(DodgeEvent.ServerDodgeEvent event) {
            //Dodges can and will get cancelled by the mod itself in various scenarios
            if(event.isCanceled()) return;

            EntityPlayer player = event.getPlayer();

            IEffectsCache cachedEffects = EffectsCacheHandler.get(player);
            if(cachedEffects == null) return;

            DodgeCallback callback = new DodgeCallback(event);
            for(ActivatableGemEffect effect : cachedEffects.getEffectsForActivator(DodgeActivator.class)) {
                ((DodgeActivator)effect.getActivator()).attemptDodgeActivation(effect, callback, player);
            }
        }
    }
}
