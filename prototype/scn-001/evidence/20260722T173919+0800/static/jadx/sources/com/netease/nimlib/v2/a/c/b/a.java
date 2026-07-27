package com.netease.nimlib.v2.a.c.b;

import android.util.Log;
import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMConnectStatus;
import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginStatus;
import com.netease.nimlib.v2.a.c.a.a;
import com.netease.nimlib.v2.a.c.a.c;
import com.netease.nimlib.v2.a.f;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a<T extends com.netease.nimlib.v2.a.f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.netease.nimlib.v2.a.c.b<T> f16875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected V2NIMLoginStatus f16876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected V2NIMConnectStatus f16877c;

    protected a(com.netease.nimlib.v2.a.c.b<T> bVar, V2NIMLoginStatus v2NIMLoginStatus, V2NIMConnectStatus v2NIMConnectStatus) {
        this.f16875a = bVar;
        this.f16876b = v2NIMLoginStatus;
        this.f16877c = v2NIMConnectStatus;
    }

    protected a<T> a(a.C0580a<T> c0580a) {
        return this;
    }

    protected a<T> a(a.b bVar) {
        return this;
    }

    public final a<T> a(com.netease.nimlib.v2.a.c.a.a aVar) {
        if (aVar instanceof c.b) {
            return a((c.b) aVar);
        }
        if (aVar instanceof c.C0581c) {
            return a((c.C0581c) aVar);
        }
        if (aVar instanceof a.C0580a) {
            return a((a.C0580a) aVar);
        }
        if (aVar instanceof a.b) {
            return a((a.b) aVar);
        }
        if (aVar instanceof c.a) {
            return a((c.a) aVar);
        }
        if (aVar instanceof c.d) {
            return a((c.d) aVar);
        }
        if (aVar instanceof c.e) {
            return a((c.e) aVar);
        }
        if (aVar instanceof c.g) {
            return a((c.g) aVar);
        }
        if (aVar instanceof c.f) {
            return a((c.f) aVar);
        }
        Log.w("V2LoginState", String.format("sendEvent to super [State:%s Event:%s] --- reject", this, aVar));
        return this;
    }

    protected a<T> a(c.a aVar) {
        return this;
    }

    protected a<T> a(c.d dVar) {
        return this;
    }

    protected a<T> a(c.e eVar) {
        return this;
    }

    protected a<T> a(c.f fVar) {
        return this;
    }

    protected a<T> a(c.g<T> gVar) {
        return this;
    }

    public abstract void a(a<T> aVar, com.netease.nimlib.v2.a.c.a.a aVar2);

    public V2NIMConnectStatus b() {
        return this.f16877c;
    }

    @NonNull
    public String toString() {
        return getClass().getSimpleName() + "(loginStatus=" + this.f16876b + ", connectStatus=" + this.f16877c + ")";
    }

    @NonNull
    private final a<T> a(c.C0581c c0581c) {
        return d.b(this.f16875a, c0581c.a());
    }

    @NonNull
    public a<T> a(c.b bVar) {
        return d.a(this.f16875a, bVar.a());
    }

    protected a<T> a(com.netease.nimlib.v2.a.c.a.a aVar, boolean z, boolean z2) {
        this.f16875a.b();
        return d.a(this.f16875a, (com.netease.nimlib.v2.f.a) null);
    }

    public V2NIMLoginStatus a() {
        return this.f16876b;
    }
}
