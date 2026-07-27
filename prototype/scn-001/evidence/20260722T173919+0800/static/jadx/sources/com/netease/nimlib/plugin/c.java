package com.netease.nimlib.plugin;

import android.content.Context;
import com.netease.nimlib.i.k;
import com.netease.nimlib.o.l;
import com.netease.nimlib.sdk.msg.attachment.MsgAttachment;
import com.netease.nimlib.sdk.msg.constant.MsgTypeEnum;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f15899c = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a> f15900a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<a> f15901b = new ArrayList();

    public static c a() {
        return f15899c;
    }

    private List<a> d() {
        return this.f15900a;
    }

    private List<a> e() {
        return this.f15901b;
    }

    private static List<String> f() {
        ArrayList arrayList = new ArrayList(16);
        arrayList.add("com.netease.nimlib.qchat.plugin.Plugin");
        arrayList.add("com.netease.nimlib.chatroom.plugin.Plugin");
        arrayList.add("com.netease.nimlib.avchat.plugin.Plugin");
        arrayList.add("com.netease.nimlib.rts.plugin.Plugin");
        arrayList.add("com.netease.nimlib.fts.plugin.Plugin");
        arrayList.add("com.netease.nimlib.lucene.plugin.Plugin");
        arrayList.add("com.netease.nimlib.sf.plugin.Plugin");
        arrayList.add("com.netease.nimlib.document.plugin.Plugin");
        arrayList.add("com.netease.nimlib.mixpush.plugin.Plugin");
        arrayList.add("com.netease.nimlib.avsignalling.plugin.Plugin");
        arrayList.add("com.netease.nimlib.superteam.plugin.Plugin");
        arrayList.add("com.netease.nimlib.ysf.plugin.Plugin");
        return arrayList;
    }

    public void b(Context context) {
        b(context, true);
    }

    public Map<Class<?>, Class<? extends k>> c() {
        HashMap map = new HashMap();
        Iterator<a> it = d().iterator();
        while (it.hasNext()) {
            Map<Class<?>, Class<? extends k>> mapA = it.next().a();
            if (mapA != null) {
                map.putAll(mapA);
            }
        }
        return map;
    }

    private void b(Context context, boolean z) {
        Class<?> clsLoadClass;
        Annotation annotation;
        List<String> listF = f();
        if (listF == null || listF.size() == 0) {
            return;
        }
        ArrayList<Class> arrayList = new ArrayList(5);
        for (String str : listF) {
            try {
                clsLoadClass = context.getClassLoader().loadClass(str);
                annotation = clsLoadClass.getAnnotation(d.class);
            } catch (Throwable unused) {
            }
            if (!z || annotation != null) {
                if (a.class.isAssignableFrom(clsLoadClass)) {
                    arrayList.add(clsLoadClass);
                    com.netease.nimlib.log.c.b.a.d("PluginLoader", "plugin [" + str + "] found");
                }
            }
        }
        for (Class cls : arrayList) {
            try {
                a aVar = (a) cls.newInstance();
                if (z) {
                    this.f15901b.add(aVar);
                } else {
                    this.f15900a.add(aVar);
                }
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("PluginLoader", "unable to load plugin " + cls.getName(), th);
            }
        }
        c(context, z);
    }

    public void a(Context context) {
        b(context, false);
    }

    public MsgAttachment a(int i, String str) {
        if (i == MsgTypeEnum.text.getValue()) {
            return null;
        }
        JSONObject jSONObjectA = l.a(str);
        Iterator<a> it = d().iterator();
        while (it.hasNext()) {
            MsgAttachment msgAttachmentA = it.next().a(i, jSONObjectA);
            if (msgAttachmentA != null) {
                return msgAttachmentA;
            }
        }
        return null;
    }

    private void c(Context context, boolean z) {
        Iterator<a> it = (z ? e() : d()).iterator();
        while (it.hasNext()) {
            it.next().a(context);
        }
    }

    public void a(Context context, boolean z) {
        Iterator<a> it = (z ? e() : d()).iterator();
        while (it.hasNext()) {
            it.next().b(context);
        }
    }

    public void c(Context context) {
        Iterator<a> it = d().iterator();
        while (it.hasNext()) {
            it.next().c(context);
        }
    }

    public void a(Context context, boolean z, boolean z2) {
        Iterator<a> it = d().iterator();
        while (it.hasNext()) {
            it.next().a(context, z, z2);
        }
    }

    public Map<Class<? extends com.netease.nimlib.biz.e.a>, com.netease.nimlib.biz.c.a> b() {
        HashMap map = new HashMap();
        Iterator<a> it = d().iterator();
        while (it.hasNext()) {
            Map<Class<? extends com.netease.nimlib.biz.e.a>, com.netease.nimlib.biz.c.a> mapB = it.next().b();
            if (mapB != null) {
                map.putAll(mapB);
            }
        }
        return map;
    }
}
