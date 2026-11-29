package rlsocketed.compat;

/**
 * Added to ServerDodgeEvent via mixin, holds the cooldown in ticks the dodge will cause if it goes through
 */
public interface IDodgeCooldownHolder {
    int rlsocketed$getDodgeCooldown();
    void rlsocketed$setDodgeCooldown(int ticks);
}
