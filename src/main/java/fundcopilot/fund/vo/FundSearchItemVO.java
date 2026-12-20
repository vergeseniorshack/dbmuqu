// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
package fundcopilot.fund.vo;

public record FundSearchItemVO(
        String fundCode,
        String fundName,
        String fundType,
        String riskLevel,
        String displayTag
) {
}
