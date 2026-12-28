package venomized.mods.extendedsignals.core.trains.tracks.points;

import venomized.mods.extendedsignals.core.block.entity.dynamic.PointModifierProperties;

public interface IConfigurableEdgePoint {
    void refreshPointProperties(PointModifierProperties properties);
}
