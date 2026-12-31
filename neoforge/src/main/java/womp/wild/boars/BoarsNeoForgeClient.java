package womp.wild.boars;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.registries.RegisterEvent;
import womp.wild.boars.client.BoarsClient;
import womp.wild.boars.client.model.BabyBoarModel;
import womp.wild.boars.client.model.BoarWithTusksModel;
import womp.wild.boars.client.renderer.BoarRenderer;
import womp.wild.boars.registry.BoarEntities;

@Mod(value = BoarsCommon.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = BoarsCommon.MOD_ID, value = Dist.CLIENT)
public class BoarsNeoForgeClient {
    
    @SubscribeEvent
    public static void registerLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(BoarsClient.BOAR_MODEL, BoarWithTusksModel::createBodyLayer);
        event.registerLayerDefinition(BoarsClient.BABY_BOAR_MODEL, BabyBoarModel::createBodyLayer);
    }

    public BoarsNeoForgeClient(IEventBus bus) {
        bus.addListener(this::registerRenderers);
    }

    public void registerRenderers(RegisterEvent event) {
        if (event.getRegistryKey().equals(ClientRegistries.ENTITY_RENDERER)) {
            event.register(ClientRegistries.ENTITY_RENDERER, _ -> {
                EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, BoarEntities.WILD_BOAR.get(), BoarRenderer::new);
            });
        }
    }
}
