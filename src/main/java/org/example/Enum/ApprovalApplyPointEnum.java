package org.example.Enum;


public enum ApprovalApplyPointEnum {
    /**
     * 1订单审核后
     */
    AUDIT_AFTER(1, "订单审核后（先审核再审批）","[1]"),
    /**
     * 2订单审核前
     */
    AUDIT_BEFORE(2, "订单审核前（先审批再审核）","[2]"),
    /**
     * 订单复核后
     */
    RE_AUDIT_AFTER(3, "订单复核后（先复核再审批）","[3]"),
    /**
     * 4出库验货
     */
    OUT(4, "出库验货","[4]"),
    /**
     * 客户信用额度冻结失败
     */
    FREEZE_CREDIT_LIMIT_FAIL(5, "客户信用额度冻结失败","[5]"),
    /**
     * 订单审核失败
     */
    AUDIT_ERROR(6, "订单审核失败","[6]"),
    ;
    private final Integer value;
    private final String explain;
    private final String dbValue;

    ApprovalApplyPointEnum(Integer value, String explain,String dbValue) {
        this.value = value;
        this.explain = explain;
        this.dbValue = dbValue;
    }

    /**
     * 根据value获取对应的枚举
     * @param value
     * @return
     */
    public static ApprovalApplyPointEnum getByValue(Integer value) {
        if (value == null) {
            return null;
        }
        for (ApprovalApplyPointEnum applyPointEnum : values()) {
            if (applyPointEnum.getValue().equals(value)) {
                return applyPointEnum;
            }
        }
        return null;
    }

    /**
     * 通过编码获取名称
     *
     * @param code
     * @return
     */
    public static String getNameByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (ApprovalApplyPointEnum applyPointEnum : values()) {
            if (applyPointEnum.getValue().equals(code)) {
                return applyPointEnum.getExplain();
            }
        }
        return null;
    }
    /**
     * 根据数据库存储值获取对应的枚举，注意数据库存的是[1],[2]中结构
     * @param dbValue
     * @return
     */
    public static String getExplainByDbValue(String dbValue) {
        if (dbValue == null) {
            return null;
        }
        for (ApprovalApplyPointEnum applyPointEnum : values()) {
            if (applyPointEnum.getDbValue().equals(dbValue)) {
                return applyPointEnum.getExplain();
            }
        }
        return null;
    }
    public Integer getValue() {
        return value;
    }

    public String getExplain() {
        return explain;
    }

    /**
     * @return the dbValue
     */
    public String getDbValue() {
        return dbValue;
    }
}
