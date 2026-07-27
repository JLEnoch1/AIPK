package com.bytedance.sdk.openadsdk.core.wq.j;

import android.util.SparseArray;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.TTC;
import com.bytedance.sdk.openadsdk.TTM;
import com.bytedance.sdk.openadsdk.api.TTILog;
import com.bytedance.sdk.openadsdk.tools.LogAdapter;
import java.lang.reflect.Method;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class cw {

    public interface j {
        void cw(String str, String str2);

        void j();

        void j(String str, String str2);

        void j(String str, String str2, Throwable th);

        void j(String str, Throwable th);

        void r(String str, String str2);

        void up(String str, String str2);

        void xt(String str, String str2);

        void xt(String str, String str2, Throwable th);
    }

    public static void cw(Object obj) {
        String strR = "";
        try {
            if (xt(obj)) {
                SparseArray sparseArray = new SparseArray();
                sparseArray.put(-99999987, -8999923);
                sparseArray.put(-99999985, String.class);
                strR = (String) ((Function) obj).apply(sparseArray);
            } else {
                TTC ttc = (TTC) obj.getClass().getAnnotation(TTC.class);
                if (ttc != null) {
                    strR = r(ttc);
                }
            }
        } catch (Throwable unused) {
        }
        strR.hashCode();
        if (strR.equals("net")) {
            com.bytedance.sdk.openadsdk.tl.cw.j = null;
        }
    }

    public static void j(Object obj) {
        try {
            if (!xt(obj)) {
                if (obj != null) {
                    j(null, obj, r(obj), false);
                    return;
                }
                return;
            }
            Function function = (Function) obj;
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, -8999924);
            sparseArray.put(-99999985, Object.class);
            Object objApply = function.apply(sparseArray);
            if (objApply != null) {
                SparseArray sparseArray2 = new SparseArray();
                sparseArray2.put(-99999987, -8999923);
                sparseArray2.put(-99999985, String.class);
                j(function, objApply, (String) function.apply(sparseArray2), true);
            }
        } catch (Throwable th) {
            vl.xt("HookObject", "register object  " + obj + " failed for: " + th.getMessage());
        }
    }

    private static String r(Object obj) {
        if (obj == null) {
            return "";
        }
        TTC ttc = obj instanceof Class ? (TTC) ((Class) obj).getAnnotation(TTC.class) : (TTC) obj.getClass().getAnnotation(TTC.class);
        return ttc == null ? "" : ttc.value();
    }

    public static boolean xt(Object obj) {
        Boolean bool;
        if (obj == null || !(obj instanceof Function)) {
            return false;
        }
        try {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, -99999986);
            sparseArray.put(-99999985, SparseArray.class);
            SparseArray sparseArray2 = (SparseArray) ((Function) obj).apply(sparseArray);
            if (sparseArray2 != null && (bool = (Boolean) sparseArray2.get(-99999978)) != null) {
                if (bool.booleanValue()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            vl.j(e);
        }
        return false;
    }

    public static class xt implements j {
        Object j;
        Function xt;

        public xt(Object obj) {
            this.j = obj;
        }

        @Override // com.bytedance.sdk.openadsdk.core.wq.j.cw.j
        public void cw(String str, String str2) {
            if (this.xt != null) {
                j(-8999902, str, str2, null);
            }
            Object obj = this.j;
            if (obj != null) {
                ((TTILog) obj).i(str, str2);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.wq.j.cw.j
        public void j(String str, String str2) {
            if (this.xt != null) {
                j(-8999900, str, str2, null);
            }
            Object obj = this.j;
            if (obj != null) {
                ((TTILog) obj).v(str, str2);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.wq.j.cw.j
        public void r(String str, String str2) {
            if (this.xt != null) {
                j(-8999903, str, str2, null);
            }
            Object obj = this.j;
            if (obj != null) {
                ((TTILog) obj).w(str, str2);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.wq.j.cw.j
        public void up(String str, String str2) {
            if (this.xt != null) {
                j(-8999905, str, str2, null);
            }
            Object obj = this.j;
            if (obj != null) {
                ((TTILog) obj).e(str, str2);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.wq.j.cw.j
        public void xt(String str, String str2) {
            if (this.xt != null) {
                j(-8999901, str, str2, null);
            }
            Object obj = this.j;
            if (obj != null) {
                ((TTILog) obj).d(str, str2);
            }
        }

        public xt(Function<SparseArray<Object>, Object> function) {
            this.xt = function;
        }

        @Override // com.bytedance.sdk.openadsdk.core.wq.j.cw.j
        public void j(String str, String str2, Throwable th) {
            if (this.xt != null) {
                j(-8999903, str, str2, th);
            }
            Object obj = this.j;
            if (obj != null) {
                ((TTILog) obj).w(str, str2, th);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.wq.j.cw.j
        public void xt(String str, String str2, Throwable th) {
            if (this.xt != null) {
                j(-8999905, str, str2, th);
            }
            Object obj = this.j;
            if (obj != null) {
                ((TTILog) obj).e(str, str2, th);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.wq.j.cw.j
        public void j(String str, Throwable th) {
            if (this.xt != null) {
                j(-8999905, str, null, th);
            }
            Object obj = this.j;
            if (obj != null) {
                ((TTILog) obj).e(str, th);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.wq.j.cw.j
        public void j() {
            if (this.xt != null) {
                SparseArray sparseArray = new SparseArray();
                sparseArray.put(-99999987, -8999907);
                sparseArray.put(-99999985, Void.class);
                this.xt.apply(sparseArray);
            }
            Object obj = this.j;
            if (obj != null) {
                ((TTILog) obj).flush();
            }
        }

        private void j(int i, String str, String str2, Throwable th) {
            SparseArray sparseArray = new SparseArray();
            sparseArray.put(-99999987, Integer.valueOf(i));
            sparseArray.put(-99999985, Void.class);
            sparseArray.put(-8999920, str);
            sparseArray.put(-8999921, str2);
            sparseArray.put(-8999922, th);
            this.xt.apply(sparseArray);
        }
    }

    private static void xt(Function<SparseArray<Object>, Object> function, Object obj, boolean z) {
        if (vl.cw()) {
            com.bytedance.sdk.openadsdk.tl.cw cwVar = new com.bytedance.sdk.openadsdk.tl.cw();
            com.bytedance.sdk.openadsdk.tl.cw.j = cwVar;
            try {
                for (Method method : obj.getClass().getDeclaredMethods()) {
                    if (z) {
                        SparseArray sparseArray = new SparseArray();
                        sparseArray.put(-99999987, -8999909);
                        sparseArray.put(-99999985, Integer.class);
                        sparseArray.put(-8999925, method);
                        Integer num = (Integer) function.apply(sparseArray);
                        if (num != null) {
                            method.setAccessible(true);
                            cwVar.j(num.intValue(), method);
                        }
                    } else {
                        TTM ttm = (TTM) method.getAnnotation(TTM.class);
                        if (ttm != null) {
                            method.setAccessible(true);
                            cwVar.j(ttm.value(), method);
                        }
                    }
                }
            } catch (Throwable th) {
                vl.j(th);
            }
            cwVar.j(obj);
        }
    }

    private static void j(Function<SparseArray<Object>, Object> function, Object obj, String str, boolean z) {
        if (obj == null) {
            return;
        }
        str.hashCode();
        if (str.equals("log")) {
            j(function, obj, z);
        } else if (str.equals("net")) {
            xt(function, obj, z);
        }
        vl.xt("HookObject", "register object  " + obj + " successed~ ");
    }

    private static void j(Function<SparseArray<Object>, Object> function, Object obj, boolean z) {
        try {
            if (z) {
                LogAdapter.j((j) new xt(function), true);
            } else if (obj instanceof TTILog) {
                LogAdapter.j((j) new xt(obj), true);
            }
        } catch (Throwable th) {
            vl.j(th);
        }
    }

    public static com.bytedance.sdk.openadsdk.tl.xt j(String str) {
        str.hashCode();
        if (str.equals("net")) {
            return com.bytedance.sdk.openadsdk.tl.cw.j;
        }
        return null;
    }
}
