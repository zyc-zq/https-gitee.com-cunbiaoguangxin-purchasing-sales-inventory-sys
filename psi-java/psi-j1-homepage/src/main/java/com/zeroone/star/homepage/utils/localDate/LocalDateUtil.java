package com.zeroone.star.homepage.utils.localDate;

import java.time.LocalDate;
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
        for (int i = 0; i < to.getMonthValue()-from.getMonthValue(); i++) {
            LocalDate cur = from.plusMonths(i);
            YearMonth month = YearMonth.of(cur.getYear(),cur.getMonth());
            int daysOfMonth = month.lengthOfMonth() - from.getDayOfMonth()+1;
            days+=daysOfMonth;
        }
        return days+to.getDayOfMonth();
    }
}
