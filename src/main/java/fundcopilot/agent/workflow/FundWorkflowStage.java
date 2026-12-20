// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package fundcopilot.agent.workflow;

public interface FundWorkflowStage {
    String stageCode();

    String stageName();

    int sortOrder();

    FundStageResult execute(FundWorkflowContext context);
}
