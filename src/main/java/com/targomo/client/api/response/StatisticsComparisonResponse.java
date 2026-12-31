package com.targomo.client.api.response;

import com.targomo.client.api.TravelOptions;
import com.targomo.client.api.response.statistics.StatisticComparisonResult;
import lombok.Getter;
import org.json.JSONObject;

/**
 * Response of a {@code charts/dependent/compare} request.
 */
@Getter
public class StatisticsComparisonResponse {

	private final TravelOptions travelOptions;
	private final long totalTimeMillis;
	/**
	 * The parsed result, {@code null} in case of a gateway time-out
	 */
	private final StatisticComparisonResult result;

	/**
	 * @param travelOptions Travel configuration
	 * @param result Response body
	 * @param requestStart Start time of request in milliseconds
	 */
	public StatisticsComparisonResponse(TravelOptions travelOptions, JSONObject result, long requestStart) {
		this.travelOptions = travelOptions;
		this.result = new StatisticComparisonResult(result);
		this.totalTimeMillis = System.currentTimeMillis() - requestStart;
	}

	/**
	 * Response without a result, e.g. in case of a gateway time-out
	 * @param travelOptions Travel configuration
	 * @param requestStart Start time of request in milliseconds
	 */
	public StatisticsComparisonResponse(TravelOptions travelOptions, long requestStart) {
		this.travelOptions = travelOptions;
		this.result = null;
		this.totalTimeMillis = System.currentTimeMillis() - requestStart;
	}
}
