package freemarker.ext.beans;

import com.xiaomi.mipush.sdk.Constants;
import freemarker.template.utility.ClassUtil;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes5.dex */
class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set f21283a = b();

    private static Map a() {
        HashMap map = new HashMap();
        map.put("boolean", Boolean.TYPE);
        map.put("byte", Byte.TYPE);
        map.put("char", Character.TYPE);
        map.put("short", Short.TYPE);
        map.put("int", Integer.TYPE);
        map.put("long", Long.TYPE);
        map.put("float", Float.TYPE);
        map.put("double", Double.TYPE);
        return map;
    }

    private static final Set b() throws Throwable {
        try {
            Properties propertiesM = ClassUtil.m(f.class, "unsafeMethods.properties");
            HashSet hashSet = new HashSet((propertiesM.size() * 4) / 3, 1.0f);
            Map mapA = a();
            Iterator it = propertiesM.keySet().iterator();
            while (it.hasNext()) {
                try {
                    hashSet.add(d((String) it.next(), mapA));
                } catch (ClassNotFoundException e) {
                    if (n.p) {
                        throw e;
                    }
                } catch (NoSuchMethodException e2) {
                    if (n.p) {
                        throw e2;
                    }
                }
            }
            return hashSet;
        } catch (Exception e3) {
            throw new RuntimeException("Could not load unsafe method set", e3);
        }
    }

    static boolean c(Method method) {
        return f21283a.contains(method);
    }

    private static Method d(String str, Map map) throws NoSuchMethodException, ClassNotFoundException {
        int iIndexOf = str.indexOf(40);
        int iLastIndexOf = str.lastIndexOf(46, iIndexOf);
        Class clsD = ClassUtil.d(str.substring(0, iLastIndexOf));
        String strSubstring = str.substring(iLastIndexOf + 1, iIndexOf);
        StringTokenizer stringTokenizer = new StringTokenizer(str.substring(iIndexOf + 1, str.length() - 1), Constants.ACCEPT_TIME_SEPARATOR_SP);
        int iCountTokens = stringTokenizer.countTokens();
        Class<?>[] clsArr = new Class[iCountTokens];
        for (int i = 0; i < iCountTokens; i++) {
            String strNextToken = stringTokenizer.nextToken();
            Class<?> cls = (Class) map.get(strNextToken);
            clsArr[i] = cls;
            if (cls == null) {
                clsArr[i] = ClassUtil.d(strNextToken);
            }
        }
        return clsD.getMethod(strSubstring, clsArr);
    }
}
