package com.targomo.client.api.quality.criterion;

import java.util.List;

public interface StatisticsCriterionDefinition  extends CriterionDefinitionInterface{

    Integer getStatisticCollectionId();

    /**
     * Optional {@code periodOrder} of the collection period the statistics are read from. Only valid together with
     * {@link #getStatisticCollectionId()}; {@code null} selects the default period. Statistics of different periods can
     * be compared by combining criteria of different periods in a math aggregation criterion.
     */
    Integer getStatisticCollectionPeriod();

    Integer getStatisticGroupId();

    List<Short> getStatisticsIds();

    List<Short> getReferenceStatisticsIds();

    String getStatisticsServiceUrl();

    void setStatisticsServiceUrl(String url);

    String getCoreServiceUrl();

}
