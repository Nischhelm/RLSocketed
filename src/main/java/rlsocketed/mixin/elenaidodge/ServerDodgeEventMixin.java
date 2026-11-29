package rlsocketed.mixin.elenaidodge;

import com.elenai.elenaidodge.api.DodgeEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import rlsocketed.compat.IDodgeCooldownHolder;

@Mixin(DodgeEvent.ServerDodgeEvent.class)
public abstract class ServerDodgeEventMixin implements IDodgeCooldownHolder {
    @Unique
    private int rlsocketed$dodgeCooldown = -1;

    @Override
    public int rlsocketed$getDodgeCooldown() {
        return this.rlsocketed$dodgeCooldown;
    }

    @Override
    public void rlsocketed$setDodgeCooldown(int ticks) {
        this.rlsocketed$dodgeCooldown = ticks;
    }
}
