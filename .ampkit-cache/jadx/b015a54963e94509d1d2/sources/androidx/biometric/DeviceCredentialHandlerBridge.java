package androidx.biometric;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.biometric.BiometricPrompt;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class DeviceCredentialHandlerBridge {
    private static final int IGNORING_NEXT_RESET = 1;
    private static final int IGNORING_RESET = 2;
    private static final int NOT_IGNORING_RESET = 0;
    static final int RESULT_ERROR = 2;
    static final int RESULT_NONE = 0;
    static final int RESULT_SUCCESS = 1;

    @Nullable
    private static DeviceCredentialHandlerBridge sInstance;

    @Nullable
    private BiometricPrompt.AuthenticationCallback mAuthenticationCallback;

    @Nullable
    private BiometricFragment mBiometricFragment;
    private int mClientThemeResId;
    private boolean mConfirmingDeviceCredential;

    @Nullable
    private Executor mExecutor;

    @Nullable
    private FingerprintDialogFragment mFingerprintDialogFragment;

    @Nullable
    private FingerprintHelperFragment mFingerprintHelperFragment;

    @Nullable
    private DialogInterface.OnClickListener mOnClickListener;
    private int mDeviceCredentialResult = 0;
    private int mIgnoreResetState = 0;

    private DeviceCredentialHandlerBridge() {
    }

    @NonNull
    static DeviceCredentialHandlerBridge getInstance() {
        if (sInstance == null) {
            sInstance = new DeviceCredentialHandlerBridge();
        }
        return sInstance;
    }

    @Nullable
    static DeviceCredentialHandlerBridge getInstanceIfNotNull() {
        return sInstance;
    }

    @Nullable
    BiometricPrompt.AuthenticationCallback getAuthenticationCallback() {
        return this.mAuthenticationCallback;
    }

    @Nullable
    BiometricFragment getBiometricFragment() {
        return this.mBiometricFragment;
    }

    int getClientThemeResId() {
        return this.mClientThemeResId;
    }

    int getDeviceCredentialResult() {
        return this.mDeviceCredentialResult;
    }

    @Nullable
    Executor getExecutor() {
        return this.mExecutor;
    }

    @Nullable
    public FingerprintDialogFragment getFingerprintDialogFragment() {
        return this.mFingerprintDialogFragment;
    }

    @Nullable
    public FingerprintHelperFragment getFingerprintHelperFragment() {
        return this.mFingerprintHelperFragment;
    }

    @Nullable
    DialogInterface.OnClickListener getOnClickListener() {
        return this.mOnClickListener;
    }

    void ignoreNextReset() {
        if (this.mIgnoreResetState == 0) {
            this.mIgnoreResetState = 1;
        }
    }

    boolean isConfirmingDeviceCredential() {
        return this.mConfirmingDeviceCredential;
    }

    void reset() {
        int i = this.mIgnoreResetState;
        if (i == 2) {
            return;
        }
        if (i == 1) {
            stopIgnoringReset();
            return;
        }
        this.mClientThemeResId = 0;
        this.mBiometricFragment = null;
        this.mFingerprintDialogFragment = null;
        this.mFingerprintHelperFragment = null;
        this.mExecutor = null;
        this.mOnClickListener = null;
        this.mAuthenticationCallback = null;
        this.mDeviceCredentialResult = 0;
        this.mConfirmingDeviceCredential = false;
        sInstance = null;
    }

    void setBiometricFragment(@Nullable BiometricFragment biometricFragment) {
        this.mBiometricFragment = biometricFragment;
    }

    @SuppressLint({"LambdaLast"})
    void setCallbacks(@NonNull Executor executor, @NonNull DialogInterface.OnClickListener onClickListener, @NonNull BiometricPrompt.AuthenticationCallback authenticationCallback) {
        this.mExecutor = executor;
        this.mOnClickListener = onClickListener;
        this.mAuthenticationCallback = authenticationCallback;
        BiometricFragment biometricFragment = this.mBiometricFragment;
        if (biometricFragment != null && Build.VERSION.SDK_INT >= 28) {
            biometricFragment.setCallbacks(executor, onClickListener, authenticationCallback);
            return;
        }
        FingerprintDialogFragment fingerprintDialogFragment = this.mFingerprintDialogFragment;
        if (fingerprintDialogFragment == null || this.mFingerprintHelperFragment == null) {
            return;
        }
        fingerprintDialogFragment.setNegativeButtonListener(onClickListener);
        this.mFingerprintHelperFragment.setCallback(executor, authenticationCallback);
        this.mFingerprintHelperFragment.setHandler(this.mFingerprintDialogFragment.getHandler());
    }

    void setClientThemeResId(int i) {
        this.mClientThemeResId = i;
    }

    void setConfirmingDeviceCredential(boolean z) {
        this.mConfirmingDeviceCredential = z;
    }

    void setDeviceCredentialResult(int i) {
        this.mDeviceCredentialResult = i;
    }

    void setFingerprintFragments(@Nullable FingerprintDialogFragment fingerprintDialogFragment, @Nullable FingerprintHelperFragment fingerprintHelperFragment) {
        this.mFingerprintDialogFragment = fingerprintDialogFragment;
        this.mFingerprintHelperFragment = fingerprintHelperFragment;
    }

    void startIgnoringReset() {
        this.mIgnoreResetState = 2;
    }

    void stopIgnoringReset() {
        this.mIgnoreResetState = 0;
    }
}
