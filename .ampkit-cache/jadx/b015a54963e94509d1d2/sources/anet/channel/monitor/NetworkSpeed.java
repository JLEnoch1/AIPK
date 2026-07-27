package anet.channel.monitor;

/* JADX INFO: loaded from: classes.dex */
public enum NetworkSpeed {
    Slow("弱网络", 1),
    Fast("强网络", 5);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1606b;

    NetworkSpeed(String str, int i) {
        this.f1605a = str;
        this.f1606b = i;
    }

    public static NetworkSpeed valueOfCode(int i) {
        return i == 1 ? Slow : Fast;
    }

    public int getCode() {
        return this.f1606b;
    }

    public String getDesc() {
        return this.f1605a;
    }
}
