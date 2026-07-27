package com.haoge.easyandroid.easy;

import android.content.Intent;
import defpackage.e31;
import defpackage.k34;
import defpackage.s31;
import java.io.File;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
final class EasyPhoto$zoomPhotoInternal$1 extends Lambda implements s31<Integer, Intent, k34> {
    final /* synthetic */ File $outputFile;
    final /* synthetic */ EasyPhoto this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EasyPhoto$zoomPhotoInternal$1(EasyPhoto easyPhoto, File file) {
        super(2);
        this.$outputFile = file;
    }

    @Override // defpackage.s31
    public /* bridge */ /* synthetic */ k34 invoke(Integer num, Intent intent) {
        invoke(num.intValue(), intent);
        return k34.f23233a;
    }

    public final void invoke(int i, Intent intent) {
        e31 e31VarB;
        if (i != 10003 || intent == null || (e31VarB = EasyPhoto.b(null)) == null) {
            return;
        }
    }
}
