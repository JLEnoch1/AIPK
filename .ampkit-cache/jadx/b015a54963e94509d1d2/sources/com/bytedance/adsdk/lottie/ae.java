package com.bytedance.adsdk.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import android.util.JsonReader;
import com.bytedance.adsdk.lottie.r.v;
import com.bytedance.component.sdk.annotation.RawRes;
import com.bytedance.component.sdk.annotation.WorkerThread;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes2.dex */
public class ae {
    private static final Map<String, jy<m>> j = new HashMap();
    private static final Set<Object> xt = new HashSet();
    private static final byte[] cw = {80, 75, 3, 4};

    @WorkerThread
    public static vl<m> cw(Context context, String str) {
        return cw(context, str, "asset_" + str);
    }

    public static jy<m> xt(Context context, String str) {
        return xt(context, str, "asset_" + str);
    }

    @WorkerThread
    public static vl<m> cw(Context context, String str, String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return xt(context.getAssets().open(str), str2);
            }
            return j(context, new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e) {
            return new vl<>((Throwable) e);
        }
    }

    public static jy<m> j(Context context, String str) {
        return j(context, str, "url_" + str);
    }

    public static jy<m> xt(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return j(str2, new Callable<vl<m>>() { // from class: com.bytedance.adsdk.lottie.ae.4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public vl<m> call() throws Exception {
                return ae.cw(applicationContext, str, str2);
            }
        });
    }

    public static jy<m> j(final Context context, final String str, final String str2) {
        return j(str2, new Callable<vl<m>>() { // from class: com.bytedance.adsdk.lottie.ae.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public vl<m> call() throws Exception {
                vl<m> vlVarJ = up.j(context).j(context, str, str2);
                if (str2 != null && vlVarJ.j() != null) {
                    com.bytedance.adsdk.lottie.model.up.j().j(str2, vlVarJ.j());
                }
                return vlVarJ;
            }
        });
    }

    public static jy<m> j(Context context, @RawRes int i) {
        return j(context, i, cw(context, i));
    }

    @WorkerThread
    public static vl<m> xt(Context context, @RawRes int i) {
        return xt(context, i, cw(context, i));
    }

    public static jy<m> j(Context context, @RawRes final int i, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return j(str, new Callable<vl<m>>() { // from class: com.bytedance.adsdk.lottie.ae.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public vl<m> call() throws Exception {
                Context context2 = (Context) weakReference.get();
                if (context2 == null) {
                    context2 = applicationContext;
                }
                return ae.xt(context2, i, str);
            }
        });
    }

    @WorkerThread
    public static vl<m> xt(Context context, @RawRes int i, String str) {
        try {
            return xt(context.getResources().openRawResource(i), cw(context, i));
        } catch (Resources.NotFoundException e) {
            return new vl<>((Throwable) e);
        }
    }

    private static String cw(Context context, @RawRes int i) {
        StringBuilder sb = new StringBuilder("rawRes");
        sb.append(j(context) ? "_night_" : "_day_");
        sb.append(i);
        return sb.toString();
    }

    @WorkerThread
    public static vl<m> xt(InputStream inputStream, String str) {
        return j(inputStream, str, true);
    }

    private static boolean j(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0112 A[Catch: IOException -> 0x02b9, TryCatch #0 {IOException -> 0x02b9, blocks: (B:3:0x000a, B:6:0x0014, B:8:0x0020, B:62:0x014e, B:9:0x0025, B:11:0x0031, B:12:0x0036, B:14:0x0042, B:15:0x0059, B:18:0x0065, B:20:0x006d, B:22:0x0075, B:25:0x007f, B:27:0x0087, B:30:0x0090, B:31:0x0095, B:33:0x009b, B:34:0x00a4, B:54:0x0108, B:56:0x0112, B:57:0x012c, B:53:0x00ea, B:58:0x0130, B:60:0x0136, B:61:0x013f, B:35:0x00c2, B:42:0x00d9, B:51:0x00e8, B:50:0x00e5), top: B:116:0x000a, inners: #2 }] */
    @WorkerThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static vl<m> xt(Context context, ZipInputStream zipInputStream, String str) {
        FileOutputStream fileOutputStream;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            m mVarJ = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().endsWith(".json")) {
                    mVarJ = j(new JsonReader(new InputStreamReader(zipInputStream)), (String) null, false).j();
                } else if (!name.endsWith(".png") && !name.endsWith(".webp") && !name.endsWith(".jpg") && !name.endsWith(".jpeg")) {
                    if (!name.endsWith(".ttf") && !name.endsWith(".otf")) {
                        zipInputStream.closeEntry();
                    } else if (name.contains("../")) {
                        zipInputStream.closeEntry();
                        nextEntry = zipInputStream.getNextEntry();
                    } else {
                        String[] strArrSplit = name.split(HXBridgeUtil.SPLIT_MARK);
                        String str2 = strArrSplit[strArrSplit.length - 1];
                        String str3 = str2.split("\\.")[0];
                        File file = new File(com.bytedance.sdk.openadsdk.api.plugin.xt.xt(context), str2);
                        new FileOutputStream(file);
                        try {
                            fileOutputStream = new FileOutputStream(file);
                        } catch (Throwable th) {
                            com.bytedance.adsdk.lottie.up.up.j("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th);
                            Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                            if (!file.delete()) {
                            }
                            map2.put(str3, typefaceCreateFromFile);
                            nextEntry = zipInputStream.getNextEntry();
                        }
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i = zipInputStream.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i);
                            }
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            Typeface typefaceCreateFromFile2 = Typeface.createFromFile(file);
                            if (!file.delete()) {
                                com.bytedance.adsdk.lottie.up.up.xt("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                            }
                            map2.put(str3, typefaceCreateFromFile2);
                        } finally {
                        }
                    }
                } else if (name.contains("../")) {
                    zipInputStream.closeEntry();
                    nextEntry = zipInputStream.getNextEntry();
                } else {
                    String[] strArrSplit2 = name.split(HXBridgeUtil.SPLIT_MARK);
                    map.put(strArrSplit2[strArrSplit2.length - 1], BitmapFactory.decodeStream(zipInputStream));
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (mVarJ == null) {
                return new vl<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                g gVarJ = j(mVarJ, (String) entry.getKey());
                if (gVarJ != null) {
                    gVarJ.j(com.bytedance.adsdk.lottie.up.g.j((Bitmap) entry.getValue(), gVarJ.j(), gVarJ.xt()));
                }
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                boolean z = false;
                for (com.bytedance.adsdk.lottie.model.cw cwVar : mVarJ.av().values()) {
                    if (cwVar.j().equals(entry2.getKey())) {
                        cwVar.j((Typeface) entry2.getValue());
                        z = true;
                    }
                }
                if (!z) {
                    com.bytedance.adsdk.lottie.up.up.xt("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
                }
            }
            if (map.isEmpty()) {
                Iterator<Map.Entry<String, g>> it = mVarJ.i().entrySet().iterator();
                while (it.hasNext()) {
                    g value = it.next().getValue();
                    if (value == null) {
                        return null;
                    }
                    String strVl = value.vl();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = 160;
                    if (strVl.startsWith("data:") && strVl.indexOf("base64,") > 0) {
                        try {
                            byte[] bArrDecode = Base64.decode(strVl.substring(strVl.indexOf(44) + 1), 0);
                            value.j(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options));
                        } catch (IllegalArgumentException e) {
                            com.bytedance.adsdk.lottie.up.up.j("data URL did not have correct base64 format.", e);
                            return null;
                        }
                    }
                }
            }
            for (Map.Entry<String, g> entry3 : mVarJ.i().entrySet()) {
                if (entry3.getValue().ws() == null) {
                    return new vl<>((Throwable) new IllegalStateException("There is no image for " + entry3.getValue().vl()));
                }
            }
            if (str != null) {
                com.bytedance.adsdk.lottie.model.up.j().j(str, mVarJ);
            }
            return new vl<>(mVarJ);
        } catch (IOException e2) {
            return new vl<>((Throwable) e2);
        }
    }

    public static jy<m> j(final InputStream inputStream, final String str) {
        return j(str, new Callable<vl<m>>() { // from class: com.bytedance.adsdk.lottie.ae.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public vl<m> call() throws Exception {
                return ae.xt(inputStream, str);
            }
        });
    }

    @WorkerThread
    private static vl<m> j(InputStream inputStream, String str, boolean z) {
        try {
            return j(new JsonReader(new InputStreamReader(inputStream)), str);
        } finally {
            if (z) {
                com.bytedance.adsdk.lottie.up.g.j(inputStream);
            }
        }
    }

    @WorkerThread
    public static vl<m> j(JsonReader jsonReader, String str) {
        return j(jsonReader, str, true);
    }

    private static vl<m> j(JsonReader jsonReader, String str, boolean z) {
        try {
            try {
                m mVarJ = v.j(jsonReader);
                com.bytedance.adsdk.lottie.model.up.j().j(str, mVarJ);
                vl<m> vlVar = new vl<>(mVarJ);
                if (z) {
                    j(jsonReader);
                }
                return vlVar;
            } catch (Exception e) {
                vl<m> vlVar2 = new vl<>(e);
                if (z) {
                    j(jsonReader);
                }
                return vlVar2;
            }
        } catch (Throwable th) {
            if (z) {
                j(jsonReader);
            }
            throw th;
        }
    }

    public static void j(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    @WorkerThread
    public static vl<m> j(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return xt(context, zipInputStream, str);
        } finally {
            com.bytedance.adsdk.lottie.up.g.j(zipInputStream);
        }
    }

    private static g j(m mVar, String str) {
        for (g gVar : mVar.i().values()) {
            if (gVar.vl().equals(str)) {
                return gVar;
            }
        }
        return null;
    }

    private static jy<m> j(final String str, Callable<vl<m>> callable) {
        final m mVarJ = str == null ? null : com.bytedance.adsdk.lottie.model.up.j().j(str);
        if (mVarJ != null) {
            return new jy<>(new Callable<vl<m>>() { // from class: com.bytedance.adsdk.lottie.ae.7
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public vl<m> call() throws Exception {
                    return new vl<>(mVarJ);
                }
            });
        }
        if (str != null) {
            Map<String, jy<m>> map = j;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        jy<m> jyVar = new jy<>(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            jyVar.j(new oq<m>() { // from class: com.bytedance.adsdk.lottie.ae.2
                @Override // com.bytedance.adsdk.lottie.oq
                public void j(m mVar) {
                    ae.j.remove(str);
                    atomicBoolean.set(true);
                    if (ae.j.size() == 0) {
                        ae.xt(true);
                    }
                }
            });
            jyVar.cw(new oq<Throwable>() { // from class: com.bytedance.adsdk.lottie.ae.3
                @Override // com.bytedance.adsdk.lottie.oq
                public void j(Throwable th) {
                    ae.j.remove(str);
                    atomicBoolean.set(true);
                    if (ae.j.size() == 0) {
                        ae.xt(true);
                    }
                }
            });
            if (!atomicBoolean.get()) {
                Map<String, jy<m>> map2 = j;
                map2.put(str, jyVar);
                if (map2.size() == 1) {
                    xt(false);
                }
            }
        }
        return jyVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void xt(boolean z) {
        ArrayList arrayList = new ArrayList(xt);
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList.get(i);
        }
    }
}
