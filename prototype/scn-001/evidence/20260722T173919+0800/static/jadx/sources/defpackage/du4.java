package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class du4 extends wd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public tj5 f20278a;

    public du4(tj5 tj5Var) {
        this.f20278a = tj5Var;
    }

    public static du4 f(Object obj) {
        if (obj instanceof du4) {
            return (du4) obj;
        }
        if (obj != null) {
            return new du4(tj5.s(obj));
        }
        return null;
    }

    @Override // defpackage.wd5, defpackage.l65
    public bh5 b() {
        return this.f20278a;
    }

    public vp4 i() {
        if (this.f20278a.f26520a.size() == 0) {
            return null;
        }
        return vp4.f(this.f20278a.o(0));
    }

    public vp4[] j() {
        int size = this.f20278a.f26520a.size();
        vp4[] vp4VarArr = new vp4[size];
        for (int i = 0; i != size; i++) {
            vp4VarArr[i] = vp4.f(this.f20278a.o(i));
        }
        return vp4VarArr;
    }

    public boolean k() {
        return this.f20278a.f26520a.size() > 1;
    }

    public du4(me5 me5Var, l65 l65Var) {
        i75 i75Var = new i75();
        i75Var.c(me5Var);
        i75Var.c(l65Var);
        this.f20278a = new d55(new h25(i75Var));
    }
}
