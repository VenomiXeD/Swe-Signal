package venomized.mods.extendedsignals.core.model.rule.types;

import lombok.Getter;
import lombok.Setter;
import net.minecraft.nbt.CompoundTag;
import venomized.mods.extendedsignals.core.model.rule.IEvaluationContext;
import venomized.mods.extendedsignals.core.model.rule.RuleType;

public class CartCountRule extends ComparisonRule<CartCountRule> {
    @Getter
    @Setter
    private int cartCount;

    public CartCountRule(RuleType<CartCountRule> selfRuleType) {
        super(selfRuleType);
    }

    /**
     * @param context
     * @return
     */
    @Override
    public boolean evaluate(IEvaluationContext context) {
        return getComparisonOperator().compare(cartCount, context.trainData().carriageCount());
    }

    /**
     * @param tag
     */
    @Override
    public void writeToNbt(CompoundTag tag) {
        super.writeToNbt(tag);
        tag.putInt("cart_count", getCartCount());
    }

    /**
     * @param tag
     */
    @Override
    public void readFromNbt(CompoundTag tag) {
        super.readFromNbt(tag);
        setCartCount(tag.getInt("cart_count"));
    }
}
