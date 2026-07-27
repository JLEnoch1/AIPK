package com.haoge.easyandroid.easy;

import android.app.Activity;
import android.content.Intent;
import defpackage.e31;
import defpackage.k34;
import defpackage.s31;
import java.io.File;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
final class EasyPhoto$takePhotoInternal$1 extends Lambda implements s31<Integer, Intent, k34> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ File $takePhotoPath;
    final /* synthetic */ EasyPhoto this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EasyPhoto$takePhotoInternal$1(EasyPhoto easyPhoto, File file, Activity activity) {
        super(2);
        this.$takePhotoPath = file;
        this.$activity = activity;
    }

    @Override // defpackage.s31
    public /* bridge */ /* synthetic */ k34 invoke(Integer num, Intent intent) {
        invoke(num.intValue(), intent);
        return k34.f23233a;
    }

    public final void invoke(int i, Intent intent) {
        if (i == 10001) {
            if (!EasyPhoto.e(null)) {
                e31 e31VarB = EasyPhoto.b(null);
                if (e31VarB != null) {
                    return;
                }
                return;
            }
            File file = this.$takePhotoPath;
            File fileD = EasyPhoto.d(null);
            if (fileD == null) {
                fileD = new File(EasyPhoto.a(null, this.$activity));
            }
            EasyPhoto.g(null, file, fileD, this.$activity);
        }
    }
}
