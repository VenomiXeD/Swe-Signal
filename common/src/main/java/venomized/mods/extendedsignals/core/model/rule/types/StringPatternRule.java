package venomized.mods.extendedsignals.core.model.rule.types;

import lombok.Getter;
import lombok.Setter;
import net.minecraft.nbt.CompoundTag;
import org.jetbrains.annotations.Nullable;
import venomized.mods.extendedsignals.core.model.rule.RuleType;

import java.util.regex.Pattern;

public abstract class StringPatternRule<T extends StringPatternRule<T>> extends Rule<T> {
    @Getter
    @Setter
    @Nullable
    private Pattern pattern;

    public StringPatternRule(RuleType<T> selfRuleType) {
        super(selfRuleType);
    }

    /**
     * @param tag
     */
    @Override
    public void writeToNbt(CompoundTag tag) {
        if (pattern != null) {
            tag.putString("pattern", pattern.pattern());
        }
    }

    /**
     * @param tag
     */
    @Override
    public void readFromNbt(CompoundTag tag) {
        setPattern(tag.contains("pattern") ? Pattern.compile(tag.getString("pattern")) : null);
    }
}
