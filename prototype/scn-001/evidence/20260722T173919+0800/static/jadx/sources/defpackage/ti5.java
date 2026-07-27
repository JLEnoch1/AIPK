package defpackage;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ti5 implements na5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f26509a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public dz4 f26510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public al5 f26511c;
    public w95 d;
    public ml5 e;

    public ti5() {
    }

    public boolean a() {
        if (b()) {
            return false;
        }
        if (!this.f26510b.x()) {
            return this.f26510b instanceof jz4;
        }
        dz4 dz4Var = this.f26510b;
        return (dz4Var instanceof jz4) && !TextUtils.isEmpty(dz4Var.ch()) && (this.f26511c instanceof ll5) && (this.d instanceof ma5);
    }

    @Override // defpackage.na5
    public JSONObject ae() {
        return this.f26510b.h();
    }

    @Override // defpackage.na5
    public JSONObject av() {
        return this.f26511c.ws();
    }

    @Override // defpackage.na5
    public Object az() {
        return this.f26511c.oq();
    }

    public boolean b() {
        dz4 dz4Var;
        if (this.f26509a == 0 || (dz4Var = this.f26510b) == null || this.f26511c == null || this.d == null) {
            return true;
        }
        return dz4Var.x() && this.f26509a <= 0;
    }

    @Override // defpackage.na5
    public boolean cw() {
        return this.f26510b.x();
    }

    @Override // defpackage.na5
    public al5 f() {
        return this.f26511c;
    }

    @Override // defpackage.na5
    public String g() {
        return this.f26511c.j();
    }

    @Override // defpackage.na5
    public boolean i() {
        return this.d.ws();
    }

    @Override // defpackage.na5
    public String j() {
        return this.f26510b.j();
    }

    @Override // defpackage.na5
    public boolean jy() {
        return this.f26511c.jy();
    }

    @Override // defpackage.na5
    public int kt() {
        return this.f26511c.qv();
    }

    @Override // defpackage.na5
    public String m() {
        if (this.f26510b.l() != null) {
            return this.f26510b.l().f();
        }
        return null;
    }

    @Override // defpackage.na5
    public int mi() {
        return 0;
    }

    @Override // defpackage.na5
    public String oq() {
        return this.f26511c.xt();
    }

    @Override // defpackage.na5
    public JSONObject qv() {
        return this.f26511c.az();
    }

    @Override // defpackage.na5
    public String r() {
        return this.f26510b.ch();
    }

    @Override // defpackage.na5
    public dz4 tj() {
        return this.f26510b;
    }

    @Override // defpackage.na5
    public int tl() {
        if (this.d.xt() == 2) {
            return 2;
        }
        return this.f26510b.c();
    }

    @Override // defpackage.na5
    public String up() {
        return this.f26510b.s();
    }

    @Override // defpackage.na5
    public w95 v() {
        return this.d;
    }

    @Override // defpackage.na5
    public long vl() {
        return this.f26510b.ae();
    }

    @Override // defpackage.na5
    public JSONObject w() {
        return this.f26510b.w();
    }

    @Override // defpackage.na5
    public List<String> ws() {
        return this.f26510b.p();
    }

    @Override // defpackage.na5
    public long xt() {
        return this.f26510b.r();
    }

    public ti5(long j, @NonNull dz4 dz4Var, @NonNull al5 al5Var, @NonNull w95 w95Var) {
        this.f26509a = j;
        this.f26510b = dz4Var;
        this.f26511c = al5Var;
        this.d = w95Var;
    }
}
