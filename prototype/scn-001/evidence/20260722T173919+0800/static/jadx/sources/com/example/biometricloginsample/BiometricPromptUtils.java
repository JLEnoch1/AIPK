package com.example.biometricloginsample;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import defpackage.c31;
import defpackage.e31;
import defpackage.k34;
import defpackage.pn1;
import defpackage.s31;

/* JADX INFO: loaded from: classes3.dex */
public final class BiometricPromptUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BiometricPromptUtils f8949a = new BiometricPromptUtils();

    private BiometricPromptUtils() {
    }

    private final String c(Context context) {
        ApplicationInfo applicationInfo;
        PackageManager packageManager = context.getPackageManager();
        try {
            applicationInfo = packageManager.getApplicationInfo(context.getApplicationInfo().packageName, 0);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            applicationInfo = null;
        }
        String applicationLabel = applicationInfo != null ? packageManager.getApplicationLabel(applicationInfo) : "App";
        pn1.d(applicationLabel, "null cannot be cast to non-null type kotlin.String");
        return (String) applicationLabel;
    }

    public final BiometricPrompt a(FragmentActivity fragmentActivity, final e31<? super BiometricPrompt.AuthenticationResult, k34> e31Var, final c31<k34> c31Var, final s31<? super Integer, ? super CharSequence, k34> s31Var) {
        pn1.f(fragmentActivity, "activity");
        pn1.f(e31Var, "processSuccess");
        pn1.f(c31Var, "processFailed");
        pn1.f(s31Var, "processError");
        return new BiometricPrompt(fragmentActivity, ContextCompat.getMainExecutor(fragmentActivity), new BiometricPrompt.AuthenticationCallback() { // from class: com.example.biometricloginsample.BiometricPromptUtils$createBiometricPrompt$callback$1
            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationError(int i, CharSequence charSequence) {
                pn1.f(charSequence, "errString");
                super.onAuthenticationError(i, charSequence);
                s31Var.invoke(Integer.valueOf(i), charSequence);
                Log.d("BiometricPromptUtils", "errCode is " + i + " and errString is: " + ((Object) charSequence));
            }

            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationFailed() {
                super.onAuthenticationFailed();
                c31Var.invoke();
                Log.d("BiometricPromptUtils", "Biometric authentication failed for unknown reason.");
            }

            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
                pn1.f(authenticationResult, "result");
                super.onAuthenticationSucceeded(authenticationResult);
                Log.d("BiometricPromptUtils", "Authentication was successful");
                e31Var.invoke(authenticationResult);
            }
        });
    }

    public final BiometricPrompt.PromptInfo b(FragmentActivity fragmentActivity) {
        pn1.f(fragmentActivity, "activity");
        BiometricPrompt.PromptInfo.Builder builder = new BiometricPrompt.PromptInfo.Builder();
        builder.setTitle(f8949a.c(fragmentActivity));
        builder.setSubtitle("请录入指纹");
        builder.setDescription("");
        builder.setConfirmationRequired(false);
        builder.setNegativeButtonText("取消");
        BiometricPrompt.PromptInfo promptInfoBuild = builder.build();
        pn1.e(promptInfoBuild, "Builder().apply {\n      …t(\"取消\")\n        }.build()");
        return promptInfoBuild;
    }
}
