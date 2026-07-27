package com.netease.nimlib.i;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.sdk.v2.V2NIMErrorCode;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class l implements com.netease.nimlib.i.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f15184c;
    private int d;
    private Looper e;
    private boolean h;
    private int g = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15183b = o.a();
    private a f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected b f15182a = new b();

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Method f15185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f15186b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object[] f15187c;

        a() {
        }

        public String toString() {
            return " method: " + this.f15186b;
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f15189b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f15190c;

        public String toString() {
            return "Response{code=" + this.f15188a + ", reply=" + this.f15189b + ", message='" + this.f15190c + "'}";
        }
    }

    private void s() {
        this.g--;
    }

    @Override // com.netease.nimlib.i.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public l a(Object obj) {
        this.f15182a.f15189b = obj;
        return this;
    }

    @Override // com.netease.nimlib.i.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public l b(Object obj) {
        b bVar = this.f15182a;
        bVar.f15188a = 200;
        bVar.f15189b = obj;
        return this;
    }

    @Override // com.netease.nimlib.i.a
    public String e() {
        return this.f.f15186b;
    }

    @Override // com.netease.nimlib.i.a
    public String f() {
        return this.f.f15185a.getName();
    }

    @Override // com.netease.nimlib.i.a
    public Method g() {
        return this.f.f15185a;
    }

    @Override // com.netease.nimlib.i.a
    public Object[] h() {
        return this.f.f15187c;
    }

    @Override // com.netease.nimlib.i.a
    public String i() {
        return this.f.f15185a.getDeclaringClass().getSimpleName();
    }

    @Override // com.netease.nimlib.i.a
    public Handler j() {
        Looper looper = this.e;
        Handler handler = (looper == null || !looper.getThread().isAlive()) ? null : new Handler(this.e);
        this.e = null;
        return handler;
    }

    @Override // com.netease.nimlib.i.a
    public Object k() {
        return this.f15182a.f15189b;
    }

    @Override // com.netease.nimlib.i.a
    public int l() {
        return this.f15182a.f15188a;
    }

    @Override // com.netease.nimlib.i.a
    public String m() {
        return this.f15182a.f15190c;
    }

    @Override // com.netease.nimlib.i.a
    public boolean n() {
        return com.netease.nimlib.i.b.b(this);
    }

    @Override // com.netease.nimlib.i.a
    public void o() {
        com.netease.nimlib.i.b.c(this);
    }

    public l p() {
        if (!this.f15184c) {
            this.e = Looper.myLooper();
        }
        return this;
    }

    public int q() {
        int iR = r();
        s();
        return iR;
    }

    public int r() {
        return this.g;
    }

    public String toString() {
        return String.format("Transaction: [id: %s, sync: %s, priority: %s,  %s %s]", Integer.valueOf(this.f15183b), Boolean.valueOf(this.f15184c), Integer.valueOf(this.d), this.f, this.f15182a);
    }

    @Override // com.netease.nimlib.i.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l a(V2NIMErrorCode v2NIMErrorCode) {
        a(v2NIMErrorCode.getCode(), v2NIMErrorCode.getDescription());
        return this;
    }

    public l c(int i) {
        this.d = i;
        return this;
    }

    @Override // com.netease.nimlib.i.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l a(int i) {
        V2NIMErrorCode v2NIMErrorCodeFromCode;
        if ((this instanceof com.netease.nimlib.v2.g.k) && (v2NIMErrorCodeFromCode = V2NIMErrorCode.fromCode(i)) != null) {
            a(v2NIMErrorCodeFromCode.getCode(), v2NIMErrorCodeFromCode.getDescription());
        } else {
            a(i, "");
        }
        return this;
    }

    @Override // com.netease.nimlib.i.a
    public int c() {
        return this.f15183b;
    }

    public l d(int i) {
        this.g = i;
        return this;
    }

    @Override // com.netease.nimlib.i.a
    public int d() {
        return this.d;
    }

    public l a(String str) {
        this.f.f15186b = str;
        return this;
    }

    public l a(Method method) {
        a aVar = this.f;
        aVar.f15185a = method;
        aVar.f15186b = i() + HXBridgeUtil.SPLIT_MARK + f();
        return this;
    }

    @Override // com.netease.nimlib.i.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l a(int i, String str) {
        b bVar = this.f15182a;
        bVar.f15188a = i;
        if (TextUtils.isEmpty(bVar.f15190c)) {
            this.f15182a.f15190c = str;
        }
        return this;
    }

    public l a(Object[] objArr) {
        this.f.f15187c = objArr;
        return this;
    }

    public l a(boolean z) {
        this.f15184c = z;
        return this;
    }

    public l a(Throwable th) {
        return a(th, false);
    }

    public l b(boolean z) {
        this.h = z;
        return this;
    }

    @Override // com.netease.nimlib.i.a
    public boolean a() {
        return this.f15184c;
    }

    @Override // com.netease.nimlib.i.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l a(Throwable th, boolean z) {
        this.f15182a.f15188a = com.netease.nimlib.v2.f.a(z);
        if (th != null) {
            this.f15182a.f15190c = th.toString();
        }
        this.f15182a.f15189b = th;
        return this;
    }

    @Override // com.netease.nimlib.i.a
    public boolean b() {
        return this.h;
    }
}
