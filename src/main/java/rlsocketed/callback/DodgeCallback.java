package rlsocketed.callback;

import com.elenai.elenaidodge.api.DodgeEvent;
import socketed.api.socket.gem.effect.activatable.callback.IEffectCallback;

public class DodgeCallback implements IEffectCallback {
    private final DodgeEvent.ServerDodgeEvent event;

    public DodgeCallback(DodgeEvent.ServerDodgeEvent event) {
        this.event = event;
    }

    public DodgeEvent.ServerDodgeEvent getEvent() {
        return this.event;
    }
}
