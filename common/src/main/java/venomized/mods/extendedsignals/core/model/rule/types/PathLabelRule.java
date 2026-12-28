package venomized.mods.extendedsignals.core.model.rule.types;

import venomized.mods.extendedsignals.core.model.rule.IRuleEvaluationContext;
import venomized.mods.extendedsignals.core.model.rule.RuleType;

public class PathLabelRule extends StringPatternRule<PathLabelRule> {
    public PathLabelRule(RuleType<PathLabelRule> selfRuleType) {
        super(selfRuleType);
    }

    /**
     * @param context
     * @return
     */
    @Override
    public boolean evaluate(IRuleEvaluationContext context) {
        if (getPattern() == null) {
            return false;
        }

        // for (ITrackEdgePointReference p : context.trainData().signalScout().allPoints().stream().filter(e->e.reference() instanceof PathIdentifierEdgePoint).map(e->e.reference() ).toList()) {
        //     if (getPattern().asMatchPredicate().test(p.reference().()))
        //         return true;
        // }

        return false;
    }
}
