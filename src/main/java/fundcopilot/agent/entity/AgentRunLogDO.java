// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package fundcopilot.agent.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("agent_run_log")
public class AgentRunLogDO {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String agentName;
    private String fundCode;
    private String question;
    private String toolTrace;
    private String status;
    private Long elapsedMs;
    private String errorMessage;
    private LocalDateTime createdAt;
}
