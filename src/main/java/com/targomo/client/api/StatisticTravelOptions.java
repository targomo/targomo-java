package com.targomo.client.api;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.targomo.client.api.enums.MultiGraphTravelTimeApproximation;
import com.targomo.client.api.enums.RoutingAggregationType;
import com.targomo.client.api.geo.Coordinate;
import com.targomo.client.api.geo.DefaultSourceCoordinate;
import com.targomo.client.api.json.DefaultSourceCoordinateMapDeserializer;
import com.targomo.client.api.json.DefaultSourceCoordinateMapSerializer;
import com.targomo.client.api.pojo.CompetingRoutingOption;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.*;

/**
 * Created by gerb on 13/02/2017.
 */
@Data @EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class StatisticTravelOptions extends TravelOptions {

    @JsonDeserialize(contentAs=DefaultSourceCoordinate.class, using=DefaultSourceCoordinateMapDeserializer.class)
    @JsonSerialize(contentAs=DefaultSourceCoordinate.class, using=DefaultSourceCoordinateMapSerializer.class)
    private Map<String,Coordinate> inactiveSources = new HashMap<>();

    private boolean getClosestSources = false;

    private boolean omitIndividualStatistics = false;

    private List<Integer> cellIds = new ArrayList<>();

    private Map<String,Short> multiGraphReferencedStatisticIds = null;

    /**
     * Optional per-reference period selection for a collection multigraph request. Maps each key of
     * {@link #multiGraphReferencedStatisticIds} to the {@code periodOrder} of the collection period its statistic
     * should be read from. Keys absent here fall back to {@link #statisticCollectionPeriod} (or the default period).
     * Only valid together with {@link #multiGraphDomainStatisticCollectionId}. Enables comparing statistics of
     * different periods within a single request; periods are matched cell-by-cell via a shared geometry group.
     */
    private Map<String,Integer> multiGraphReferencedStatisticIdsPeriods = null;

    private MultiGraphTravelTimeApproximation multiGraphTravelTimeApproximation = null;

    private Integer multiGraphDomainStatisticGroupId = null;

    private Integer multiGraphDomainStatisticCollectionId = null;

    private Integer statisticCollectionPeriod = null;

    private Boolean multiGraphLayerUnboundedStatistics = null;

    private List<Short> statisticIds;

    private Integer chartInterval;

    private Integer statisticCollectionId;

    private List<CompetingRoutingOption> competingRoutingOptions;

    private RoutingAggregationType routingAggregationType = RoutingAggregationType.MIN;

    private String valuesGeometryAggregation;

    private Double filterStatsValuesByPercentile;

    // Should be true, if the new calculation method will be used which is related to individual reference ids calculation with the virtual statistic.
    private boolean multigraphCalculateGravitationPerReferenceId = true;

    private Boolean returnOriginId = false;

    private Boolean multiGraphIgnoreRoutingErrorMessages = false;

    private String customGeometryCollectionId;

    private List<String> customGeometryFeatureIds = new ArrayList<>();

    /**
     * Statistic ids referenced by a key (e.g. {@code charts/dependent/compare}). The keys can be used in
     * {@link #mathExpressions}.
     */
    private Map<String,Short> referencedStatisticIds = null;

    /**
     * Optional per-reference period selection. Maps each key of {@link #referencedStatisticIds} to the
     * {@code periodOrder} of the collection period its statistic should be read from. Keys absent here fall back to
     * {@link #statisticCollectionPeriod} (or the default period). Enables comparing statistics of different periods
     * within a single request; periods are matched cell-by-cell via a shared geometry group.
     */
    private Map<String,Integer> referencedStatisticIdsPeriods = null;

    /**
     * Named math expressions over the keys of {@link #referencedStatisticIds}, e.g. {@code "{pop_p2} - {pop_p1}"}.
     */
    private Map<String, String> mathExpressions = null;

    /**
     * Whether the results of the {@link #referencedStatisticIds} are returned in addition to the results of the
     * {@link #mathExpressions}.
     */
    private Boolean returnReferencedStatistics = true;

    @Override
    public String toString(){
        StringBuilder builder = new StringBuilder(super.toString());
        builder.append(getClass().getName());
        builder.append("\n\tinactiveSources: ");
        builder.append(Arrays.toString(inactiveSources.entrySet().toArray()));
        builder.append("\n\tomitIndividualStatistics: ");
        builder.append(omitIndividualStatistics);
        builder.append("\n\tcellIds: ");
        builder.append(cellIds!= null ? cellIds.toString() : "[]");
        builder.append("\n\tmultiGraphReferencedStatisticIds: ");
        builder.append(multiGraphReferencedStatisticIds != null ? multiGraphReferencedStatisticIds.toString() : "[]");
        builder.append("\n\tmultiGraphReferencedStatisticIdsPeriods: ");
        builder.append(multiGraphReferencedStatisticIdsPeriods != null ? multiGraphReferencedStatisticIdsPeriods.toString() : "[]");
        builder.append("\n\tmultiGraphDomainStatisticGroupId: ");
        builder.append(multiGraphDomainStatisticGroupId);
        builder.append("\n\tmultiGraphDomainStatisticCollectionId: ");
        builder.append(multiGraphDomainStatisticCollectionId);
        builder.append("\n\tstatisticCollectionPeriod: ");
        builder.append(statisticCollectionPeriod);
        builder.append("\n\tmultiGraphLayerUnboundedStatistics: ");
        builder.append(multiGraphLayerUnboundedStatistics);
        builder.append("\n\tmultiGraphTravelTimeApproximation: ");
        builder.append(multiGraphTravelTimeApproximation);
        builder.append("\n\tstatisticIds: ");
        builder.append(statisticIds != null ? statisticIds.toString() : "[]");
        builder.append("\n\tchartInterval: ");
        builder.append(chartInterval);
        builder.append("\n\tstatisticsCollectionId: ");
        builder.append(statisticCollectionId);
        builder.append("\n\tmultigraphCalculateGravitationPerReferenceId: ");
        builder.append(multigraphCalculateGravitationPerReferenceId);
        builder.append("\n\treturnOriginId: ");
        builder.append(returnOriginId);
        builder.append("\n\tcustomGeometryCollectionId: ");
        builder.append(customGeometryCollectionId);
        builder.append("\n\tcustomGeometryFeatureIds: ");
        builder.append(customGeometryFeatureIds!= null ? customGeometryFeatureIds.toString() : "[]");
        builder.append("\n\tcompetingRoutingOptions: ");
        builder.append(competingRoutingOptions);
        builder.append("\n\troutingAggregationType: ");
        builder.append(routingAggregationType);
        builder.append("\n\tmultiGraphIgnoreRoutingErrorMessages: ");
        builder.append(multiGraphIgnoreRoutingErrorMessages);
        builder.append("\n\tvaluesGeometryAggregation: ");
        builder.append(valuesGeometryAggregation);
        builder.append("\n\tfilterStatsValuesByPercentile: ");
        builder.append(filterStatsValuesByPercentile);
        builder.append("\n\treferencedStatisticIds: ");
        builder.append(referencedStatisticIds != null ? referencedStatisticIds.toString() : "[]");
        builder.append("\n\treferencedStatisticIdsPeriods: ");
        builder.append(referencedStatisticIdsPeriods != null ? referencedStatisticIdsPeriods.toString() : "[]");
        builder.append("\n\tmathExpressions: ");
        builder.append(mathExpressions != null ? mathExpressions.toString() : "[]");
        builder.append("\n\treturnReferencedStatistics: ");
        builder.append(returnReferencedStatistics);
        builder.append("\n}\n");
        return builder.toString();
    }
}
