package anet.channel.entity;

import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import anet.channel.strategy.IConnStrategy;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IConnStrategy f1571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1572b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1573c = 0;
    private String d;
    private String e;

    public a(String str, String str2, IConnStrategy iConnStrategy) {
        this.f1571a = iConnStrategy;
        this.d = str;
        this.e = str2;
    }

    public String a() {
        IConnStrategy iConnStrategy = this.f1571a;
        if (iConnStrategy != null) {
            return iConnStrategy.getIp();
        }
        return null;
    }

    public int b() {
        IConnStrategy iConnStrategy = this.f1571a;
        if (iConnStrategy != null) {
            return iConnStrategy.getPort();
        }
        return 0;
    }

    public ConnType c() {
        IConnStrategy iConnStrategy = this.f1571a;
        return iConnStrategy != null ? ConnType.valueOf(iConnStrategy.getProtocol()) : ConnType.HTTP;
    }

    public int d() {
        IConnStrategy iConnStrategy = this.f1571a;
        return (iConnStrategy == null || iConnStrategy.getConnectionTimeout() == 0) ? AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH : this.f1571a.getConnectionTimeout();
    }

    public int e() {
        IConnStrategy iConnStrategy = this.f1571a;
        return (iConnStrategy == null || iConnStrategy.getReadTimeout() == 0) ? AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH : this.f1571a.getReadTimeout();
    }

    public String f() {
        return this.d;
    }

    public int g() {
        IConnStrategy iConnStrategy = this.f1571a;
        if (iConnStrategy != null) {
            return iConnStrategy.getHeartbeat();
        }
        return 45000;
    }

    public String h() {
        return this.e;
    }

    public String toString() {
        return "ConnInfo [ip=" + a() + ",port=" + b() + ",type=" + c() + ",hb" + g() + "]";
    }
}
