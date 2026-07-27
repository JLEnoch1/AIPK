package anet.channel.util;

import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.net.Inet6Address;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Inet6Address f1758b;

    public f(Inet6Address inet6Address, int i) {
        this.f1757a = i;
        this.f1758b = inet6Address;
    }

    public String toString() {
        return this.f1758b.getHostAddress() + HXBridgeUtil.SPLIT_MARK + this.f1757a;
    }
}
