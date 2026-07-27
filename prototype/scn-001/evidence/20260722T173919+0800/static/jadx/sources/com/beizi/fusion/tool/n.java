package com.beizi.fusion.tool;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import com.baidu.idl.face.platform.common.ConstantHelper;
import com.baidu.mapapi.http.HttpClient;
import com.beizi.fusion.BeiZis;
import com.beizi.fusion.model.ResponseInfo;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.taobao.accs.common.Constants;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class n implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static n f7424a = new n();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Thread.UncaughtExceptionHandler f7425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f7426c;

    private n() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        for (Throwable cause = th.getCause(); cause != null; cause = cause.getCause()) {
            cause.printStackTrace(printWriter);
        }
        printWriter.close();
        String string = stringWriter.toString();
        a(string);
        b(string);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            a(th);
        } catch (Exception e) {
            e.printStackTrace();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f7425b;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        } else {
            Process.killProcess(Process.myPid());
        }
    }

    public static n a() {
        return f7424a;
    }

    public void a(Context context) {
        this.f7425b = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
        this.f7426c = context.getApplicationContext();
    }

    private void a(String str) {
        String strA;
        String strA2;
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put(com.aliyun.ams.emas.push.notification.b.APP_ID, com.beizi.fusion.c.b.a().b());
            jSONObject.put(Constants.KEY_PACKAGE_NAME, this.f7426c.getPackageName());
            jSONObject.put("versionName", ap.d(this.f7426c));
            jSONObject.put("versionCode", String.valueOf(ap.e(this.f7426c)));
            jSONObject.put(Constants.KEY_SDK_VERSION, "5.2.1.20");
            jSONObject2.put("osVersion", Build.VERSION.RELEASE + HXBridgeUtil.UNDERLINE_STR + Build.VERSION.SDK_INT);
            jSONObject2.put("vendor", Build.MANUFACTURER);
            jSONObject2.put(Constants.KEY_MODEL, Build.MODEL);
            jSONObject.put(ConstantHelper.LOG_DE, jSONObject2);
            jSONObject.put("crashMessage", str);
            if (!TextUtils.isEmpty(ResponseInfo.getInstance(this.f7426c).getCrashUrl()) && ResponseInfo.getInstance(this.f7426c).getCrashUrl().startsWith("http")) {
                strA = ResponseInfo.getInstance(this.f7426c).getCrashUrl();
            } else {
                strA = d.a(BeiZis.getTransferProtocol() ? "aHR0cHM6Ly9hcGktaHRwLmJlaXppLmJpei9tYi9zZGsvY3Jhc2gvdjE=" : "aHR0cDovL2FwaS5odHAuYWQtc2NvcGUuY29tLmNuOjQ1NjAwL21iL3Nkay9jcmFzaC92MQ==");
                if (TextUtils.isEmpty(strA)) {
                    return;
                }
            }
            if (TextUtils.isEmpty(strA) || (strA2 = v.a(strA, jSONObject.toString().getBytes())) == null) {
                return;
            }
            aa.a("lance", "post:" + strA2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void b(String str) {
        try {
            Context context = this.f7426c;
            if (context == null) {
                return;
            }
            File fileA = g.a(context);
            aa.a("BeiZis", "CrashHandler storagePath == " + fileA);
            if (fileA != null) {
                String str2 = fileA.getPath() + "/Beizi/log/";
                File file = new File(str2);
                if (!file.exists()) {
                    file.mkdirs();
                }
                String str3 = new SimpleDateFormat("yyyy-MM-dd HH:MM:SS").format(new Date(System.currentTimeMillis()));
                File file2 = new File(str2 + "crash_" + str3 + ".trace");
                file2.createNewFile();
                FileWriter fileWriter = new FileWriter(file2, true);
                BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
                bufferedWriter.write(str3);
                bufferedWriter.write(HttpClient.NEWLINE);
                bufferedWriter.write("------------------crash----------------------");
                bufferedWriter.write(HttpClient.NEWLINE);
                bufferedWriter.write(str);
                bufferedWriter.write(HttpClient.NEWLINE);
                bufferedWriter.write("-------------------end-----------------------");
                bufferedWriter.newLine();
                bufferedWriter.close();
                fileWriter.close();
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        aa.a("lance", "writeLog ok");
    }

    private boolean a(final Throwable th) {
        if (th == null) {
            return false;
        }
        new Thread(new Runnable() { // from class: com.beizi.fusion.tool.n.1
            @Override // java.lang.Runnable
            public void run() {
                Looper.prepare();
                n.this.b(th);
                Looper.loop();
            }
        }).start();
        try {
            Thread.sleep(1000L);
            return true;
        } catch (InterruptedException e) {
            e.printStackTrace();
            return true;
        }
    }
}
