package defpackage;

import com.netease.nimlib.biz.b.b;
import com.netease.nimlib.biz.b.c;
import com.netease.nimlib.c.a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class os4 implements a, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f25036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f25037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f25038c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ com.netease.nimlib.net.a.b.c i;

    public /* synthetic */ os4(b bVar, c cVar, String str, String str2, String str3, String str4, Object obj, boolean z, com.netease.nimlib.net.a.b.c cVar2) {
        this.f25036a = bVar;
        this.f25037b = cVar;
        this.f25038c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = obj;
        this.h = z;
        this.i = cVar2;
    }

    @Override // com.netease.nimlib.c.a
    public final void onCallback(Object obj) {
        this.f25036a.a(this.f25037b, this.f25038c, this.d, this.e, this.f, this.g, this.h, this.i, (Boolean) obj);
    }
}
