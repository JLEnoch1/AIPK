package com.icinfo.hxcertcore.httphelp;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class HttpUiTips {

    /* JADX INFO: renamed from: com.icinfo.hxcertcore.httphelp.HttpUiTips$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.icinfo.hxcertcore.httphelp.HttpUiTips$2, reason: invalid class name */
    class AnonymousClass2 implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f12941a;

        @Override // java.lang.Runnable
        public void run() {
            try {
                System.out.println("s-l");
                ProgressDialogUtil.b(this.f12941a);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.icinfo.hxcertcore.httphelp.HttpUiTips$3, reason: invalid class name */
    class AnonymousClass3 implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                System.out.println("e-l");
                ProgressDialogUtil.a();
            } catch (Exception unused) {
            }
        }
    }
}
