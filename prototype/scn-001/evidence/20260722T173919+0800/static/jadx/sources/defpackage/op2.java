package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.taobao.accs.common.Constants;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import kotlin.collections.k;

/* JADX INFO: loaded from: classes5.dex */
public final class op2 implements MethodChannel.MethodCallHandler, FlutterPlugin {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f24890c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f24891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MethodChannel f24892b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    private final String a(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[bArr.length * 2];
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            cArr2[i3] = cArr[i2 >>> 4];
            cArr2[i3 + 1] = cArr[i2 & 15];
        }
        return new String(cArr2);
    }

    private final String b(PackageManager packageManager) {
        String strE;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                Context context = this.f24891a;
                pn1.c(context);
                SigningInfo signingInfo = packageManager.getPackageInfo(context.getPackageName(), 134217728).signingInfo;
                if (signingInfo == null) {
                    return null;
                }
                if (signingInfo.hasMultipleSigners()) {
                    Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
                    pn1.e(apkContentsSigners, "signingInfo.apkContentsSigners");
                    byte[] byteArray = ((Signature) k.t(apkContentsSigners)).toByteArray();
                    pn1.e(byteArray, "signingInfo.apkContentsS…ers.first().toByteArray()");
                    strE = e(byteArray);
                } else {
                    Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                    pn1.e(signingCertificateHistory, "signingInfo.signingCertificateHistory");
                    byte[] byteArray2 = ((Signature) k.t(signingCertificateHistory)).toByteArray();
                    pn1.e(byteArray2, "signingInfo.signingCerti…ory.first().toByteArray()");
                    strE = e(byteArray2);
                }
            } else {
                Context context2 = this.f24891a;
                pn1.c(context2);
                Signature[] signatureArr = packageManager.getPackageInfo(context2.getPackageName(), 64).signatures;
                boolean z = true;
                if (signatureArr != null) {
                    if (!(signatureArr.length == 0)) {
                        z = false;
                    }
                }
                if (z) {
                    return null;
                }
                pn1.e(signatureArr, "packageInfo.signatures");
                if (k.t(signatureArr) == null) {
                    return null;
                }
                pn1.e(signatureArr, "signatures");
                byte[] byteArray3 = ((Signature) k.t(signatureArr)).toByteArray();
                pn1.e(byteArray3, "signatures.first().toByteArray()");
                strE = e(byteArray3);
            }
            return strE;
        } catch (PackageManager.NameNotFoundException | NoSuchAlgorithmException unused) {
            return null;
        }
    }

    private final String c() {
        Context context = this.f24891a;
        pn1.c(context);
        PackageManager packageManager = context.getPackageManager();
        Context context2 = this.f24891a;
        pn1.c(context2);
        String packageName = context2.getPackageName();
        return Build.VERSION.SDK_INT >= 30 ? packageManager.getInstallSourceInfo(packageName).getInitiatingPackageName() : packageManager.getInstallerPackageName(packageName);
    }

    private final long d(PackageInfo packageInfo) {
        return Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode;
    }

    private final String e(byte[] bArr) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
        messageDigest.update(bArr);
        byte[] bArrDigest = messageDigest.digest();
        pn1.e(bArrDigest, "hashText");
        return a(bArrDigest);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "binding");
        this.f24891a = flutterPluginBinding.getApplicationContext();
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "dev.fluttercommunity.plus/package_info");
        this.f24892b = methodChannel;
        pn1.c(methodChannel);
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        pn1.f(flutterPluginBinding, "binding");
        this.f24891a = null;
        MethodChannel methodChannel = this.f24892b;
        pn1.c(methodChannel);
        methodChannel.setMethodCallHandler(null);
        this.f24892b = null;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        pn1.f(methodCall, NotificationCompat.CATEGORY_CALL);
        pn1.f(result, "result");
        try {
            if (!pn1.a(methodCall.method, "getAll")) {
                result.notImplemented();
                return;
            }
            Context context = this.f24891a;
            pn1.c(context);
            PackageManager packageManager = context.getPackageManager();
            Context context2 = this.f24891a;
            pn1.c(context2);
            PackageInfo packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0);
            pn1.e(packageManager, "packageManager");
            String strB = b(packageManager);
            String strC = c();
            HashMap map = new HashMap();
            map.put("appName", packageInfo.applicationInfo.loadLabel(packageManager).toString());
            Context context3 = this.f24891a;
            pn1.c(context3);
            map.put(Constants.KEY_PACKAGE_NAME, context3.getPackageName());
            map.put("version", packageInfo.versionName);
            pn1.e(packageInfo, "info");
            map.put("buildNumber", String.valueOf(d(packageInfo)));
            if (strB != null) {
                map.put("buildSignature", strB);
            }
            if (strC != null) {
                map.put("installerStore", strC);
            }
            result.success(map);
        } catch (PackageManager.NameNotFoundException e) {
            result.error("Name not found", e.getMessage(), null);
        }
    }
}
