package defpackage;

import com.netease.nim.highavailable.enums.HAvailableFCSDownloadType;
import com.netease.nimlib.biz.b.b;
import com.netease.nimlib.c.a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fs4 implements a, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f21344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f21345b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f21346c;
    public final /* synthetic */ HAvailableFCSDownloadType d;
    public final /* synthetic */ com.netease.nimlib.biz.b.a e;

    public /* synthetic */ fs4(b bVar, String str, String str2, HAvailableFCSDownloadType hAvailableFCSDownloadType, com.netease.nimlib.biz.b.a aVar) {
        this.f21344a = bVar;
        this.f21345b = str;
        this.f21346c = str2;
        this.d = hAvailableFCSDownloadType;
        this.e = aVar;
    }

    @Override // com.netease.nimlib.c.a
    public final void onCallback(Object obj) {
        this.f21344a.a(this.f21345b, this.f21346c, this.d, this.e, (Boolean) obj);
    }
}
