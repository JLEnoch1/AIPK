package com.bun.miitmdid.core;

import android.content.Context;
import androidx.annotation.Keep;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class JLibrary {

    @Keep
    public static String ASSET = "assets/";

    @Keep
    public static String SeriailizationString = "stub_liu_0_dex_so:A3AEECD8@com/jdog;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;;";
    public static final String TAG = "JLibrary";

    @Keep
    public static ClassLoader classLoader = null;

    @Keep
    public static Context context = null;

    @Keep
    public static String o00o0a0odod = null;

    @Keep
    public static String o00o0a0odou = null;

    @Keep
    public static String xdata = ".00000000000";

    @Keep
    public static String ydata = ".11111111111";

    @Keep
    enum ReturnStatus {
        RETURN_OK,
        RETURN_ERR;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static ReturnStatus[] valuesCustom() {
            ReturnStatus[] returnStatusArrValuesCustom = values();
            int length = returnStatusArrValuesCustom.length;
            ReturnStatus[] returnStatusArr = new ReturnStatus[length];
            System.arraycopy(returnStatusArrValuesCustom, 0, returnStatusArr, 0, length);
            return returnStatusArr;
        }
    }

    @Keep
    public static ReturnStatus InitEntry(Context context2) {
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (context2 == null) {
            throw new ExceptionInInitializerError("pass InitEntry arg(context) is null");
        }
        context = context2;
        classLoader = JLibrary.class.getClassLoader();
        String str = SeriailizationString;
        System.loadLibrary(str.substring(str.lastIndexOf(58) + 1, SeriailizationString.indexOf(64)));
        return ReturnStatus.RETURN_OK;
    }

    @Keep
    public static ByteBuffer ReadByteBuffer(String str) {
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(fileInputStream.available());
            for (int i = 0; i < fileInputStream.available(); i += fileInputStream.read(byteBufferAllocate.array(), i, fileInputStream.available() - i)) {
            }
            fileInputStream.close();
            return byteBufferAllocate;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Keep
    public static Object[] o0o0o0o0o0(Object obj, String str, String str2, List<IOException> list) throws IllegalAccessException, NoSuchMethodException, IllegalArgumentException, InvocationTargetException {
        String[] strArrSplit = str.split(";");
        ArrayList arrayList = new ArrayList();
        for (String str3 : strArrSplit) {
            arrayList.add(ReadByteBuffer(str3));
        }
        return (Object[]) o0o0o0o0o0o0(obj, str2, ByteBuffer[].class, List.class).invoke(obj, arrayList.toArray(new ByteBuffer[arrayList.size()]), list);
    }

    @Keep
    private static Method o0o0o0o0o0o0(Object obj, String str, Class<?>... clsArr) throws NoSuchMethodException {
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Method declaredMethod = superclass.getDeclaredMethod(str, clsArr);
                if (!declaredMethod.isAccessible()) {
                    declaredMethod.setAccessible(true);
                }
                return declaredMethod;
            } catch (NoSuchMethodException unused) {
            }
        }
        throw new NoSuchMethodException("Method " + str + " with parameters " + Arrays.asList(clsArr) + " not found in " + obj.getClass());
    }

    @Keep
    public static void o0oo0o0(Context context2, String str) throws Exception {
        try {
            InputStream inputStreamOpen = context2.getAssets().open(str);
            o00o0a0odod = Utils.getXdataDir(context2, "");
            o00o0a0odou = Utils.getYdataDir(context2, "");
            File file = new File(o00o0a0odod);
            File file2 = new File(o00o0a0odou);
            if (!file.exists()) {
                file.mkdir();
                file2.mkdir();
            }
            if (!Utils.update(context2)) {
                if (new File(String.valueOf(o00o0a0odod) + str).exists()) {
                    return;
                }
            }
            Utils.x0xooXdata(inputStreamOpen, String.valueOf(o00o0a0odod) + str, context2);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
