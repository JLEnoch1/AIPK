package com.netease.nimlib.v2.g;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.i.o;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class f implements com.netease.nimlib.i.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f17230b;
    private boolean d;
    private int e;
    private Looper f;
    private boolean i;
    private com.netease.nimlib.v2.g.b j;
    private int h = 0;
    private a g = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected b f17229a = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17231c = o.a();

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Method f17232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f17233b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object[] f17234c;

        a() {
        }

        public String toString() {
            return " method: " + this.f17233b;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f17235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f17236b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f17237c;

        public String toString() {
            return "Response{code=" + this.f17235a + ", reply=" + this.f17236b + ", message='" + this.f17237c + "'}";
        }
    }

    public f(com.netease.nimlib.v2.g.b bVar) {
        this.j = bVar;
    }

    @Override // com.netease.nimlib.i.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public f a(Object obj) {
        this.f17229a.f17236b = obj;
        return this;
    }

    @Override // com.netease.nimlib.i.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public f b(Object obj) {
        b bVar = this.f17229a;
        bVar.f17235a = 200;
        bVar.f17236b = obj;
        return this;
    }

    @Override // com.netease.nimlib.i.a
    public String e() {
        return this.g.f17233b;
    }

    @Override // com.netease.nimlib.i.a
    public String f() {
        return this.g.f17232a.getName();
    }

    @Override // com.netease.nimlib.i.a
    public Method g() {
        return this.g.f17232a;
    }

    @Override // com.netease.nimlib.i.a
    public Object[] h() {
        return this.g.f17234c;
    }

    @Override // com.netease.nimlib.i.a
    public String i() {
        return this.g.f17232a.getDeclaringClass().getSimpleName();
    }

    @Override // com.netease.nimlib.i.a
    public Handler j() {
        Looper looper = this.f;
        Handler handler = (looper == null || !looper.getThread().isAlive()) ? null : new Handler(this.f);
        this.f = null;
        return handler;
    }

    @Override // com.netease.nimlib.i.a
    public Object k() {
        return this.f17229a.f17236b;
    }

    @Override // com.netease.nimlib.i.a
    public int l() {
        return this.f17229a.f17235a;
    }

    @Override // com.netease.nimlib.i.a
    public String m() {
        return this.f17229a.f17237c;
    }

    @Override // com.netease.nimlib.i.a
    public boolean n() {
        return this.j.b(this);
    }

    @Override // com.netease.nimlib.i.a
    public void o() {
        this.j.c(this);
    }

    public f p() {
        if (!this.d) {
            this.f = Looper.myLooper();
        }
        return this;
    }

    public String toString() {
        return String.format("Transaction: [id: %s, sync: %s, priority: %s,  %s %s]", Integer.valueOf(this.f17231c), Boolean.valueOf(this.d), Integer.valueOf(this.e), this.g, this.f17229a);
    }

    @Override // com.netease.nimlib.i.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f a(V2NIMErrorCode v2NIMErrorCode) {
        a(v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription());
        return this;
    }

    public f c(int i) {
        this.e = i;
        return this;
    }

    @Override // com.netease.nimlib.i.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f a(int i) {
        V2NIMErrorCode v2NIMErrorCodeFromCode;
        if (com.netease.nimlib.c.m() && (v2NIMErrorCodeFromCode = V2NIMErrorCode.fromCode(i)) != null) {
            a(v2NIMErrorCodeFromCode.getCode(), v2NIMErrorCodeFromCode.getDescription());
        } else {
            a(i, "");
        }
        return this;
    }

    @Override // com.netease.nimlib.i.a
    public int c() {
        return this.f17231c;
    }

    @Override // com.netease.nimlib.i.a
    public int d() {
        return this.e;
    }

    public void d(int i) {
        this.f17230b = i;
    }

    public f a(Method method) {
        a aVar = this.g;
        aVar.f17232a = method;
        aVar.f17233b = i() + HXBridgeUtil.SPLIT_MARK + f();
        return this;
    }

    public f a(Object[] objArr) {
        this.g.f17234c = objArr;
        return this;
    }

    @Override // com.netease.nimlib.i.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f a(int i, String str) {
        b bVar = this.f17229a;
        bVar.f17235a = i;
        if (TextUtils.isEmpty(bVar.f17237c)) {
            this.f17229a.f17237c = str;
        }
        return this;
    }

    public f a(boolean z) {
        this.d = z;
        return this;
    }

    @Override // com.netease.nimlib.i.a
    public boolean a() {
        return this.d;
    }

    public com.netease.nimlib.i.a b(boolean z) {
        this.i = z;
        return this;
    }

    @Override // com.netease.nimlib.i.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f a(Throwable th, boolean z) {
        this.f17229a.f17235a = com.netease.nimlib.v2.f.a(z);
        if (th != null) {
            this.f17229a.f17237c = th.toString();
        }
        this.f17229a.f17236b = th;
        return this;
    }

    @Override // com.netease.nimlib.i.a
    public boolean b() {
        return this.i;
    }
}
