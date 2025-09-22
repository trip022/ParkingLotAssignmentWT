package PLMS.org.com.pl.util;

import PLMS.org.com.pl.entity.enums.SlotType;

import java.time.Duration;

public class PricingRules {
    public static double computeCharge(SlotType type, Duration duration)
    {
        long hours = Math.max(0, duration.toHoursPart() +
                (duration.toMinutesPart()>0?1:0));
        if(type==SlotType.BIKE){
            if(hours<=1) return 0;
            return 10*(hours-1);
        }
        if(type==SlotType.CAR){
            if(hours<=2) return 0;
            return 30*(hours-2);
        }
        if(type==SlotType.TRUCK){
            if(hours<=1) return 0;
            return 50*(hours-1);
        }
        return 0;
    }
}