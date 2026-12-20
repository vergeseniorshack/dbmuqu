// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package fundcopilot.agent.vo;

import java.time.LocalDateTime;

public record FundAgentReportSectionVO(
        Long id,
        String stageCode,
        String sectionType,
        String title,
        String content,
        Integer sortOrder,
        LocalDateTime createdAt
) {
}
