package defpackage;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.storage.StorageManager;
import android.provider.DocumentsContract;
import android.util.Log;
import android.webkit.MimeTypeMap;
import androidx.annotation.Nullable;
import com.baidu.platform.comapi.basestruct.ComplexPt;
import com.litepal_n.parser.LitePalParser;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.pv0;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public class lw0 {
    public static boolean a(Context context) {
        try {
            File[] fileArrListFiles = new File(context.getCacheDir() + "/file_picker/").listFiles();
            if (fileArrListFiles == null) {
                return true;
            }
            for (File file : fileArrListFiles) {
                file.delete();
            }
            return true;
        } catch (Exception e) {
            Log.e("FilePickerUtils", "There was an error while clearing cached files: " + e.toString());
            return false;
        }
    }

    @TargetApi(21)
    private static String b(Uri uri) {
        String str;
        String[] strArrSplit = DocumentsContract.getTreeDocumentId(uri).split(Constants.COLON_SEPARATOR);
        return (strArrSplit.length < 2 || (str = strArrSplit[1]) == null) ? File.separator : str;
    }

    public static String c(Uri uri, Context context) {
        String string = null;
        try {
            if (uri.getScheme().equals("content")) {
                Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            string = cursorQuery.getString(cursorQuery.getColumnIndex("_display_name"));
                        }
                    } finally {
                        cursorQuery.close();
                    }
                }
            }
            if (string != null) {
                return string;
            }
            String path = uri.getPath();
            int iLastIndexOf = path.lastIndexOf(47);
            return iLastIndexOf != -1 ? path.substring(iLastIndexOf + 1) : path;
        } catch (Exception e) {
            Log.e("FilePickerUtils", "Failed to handle file name: " + e.toString());
            return null;
        }
    }

    @Nullable
    public static String d(@Nullable Uri uri, Context context) {
        if (uri == null) {
            return null;
        }
        String strG = g(f(uri), context);
        new pv0.a();
        if (strG == null) {
            return File.separator;
        }
        String str = File.separator;
        if (strG.endsWith(str)) {
            strG = strG.substring(0, strG.length() - 1);
        }
        String strB = b(uri);
        if (strB.endsWith(str)) {
            strB = strB.substring(0, strB.length() - 1);
        }
        if (strB.length() <= 0) {
            return strG;
        }
        if (strB.startsWith(str)) {
            return strG + strB;
        }
        return strG + str + strB;
    }

    public static String[] e(ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(arrayList.get(i));
            if (mimeTypeFromExtension == null) {
                Log.w("FilePickerUtils", "Custom file type " + arrayList.get(i) + " is unsupported and will be ignored.");
            } else {
                arrayList2.add(mimeTypeFromExtension);
            }
        }
        Log.d("FilePickerUtils", "Allowed file extensions mimes: " + arrayList2);
        return (String[]) arrayList2.toArray(new String[0]);
    }

    @TargetApi(21)
    private static String f(Uri uri) {
        String[] strArrSplit = DocumentsContract.getTreeDocumentId(uri).split(Constants.COLON_SEPARATOR);
        if (strArrSplit.length > 0) {
            return strArrSplit[0];
        }
        return null;
    }

    @SuppressLint({"ObsoleteSdkInt"})
    private static String g(String str, Context context) {
        try {
            StorageManager storageManager = (StorageManager) context.getSystemService(LitePalParser.NODE_STORAGE);
            Class<?> cls = Class.forName("android.os.storage.StorageVolume");
            Method method = storageManager.getClass().getMethod("getVolumeList", new Class[0]);
            Method method2 = cls.getMethod("getUuid", new Class[0]);
            Method method3 = cls.getMethod("getPath", new Class[0]);
            Method method4 = cls.getMethod("isPrimary", new Class[0]);
            Object objInvoke = method.invoke(storageManager, new Object[0]);
            int length = Array.getLength(objInvoke);
            for (int i = 0; i < length; i++) {
                Object obj = Array.get(objInvoke, i);
                String str2 = (String) method2.invoke(obj, new Object[0]);
                if (((Boolean) method4.invoke(obj, new Object[0])).booleanValue() && "primary".equals(str)) {
                    return (String) method3.invoke(obj, new Object[0]);
                }
                if (str2 != null && str2.equals(str)) {
                    return (String) method3.invoke(obj, new Object[0]);
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public static pv0 h(Context context, Uri uri, boolean z) {
        FileOutputStream fileOutputStream;
        Log.i("FilePickerUtils", "Caching from URI: " + uri.toString());
        pv0.a aVar = new pv0.a();
        String strC = c(uri, context);
        StringBuilder sb = new StringBuilder();
        sb.append(context.getCacheDir().getAbsolutePath());
        sb.append("/file_picker/");
        sb.append(strC != null ? strC : Integer.valueOf(new Random().nextInt(ComplexPt.TEN_THOUSAND)));
        String string = sb.toString();
        File file = new File(string);
        if (file.exists() && z) {
            int length = (int) file.length();
            byte[] bArr = new byte[length];
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                bufferedInputStream.read(bArr, 0, length);
                bufferedInputStream.close();
            } catch (FileNotFoundException e) {
                Log.e("FilePickerUtils", "File not found: " + e.getMessage(), null);
            } catch (IOException e2) {
                Log.e("FilePickerUtils", "Failed to close file streams: " + e2.getMessage(), null);
            }
            aVar.b(bArr);
        } else {
            file.getParentFile().mkdirs();
            try {
                fileOutputStream = new FileOutputStream(string);
            } catch (Exception e3) {
                e = e3;
                fileOutputStream = null;
            }
            try {
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                    InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                    byte[] bArr2 = new byte[8192];
                    while (true) {
                        int i = inputStreamOpenInputStream.read(bArr2);
                        if (i < 0) {
                            break;
                        }
                        bufferedOutputStream.write(bArr2, 0, i);
                    }
                    if (z) {
                        try {
                            byte[] bArr3 = new byte[(int) file.length()];
                            FileInputStream fileInputStream = new FileInputStream(file);
                            fileInputStream.read(bArr3);
                            fileInputStream.close();
                            aVar.b(bArr3);
                        } catch (Exception e4) {
                            Log.e("FilePickerUtils", "Failed to load bytes into memory with error " + e4.toString() + ". Probably the file is too big to fit device memory. Bytes won't be added to the file this time.");
                        }
                    }
                    bufferedOutputStream.flush();
                } finally {
                    fileOutputStream.getFD().sync();
                }
            } catch (Exception e5) {
                e = e5;
                try {
                    fileOutputStream.close();
                    Log.e("FilePickerUtils", "Failed to retrieve path: " + e.getMessage(), null);
                    return null;
                } catch (IOException | NullPointerException unused) {
                    Log.e("FilePickerUtils", "Failed to close file streams: " + e.getMessage(), null);
                    return null;
                }
            }
        }
        Log.d("FilePickerUtils", "File loaded and cached at:" + string);
        aVar.d(string).c(strC).e(Integer.parseInt(String.valueOf(file.length())));
        return aVar.a();
    }
}
