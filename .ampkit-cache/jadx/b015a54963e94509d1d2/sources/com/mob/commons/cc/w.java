package com.mob.commons.cc;

import com.alibaba.sdk.android.man.util.MANConfig;
import com.mob.commons.cc.y;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import xyz.adscope.common.network.Headers;
import xyz.adscope.common.network.cookie.db.Field;

/* JADX INFO: loaded from: classes4.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final HashMap<String, Class<?>> f13401a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<y> f13402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<Object> f13403c;

    public w(ArrayList<y> arrayList, ArrayList<Object> arrayList2) {
        this.f13402b = arrayList;
        this.f13403c = arrayList2;
    }

    public void a(HashMap<String, Object> map, u uVar) throws Throwable {
        s sVar = new s(map, uVar);
        a(sVar);
        a(0, this.f13402b.size(), sVar, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001e, code lost:
    
        r0.d = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(int i, int i2, s sVar, List<Object> list) throws Throwable {
        String string;
        y.a aVar = new y.a();
        aVar.f13414a = i;
        aVar.f13415b = sVar;
        aVar.f13416c = list;
        aVar.f = this.f13402b;
        aVar.g = this.f13403c;
        while (true) {
            try {
                if (aVar.f13414a >= i2) {
                    break;
                }
                if (sVar.f()) {
                    break;
                }
                this.f13402b.get(aVar.f13414a).a(aVar);
                if (aVar.e) {
                    break;
                } else {
                    aVar.f13414a++;
                }
            } catch (Throwable th) {
                th = th;
                if (th instanceof v) {
                    string = th.getMessage() == null ? th.getClass().getSimpleName() : th.getMessage();
                    th = th.getCause();
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Suba Runtime Error: ");
                    sb.append(th.getMessage() == null ? th.getClass().getSimpleName() : th.getMessage());
                    string = sb.toString();
                }
                throw new v(string + "\r\n\tat " + this.f13402b.get(aVar.f13414a).f13412b + " (" + this.f13402b.get(aVar.f13414a).f13413c + ")", th);
            }
        }
        if (aVar.d || sVar.d() <= 0 || list == null) {
            return;
        }
        try {
            list.add(sVar.a());
        } catch (Throwable unused) {
        }
    }

    private void a(s sVar) {
        sVar.a("Object", Object.class);
        sVar.a("Class", Class.class);
        sVar.a(MANConfig.NETWORK_SINGLE_REQUEST_METHOD_KEY, Method.class);
        sVar.a("String", String.class);
        sVar.a("Thread", Thread.class);
        sVar.a(com.mob.commons.s.a("008^gjdgPeedHffAgf"), Runnable.class);
        sVar.a(com.mob.commons.s.a("006Melecfi%if8df"), System.class);
        sVar.a("File", File.class);
        sVar.a(Field.URL, URL.class);
        sVar.a("Double", Double.class);
        sVar.a("Float", Float.class);
        sVar.a("Long", Long.class);
        sVar.a("Integer", Integer.class);
        sVar.a(com.mob.commons.s.a("005Eel2h:dkdj5i"), Short.class);
        sVar.a("Byte", Byte.class);
        sVar.a("Number", Number.class);
        sVar.a(com.mob.commons.s.a("009TedYhd^djVdcifUdj"), Character.class);
        sVar.a("Boolean", Boolean.class);
        sVar.a(com.mob.commons.s.a("006=dcdkdgffGgf"), Double.TYPE);
        sVar.a(com.mob.commons.s.a("005+efHgXdk+di"), Float.TYPE);
        sVar.a("long", Long.TYPE);
        sVar.a(com.mob.commons.s.a("0036diFei"), Integer.TYPE);
        sVar.a("short", Short.TYPE);
        sVar.a("byte", Byte.TYPE);
        sVar.a(com.mob.commons.s.a("004chdUdj"), Character.TYPE);
        sVar.a("boolean", Boolean.TYPE);
        sVar.a("bigInt", BigInteger.class);
        sVar.a("BigInteger", BigInteger.class);
        sVar.a("bigDec", BigDecimal.class);
        sVar.a("BigDecimal", BigDecimal.class);
        sVar.a("List", List.class);
        sVar.a("Map", Map.class);
        sVar.a("Function", z.class);
        sVar.a("fun", z.class);
        sVar.a(Headers.KEY_RANGE, aa.class);
        sVar.a("Array", Array.class);
        sVar.a("Suba", x.class);
        sVar.a("VM", x.class);
        for (Map.Entry<String, Class<?>> entry : f13401a.entrySet()) {
            sVar.a(entry.getKey(), entry.getValue());
        }
    }

    public ArrayList<y> a() {
        return this.f13402b;
    }
}
