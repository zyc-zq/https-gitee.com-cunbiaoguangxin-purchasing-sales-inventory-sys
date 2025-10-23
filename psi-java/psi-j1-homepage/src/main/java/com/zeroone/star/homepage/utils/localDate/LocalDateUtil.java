package com.zeroone.star.homepage.utils.localDate;

import java.time.Duration;
import java.time.LocalDate;
import java.time.Period;
import java.time.YearMonth;

/**
 * @author Fantasy_Hv
 */
public class LocalDateUtil {
    /**
     * 计算间隔天数，包含开头和结尾,调用前应保证输入合理性
     * @return 天数
     */

    public static int countDays(LocalDate from, LocalDate to){
        int days = 0;
        LocalDate cur = from;
        while ( cur.isBefore(to)) {
            YearMonth month = YearMonth.of(cur.getYear(), cur.getMonth());
            int daysOfMonth = cur.getMonth()==to.getMonth()&&cur.getYear()==to.getYear() ? to.getDayOfMonth()- cur.getDayOfMonth() : month.lengthOfMonth() - from.getDayOfMonth() ;
            days += daysOfMonth+1;
            cur = cur.plusMonths(1);
        }
        return days;
    }
}
