package venomized.mods.extendedsignals.core.model;

import net.neoforged.neoforge.common.TranslatableEnum;
import org.apache.commons.lang3.function.ToBooleanBiFunction;

import java.util.Objects;

public enum ComparisonOperator implements ToBooleanBiFunction<Number, Number>, TranslatableEnum {
    EQUAL_TO,
    NOT_EQUAL_TO,
    GREATER_THAN,
    GREATER_THAN_OR_EQUAL_TO,
    LESS_THAN,
    LESS_THAN_OR_EQUAL_TO,
    ;

    /**
     * @param number  the first function argument.
     * @param number2 the second function argument.
     * @return
     */
    @Override
    public boolean applyAsBoolean(Number number, Number number2) {
        return compare(number, number2);
    }

    public boolean compare(Number a, Number b) {
        Objects.requireNonNull(a);
        Objects.requireNonNull(b);
        return switch (this) {
            case EQUAL_TO -> Objects.equals(a, b);
            case NOT_EQUAL_TO -> !Objects.equals(a, b);
            case GREATER_THAN -> b.doubleValue() > a.doubleValue();
            case GREATER_THAN_OR_EQUAL_TO -> b.doubleValue() >= a.doubleValue();
            case LESS_THAN -> b.doubleValue() < a.doubleValue();
            case LESS_THAN_OR_EQUAL_TO -> b.doubleValue() <= a.doubleValue();
        };
    }
}
