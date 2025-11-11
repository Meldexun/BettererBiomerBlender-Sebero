package fionathemortal.betterbiomeblend.config;

import fionathemortal.betterbiomeblend.BetterBiomeBlend;
import fionathemortal.betterbiomeblend.client.BiomeColor;
import fionathemortal.betterbiomeblend.client.handler.ClientEventHandler;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@Config(modid = BetterBiomeBlend.MOD_ID)
public class BetterBiomeBlendConfig {
    
    @Config.Name("Blend Radius")
    @Config.Comment("Higher values = smoother blending but more performance impact")
    @Config.RangeInt(
        min = ClientEventHandler.BIOME_BLEND_RADIUS_MIN,
        max = ClientEventHandler.BIOME_BLEND_RADIUS_MAX)
    @Config.RequiresWorldRestart
    public static int blendRadius = 14;
    
    @Config.Name("Cache Size")
    @Config.Comment("Number of color chunks to cache. Higher = less recalculation, more memory")
    @Config.RangeInt(min = 512, max = 8192)
    @Config.RequiresMcRestart
    public static int cacheSize = 2048;
    
    @Config.Name("Enable Distance-Based Quality")
    @Config.Comment("Reduce blending quality for distant chunks to improve performance")
    public static boolean enableDistanceBasedQuality = true;
    
    @Config.Name("High Quality Distance")
    @Config.Comment("Distance (in blocks) for full quality blending")
    @Config.RangeDouble(min = 16, max = 256)
    public static double highQualityDistance = 64;
    
    @Config.Name("Medium Quality Distance")
    @Config.Comment("Distance (in blocks) for medium quality blending")
    @Config.RangeDouble(min = 32, max = 512)
    public static double mediumQualityDistance = 128;
    
    @Config.Name("Low Quality Distance")
    @Config.Comment("Distance (in blocks) for low quality blending")
    @Config.RangeDouble(min = 64, max = 1024)
    public static double lowQualityDistance = 256;
    
    @Config.Name("Enable Async Generation")
    @Config.Comment("Generate color chunks asynchronously (experimental)")
    public static boolean enableAsyncGeneration = false;
    
    @Config.Name("Async Thread Count")
    @Config.Comment("Number of threads for async color generation")
    @Config.RangeInt(min = 1, max = 8)
    public static int asyncThreadCount = 2;
    
    @Config.Name("Enable Smart Invalidation")
    @Config.Comment("Only invalidate chunks that are actually affected by biome changes")
    public static boolean enableSmartInvalidation = true;
    
    @Config.Name("Grass Color Blending")
    @Config.Comment("Enable blending for grass colors")
    public static boolean blendGrass = true;
    
    @Config.Name("Water Color Blending")
    @Config.Comment("Enable blending for water colors")
    public static boolean blendWater = true;
    
    @Config.Name("Foliage Color Blending")
    @Config.Comment("Enable blending for foliage colors")
    public static boolean blendFoliage = true;
    
    @Config.Name("Cache Cleanup Interval")
    @Config.Comment("Ticks between cache cleanup passes (0 = disabled)")
    @Config.RangeInt(min = 0, max = 12000)
    public static int cacheCleanupInterval = 1200;
    
    @Config.Name("Max Cache Age")
    @Config.Comment("Maximum age (in ticks) for cached chunks before cleanup")
    @Config.RangeInt(min = 600, max = 24000)
    public static int maxCacheAge = 6000;
    
    @Config.Name("Use Bilinear Interpolation")
    @Config.Comment("Use bilinear interpolation for smoother color transitions")
    public static boolean useBilinearInterpolation = false;
    
    @Config.Name("Enable Debug Overlay")
    @Config.Comment("Show debug information about color chunk cache")
    public static boolean enableDebugOverlay = false;
    
    @Mod.EventBusSubscriber(modid = BetterBiomeBlend.MOD_ID)
    private static class EventHandler {
        
        @SubscribeEvent
        @SideOnly(Side.CLIENT)
        public static void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event) {
            if (event.getModID().equals(BetterBiomeBlend.MOD_ID)) {
                ConfigManager.sync(BetterBiomeBlend.MOD_ID, Config.Type.INSTANCE);
                
                // Clear blend caches when config changes
                BiomeColor.clearBlendCaches();
            }
        }
    }
}
