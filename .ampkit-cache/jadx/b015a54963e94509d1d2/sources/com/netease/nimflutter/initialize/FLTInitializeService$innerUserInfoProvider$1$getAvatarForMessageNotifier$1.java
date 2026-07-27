package com.netease.nimflutter.initialize;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.netease.nimflutter.FLTConvertKt;
import com.netease.nimflutter.MethodChannelSuspendResult;
import com.netease.nimflutter.NimCore;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.yunxin.kit.alog.ALog;
import defpackage.e50;
import defpackage.j90;
import defpackage.k14;
import defpackage.k34;
import defpackage.m90;
import defpackage.mu;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import defpackage.s31;
import defpackage.wx;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.b;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes4.dex */
@j90(c = "com.netease.nimflutter.initialize.FLTInitializeService$innerUserInfoProvider$1$getAvatarForMessageNotifier$1", f = "Initializer.kt", l = {MediaPlayer.MEDIA_PLAYER_OPTION_PLAY_TYPE}, m = "invokeSuspend")
final class FLTInitializeService$innerUserInfoProvider$1$getAvatarForMessageNotifier$1 extends SuspendLambda implements s31<e50, o40<? super Bitmap>, Object> {
    final /* synthetic */ Context $applicationContext;
    final /* synthetic */ NimCore $nimCore;
    final /* synthetic */ String $sessionId;
    final /* synthetic */ SessionTypeEnum $sessionType;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ FLTInitializeService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FLTInitializeService$innerUserInfoProvider$1$getAvatarForMessageNotifier$1(FLTInitializeService fLTInitializeService, NimCore nimCore, Context context, String str, SessionTypeEnum sessionTypeEnum, o40<? super FLTInitializeService$innerUserInfoProvider$1$getAvatarForMessageNotifier$1> o40Var) {
        super(2, o40Var);
        this.this$0 = fLTInitializeService;
        this.$nimCore = nimCore;
        this.$applicationContext = context;
        this.$sessionId = str;
        this.$sessionType = sessionTypeEnum;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final o40<k34> create(Object obj, o40<?> o40Var) {
        return new FLTInitializeService$innerUserInfoProvider$1$getAvatarForMessageNotifier$1(this.this$0, this.$nimCore, this.$applicationContext, this.$sessionId, this.$sessionType, o40Var);
    }

    @Override // defpackage.s31
    public final Object invoke(e50 e50Var, o40<? super Bitmap> o40Var) {
        return ((FLTInitializeService$innerUserInfoProvider$1$getAvatarForMessageNotifier$1) create(e50Var, o40Var)).invokeSuspend(k34.f23233a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        Object objD = b.d();
        int i = this.label;
        if (i == 0) {
            p83.b(obj);
            FLTInitializeService fLTInitializeService = this.this$0;
            String str = this.$sessionId;
            SessionTypeEnum sessionTypeEnum = this.$sessionType;
            this.L$0 = fLTInitializeService;
            this.L$1 = str;
            this.L$2 = sessionTypeEnum;
            this.label = 1;
            mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(this), 1);
            muVar.A();
            fLTInitializeService.notifyEvent("onGetAvatarForMessageNotifier", b0.k(k14.a("sessionId", str), k14.a("sessionType", FLTConvertKt.stringFromSessionTypeEnum(sessionTypeEnum))), new MethodChannelSuspendResult(muVar));
            obj = muVar.x();
            if (obj == b.d()) {
                m90.c(this);
            }
            if (obj == objD) {
                return objD;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
        }
        Map map = (Map) obj;
        String str2 = (String) (map != null ? map.get(FileAttachment.KEY_PATH) : null);
        String str3 = (String) (map != null ? map.get("type") : null);
        Integer num = (Integer) (map != null ? map.get("inSampleSize") : null);
        int iIntValue = num != null ? num.intValue() : 2;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            ALog.w(this.this$0.getServiceName(), "onGetAvatarForMessageNotifier##param error, path=" + str2 + ", type=" + str3 + ", inSampleSize=" + iIntValue);
            return null;
        }
        if (!pn1.a(str3, "asset")) {
            if (pn1.a(str3, "file")) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inSampleSize = iIntValue;
                pn1.c(str2);
                return BitmapFactory.decodeFile(str2, options);
            }
            ALog.w(this.this$0.getServiceName(), "onGetAvatarForMessageNotifier##type error, type=" + str3);
            return null;
        }
        FlutterPlugin.FlutterAssets flutterAssets = this.$nimCore.getFlutterAssets();
        pn1.c(str2);
        InputStream inputStreamOpen = this.$applicationContext.getAssets().open(flutterAssets.getAssetFilePathByName(str2));
        try {
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inSampleSize = iIntValue;
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpen, null, options2);
            wx.a(inputStreamOpen, null);
            return bitmapDecodeStream;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wx.a(inputStreamOpen, th);
                throw th2;
            }
        }
    }
}
