package venomized.mods.extendedsignals.core.model.rule.types;

import it.unimi.dsi.fastutil.objects.ReferenceArrayList;
import net.createmod.catnip.nbt.NBTHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import venomized.mods.extendedsignals.core.model.rule.IRule;
import venomized.mods.extendedsignals.core.model.rule.RuleType;
import venomized.mods.extendedsignals.core.model.rule.Rules;

import java.util.Collections;
import java.util.List;

public abstract class CompositeRule<S extends IRule> extends Rule<S> implements ICompositeRule {
    private final List<IRule> children = new ReferenceArrayList<>();

    /**
     * @return
     */
    @Override
    public List<IRule> children() {
        return children;
    }

    public CompositeRule<S> withRules(Rule<?>... rules) {
        Collections.addAll(children, rules);
        return this;
    }

    public CompositeRule(RuleType<S> selfRuleType) {
        super(selfRuleType);
    }

    /**
     * @param tag
     */
    @Override
    public void writeToNbt(CompoundTag tag) {
        ListTag listTag = new ListTag();
        for (IRule rule : children()) {
            listTag.add(Rules.serialize(rule));
        }
        tag.put("rules", listTag);
    }

    /**
     * @param tag
     */
    @Override
    public void readFromNbt(CompoundTag tag) {
        children.clear();
        NBTHelper.iterateCompoundList(tag.getList("rules", Tag.TAG_COMPOUND), ruleNBT -> {
            IRule rule = Rules.deserialize(ruleNBT);
            if (rule != null) {
                children.add(rule);
            }
        });
    }
}
