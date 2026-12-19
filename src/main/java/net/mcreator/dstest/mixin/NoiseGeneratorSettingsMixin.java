package net.mcreator.dstest.mixin;

import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.core.Holder;

import net.mcreator.dstest.init.DstestModBiomes;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;

@Mixin(NoiseGeneratorSettings.class)
public class NoiseGeneratorSettingsMixin implements DstestModBiomes.DstestModNoiseGeneratorSettings {
	@Unique
	private Holder<DimensionType> dstest_dimensionTypeReference;

	@WrapMethod(method = "surfaceRule")
	public SurfaceRules.RuleSource surfaceRule(Operation<SurfaceRules.RuleSource> original) {
		SurfaceRules.RuleSource retval = original.call();
		if (this.dstest_dimensionTypeReference != null) {
			retval = DstestModBiomes.adaptSurfaceRule(retval, this.dstest_dimensionTypeReference);
		}
		return retval;
	}

	@Override
	public void setdstestDimensionTypeReference(Holder<DimensionType> dimensionType) {
		this.dstest_dimensionTypeReference = dimensionType;
	}
}