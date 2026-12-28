package venomized.mods.extendedsignals.core.trains.tracks.points;

import net.minecraft.network.chat.Component;
import venomized.mods.extendedsignals.core.model.rule.IRule;
import venomized.mods.extendedsignals.core.model.rule.IRuleEvaluationContext;
import venomized.mods.extendedsignals.core.trains.signals.IDiscardCondition;
import venomized.mods.extendedsignals.core.trains.signals.ISpeedCondition;

import java.util.Collection;
import java.util.List;

public class SpeedModifier extends DirectionalEdgePoint<SpeedModifier> {
    public Collection<SpeedCondition> getSpeedRules() {
        return List.of(
                new SpeedCondition("local", 40, null)
        );
    }

    public Collection<DiscardCondition> getDiscardConditions() {
        return List.of(
                new DiscardCondition("line", null)
        );
    }

    public record SpeedCondition(String tag, double speedKph, IRule rule) implements ISpeedCondition {
        /**
         * @return
         */
        @Override
        public double speed() {
            return speedKph();
        }

        /**
         * @param context
         * @return
         */
        @Override
        public boolean condition(IRuleEvaluationContext context) {
            if (rule == null)
                return true;

            return rule.evaluate(context);
        }
    }

    public record DiscardCondition(String tag, IRule rule) implements IDiscardCondition {
        @Override
        public boolean condition(IRuleEvaluationContext context) {
            if (rule == null)
                return true;

            return rule.evaluate(context);
        }
    }

    /**
     * @return
     */
    @Override
    public Component getName() {
        return Component.literal("Speed");
    }
}
