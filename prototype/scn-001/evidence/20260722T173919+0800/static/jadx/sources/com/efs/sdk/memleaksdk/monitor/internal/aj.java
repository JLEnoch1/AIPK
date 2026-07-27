package com.efs.sdk.memleaksdk.monitor.internal;

import com.efs.sdk.memleaksdk.monitor.internal.av;
import defpackage.c31;
import defpackage.pn1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
public final class aj {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f8381c = new a(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f8382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f8383b;

    public static final class a {

        /* JADX INFO: renamed from: com.efs.sdk.memleaksdk.monitor.internal.aj$a$a, reason: collision with other inner class name */
        static final class C0390a extends Lambda implements c31<aj> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ au f8384a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0390a(au auVar) {
                super(0);
                this.f8384a = auVar;
            }

            @Override // defpackage.c31
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final aj invoke() {
                av.b bVarA = this.f8384a.a("android.os.Build");
                pn1.c(bVarA);
                av.b bVarA2 = this.f8384a.a("android.os.Build$VERSION");
                pn1.c(bVarA2);
                at atVarB = bVarA.b("MANUFACTURER");
                pn1.c(atVarB);
                String strG = atVarB.f8516c.g();
                pn1.c(strG);
                at atVarB2 = bVarA2.b("SDK_INT");
                pn1.c(atVarB2);
                Integer numB = atVarB2.f8516c.b();
                pn1.c(numB);
                return new aj(strG, numB.intValue());
            }
        }

        private a() {
        }

        public /* synthetic */ a(byte b2) {
            this();
        }

        public final aj a(au auVar) {
            pn1.f(auVar, "graph");
            aq aqVarB = auVar.b();
            String name = aj.class.getName();
            pn1.e(name, "AndroidBuildMirror::class.java.name");
            return (aj) aqVarB.a(name, new C0390a(auVar));
        }
    }

    public aj(String str, int i) {
        pn1.f(str, "manufacturer");
        this.f8382a = str;
        this.f8383b = i;
    }
}
