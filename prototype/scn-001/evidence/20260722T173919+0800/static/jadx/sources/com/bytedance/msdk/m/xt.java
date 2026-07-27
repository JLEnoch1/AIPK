package com.bytedance.msdk.m;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.up.m;
import com.bytedance.sdk.component.utils.vl;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private static final Map<String, Boolean> j = new ConcurrentHashMap();

    static final synchronized void j(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        j.put(str, Boolean.TRUE);
    }

    public static final synchronized boolean xt(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Boolean bool = j.get(str);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static synchronized void j(Context context) {
        List<com.bytedance.msdk.core.oq.j> listXt = com.bytedance.msdk.ae.j.xt.j().xt();
        if (listXt != null) {
            for (com.bytedance.msdk.core.oq.j jVar : listXt) {
                final com.bytedance.msdk.api.r.j.xt.cw.xt xtVarCw = jVar.cw();
                try {
                    if (!xt(jVar.up())) {
                        j(context, xtVarCw, new com.bytedance.msdk.j.j.cw() { // from class: com.bytedance.msdk.m.xt.1
                            @Override // com.bytedance.msdk.j.j.cw
                            public void j() {
                                com.bytedance.msdk.m.xt.j.j(xtVarCw.xt(), (Pair<Boolean, String>) new Pair(Boolean.TRUE, ""));
                            }

                            @Override // com.bytedance.msdk.j.j.cw
                            public void j(@NonNull com.bytedance.msdk.api.j jVar2) {
                                if (jVar2 != null) {
                                    com.bytedance.msdk.m.xt.j.j(xtVarCw.xt(), (Pair<Boolean, String>) new Pair(Boolean.FALSE, "errorCode = " + jVar2.j + " errorMessage = " + jVar2.xt));
                                }
                            }
                        });
                        j(jVar.up());
                    }
                } catch (Exception e) {
                    vl.j(e);
                    com.bytedance.msdk.m.xt.j.j(xtVarCw.xt(), (Pair<Boolean, String>) new Pair(Boolean.FALSE, e.toString()));
                    m.j(xtVarCw.xt(), (com.bytedance.msdk.xt.cw) null, (com.bytedance.msdk.api.j.xt) null, (oq) null, new com.bytedance.msdk.api.j(49013, e.toString()));
                }
            }
            return;
        }
        m.j("", (com.bytedance.msdk.xt.cw) null, (com.bytedance.msdk.api.j.xt) null, (oq) null, new com.bytedance.msdk.api.j(49013, "获取的自定义Adapter总配置为null"));
    }

    public static boolean xt(Class<?> cls, Class<?> cls2) {
        for (Class<? super Object> superclass = cls.getSuperclass(); superclass != null; superclass = superclass.getSuperclass()) {
            if (superclass == cls2) {
                return true;
            }
        }
        return false;
    }

    private static com.bytedance.msdk.api.r.j.xt.m.j j(com.bytedance.msdk.api.r.j.xt.cw.xt xtVar, com.bytedance.msdk.j.j.cw cwVar) {
        com.bytedance.msdk.api.r.j.xt.m.j jVarJ = com.bytedance.msdk.m.xt.j.r().j(xtVar.xt());
        if (jVarJ == null) {
            if (com.bytedance.msdk.core.qv.j.j().cw()) {
                jVarJ = new com.bytedance.msdk.j.r.j.j();
            } else if (j((Class<?>) null)) {
                try {
                    Object objNewInstance = Class.forName(xtVar.cw()).newInstance();
                    if (objNewInstance instanceof com.bytedance.msdk.api.r.j.xt.m.j) {
                        jVarJ = (com.bytedance.msdk.api.r.j.xt.m.j) objNewInstance;
                    }
                } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
                    e.printStackTrace();
                }
            }
            com.bytedance.msdk.m.xt.j.r().j(xtVar.xt(), jVarJ);
        }
        return jVarJ;
    }

    private static void j(Context context, com.bytedance.msdk.api.r.j.xt.cw.xt xtVar, com.bytedance.msdk.j.j.cw cwVar) throws Exception {
        if (xtVar == null || TextUtils.isEmpty(xtVar.cw())) {
            if (xtVar == null) {
                throw new Exception("自定义ADN初始化失败，获取的自定义Adapter单条配置为null");
            }
            throw new Exception("自定义ADN初始化失败，获取的自定义Adapter单条配置初始化类名为空");
        }
        com.bytedance.msdk.api.r.j.xt.m.j jVarJ = j(xtVar, cwVar);
        if (jVarJ != null) {
            if (!jVarJ.r()) {
                j(context, xtVar, jVarJ);
            }
            cwVar.j();
            return;
        }
        throw new Exception("GMCustomAdapterConfiguration is null");
    }

    private static void j(Context context, com.bytedance.msdk.api.r.j.xt.cw.xt xtVar, com.bytedance.msdk.api.r.j.xt.m.j jVar) {
        if (context == null) {
            m.j(xtVar.xt(), (com.bytedance.msdk.xt.cw) null, (com.bytedance.msdk.api.j.xt) null, (oq) null, new com.bytedance.msdk.api.j(49013, "context为null"));
            return;
        }
        try {
            jVar.xt(context.getApplicationContext(), xtVar, com.bytedance.msdk.core.j.qv().la());
        } catch (Exception e) {
            m.j(xtVar.xt(), (com.bytedance.msdk.xt.cw) null, (com.bytedance.msdk.api.j.xt) null, (oq) null, new com.bytedance.msdk.api.j(49013, "调用自定义Adapter初始化方法出现异常 " + e.getClass().getName()));
            vl.j(e);
        }
    }

    private static boolean j(Class<?> cls) {
        String strJ;
        if (!xt(cls, com.bytedance.msdk.api.r.j.xt.m.j.class)) {
            strJ = "自定义ADN初始化失败  ---------  初始化类 " + cls.getSimpleName() + " 需要继承自自定义ADN的初始化Adapter类 " + com.bytedance.msdk.api.r.j.xt.m.j.class.getSimpleName();
        } else {
            strJ = j(cls, (Class<?>) com.bytedance.msdk.api.r.j.xt.m.j.class);
        }
        if (TextUtils.isEmpty(strJ)) {
            return true;
        }
        com.bytedance.msdk.j.up.cw.r("TTMediationSDK_SDK_Init", strJ);
        m.j("", (com.bytedance.msdk.xt.cw) null, (com.bytedance.msdk.api.j.xt) null, (oq) null, new com.bytedance.msdk.api.j(49013, strJ));
        return false;
    }

    public static String j(Class<?> cls, Class<?> cls2) {
        for (Method method : cls2.getMethods()) {
            HashSet hashSet = new HashSet();
            for (Method method2 : Object.class.getMethods()) {
                hashSet.add(method2.getName());
            }
            if (!hashSet.contains(method.getName())) {
                try {
                    cls.getMethod(method.getName(), method.getParameterTypes());
                } catch (NoSuchMethodException e) {
                    vl.j(e);
                    return "自定义ADN校验API失败接入API不符合版本需求，不符合的API的方法名为 " + method.getName();
                }
            }
        }
        return "";
    }

    public static synchronized void j(Context context, String str) {
        if (!xt(str)) {
            j(context);
        }
    }
}
