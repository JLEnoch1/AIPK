package com.haoge.easyandroid.easy;

import android.content.SharedPreferences;
import android.os.HandlerThread;
import defpackage.c31;
import defpackage.ce0;
import defpackage.t43;
import defpackage.ut1;
import defpackage.ws1;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.b;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: loaded from: classes4.dex */
public final class EasySharedPreferences implements SharedPreferences.OnSharedPreferenceChangeListener {
    public static final a e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Class<?>, EasySharedPreferences> f11946a = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ut1 f11947b = b.a(new c31<HandlerThread>() { // from class: com.haoge.easyandroid.easy.EasySharedPreferences$Companion$thread$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.c31
        public final HandlerThread invoke() {
            HandlerThread handlerThread = new HandlerThread("shared_update_thread");
            handlerThread.start();
            return handlerThread;
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ut1 f11948c = b.a(new c31<Boolean>() { // from class: com.haoge.easyandroid.easy.EasySharedPreferences$Companion$FASTJSON$2
        @Override // defpackage.c31
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2() {
            return EasySharedPreferences.e.b("com.alibaba.fastjson.JSON");
        }
    });
    private static final ut1 d = b.a(new c31<Boolean>() { // from class: com.haoge.easyandroid.easy.EasySharedPreferences$Companion$GSON$2
        @Override // defpackage.c31
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2() {
            return EasySharedPreferences.e.b("com.google.gson.Gson");
        }
    });

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ ws1[] f11949a = {t43.h(new PropertyReference1Impl(t43.b(a.class), "thread", "getThread()Landroid/os/HandlerThread;")), t43.h(new PropertyReference1Impl(t43.b(a.class), "FASTJSON", "getFASTJSON()Z")), t43.h(new PropertyReference1Impl(t43.b(a.class), "GSON", "getGSON()Z"))};

        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean b(String str) {
            try {
                Class.forName(str);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }
    }
}
