package com.targomo.client.api.response.statistics;

import org.json.JSONObject;
import org.junit.Test;

import java.util.LinkedHashMap;
import java.util.Map;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

public class StatisticComparisonResultTest {

    @Test
    public void parsesBucketsNonFiniteValuesAndIndividualStatistics() {
        String json = "{" +
                "\"referencedStatistics\":{\"pop_1\":{\"300\":10.0,\"600\":0.0}}," +
                "\"mathExpressions\":{\"pct\":{\"300\":50.0,\"600\":null}}," +
                "\"reachableTargets\":{\"pop_1\":{\"300\":1,\"600\":0}}," +
                "\"individualStatistics\":{\"s1\":{\"mathExpressions\":{\"pct\":{\"300\":50.0}}}}," +
                "\"message\":\"\",\"unknownField\":1}";

        StatisticComparisonResult result = new StatisticComparisonResult(new JSONObject(json));

        Map<Integer, Double> pct = new LinkedHashMap<>();
        pct.put(300, 50.0);
        pct.put(600, null);
        assertEquals(pct, result.getMathExpressions().get("pct"));
        assertEquals(Double.valueOf(10.0), result.getReferencedStatistics().get("pop_1").get(300));
        assertEquals(Integer.valueOf(1), result.getReachableTargets().get("pop_1").get(300));
        assertEquals(Double.valueOf(50.0), result.getIndividualStatistics().get("s1").getMathExpressions().get("pct").get(300));
        assertEquals("", result.getMessage());
    }

    @Test
    public void referencedStatisticsAreNullIfNotReturned() {
        StatisticComparisonResult result = new StatisticComparisonResult(new JSONObject("{\"mathExpressions\":{\"diff\":{\"300\":5.0}}}"));

        assertNull(result.getReferencedStatistics());
        assertNull(result.getIndividualStatistics());
        assertNull(result.getMessage());
    }
}
