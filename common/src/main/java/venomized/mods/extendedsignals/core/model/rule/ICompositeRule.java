package venomized.mods.extendedsignals.core.model.rule;

import java.util.Collections;
import java.util.List;

public interface ICompositeRule extends IRule {
    List<IRule> children();

    default void addRule(IRule rule) {
        children().add(rule);
    }

    default IRule ruleAt(int index) {
        return children().get(index);
    }

    default void removeRule(IRule rule) {
        children().remove(rule);
    }

    default void removeRule(int index) {
        children().remove(index);
    }
}
