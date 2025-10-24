package com.zeroone.star.homepage.utils.localDate;

import lombok.NonNull;

import java.time.Duration;
import java.time.LocalDate;
import java.time.Period;
import java.time.YearMonth;

/**
 * @author Fantasy_Hv
 */
public class LocalDateUtil {
    /**
     * 计算间隔天数，包含开头和结尾
     * @return 天数
     */

    public static int countDays(@NonNull LocalDate from,@NonNull LocalDate to){
        if (from.isAfter(to))throw new IllegalArgumentException("参数错误");
        int days = 0;
        LocalDate cur = from;
        do {
            YearMonth monthContext = YearMonth.of(cur.getYear(), cur.getMonth());
            int daysOfMonth = cur.getMonth()==to.getMonth()&&cur.getYear()==to.getYear() ? to.getDayOfMonth()- cur.getDayOfMonth() : monthContext.lengthOfMonth() - from.getDayOfMonth() ;
            days += daysOfMonth+1;
            cur = cur.plusDays(monthContext.lengthOfMonth()-cur.getDayOfMonth()+1);
        }while ( cur.isBefore(to)|| cur.isEqual(to));
        return days;
    }
}
