package com.haoge.easyandroid.easy;

import defpackage.c31;
import defpackage.ce0;
import defpackage.t43;
import defpackage.ut1;
import defpackage.ws1;
import kotlin.b;
import kotlin.jvm.internal.PropertyReference1Impl;

/* JADX INFO: loaded from: classes4.dex */
public final class EasyBundle {
    public static final a d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ut1 f11909a = b.a(new c31<Boolean>() { // from class: com.haoge.easyandroid.easy.EasyBundle$Companion$FASTJSON$2
        @Override // defpackage.c31
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2() {
            return EasyBundle.d.b("com.alibaba.fastjson.JSON");
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ut1 f11910b = b.a(new c31<Boolean>() { // from class: com.haoge.easyandroid.easy.EasyBundle$Companion$GSON$2
        @Override // defpackage.c31
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(invoke2());
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final boolean invoke2() {
            return EasyBundle.d.b("com.google.gson.Gson");
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.haoge.easyandroid.easy.a f11911c = new com.haoge.easyandroid.easy.a();

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ ws1[] f11912a = {t43.h(new PropertyReference1Impl(t43.b(a.class), "FASTJSON", "getFASTJSON()Z")), t43.h(new PropertyReference1Impl(t43.b(a.class), "GSON", "getGSON()Z"))};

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
