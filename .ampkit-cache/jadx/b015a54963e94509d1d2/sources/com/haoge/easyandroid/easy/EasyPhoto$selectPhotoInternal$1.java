package com.haoge.easyandroid.easy;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import defpackage.e31;
import defpackage.k34;
import defpackage.pn1;
import defpackage.s31;
import java.io.File;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
final class EasyPhoto$selectPhotoInternal$1 extends Lambda implements s31<Integer, Intent, k34> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ EasyPhoto this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EasyPhoto$selectPhotoInternal$1(EasyPhoto easyPhoto, Activity activity) {
        super(2);
        this.$activity = activity;
    }

    @Override // defpackage.s31
    public /* bridge */ /* synthetic */ k34 invoke(Integer num, Intent intent) {
        invoke(num.intValue(), intent);
        return k34.f23233a;
    }

    public final void invoke(int i, Intent intent) {
        if (i != 10002 || intent == null) {
            return;
        }
        try {
            Uri data = intent.getData();
            pn1.b(data, "data.data");
            File fileF = EasyPhoto.f(null, data);
            if (EasyPhoto.e(null)) {
                File fileD = EasyPhoto.d(null);
                if (fileD == null) {
                    fileD = new File(EasyPhoto.a(null, this.$activity));
                }
                EasyPhoto.g(null, fileF, fileD, this.$activity);
                return;
            }
            e31 e31VarB = EasyPhoto.b(null);
            if (e31VarB != null) {
            }
        } catch (Exception e) {
            e31 e31VarC = EasyPhoto.c(null);
            if (e31VarC != null) {
            }
        }
    }
}
