// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package fundcopilot.fund.vo;

import java.time.LocalDateTime;
import java.util.List;

public record FundCompareResultVO(
        List<FundCompareColumnVO> columns,
        List<FundCompareRowVO> rows,
        String summary,
        LocalDateTime generatedAt
) {
}
