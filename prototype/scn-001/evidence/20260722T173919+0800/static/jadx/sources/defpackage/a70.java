package defpackage;

import java.lang.reflect.Field;
import java.util.ArrayList;
import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.a;
import org.greenrobot.greendao.identityscope.IdentityScopeType;

/* JADX INFO: loaded from: classes4.dex */
public final class a70 implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m80 f1191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a23[] f1193c;
    public final String[] d;
    public final String[] e;
    public final String[] f;
    public final a23 g;
    public final boolean h;
    public final gs3 i;
    private ph1<?, ?> j;

    public a70(m80 m80Var, Class<? extends a<?, ?>> cls) {
        this.f1191a = m80Var;
        try {
            this.f1192b = (String) cls.getField("TABLENAME").get(null);
            a23[] a23VarArrE = e(cls);
            this.f1193c = a23VarArrE;
            this.d = new String[a23VarArrE.length];
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            a23 a23Var = null;
            for (int i = 0; i < a23VarArrE.length; i++) {
                a23 a23Var2 = a23VarArrE[i];
                String str = a23Var2.e;
                this.d[i] = str;
                if (a23Var2.d) {
                    arrayList.add(str);
                    a23Var = a23Var2;
                } else {
                    arrayList2.add(str);
                }
            }
            this.f = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
            String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
            this.e = strArr;
            a23 a23Var3 = strArr.length == 1 ? a23Var : null;
            this.g = a23Var3;
            this.i = new gs3(m80Var, this.f1192b, this.d, strArr);
            if (a23Var3 == null) {
                this.h = false;
            } else {
                Class<?> cls2 = a23Var3.f1157b;
                this.h = cls2.equals(Long.TYPE) || cls2.equals(Long.class) || cls2.equals(Integer.TYPE) || cls2.equals(Integer.class) || cls2.equals(Short.TYPE) || cls2.equals(Short.class) || cls2.equals(Byte.TYPE) || cls2.equals(Byte.class);
            }
        } catch (Exception e) {
            throw new DaoException("Could not init DAOConfig", e);
        }
    }

    private static a23[] e(Class<? extends a<?, ?>> cls) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException {
        Field[] declaredFields = Class.forName(cls.getName() + "$Properties").getDeclaredFields();
        ArrayList<a23> arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if ((field.getModifiers() & 9) == 9) {
                Object obj = field.get(null);
                if (obj instanceof a23) {
                    arrayList.add((a23) obj);
                }
            }
        }
        a23[] a23VarArr = new a23[arrayList.size()];
        for (a23 a23Var : arrayList) {
            int i = a23Var.f1156a;
            if (a23VarArr[i] != null) {
                throw new DaoException("Duplicate property ordinals");
            }
            a23VarArr[i] = a23Var;
        }
        return a23VarArr;
    }

    public void a() {
        ph1<?, ?> ph1Var = this.j;
        if (ph1Var != null) {
            ph1Var.clear();
        }
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a70 clone() {
        return new a70(this);
    }

    public ph1<?, ?> c() {
        return this.j;
    }

    public void d(IdentityScopeType identityScopeType) {
        if (identityScopeType == IdentityScopeType.None) {
            this.j = null;
            return;
        }
        if (identityScopeType != IdentityScopeType.Session) {
            throw new IllegalArgumentException("Unsupported type: " + identityScopeType);
        }
        if (this.h) {
            this.j = new qh1();
        } else {
            this.j = new rh1();
        }
    }

    public a70(a70 a70Var) {
        this.f1191a = a70Var.f1191a;
        this.f1192b = a70Var.f1192b;
        this.f1193c = a70Var.f1193c;
        this.d = a70Var.d;
        this.e = a70Var.e;
        this.f = a70Var.f;
        this.g = a70Var.g;
        this.i = a70Var.i;
        this.h = a70Var.h;
    }
}
