package com.ecommerce.shipping.strategy;

import com.ecommerce.shipping.enums.TransportMode;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Factory to resolve the appropriate {@link TransportPricingStrategy}
 * based on the {@link TransportMode} determined by distance.
 */
@Component
public class TransportPricingStrategyFactory {

    private final Map<String, TransportPricingStrategy> strategyMap;

    public TransportPricingStrategyFactory(List<TransportPricingStrategy> strategies) {
        this.strategyMap = strategies.stream()
                .collect(Collectors.toMap(
                        s -> s.getTransportModeName().toUpperCase(),
                        Function.identity()
                ));
    }

    /**
     * Returns the pricing strategy for the given distance.
     *
     * @param distanceKm distance in kilometres
     * @return the matching {@link TransportPricingStrategy}
     */
    public TransportPricingStrategy getStrategy(double distanceKm) {
        TransportMode mode = TransportMode.fromDistance(distanceKm);
        TransportPricingStrategy strategy = strategyMap.get(mode.name().toUpperCase());
        if (strategy == null) {
            throw new IllegalArgumentException("No pricing strategy found for transport mode: " + mode);
        }
        return strategy;
    }
}
