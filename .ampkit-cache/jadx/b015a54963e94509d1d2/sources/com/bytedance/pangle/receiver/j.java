package com.bytedance.pangle.receiver;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import com.bytedance.pangle.util.FieldUtils;
import com.bytedance.pangle.util.g;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class j {
    private static final cw j;

    private interface cw {
        boolean j(Context context) throws Throwable;
    }

    private static class r extends C0266j {
        private r() {
            super();
        }

        @Override // com.bytedance.pangle.receiver.j.C0266j, com.bytedance.pangle.receiver.j.cw
        public boolean j(Context context) throws Throwable {
            Object objJ = j(context, "mWhiteList");
            if (!(objJ instanceof List)) {
                return false;
            }
            ((List) objJ).add(context.getPackageName());
            return true;
        }
    }

    private static class up extends C0266j {
        private up() {
            super();
        }

        @Override // com.bytedance.pangle.receiver.j.C0266j, com.bytedance.pangle.receiver.j.cw
        public boolean j(Context context) throws Throwable {
            Object objJ = j(context, "mWhiteListMap");
            if (!(objJ instanceof Map)) {
                return false;
            }
            Map map = (Map) objJ;
            List arrayList = (List) map.get(0);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(0, arrayList);
            }
            arrayList.add(context.getPackageName());
            return true;
        }
    }

    private static class xt extends up {
        private xt() {
            super();
        }

        @Override // com.bytedance.pangle.receiver.j.up, com.bytedance.pangle.receiver.j.C0266j, com.bytedance.pangle.receiver.j.cw
        public boolean j(Context context) throws Throwable {
            return false;
        }
    }

    static {
        int i = Build.VERSION.SDK_INT;
        if (i < 24) {
            j = new C0266j();
            return;
        }
        if (i < 26) {
            j = new r();
        } else if (i < 28) {
            j = new up();
        } else {
            j = new xt();
        }
    }

    public static void j(Application application) {
        if (application != null) {
            try {
                if (g.kt()) {
                    j.j(application.getBaseContext());
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.bytedance.pangle.receiver.j$j, reason: collision with other inner class name */
    private static class C0266j implements cw {
        private C0266j() {
        }

        private Object xt(Context context) {
            Field field;
            Object field2;
            try {
                Field field3 = FieldUtils.getField(Class.forName("android.app.LoadedApk"), "mReceiverResource");
                if (field3 == null || (field = FieldUtils.getField(Class.forName("android.app.ContextImpl"), "mPackageInfo")) == null || (field2 = FieldUtils.readField(field, context)) == null) {
                    return null;
                }
                return FieldUtils.readField(field3, field2);
            } catch (Throwable unused) {
                return null;
            }
        }

        @Override // com.bytedance.pangle.receiver.j.cw
        public boolean j(Context context) throws Throwable {
            Object objXt = xt(context);
            Object objJ = j(objXt, "mWhiteList");
            if (!(objJ instanceof String[])) {
                if (objXt == null) {
                    return false;
                }
                FieldUtils.writeField(objXt, "mResourceConfig", (Object) null);
                return false;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(context.getPackageName());
            Collections.addAll(arrayList, (String[]) objJ);
            FieldUtils.writeField(objXt, "mWhiteList", arrayList.toArray(new String[arrayList.size()]));
            return true;
        }

        Object j(Context context, String str) {
            return j(xt(context), str);
        }

        private Object j(Object obj, String str) {
            if (obj == null) {
                return null;
            }
            try {
                return FieldUtils.readField(obj, str);
            } catch (Throwable unused) {
                return null;
            }
        }
    }
}
