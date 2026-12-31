package net.ygreenmc.mods.peachcrisp.sound;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

import net.ygreenmc.mods.peachcrisp.PeachCrisp;

/**
 * 音效注册。
 * <p>
 * 礼盒开合的音色借原版木桶（见 {@code assets/peach-crisp/sounds.json} 里 type=event 的重定向），
 * 但用独立的事件 id，这样隐藏式字幕显示的是「礼盒」，而不是「木桶」。
 */
public final class ModSounds {

    /** 盖上盒盖。 */
    public static final SoundEvent GIFT_BOX_CLOSE = register("block.gift_box.close");
    /** 取下盒盖。 */
    public static final SoundEvent GIFT_BOX_OPEN = register("block.gift_box.open");

    private ModSounds() {
    }

    private static SoundEvent register(String path) {
        Identifier id = PeachCrisp.id(path);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }

    /** 触发本类的静态初始化。 */
    public static void initialize() {
    }
}
