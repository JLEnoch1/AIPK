package defpackage;

import java.util.Date;
import java.util.List;
import org.greenrobot.greendao.DaoException;

/* JADX INFO: loaded from: classes4.dex */
public interface rd4 {

    public static class b extends a {
        public final a23 d;
        public final String e;

        public b(a23 a23Var, String str, Object obj) {
            super(c(a23Var, obj));
            this.d = a23Var;
            this.e = str;
        }

        private static Object c(a23 a23Var, Object obj) {
            if (obj != null && obj.getClass().isArray()) {
                throw new DaoException("Illegal value: found array, but simple object required");
            }
            Class<?> cls = a23Var.f1157b;
            if (cls == Date.class) {
                if (obj instanceof Date) {
                    return Long.valueOf(((Date) obj).getTime());
                }
                if (obj instanceof Long) {
                    return obj;
                }
                throw new DaoException("Illegal date value: expected java.util.Date or Long for value " + obj);
            }
            if (cls == Boolean.TYPE || cls == Boolean.class) {
                if (obj instanceof Boolean) {
                    return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
                }
                if (obj instanceof Number) {
                    int iIntValue = ((Number) obj).intValue();
                    if (iIntValue != 0 && iIntValue != 1) {
                        throw new DaoException("Illegal boolean value: numbers must be 0 or 1, but was " + obj);
                    }
                } else if (obj instanceof String) {
                    String str = (String) obj;
                    if ("TRUE".equalsIgnoreCase(str)) {
                        return 1;
                    }
                    if ("FALSE".equalsIgnoreCase(str)) {
                        return 0;
                    }
                    throw new DaoException("Illegal boolean value: Strings must be \"TRUE\" or \"FALSE\" (case insensitive), but was " + obj);
                }
            }
            return obj;
        }

        @Override // defpackage.rd4
        public void b(StringBuilder sb, String str) {
            mo3.h(sb, str, this.d).append(this.e);
        }
    }

    public static class c extends a {
        protected final String d;

        public c(String str, Object... objArr) {
            super(objArr);
            this.d = str;
        }

        @Override // defpackage.rd4
        public void b(StringBuilder sb, String str) {
            sb.append(this.d);
        }
    }

    void a(List<Object> list);

    void b(StringBuilder sb, String str);

    public static abstract class a implements rd4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final boolean f25883a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final Object f25884b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final Object[] f25885c;

        public a(Object obj) {
            this.f25884b = obj;
            this.f25883a = true;
            this.f25885c = null;
        }

        @Override // defpackage.rd4
        public void a(List<Object> list) {
            if (this.f25883a) {
                list.add(this.f25884b);
                return;
            }
            Object[] objArr = this.f25885c;
            if (objArr != null) {
                for (Object obj : objArr) {
                    list.add(obj);
                }
            }
        }

        public a(Object[] objArr) {
            this.f25884b = null;
            this.f25883a = false;
            this.f25885c = objArr;
        }
    }
}
