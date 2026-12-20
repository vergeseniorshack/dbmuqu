// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package fundcopilot.fund.vo;

import java.math.BigDecimal;
import java.time.LocalDate;

public record FundNavPointVO(
        LocalDate navDate,
        BigDecimal unitNav,
        BigDecimal accumulatedNav,
        BigDecimal dailyGrowthRate
) {
}
