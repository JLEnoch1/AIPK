package com.bytedance.sdk.openadsdk.api.plugin;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

/* JADX INFO: loaded from: classes3.dex */
public class j extends ContextWrapper {
    private File ae;
    private File cw;
    private final Object j;
    private File m;
    private File r;
    private File tl;
    private File up;
    private File xt;

    public j(Context context) {
        super(context);
        this.j = new Object();
    }

    private String j(String str) {
        return j() + HXBridgeUtil.UNDERLINE_STR + str;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public String[] databaseList() {
        if (j() == null) {
            return super.databaseList();
        }
        String[] strArrDatabaseList = super.databaseList();
        int length = strArrDatabaseList.length;
        boolean[] zArr = new boolean[length];
        int i = 0;
        for (int i2 = 0; i2 < strArrDatabaseList.length; i2++) {
            if (strArrDatabaseList[i2].startsWith(j())) {
                zArr[i2] = true;
                i++;
            } else {
                zArr[i2] = false;
            }
        }
        String[] strArr = new String[i];
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            if (zArr[i4]) {
                strArr[i3] = strArrDatabaseList[i4];
                i3++;
            }
        }
        return strArr;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean deleteDatabase(String str) {
        return j() == null ? super.deleteDatabase(str) : super.deleteDatabase(j(str));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean deleteFile(String str) {
        return j(getFilesDir(), str).delete();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean deleteSharedPreferences(String str) {
        return j() == null ? super.deleteSharedPreferences(str) : super.deleteSharedPreferences(j(str));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getCacheDir() {
        File fileJ;
        if (j() == null) {
            return super.getCacheDir();
        }
        synchronized (this.j) {
            if (this.m == null) {
                this.m = new File(super.getCacheDir(), j());
            }
            fileJ = j(this.m);
        }
        return fileJ;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getCodeCacheDir() {
        File fileJ;
        if (j() == null) {
            return super.getCodeCacheDir();
        }
        synchronized (this.j) {
            if (this.ae == null) {
                this.ae = new File(super.getCodeCacheDir(), j());
            }
            fileJ = j(this.ae);
        }
        return fileJ;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getDataDir() {
        File fileJ;
        if (j() == null) {
            return super.getDataDir();
        }
        synchronized (this.j) {
            if (this.xt == null) {
                this.xt = new File(xt(), j());
            }
            fileJ = j(this.xt);
        }
        return fileJ;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getDatabasePath(String str) {
        return j() == null ? super.getDatabasePath(str) : super.getDatabasePath(j(str));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getDir(String str, int i) {
        return (i != 0 || j() == null) ? super.getDir(str, i) : j(new File(super.getDir(str, i), j()));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getExternalCacheDir() {
        File fileJ;
        if (j() == null) {
            return super.getExternalCacheDir();
        }
        synchronized (this.j) {
            if (this.tl == null) {
                this.tl = new File(super.getExternalCacheDir(), j());
            }
            fileJ = j(this.tl);
        }
        return fileJ;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File[] getExternalCacheDirs() {
        if (j() == null) {
            return super.getExternalCacheDirs();
        }
        File[] externalCacheDirs = super.getExternalCacheDirs();
        File[] fileArr = new File[externalCacheDirs.length];
        for (int i = 0; i < externalCacheDirs.length; i++) {
            fileArr[i] = j(new File(externalCacheDirs[i], j()));
        }
        return fileArr;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getExternalFilesDir(String str) {
        return j() == null ? super.getExternalFilesDir(str) : j(new File(super.getExternalFilesDir(str), j()));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File[] getExternalFilesDirs(String str) {
        if (j() == null) {
            return super.getExternalFilesDirs(str);
        }
        File[] externalFilesDirs = super.getExternalFilesDirs(str);
        File[] fileArr = new File[externalFilesDirs.length];
        for (int i = 0; i < externalFilesDirs.length; i++) {
            fileArr[i] = j(new File(externalFilesDirs[i], j()));
        }
        return fileArr;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File[] getExternalMediaDirs() {
        if (j() == null) {
            return super.getExternalMediaDirs();
        }
        File[] externalMediaDirs = super.getExternalMediaDirs();
        File[] fileArr = new File[externalMediaDirs.length];
        for (int i = 0; i < externalMediaDirs.length; i++) {
            fileArr[i] = j(new File(externalMediaDirs[i], j()));
        }
        return fileArr;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getFilesDir() {
        File fileJ;
        if (j() == null) {
            return super.getFilesDir();
        }
        synchronized (this.j) {
            if (this.cw == null) {
                this.cw = new File(super.getFilesDir(), j());
            }
            fileJ = j(this.cw);
        }
        return fileJ;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getNoBackupFilesDir() {
        File fileJ;
        if (j() == null) {
            return super.getNoBackupFilesDir();
        }
        synchronized (this.j) {
            if (this.r == null) {
                this.r = new File(super.getNoBackupFilesDir(), j());
            }
            fileJ = j(this.r);
        }
        return fileJ;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getObbDir() {
        File fileJ;
        if (j() == null) {
            return super.getObbDir();
        }
        synchronized (this.j) {
            if (this.up == null) {
                this.up = new File(super.getObbDir(), j());
            }
            fileJ = j(this.up);
        }
        return fileJ;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File[] getObbDirs() {
        if (j() == null) {
            return super.getObbDirs();
        }
        File[] obbDirs = super.getObbDirs();
        File[] fileArr = new File[obbDirs.length];
        for (int i = 0; i < obbDirs.length; i++) {
            fileArr[i] = j(new File(obbDirs[i], j()));
        }
        return fileArr;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public SharedPreferences getSharedPreferences(String str, int i) {
        return (i != 0 || j() == null) ? super.getSharedPreferences(str, i) : super.getSharedPreferences(j(str), i);
    }

    protected String j() {
        return "pangle_com.byted.pangle";
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public boolean moveDatabaseFrom(Context context, String str) {
        if (j() == null) {
            return super.moveDatabaseFrom(context, str);
        }
        throw new UnsupportedOperationException("Calling moveDatabaseFrom in plugins is not supported.");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public FileInputStream openFileInput(String str) throws FileNotFoundException {
        return j() == null ? super.openFileInput(str) : new FileInputStream(j(getFilesDir(), str));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public FileOutputStream openFileOutput(String str, int i) throws FileNotFoundException {
        return (i != 0 || j() == null) ? super.openFileOutput(str, i) : new FileOutputStream(j(getFilesDir(), str), false);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public SQLiteDatabase openOrCreateDatabase(String str, int i, SQLiteDatabase.CursorFactory cursorFactory) {
        return (i != 0 || j() == null) ? super.openOrCreateDatabase(str, i, cursorFactory) : super.openOrCreateDatabase(j(str), i, cursorFactory);
    }

    public File xt() {
        return super.getFilesDir().getParentFile();
    }

    private static File j(File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    private static File j(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        throw new IllegalArgumentException("File " + str + " contains a path separator");
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public SQLiteDatabase openOrCreateDatabase(String str, int i, SQLiteDatabase.CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
        if (i == 0 && j() != null) {
            return super.openOrCreateDatabase(j(str), i, cursorFactory, databaseErrorHandler);
        }
        return super.openOrCreateDatabase(str, i, cursorFactory, databaseErrorHandler);
    }
}
