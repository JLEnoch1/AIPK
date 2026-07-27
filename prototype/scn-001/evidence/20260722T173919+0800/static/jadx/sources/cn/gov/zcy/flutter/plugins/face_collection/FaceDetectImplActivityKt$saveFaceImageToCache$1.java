package cn.gov.zcy.flutter.plugins.face_collection;

import android.app.Activity;
import android.content.Intent;
import defpackage.c31;
import defpackage.hw;
import defpackage.k34;
import defpackage.pn1;
import defpackage.wx;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.util.UUID;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
final class FaceDetectImplActivityKt$saveFaceImageToCache$1 extends Lambda implements c31<k34> {
    final /* synthetic */ String $data;
    final /* synthetic */ Activity $this_saveFaceImageToCache;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FaceDetectImplActivityKt$saveFaceImageToCache$1(Activity activity, String str) {
        super(0);
        this.$this_saveFaceImageToCache = activity;
        this.$data = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$2(Activity activity, File file) {
        pn1.f(activity, "$this_saveFaceImageToCache");
        pn1.f(file, "$imgFile");
        Intent intent = new Intent();
        intent.putExtra("FACE_IMAGE", file.getPath());
        k34 k34Var = k34.f23233a;
        activity.setResult(-1, intent);
        activity.finish();
    }

    @Override // defpackage.c31
    public /* bridge */ /* synthetic */ k34 invoke() throws IOException {
        invoke2();
        return k34.f23233a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() throws IOException {
        File file = new File(this.$this_saveFaceImageToCache.getCacheDir().getPath() + "/face");
        final File file2 = new File(file, String.valueOf(UUID.randomUUID()));
        file.mkdirs();
        if (!file2.exists()) {
            file2.createNewFile();
        }
        Writer outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file2), hw.f22010b);
        PrintWriter printWriter = new PrintWriter(outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192));
        try {
            printWriter.print(this.$data);
            k34 k34Var = k34.f23233a;
            wx.a(printWriter, null);
            final Activity activity = this.$this_saveFaceImageToCache;
            activity.runOnUiThread(new Runnable() { // from class: cn.gov.zcy.flutter.plugins.face_collection.b
                @Override // java.lang.Runnable
                public final void run() {
                    FaceDetectImplActivityKt$saveFaceImageToCache$1.invoke$lambda$2(activity, file2);
                }
            });
        } finally {
        }
    }
}
