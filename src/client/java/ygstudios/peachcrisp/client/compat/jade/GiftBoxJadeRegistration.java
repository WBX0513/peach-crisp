package ygstudios.peachcrisp.client.compat.jade;

import ygstudios.peachcrisp.block.custom.GiftBoxBlock;

import snownee.jade.api.IWailaClientRegistration;

public final class GiftBoxJadeRegistration {

    private GiftBoxJadeRegistration() {
    }

    public static void register(IWailaClientRegistration registration) {
        registration.registerBlockComponent(GiftBoxSealProvider.INSTANCE, GiftBoxBlock.class);
    }
}
