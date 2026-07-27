package xyz.adscope.common.cache;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import xyz.adscope.common.cache.model.CacheModel;
import xyz.adscope.common.db.DataBaseManager;
import xyz.adscope.common.imageloader.StorageUtils;
import xyz.adscope.common.tool.security.MD5Util;

/* JADX INFO: loaded from: classes6.dex */
public class CacheManager {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f27937c = "image_cache" + File.separator;
    private static CacheManager d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DataBaseManager f27938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f27939b;

    public CacheManager(Context context) {
        this.f27939b = context;
        DataBaseManager dataBaseManager = new DataBaseManager(context);
        this.f27938a = dataBaseManager;
        dataBaseManager.setTableNameAndModel("cache_image_video_table", CacheModel.class);
        File filesCacheDirectory = StorageUtils.getFilesCacheDirectory(context, f27937c);
        if (filesCacheDirectory.exists()) {
            return;
        }
        filesCacheDirectory.mkdirs();
    }

    private long a(File file) {
        File[] fileArrListFiles;
        long length = 0;
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                length += file2.length();
            }
        }
        return length;
    }

    private List<CacheModel> b() {
        DataBaseManager dataBaseManager = this.f27938a;
        if (dataBaseManager != null) {
            List listQuery = dataBaseManager.query(null);
            int size = (listQuery == null || listQuery.size() <= 0) ? 0 : listQuery.size() / 2;
            List<CacheModel> listQuery2 = this.f27938a.query("lastUsedTime", size + "");
            if (listQuery2 != null && listQuery2.size() > 0) {
                return listQuery2;
            }
        }
        return null;
    }

    private String c() {
        return f27937c + "no_delete";
    }

    public static CacheManager getInstance(Context context) {
        if (d == null) {
            synchronized (CacheManager.class) {
                if (d == null) {
                    d = new CacheManager(context);
                }
            }
        }
        return d;
    }

    public Bitmap getBitmapByFileName(String str, boolean z) {
        if (z && this.f27938a != null) {
            HashMap map = new HashMap();
            map.put("fileName", MD5Util.md5(str));
            ContentValues contentValues = new ContentValues();
            contentValues.put("lastUsedTime", Long.valueOf(System.currentTimeMillis()));
            this.f27938a.update((Object) map, contentValues);
        }
        File fileA = a(z, MD5Util.md5(str));
        if (!fileA.exists() || fileA.length() <= 0) {
            return null;
        }
        return BitmapFactory.decodeFile(fileA.getAbsolutePath());
    }

    public void performCacheCleanup() {
        List<CacheModel> listB;
        if (a(StorageUtils.getFilesCacheDirectory(this.f27939b, a())) <= 209715200 || (listB = b()) == null || listB.size() <= 0) {
            return;
        }
        Iterator<CacheModel> it = listB.iterator();
        while (it.hasNext()) {
            a(it.next().getFileName());
        }
    }

    public void saveImage(String str, Bitmap bitmap, boolean z) {
        File fileA = a(z, MD5Util.md5(str));
        try {
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, new FileOutputStream(fileA));
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (z) {
            CacheModel cacheModel = new CacheModel();
            cacheModel.setFileSize(fileA.length());
            cacheModel.setFileName(MD5Util.md5(str));
            cacheModel.setCanDelete(!z ? 1 : 0);
            cacheModel.setLastUsedTime(System.currentTimeMillis());
            DataBaseManager dataBaseManager = this.f27938a;
            if (dataBaseManager != null) {
                dataBaseManager.insert(cacheModel);
            }
        }
    }

    private void a(String str) {
        File fileA = a(true, str);
        if (fileA.exists()) {
            fileA.delete();
        }
        HashMap map = new HashMap();
        map.put("fileName", str);
        DataBaseManager dataBaseManager = this.f27938a;
        if (dataBaseManager != null) {
            dataBaseManager.delete(map);
        }
    }

    private File a(boolean z, String str) {
        File filesCacheDirectory = StorageUtils.getFilesCacheDirectory(this.f27939b, z ? a() : c());
        if (!filesCacheDirectory.exists()) {
            filesCacheDirectory.mkdirs();
        }
        return new File(filesCacheDirectory.getPath(), str);
    }

    private String a() {
        return f27937c + "can_delete";
    }
}
