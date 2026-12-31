package venomized.mods.extendedsignals.core.trains.signals;

import venomized.mods.extendedsignals.core.api.ITrain;
import venomized.mods.extendedsignals.core.model.rule.IEvaluationContext;

public record SignalScoutEvaluationContext(boolean primary, ITrain train) implements IEvaluationContext {
    /**
     * @return
     */
    @Override
    public boolean direction() {
        return primary();
    }

    /**
     * @return
     */
    @Override
    public ITrain trainData() {
        return train();
    }
}
