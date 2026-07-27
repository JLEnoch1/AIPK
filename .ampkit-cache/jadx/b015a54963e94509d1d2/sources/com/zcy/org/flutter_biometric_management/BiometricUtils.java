package com.zcy.org.flutter_biometric_management;

import android.content.Context;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import androidx.annotation.RequiresApi;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.fragment.app.FragmentActivity;
import com.baidu.location.LocationConst;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.example.biometricloginsample.BiometricPromptUtils;
import com.taobao.agoo.a.a.b;
import com.umeng.analytics.pro.f;
import defpackage.c31;
import defpackage.e31;
import defpackage.e60;
import defpackage.k14;
import defpackage.k34;
import defpackage.pn1;
import defpackage.s31;
import defpackage.sb1;
import defpackage.w50;
import defpackage.yw;
import io.flutter.plugin.common.MethodChannel;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.crypto.Cipher;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.o;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes5.dex */
@RequiresApi(23)
public final class BiometricUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BiometricPrompt f19891a;

    public final int a(Context context) {
        pn1.f(context, f.X);
        int iCanAuthenticate = BiometricManager.from(context).canAuthenticate();
        if (iCanAuthenticate == 0) {
            return 0;
        }
        if (iCanAuthenticate == 1) {
            return 3;
        }
        if (iCanAuthenticate != 11) {
            return iCanAuthenticate != 12 ? -1 : 1;
        }
        return 2;
    }

    public final BiometricPrompt b() {
        BiometricPrompt biometricPrompt = this.f19891a;
        if (biometricPrompt != null) {
            return biometricPrompt;
        }
        pn1.x("biometricPrompt");
        return null;
    }

    @RequiresApi(23)
    public final void c(MethodChannel.Result result, String str, String str2, Context context) {
        pn1.f(result, "result");
        pn1.f(str, "secretKeyName");
        pn1.f(str2, "encryptToken");
        pn1.f(context, f.X);
        int iCanAuthenticate = BiometricManager.from(context).canAuthenticate();
        w50 w50VarA = e60.a();
        if (iCanAuthenticate == 0) {
            try {
                w50VarA.d(str, ((yw) new sb1().i(str2, yw.class)).b());
                result.success(b0.k(k14.a("result", Boolean.FALSE), k14.a(LocationConst.HDYawConst.KEY_HD_YAW_STATE, b.JSON_SUCCESS)));
            } catch (KeyPermanentlyInvalidatedException unused) {
                result.success(b0.k(k14.a("result", Boolean.TRUE), k14.a(LocationConst.HDYawConst.KEY_HD_YAW_STATE, b.JSON_SUCCESS)));
            } catch (Exception e) {
                result.success(b0.k(k14.a(MediationConstant.KEY_ERROR_MSG, e.toString()), k14.a(LocationConst.HDYawConst.KEY_HD_YAW_STATE, "error")));
            }
        }
    }

    public final void d(MethodChannel.Result result, String str, String str2, Context context, FragmentActivity fragmentActivity) {
        pn1.f(result, "result");
        pn1.f(str, "secretKeyName");
        pn1.f(str2, "encryptToken");
        pn1.f(context, f.X);
        pn1.f(fragmentActivity, "activity");
        try {
            final List listN = o.n(result);
            int iCanAuthenticate = BiometricManager.from(context).canAuthenticate();
            final w50 w50VarA = e60.a();
            if (iCanAuthenticate == 0) {
                final yw ywVar = (yw) new sb1().i(str2, yw.class);
                Cipher cipherD = w50VarA.d(str, ywVar.b());
                try {
                    final Ref$IntRef ref$IntRef = new Ref$IntRef();
                    ref$IntRef.element = 1;
                    BiometricPromptUtils biometricPromptUtils = BiometricPromptUtils.f8949a;
                    e(biometricPromptUtils.a(fragmentActivity, new e31<BiometricPrompt.AuthenticationResult, k34>() { // from class: com.zcy.org.flutter_biometric_management.BiometricUtils$readBiometric$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // defpackage.e31
                        public /* bridge */ /* synthetic */ k34 invoke(BiometricPrompt.AuthenticationResult authenticationResult) {
                            invoke2(authenticationResult);
                            return k34.f23233a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(BiometricPrompt.AuthenticationResult authenticationResult) {
                            Cipher cipher;
                            pn1.f(authenticationResult, "it");
                            BiometricPrompt.CryptoObject cryptoObject = authenticationResult.getCryptoObject();
                            if (cryptoObject == null || (cipher = cryptoObject.getCipher()) == null) {
                                return;
                            }
                            w50 w50Var = w50VarA;
                            yw ywVar2 = ywVar;
                            List<MethodChannel.Result> list = listN;
                            Map mapK = b0.k(k14.a(LocationConst.HDYawConst.KEY_HD_YAW_STATE, b.JSON_SUCCESS), k14.a("plainText", w50Var.b(ywVar2.a(), cipher)));
                            if (!list.isEmpty()) {
                                ((MethodChannel.Result) CollectionsKt___CollectionsKt.M(list)).success(mapK);
                                list.clear();
                            }
                        }
                    }, new c31<k34>() { // from class: com.zcy.org.flutter_biometric_management.BiometricUtils$readBiometric$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // defpackage.c31
                        public /* bridge */ /* synthetic */ k34 invoke() {
                            invoke2();
                            return k34.f23233a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            Ref$IntRef ref$IntRef2 = ref$IntRef;
                            int i = ref$IntRef2.element;
                            if (i < 5) {
                                ref$IntRef2.element = i + 1;
                                return;
                            }
                            this.b().cancelAuthentication();
                            Map mapK = b0.k(k14.a(LocationConst.HDYawConst.KEY_HD_YAW_STATE, "failed"), k14.a("errString", "验证失败"));
                            if (!listN.isEmpty()) {
                                ((MethodChannel.Result) CollectionsKt___CollectionsKt.M(listN)).success(mapK);
                                listN.clear();
                            }
                        }
                    }, new s31<Integer, CharSequence, k34>() { // from class: com.zcy.org.flutter_biometric_management.BiometricUtils$readBiometric$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // defpackage.s31
                        public /* bridge */ /* synthetic */ k34 invoke(Integer num, CharSequence charSequence) {
                            invoke(num.intValue(), charSequence);
                            return k34.f23233a;
                        }

                        public final void invoke(int i, CharSequence charSequence) {
                            pn1.f(charSequence, "it2");
                            Map mapK = b0.k(k14.a("errCode", Integer.valueOf(i)), k14.a("errString", charSequence), k14.a(LocationConst.HDYawConst.KEY_HD_YAW_STATE, "error"));
                            if (true ^ listN.isEmpty()) {
                                ((MethodChannel.Result) CollectionsKt___CollectionsKt.M(listN)).success(mapK);
                                listN.clear();
                            }
                        }
                    }));
                    b().authenticate(biometricPromptUtils.b(fragmentActivity), new BiometricPrompt.CryptoObject(cipherD));
                } catch (KeyPermanentlyInvalidatedException unused) {
                    result.success(b0.k(k14.a("errCode", 2), k14.a("errString", "KeyPermanentlyInvalidatedException"), k14.a(LocationConst.HDYawConst.KEY_HD_YAW_STATE, "error")));
                } catch (Exception e) {
                    result.success(b0.k(k14.a("errCode", 2), k14.a("errString", e.toString()), k14.a(LocationConst.HDYawConst.KEY_HD_YAW_STATE, "error")));
                }
            }
        } catch (Exception e2) {
            result.success(b0.k(k14.a("errCode", 2), k14.a("errString", e2.toString()), k14.a(LocationConst.HDYawConst.KEY_HD_YAW_STATE, "error")));
        }
    }

    public final void e(BiometricPrompt biometricPrompt) {
        pn1.f(biometricPrompt, "<set-?>");
        this.f19891a = biometricPrompt;
    }

    @RequiresApi(23)
    public final void f(MethodChannel.Result result, final String str, Context context, FragmentActivity fragmentActivity) {
        pn1.f(result, "result");
        pn1.f(str, "token");
        pn1.f(context, f.X);
        pn1.f(fragmentActivity, "activity");
        try {
            final List listN = o.n(result);
            int iCanAuthenticate = BiometricManager.from(context).canAuthenticate();
            final w50 w50VarA = e60.a();
            if (iCanAuthenticate == 0) {
                try {
                    final String string = UUID.randomUUID().toString();
                    pn1.e(string, "randomUUID().toString()");
                    final Ref$IntRef ref$IntRef = new Ref$IntRef();
                    ref$IntRef.element = 1;
                    Cipher cipherA = w50VarA.a(string);
                    BiometricPromptUtils biometricPromptUtils = BiometricPromptUtils.f8949a;
                    e(biometricPromptUtils.a(fragmentActivity, new e31<BiometricPrompt.AuthenticationResult, k34>() { // from class: com.zcy.org.flutter_biometric_management.BiometricUtils$writeBiometric$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // defpackage.e31
                        public /* bridge */ /* synthetic */ k34 invoke(BiometricPrompt.AuthenticationResult authenticationResult) {
                            invoke2(authenticationResult);
                            return k34.f23233a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(BiometricPrompt.AuthenticationResult authenticationResult) {
                            Cipher cipher;
                            pn1.f(authenticationResult, "it");
                            BiometricPrompt.CryptoObject cryptoObject = authenticationResult.getCryptoObject();
                            if (cryptoObject == null || (cipher = cryptoObject.getCipher()) == null) {
                                return;
                            }
                            w50 w50Var = w50VarA;
                            String str2 = str;
                            String str3 = string;
                            List<MethodChannel.Result> list = listN;
                            Map mapK = b0.k(k14.a("encryptStr", new sb1().r(w50Var.c(str2, cipher))), k14.a("secretKeyName", str3), k14.a(LocationConst.HDYawConst.KEY_HD_YAW_STATE, b.JSON_SUCCESS));
                            if (!list.isEmpty()) {
                                ((MethodChannel.Result) CollectionsKt___CollectionsKt.M(list)).success(mapK);
                                list.clear();
                            }
                        }
                    }, new c31<k34>() { // from class: com.zcy.org.flutter_biometric_management.BiometricUtils$writeBiometric$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // defpackage.c31
                        public /* bridge */ /* synthetic */ k34 invoke() {
                            invoke2();
                            return k34.f23233a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            Ref$IntRef ref$IntRef2 = ref$IntRef;
                            int i = ref$IntRef2.element;
                            if (i < 5) {
                                ref$IntRef2.element = i + 1;
                                return;
                            }
                            this.b().cancelAuthentication();
                            Map mapK = b0.k(k14.a(LocationConst.HDYawConst.KEY_HD_YAW_STATE, "failed"), k14.a("errString", "验证失败，请重新验证"));
                            if (!listN.isEmpty()) {
                                ((MethodChannel.Result) CollectionsKt___CollectionsKt.M(listN)).success(mapK);
                                listN.clear();
                            }
                        }
                    }, new s31<Integer, CharSequence, k34>() { // from class: com.zcy.org.flutter_biometric_management.BiometricUtils$writeBiometric$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // defpackage.s31
                        public /* bridge */ /* synthetic */ k34 invoke(Integer num, CharSequence charSequence) {
                            invoke(num.intValue(), charSequence);
                            return k34.f23233a;
                        }

                        public final void invoke(int i, CharSequence charSequence) {
                            pn1.f(charSequence, "it2");
                            Map mapK = b0.k(k14.a("errCode", Integer.valueOf(i)), k14.a("errString", charSequence), k14.a(LocationConst.HDYawConst.KEY_HD_YAW_STATE, "error"));
                            if (true ^ listN.isEmpty()) {
                                ((MethodChannel.Result) CollectionsKt___CollectionsKt.M(listN)).success(mapK);
                                listN.clear();
                            }
                        }
                    }));
                    b().authenticate(biometricPromptUtils.b(fragmentActivity), new BiometricPrompt.CryptoObject(cipherA));
                } catch (KeyPermanentlyInvalidatedException unused) {
                    result.success(b0.k(k14.a("errCode", 1), k14.a("errString", "KeyPermanentlyInvalidatedException"), k14.a(LocationConst.HDYawConst.KEY_HD_YAW_STATE, "error")));
                } catch (Exception e) {
                    result.success(b0.k(k14.a("errCode", 2), k14.a("errString", e.toString()), k14.a(LocationConst.HDYawConst.KEY_HD_YAW_STATE, "error")));
                }
            }
        } catch (Exception e2) {
            result.success(b0.k(k14.a("errCode", 2), k14.a("errString", e2.toString()), k14.a(LocationConst.HDYawConst.KEY_HD_YAW_STATE, "error")));
        }
    }
}
