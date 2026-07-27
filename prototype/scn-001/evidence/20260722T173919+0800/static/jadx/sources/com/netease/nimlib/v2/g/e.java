package com.netease.nimlib.v2.g;

import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Method> f17227a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f17228b;

    public e(Class<?> cls, d dVar) {
        for (Method method : cls.getDeclaredMethods()) {
            this.f17227a.put(a(method), method);
        }
        this.f17228b = dVar;
    }

    private String a(Method method) {
        StringBuilder sb = new StringBuilder();
        sb.append(method.getName());
        for (Class<?> cls : method.getParameterTypes()) {
            sb.append(HXBridgeUtil.UNDERLINE_STR);
            sb.append(cls.getSimpleName());
        }
        return sb.toString();
    }

    public d a() {
        return this.f17228b;
    }

    public Object a(com.netease.nimlib.i.a aVar) throws Throwable {
        return this.f17227a.get(a(aVar.g())).invoke(this.f17228b, aVar.h());
    }
}
