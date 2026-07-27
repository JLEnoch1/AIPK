package com.fluttercandies.photo_manager.core;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.annotation.RequiresApi;
import com.fluttercandies.photo_manager.core.utils.IDBUtils;
import com.netease.nimlib.sdk.team.model.MemberChangeAttachment;
import com.umeng.analytics.pro.f;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.e31;
import defpackage.o83;
import defpackage.pn1;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.PluginRegistry;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.o;

/* JADX INFO: loaded from: classes3.dex */
public final class PhotoManagerDeleteManager implements PluginRegistry.ActivityResultListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f9161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Activity f9162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9163c;
    private o83 d;

    public PhotoManagerDeleteManager(Context context, Activity activity) {
        pn1.f(context, f.X);
        this.f9161a = context;
        this.f9162b = activity;
        this.f9163c = 40069;
    }

    private final ContentResolver d() {
        ContentResolver contentResolver = this.f9161a.getContentResolver();
        pn1.e(contentResolver, "context.contentResolver");
        return contentResolver;
    }

    private final void e(int i) {
        MethodCall methodCallD;
        List list;
        if (i != -1) {
            o83 o83Var = this.d;
            if (o83Var != null) {
                o83Var.i(o.j());
                return;
            }
            return;
        }
        o83 o83Var2 = this.d;
        if (o83Var2 == null || (methodCallD = o83Var2.d()) == null || (list = (List) methodCallD.argument(MemberChangeAttachment.TAG_ACCOUNTS)) == null) {
            return;
        }
        pn1.e(list, "call?.argument<List<Stri…>>(\"ids\") ?: return@apply");
        o83 o83Var3 = this.d;
        if (o83Var3 != null) {
            o83Var3.i(list);
        }
    }

    public final void a(Activity activity) {
        this.f9162b = activity;
    }

    public final void b(List<String> list) {
        pn1.f(list, MemberChangeAttachment.TAG_ACCOUNTS);
        String strU = CollectionsKt___CollectionsKt.U(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, new e31<String, CharSequence>() { // from class: com.fluttercandies.photo_manager.core.PhotoManagerDeleteManager$deleteInApi28$where$1
            @Override // defpackage.e31
            public final CharSequence invoke(String str) {
                pn1.f(str, "it");
                return "?";
            }
        }, 30, null);
        Object[] array = list.toArray(new String[0]);
        pn1.d(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        d().delete(IDBUtils.f9182a.a(), "_id in (" + strU + ')', (String[]) array);
    }

    @RequiresApi(30)
    public final void c(List<? extends Uri> list, o83 o83Var) throws IntentSender.SendIntentException {
        pn1.f(list, "uris");
        pn1.f(o83Var, "resultHandler");
        this.d = o83Var;
        ContentResolver contentResolverD = d();
        ArrayList arrayList = new ArrayList();
        for (Uri uri : list) {
            if (uri != null) {
                arrayList.add(uri);
            }
        }
        PendingIntent pendingIntentCreateTrashRequest = MediaStore.createTrashRequest(contentResolverD, arrayList, true);
        pn1.e(pendingIntentCreateTrashRequest, "createTrashRequest(cr, u….mapNotNull { it }, true)");
        Activity activity = this.f9162b;
        if (activity != null) {
            activity.startIntentSenderForResult(pendingIntentCreateTrashRequest.getIntentSender(), this.f9163c, null, 0, 0, 0);
        }
    }

    public final Context getContext() {
        return this.f9161a;
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public boolean onActivityResult(int i, int i2, Intent intent) {
        if (i == this.f9163c) {
            e(i2);
        }
        return true;
    }
}
