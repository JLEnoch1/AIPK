package defpackage;

import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;

/* JADX INFO: loaded from: classes3.dex */
public final class fq0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EventMessage[] f20882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f20883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20884c;
    public final String d;
    public final long e;

    public fq0(String str, String str2, long j, long[] jArr, EventMessage[] eventMessageArr) {
        this.f20884c = str;
        this.d = str2;
        this.e = j;
        this.f20883b = jArr;
        this.f20882a = eventMessageArr;
    }

    public String a() {
        return this.f20884c + HXBridgeUtil.SPLIT_MARK + this.d;
    }
}
