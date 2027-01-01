package net.ygreenmc.mods.peachcrisp.compat.jade;

import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaPlugin;

public class PeachCrispJadePlugin implements IWailaPlugin {

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        try {
            Class.forName("net.ygreenmc.mods.peachcrisp.client.compat.jade.GiftBoxJadeRegistration")
                    .getMethod("register", IWailaClientRegistration.class)
                    .invoke(null, registration);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
}
