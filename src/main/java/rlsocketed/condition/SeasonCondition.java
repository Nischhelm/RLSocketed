package rlsocketed.condition;

import com.google.gson.annotations.SerializedName;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import sereneseasons.api.season.ISeasonState;
import sereneseasons.api.season.Season;
import sereneseasons.api.season.SeasonHelper;
import sereneseasons.config.SeasonsConfig;
import socketed.SocketedCommon;
import socketed.api.socket.gem.effect.activatable.callback.IEffectCallback;
import socketed.api.socket.gem.effect.activatable.condition.GenericCondition;

import javax.annotation.Nullable;

public class SeasonCondition extends GenericCondition {
    public static final String TYPE_NAME = "Season";

    @SerializedName("Season")
    protected final Season season;

    @SerializedName("Sub Season")
    protected final Season.SubSeason subSeason;

    public SeasonCondition(@Nullable Season season, @Nullable Season.SubSeason subSeason) {
        super();
        this.season = season;
        this.subSeason = subSeason;
    }

    @Override
    public boolean testCondition(@Nullable IEffectCallback callback, EntityPlayer playerSource, EntityLivingBase effectTarget) {
        World world = effectTarget.world;
        if(!SeasonsConfig.isDimensionWhitelisted(world.provider.getDimension())) return false;
        ISeasonState state = SeasonHelper.getSeasonState(world);
        if(state == null) return false;
        if(this.subSeason != null) return state.getSubSeason() == this.subSeason;
        return state.getSeason() == this.season;
    }

    @Override
    public String getTypeName() {
        return TYPE_NAME;
    }

    /**
     * Season or Sub Season: Required, exactly one of them
     */
    @Override
    public boolean validate() {
        if(this.season == null && this.subSeason == null) SocketedCommon.LOGGER.warn("Invalid {} Condition, must define either Season (SPRING, SUMMER, AUTUMN, WINTER) or Sub Season (EARLY_SPRING, MID_SPRING, ..., LATE_WINTER)", this.getTypeName());
        else if(this.season != null && this.subSeason != null) SocketedCommon.LOGGER.warn("Invalid {} Condition, can only define one of Season or Sub Season", this.getTypeName());
        else return true;
        return false;
    }
}
