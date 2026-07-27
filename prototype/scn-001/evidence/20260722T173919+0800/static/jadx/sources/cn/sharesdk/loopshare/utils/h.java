package cn.sharesdk.loopshare.utils;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public class h {
    public static boolean a(String str) {
        try {
            Class<?> cls = Class.forName("com.youzu.yad.YAD");
            Object objA = a();
            cls.getMethod("ulinkclickEvent", String.class, objA.getClass()).invoke(null, str, objA);
            return true;
        } catch (ClassNotFoundException e) {
            MobLinkLog.getInstance().d(e);
            return false;
        } catch (IllegalAccessException e2) {
            MobLinkLog.getInstance().e(e2);
            return false;
        } catch (IllegalArgumentException e3) {
            MobLinkLog.getInstance().e(e3);
            return false;
        } catch (NoSuchMethodException e4) {
            MobLinkLog.getInstance().e(e4);
            return false;
        } catch (InvocationTargetException e5) {
            MobLinkLog.getInstance().e(e5);
            return false;
        }
    }

    private static Object a() {
        return new Object();
    }
}
