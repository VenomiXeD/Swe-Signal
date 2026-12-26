package venomized.mods.extendedsignals.core.model.rule;

import lombok.Getter;
import lombok.Setter;
import net.minecraft.nbt.CompoundTag;

import java.util.regex.Pattern;

public abstract class StringPatternRule<T extends StringPatternRule<T>> extends Rule<T> {
    @Getter
    @Setter
    private Pattern pattern;

    public StringPatternRule(RuleType<T> selfRuleType) {
        super(selfRuleType);
    }

    /**
     * @param tag
     */
    @Override
    public void writeToNbt(CompoundTag tag) {
        tag.putString("pattern", pattern.pattern());
    }

    /**
     * @param tag
     */
    @Override
    public void readFromNbt(CompoundTag tag) {
        setPattern(Pattern.compile(tag.getString("pattern")));
    }
}
