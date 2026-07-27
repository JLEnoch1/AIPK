package cn.gov.zcy.gpcclient.utils;

/* JADX INFO: loaded from: classes.dex */
public enum AppType {
    ZCY(1),
    GYS(2),
    DS(3),
    INTEGRATION(4),
    REIMBURSE(5);

    private final int value;

    AppType(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
