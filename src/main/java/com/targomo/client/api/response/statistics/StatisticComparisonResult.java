package com.targomo.client.api.response.statistics;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.json.JSONObject;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiFunction;

/**
 * Result of a {@code charts/dependent/compare} request: the values of each travel time bucket (keyed by the upper
 * bound of the bucket) for each referenced statistic and each math expression.
 */
@Getter
@ToString
@EqualsAndHashCode
public class StatisticComparisonResult {

    private static final String REFERENCED_STATISTICS = "referencedStatistics";
    private static final String MATH_EXPRESSIONS = "mathExpressions";
    private static final String REACHABLE_TARGETS = "reachableTargets";
    private static final String INDIVIDUAL_STATISTICS = "individualStatistics";
    private static final String MESSAGE = "message";

    /**
     * Bucket values per reference key. {@code null} if the referenced statistics were not requested.
     */
    private final Map<String, Map<Integer, Double>> referencedStatistics;

    /**
     * Bucket values per math expression name. A bucket value is {@code null} if the expression result is not finite
     * (e.g. a division by zero).
     */
    private final Map<String, Map<Integer, Double>> mathExpressions;

    /**
     * Number of reachable cells per bucket for each reference key.
     */
    private final Map<String, Map<Integer, Integer>> reachableTargets;

    /**
     * The results per closest source. {@code null} if individual statistics were omitted.
     */
    private final Map<String, StatisticComparisonResult> individualStatistics;

    private final String message;

    /**
     * @param jsonResult Result as json object
     */
    public StatisticComparisonResult(JSONObject jsonResult) {
        this.referencedStatistics = parseBucketsPerKey(jsonResult, REFERENCED_STATISTICS, StatisticComparisonResult::getDouble);
        this.mathExpressions = parseBucketsPerKey(jsonResult, MATH_EXPRESSIONS, StatisticComparisonResult::getDouble);
        this.reachableTargets = parseBucketsPerKey(jsonResult, REACHABLE_TARGETS, (buckets, bucket) -> buckets.isNull(bucket) ? null : buckets.getInt(bucket));
        this.individualStatistics = parsePerKey(jsonResult, INDIVIDUAL_STATISTICS, (sources, source) -> new StatisticComparisonResult(sources.getJSONObject(source)));
        this.message = jsonResult.isNull(MESSAGE) ? null : jsonResult.getString(MESSAGE);
    }

    private static <T> Map<String, Map<Integer, T>> parseBucketsPerKey(JSONObject jsonResult, String field,
                                                                       BiFunction<JSONObject, String, T> valueParser) {
        return parsePerKey(jsonResult, field, (values, key) -> {
            JSONObject buckets = values.getJSONObject(key);
            Map<Integer, T> result = new LinkedHashMap<>();
            final Iterator<String> bucketIterator = buckets.keys();
            while (bucketIterator.hasNext()) {
                final String bucket = bucketIterator.next();
                result.put(Integer.valueOf(bucket), valueParser.apply(buckets, bucket));
            }
            return result;
        });
    }

    /**
     * @return the values of the json object {@code field} parsed per key, {@code null} if the field doesn't exist
     */
    private static <T> Map<String, T> parsePerKey(JSONObject jsonResult, String field, BiFunction<JSONObject, String, T> valueParser) {
        if (jsonResult.isNull(field)) {
            return null;
        }
        JSONObject values = jsonResult.getJSONObject(field);
        Map<String, T> result = new LinkedHashMap<>();
        final Iterator<String> keyIterator = values.keys();
        while (keyIterator.hasNext()) {
            final String key = keyIterator.next();
            result.put(key, valueParser.apply(values, key));
        }
        return result;
    }

    private static Double getDouble(JSONObject buckets, String bucket) {
        return buckets.isNull(bucket) ? null : buckets.getDouble(bucket);
    }
}
