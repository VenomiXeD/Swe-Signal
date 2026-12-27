package venomized.mods.extendedsignals.core.model.rule.types;

import venomized.mods.extendedsignals.core.api.EdgePointSnapshot;
import venomized.mods.extendedsignals.core.create.tracks.points.PathIdentifierEdgePoint;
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

        for (EdgePointSnapshot<PathIdentifierEdgePoint> edgePointSnapshot : context.trainData().pathEdgePoints().ofType(PathIdentifierEdgePoint.class)) {
            if (getPattern().asMatchPredicate().test(edgePointSnapshot.point().getPathIdentifierKey()))
                return true;
        }

        return false;
    }
}
