// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package fundcopilot.observation.vo;

import java.time.LocalDateTime;
import java.util.List;

public record ObservationBoardVO(
        List<ObservationCategoryVO> categories,
        String methodology,
        String disclaimer,
        LocalDateTime generatedAt
) {
}
