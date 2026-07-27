package com.netease.nimlib.session.a;

import androidx.annotation.Nullable;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f16648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f16649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16650c;
    private boolean d;
    private final String e;
    private final SessionTypeEnum f;

    @Nullable
    private final a g;

    public interface a {
        void a(String str, SessionTypeEnum sessionTypeEnum);
    }

    public c(String str, SessionTypeEnum sessionTypeEnum, @Nullable a aVar) {
        this.e = str;
        this.f = sessionTypeEnum;
        this.g = aVar;
    }

    public void a() {
        this.f16648a = true;
    }

    public synchronized void b() {
        a aVar;
        if (this.f16649b) {
            return;
        }
        this.f16649b = true;
        if (e() && (aVar = this.g) != null) {
            aVar.a(this.e, this.f);
        }
    }

    public void c() {
        this.f16650c = true;
    }

    public synchronized void d() {
        a aVar;
        if (this.d) {
            return;
        }
        this.d = true;
        if (e() && (aVar = this.g) != null) {
            aVar.a(this.e, this.f);
        }
    }

    public boolean e() {
        return this.f16649b && this.d;
    }
}
