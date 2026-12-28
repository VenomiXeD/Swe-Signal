package venomized.mods.extendedsignals.core.model.rule.types;

import venomized.mods.extendedsignals.core.api.ITrackEdgePointReference;
import venomized.mods.extendedsignals.core.model.rule.IRuleEvaluationContext;
import venomized.mods.extendedsignals.core.model.rule.RuleType;
import venomized.mods.extendedsignals.core.trains.tracks.points.PathIdentifierEdgePoint;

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

        for (ITrackEdgePointReference p : context.trainData().journeyEdgePoints()) {
            if (!(p.reference() instanceof PathIdentifierEdgePoint idEdgePoint)) {
                continue;
            }
            return getPattern().asMatchPredicate().test(idEdgePoint.getPathKey());
        }
        return false;
    }
}
