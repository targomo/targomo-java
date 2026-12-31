package com.targomo.client.api.quality.criterion;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.experimental.SuperBuilder;
import lombok.extern.jackson.Jacksonized;

import java.util.List;
import java.util.Map;

@EqualsAndHashCode(callSuper = true)
@Jacksonized
@SuperBuilder(toBuilder = true)
@ToString(callSuper = true)
@Getter
@JsonInclude(JsonInclude.Include.NON_EMPTY)
public class StatisticsReachabilityCriterionDefinition extends RoutingBasedCriterionDefinition implements StatisticsCriterionDefinition{

    private final Integer statisticGroupId;
    private final Integer statisticCollectionId;
    private final Integer statisticCollectionPeriod;
    private final Integer virtualMaxEdgeWeight;

    /**
     * The statistics to sum up. Required, unless the criterion compares {@link #referencedStatisticIds}.
     */
    private final List<Short> statisticsIds;
    private final List<Short> referenceStatisticsIds;

    private final Double filterStatsValuesByPercentile;
    private final StatisticIdsAggregationType statisticIdsAggregation;

    private final Boolean cellsCount;
    @Setter
    private String statisticsServiceUrl;

    /**
     * Statistics referenced by a key, used in {@link #mathExpression}. Instead of summing up {@link #statisticsIds},
     * the value of the criterion is the result of {@link #mathExpression}, calculated by the statistics service in a
     * single request (e.g. to compare statistics of different periods of the collection).
     */
    private final Map<String, Short> referencedStatisticIds;

    /**
     * Optional {@code periodOrder} of the collection period each key of {@link #referencedStatisticIds} is read from.
     * Keys absent here are read from {@link #statisticCollectionPeriod} (or the default period).
     */
    private final Map<String, Integer> referencedStatisticIdsPeriods;

    /**
     * Math expression over the keys of {@link #referencedStatisticIds}, e.g. {@code "{pop_2} - {pop_1}"}.
     */
    private final String mathExpression;

    /**
     * @return {@code true} if the criterion is calculated from {@link #referencedStatisticIds} and {@link #mathExpression}
     * instead of {@link #statisticsIds}
     */
    @JsonIgnore
    public boolean hasReferencedStatisticIds() {
        return referencedStatisticIds != null && !referencedStatisticIds.isEmpty();
    }

}
