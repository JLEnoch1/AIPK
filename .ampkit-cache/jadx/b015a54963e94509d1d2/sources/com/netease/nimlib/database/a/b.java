package com.netease.nimlib.database.a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.netease.nimlib.database.a.b;
import com.netease.nimlib.o.a;
import com.netease.nimlib.session.MsgDBHelper;

/* JADX INFO: loaded from: classes4.dex */
public class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f15038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f15039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f15040c;
    private String d;
    private boolean e;

    protected b(a aVar) {
        this.f15038a = aVar;
        this.f15039b = null;
        this.f15040c = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object a(Object obj) {
        return obj == null ? "" : obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String c(String str) {
        return str == null ? "" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String d(String str) {
        return str == null ? "" : str;
    }

    @Override // com.netease.nimlib.database.a.a
    public boolean a(Context context, String str, String str2, d[] dVarArr, int i) {
        this.d = str;
        a aVar = this.f15038a;
        this.e = aVar instanceof com.netease.nimlib.database.encrypt.b;
        return aVar.a(context, str, str2, dVarArr, i);
    }

    @Override // com.netease.nimlib.database.a.a
    public Cursor b(String str) {
        com.netease.nimlib.n.e.c cVarA = com.netease.nimlib.n.d.a().a(this.d);
        Cursor cursorB = this.f15038a.b(str);
        com.netease.nimlib.n.d.a().a(cVarA, this.e);
        return cursorB;
    }

    @Override // com.netease.nimlib.database.a.a
    public long c(String str, String str2, ContentValues contentValues) {
        com.netease.nimlib.n.e.c cVarA = com.netease.nimlib.n.d.a().a(this.d);
        long jC = this.f15038a.c(str, str2, contentValues);
        com.netease.nimlib.n.d.a().a(cVarA, this.e);
        return jC;
    }

    @Override // com.netease.nimlib.database.g
    public boolean d() {
        return this.f15038a.d();
    }

    @Override // com.netease.nimlib.database.a.a
    public boolean e() {
        return this.f15038a.e();
    }

    @Override // com.netease.nimlib.database.a.a
    public void f() {
        this.f15038a.f();
    }

    @Override // com.netease.nimlib.database.a.a
    public void g() {
        this.f15038a.g();
    }

    @Override // com.netease.nimlib.database.a.a
    public void h() {
        this.f15038a.h();
    }

    @Override // com.netease.nimlib.database.a.a
    public void i() {
        this.f15038a.i();
    }

    public String j() {
        return this.f15039b;
    }

    @Override // com.netease.nimlib.database.a.a
    public void a(String str) {
        com.netease.nimlib.n.e.c cVarA = com.netease.nimlib.n.d.a().a(this.d);
        this.f15038a.a(str);
        com.netease.nimlib.n.d.a().a(cVarA, this.e);
    }

    @Override // com.netease.nimlib.database.a.a
    public long b(String str, String str2, ContentValues contentValues) {
        com.netease.nimlib.n.e.c cVarA = com.netease.nimlib.n.d.a().a(this.d);
        long jB = this.f15038a.b(str, str2, contentValues);
        com.netease.nimlib.n.d.a().a(cVarA, this.e);
        return jB;
    }

    @Override // com.netease.nimlib.database.g
    public void c() {
        this.f15038a.c();
    }

    protected b(a aVar, String str) {
        this.f15038a = aVar;
        this.f15039b = str;
        this.f15040c = true;
    }

    @Override // com.netease.nimlib.database.a.a
    public void a(String str, Object[] objArr) {
        com.netease.nimlib.n.e.c cVarA = com.netease.nimlib.n.d.a().a(this.d);
        if (MsgDBHelper.abTestSelected) {
            com.netease.nimlib.o.a.a(objArr, new a.InterfaceC0568a() { // from class: us4
                @Override // com.netease.nimlib.o.a.InterfaceC0568a
                public final Object transform(Object obj) {
                    return b.a(obj);
                }
            });
        }
        this.f15038a.a(str, objArr);
        com.netease.nimlib.n.d.a().a(cVarA, this.e);
    }

    @Override // com.netease.nimlib.database.g
    public void b() {
        this.f15038a.b();
    }

    @Override // com.netease.nimlib.database.a.a
    public int a(String str, String str2) {
        com.netease.nimlib.n.e.c cVarA = com.netease.nimlib.n.d.a().a(this.d);
        int iA = this.f15038a.a(str, str2);
        com.netease.nimlib.n.d.a().a(cVarA, this.e);
        return iA;
    }

    @Override // com.netease.nimlib.database.a.a
    public int a(String str, String str2, String[] strArr) {
        com.netease.nimlib.n.e.c cVarA = com.netease.nimlib.n.d.a().a(this.d);
        if (MsgDBHelper.abTestSelected) {
            com.netease.nimlib.o.a.a(strArr, new a.InterfaceC0568a() { // from class: hs4
                @Override // com.netease.nimlib.o.a.InterfaceC0568a
                public final Object transform(Object obj) {
                    return b.d((String) obj);
                }
            });
        }
        int iA = this.f15038a.a(str, str2, strArr);
        com.netease.nimlib.n.d.a().a(cVarA, this.e);
        return iA;
    }

    @Override // com.netease.nimlib.database.a.a
    public Cursor a(String str, String[] strArr) {
        com.netease.nimlib.n.e.c cVarA = com.netease.nimlib.n.d.a().a(this.d);
        if (MsgDBHelper.abTestSelected) {
            com.netease.nimlib.o.a.a(strArr, new a.InterfaceC0568a() { // from class: ps4
                @Override // com.netease.nimlib.o.a.InterfaceC0568a
                public final Object transform(Object obj) {
                    return b.c((String) obj);
                }
            });
        }
        Cursor cursorA = this.f15038a.a(str, strArr);
        com.netease.nimlib.n.d.a().a(cVarA, this.e);
        return cursorA;
    }

    @Override // com.netease.nimlib.database.a.a
    public long a(String str, String str2, ContentValues contentValues) {
        com.netease.nimlib.n.e.c cVarA = com.netease.nimlib.n.d.a().a(this.d);
        long jA = this.f15038a.a(str, str2, contentValues);
        com.netease.nimlib.n.d.a().a(cVarA, this.e);
        return jA;
    }

    @Override // com.netease.nimlib.database.a.a
    public long a(String str, ContentValues contentValues, String str2, String[] strArr) {
        return this.f15038a.a(str, contentValues, str2, strArr);
    }

    @Override // com.netease.nimlib.database.g
    public boolean a() {
        return this.f15038a.a();
    }
}
