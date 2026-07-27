package defpackage;

import com.netease.nim.highavailable.enums.HAvailableFCSDownloadType;
import com.netease.nimlib.biz.b.b;
import com.netease.nimlib.c.a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ws4 implements a, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f27546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f27547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27548c;
    public final /* synthetic */ HAvailableFCSDownloadType d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ com.netease.nimlib.biz.b.a g;

    public /* synthetic */ ws4(b bVar, String str, String str2, HAvailableFCSDownloadType hAvailableFCSDownloadType, int i, int i2, com.netease.nimlib.biz.b.a aVar) {
        this.f27546a = bVar;
        this.f27547b = str;
        this.f27548c = str2;
        this.d = hAvailableFCSDownloadType;
        this.e = i;
        this.f = i2;
        this.g = aVar;
    }

    @Override // com.netease.nimlib.c.a
    public final void onCallback(Object obj) {
        this.f27546a.a(this.f27547b, this.f27548c, this.d, this.e, this.f, this.g, (Boolean) obj);
    }
}
