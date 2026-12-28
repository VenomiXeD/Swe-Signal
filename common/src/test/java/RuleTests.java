import net.minecraft.nbt.CompoundTag;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import venomized.mods.extendedsignals.core.model.rule.IRule;
import venomized.mods.extendedsignals.core.model.rule.Rules;
import venomized.mods.extendedsignals.core.model.rule.types.AndRule;
import venomized.mods.extendedsignals.core.model.rule.types.ConstantRule;

public class RuleTests {
    @Test
    void test_composable_rules_serialize_count() {
        ConstantRule constantRule0 = Rules.RULE_CONSTANT.createRule();
        ConstantRule constantRule1 = Rules.RULE_CONSTANT.createRule();

        AndRule originalAnd = Rules.RULE_AND.createRule();
        originalAnd.addRule(constantRule0);
        originalAnd.addRule(constantRule1);

        CompoundTag serialized = Rules.serialize(originalAnd);
        IRule deserialized = IRule.deserialize(serialized);

        Assertions.assertInstanceOf(AndRule.class, deserialized);
        Assertions.assertEquals(originalAnd.children().size(), ((AndRule) deserialized).children().size());
    }
}
