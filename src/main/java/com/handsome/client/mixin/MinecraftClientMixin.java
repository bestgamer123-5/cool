package com.handsome.client.mixin;
import com.handsome.client.HandsomeClient; import org.spongepowered.asm.mixin.Mixin; import org.spongepowered.asm.mixin.injection.At; import org.spongepowered.asm.mixin.injection.Inject; import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
@Mixin(targets = "net.minecraft.client.MinecraftClient")
public abstract class MinecraftClientMixin { @Inject(method="tick", at=@At("HEAD"), require=0) private void handsome$tick(CallbackInfo ci){ if(HandsomeClient.get()!=null) HandsomeClient.get().modules().onTick(); } }
