package defpackage;

import com.netease.nim.highavailable.enums.HAvailableFCSDownloadType;
import com.netease.nimlib.c.a;
import com.netease.nimlib.v2.e.b;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class rs4 implements a, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f26005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.netease.nimlib.v2.e.a f26006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HAvailableFCSDownloadType f26007c;

    public /* synthetic */ rs4(b bVar, com.netease.nimlib.v2.e.a aVar, HAvailableFCSDownloadType hAvailableFCSDownloadType) {
        this.f26005a = bVar;
        this.f26006b = aVar;
        this.f26007c = hAvailableFCSDownloadType;
    }

    @Override // com.netease.nimlib.c.a
    public final void onCallback(Object obj) {
        this.f26005a.a(this.f26006b, this.f26007c, (Boolean) obj);
    }
}
