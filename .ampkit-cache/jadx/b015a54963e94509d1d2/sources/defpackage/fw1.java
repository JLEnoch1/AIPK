package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.location.LocationRequestCompat;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.huawei.hms.framework.common.ContainerUtils;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.umeng.analytics.pro.bx;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class fw1 {
    private static final String d = "fw1";
    private static final Uri e = MediaStore.Files.getContentUri("external");
    private static final String[] f = {bx.d, "_data", "mime_type", MediaFormat.KEY_WIDTH, MediaFormat.KEY_HEIGHT, "duration", "_size", "bucket_display_name", "_display_name", "bucket_id"};
    private static final String[] g = {String.valueOf(1), String.valueOf(3)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f21383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f21384b = md3.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PictureSelectionConfig f21385c = PictureSelectionConfig.c();

    public fw1(Context context) {
        this.f21383a = context.getApplicationContext();
    }

    private String b(long j, long j2) {
        int i = this.f21385c.v;
        long jMin = i == 0 ? LocationRequestCompat.PASSIVE_INTERVAL : i;
        if (j != 0) {
            jMin = Math.min(jMin, j);
        }
        Locale locale = Locale.CHINA;
        Object[] objArr = new Object[3];
        objArr[0] = Long.valueOf(Math.max(j2, this.f21385c.w));
        objArr[1] = Math.max(j2, (long) this.f21385c.w) == 0 ? "" : ContainerUtils.KEY_VALUE_DELIMITER;
        objArr[2] = Long.valueOf(jMin);
        return String.format(locale, "%d <%s duration and duration <= %d", objArr);
    }

    private LocalMediaFolder c(String str, String str2, List<LocalMediaFolder> list) {
        if (!this.f21385c.g1) {
            for (LocalMediaFolder localMediaFolder : list) {
                String strH = localMediaFolder.h();
                if (!TextUtils.isEmpty(strH) && strH.equals(str2)) {
                    return localMediaFolder;
                }
            }
            LocalMediaFolder localMediaFolder2 = new LocalMediaFolder();
            localMediaFolder2.x(str2);
            localMediaFolder2.u(str);
            list.add(localMediaFolder2);
            return localMediaFolder2;
        }
        File parentFile = new File(str).getParentFile();
        for (LocalMediaFolder localMediaFolder3 : list) {
            String strH2 = localMediaFolder3.h();
            if (!TextUtils.isEmpty(strH2) && parentFile != null && strH2.equals(parentFile.getName())) {
                return localMediaFolder3;
            }
        }
        LocalMediaFolder localMediaFolder4 = new LocalMediaFolder();
        localMediaFolder4.x(parentFile != null ? parentFile.getName() : "");
        localMediaFolder4.u(str);
        list.add(localMediaFolder4);
        return localMediaFolder4;
    }

    private String d(long j) {
        return e.buildUpon().appendPath(h64.e(Long.valueOf(j))).build().toString();
    }

    private String e() {
        PictureSelectionConfig pictureSelectionConfig = this.f21385c;
        int i = pictureSelectionConfig.f13110a;
        if (i == 0) {
            return g(b(0L, 0L), this.f21385c.Q);
        }
        if (i == 1) {
            if (TextUtils.isEmpty(pictureSelectionConfig.i)) {
                return this.f21385c.Q ? "media_type=? AND _size>0" : "media_type=? AND _size>0 AND mime_type!='image/gif'";
            }
            return "media_type=? AND _size>0 AND mime_type='" + this.f21385c.i + "'";
        }
        if (i == 2) {
            if (TextUtils.isEmpty(pictureSelectionConfig.i)) {
                return h();
            }
            return "media_type=? AND _size>0 AND mime_type='" + this.f21385c.i + "'";
        }
        if (i != 3) {
            return null;
        }
        if (TextUtils.isEmpty(pictureSelectionConfig.i)) {
            return i(b(0L, 500L));
        }
        return "media_type=? AND _size>0 AND mime_type='" + this.f21385c.i + "'";
    }

    private String[] f() {
        int i = this.f21385c.f13110a;
        if (i == 0) {
            return g;
        }
        if (i == 1) {
            return j(1);
        }
        if (i == 2) {
            return j(3);
        }
        if (i != 3) {
            return null;
        }
        return j(2);
    }

    private static String g(String str, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("(media_type=?");
        sb.append(z ? "" : " AND mime_type!='image/gif'");
        sb.append(" OR ");
        sb.append("media_type=? AND ");
        sb.append(str);
        sb.append(") AND ");
        sb.append("_size");
        sb.append(">0");
        return sb.toString();
    }

    private static String h() {
        return "media_type=? AND _size>0";
    }

    private static String i(String str) {
        return "media_type=? AND _size>0 AND " + str;
    }

    private static String[] j(int i) {
        return new String[]{String.valueOf(i)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int k(LocalMediaFolder localMediaFolder, LocalMediaFolder localMediaFolder2) {
        if (localMediaFolder.d() == null || localMediaFolder2.d() == null) {
            return 0;
        }
        return Integer.compare(localMediaFolder2.f(), localMediaFolder.f());
    }

    private void m(List<LocalMediaFolder> list) {
        Collections.sort(list, new Comparator() { // from class: ew1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return fw1.k((LocalMediaFolder) obj, (LocalMediaFolder) obj2);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01b8 A[EDGE_INSN: B:100:0x01b8->B:65:0x01b8 BREAK  A[LOOP:0: B:7:0x0080->B:73:0x0204], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0151 A[Catch: all -> 0x0221, Exception -> 0x0223, TryCatch #1 {Exception -> 0x0223, blocks: (B:4:0x001d, B:6:0x0032, B:7:0x0080, B:9:0x0092, B:11:0x0099, B:13:0x00a3, B:14:0x00a7, B:16:0x00b5, B:18:0x00bb, B:20:0x00c4, B:22:0x00ca, B:63:0x01b2, B:65:0x01b8, B:67:0x01be, B:69:0x01dc, B:71:0x01ed, B:70:0x01e5, B:26:0x00d2, B:28:0x00d8, B:33:0x00f2, B:35:0x00f8, B:38:0x0103, B:40:0x0131, B:43:0x013b, B:45:0x0141, B:47:0x014b, B:50:0x0151, B:52:0x0155, B:62:0x016b, B:19:0x00c0), top: B:98:0x001d, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0204 A[LOOP:0: B:7:0x0080->B:73:0x0204, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<LocalMediaFolder> l() {
        String strA;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        LocalMediaFolder localMediaFolder;
        ContentResolver contentResolver = this.f21383a.getContentResolver();
        Uri uri = e;
        String[] strArr = f;
        Cursor cursorQuery = contentResolver.query(uri, strArr, e(), f(), "_id DESC");
        try {
            if (cursorQuery == null) {
                if (cursorQuery == null || cursorQuery.isClosed()) {
                    return null;
                }
                cursorQuery.close();
                return null;
            }
            try {
                ArrayList arrayList = new ArrayList();
                LocalMediaFolder localMediaFolder2 = new LocalMediaFolder();
                ArrayList arrayList2 = new ArrayList();
                if (cursorQuery.getCount() > 0) {
                    int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow(strArr[0]);
                    int columnIndexOrThrow2 = cursorQuery.getColumnIndexOrThrow(strArr[1]);
                    int columnIndexOrThrow3 = cursorQuery.getColumnIndexOrThrow(strArr[2]);
                    int columnIndexOrThrow4 = cursorQuery.getColumnIndexOrThrow(strArr[3]);
                    int columnIndexOrThrow5 = cursorQuery.getColumnIndexOrThrow(strArr[4]);
                    int columnIndexOrThrow6 = cursorQuery.getColumnIndexOrThrow(strArr[5]);
                    int columnIndexOrThrow7 = cursorQuery.getColumnIndexOrThrow(strArr[6]);
                    int columnIndexOrThrow8 = cursorQuery.getColumnIndexOrThrow(strArr[7]);
                    int columnIndexOrThrow9 = cursorQuery.getColumnIndexOrThrow(strArr[8]);
                    int columnIndexOrThrow10 = cursorQuery.getColumnIndexOrThrow(strArr[9]);
                    cursorQuery.moveToFirst();
                    int i7 = columnIndexOrThrow2;
                    while (true) {
                        long j = cursorQuery.getLong(columnIndexOrThrow);
                        int i8 = columnIndexOrThrow;
                        int i9 = i7;
                        String string = cursorQuery.getString(i9);
                        i7 = i9;
                        String strD = this.f21384b ? d(j) : string;
                        String string2 = cursorQuery.getString(columnIndexOrThrow3);
                        if (TextUtils.isEmpty(string2)) {
                            string2 = jv2.r();
                        }
                        LocalMediaFolder localMediaFolder3 = localMediaFolder2;
                        int i10 = columnIndexOrThrow3;
                        String str = string2;
                        if (str.endsWith("image/*")) {
                            strA = jv2.e(strD) ? jv2.a(string) : jv2.a(strD);
                            if (this.f21385c.Q || !jv2.f(strA)) {
                            }
                            i3 = columnIndexOrThrow10;
                            i4 = columnIndexOrThrow8;
                            i = columnIndexOrThrow4;
                            i2 = columnIndexOrThrow5;
                            i5 = columnIndexOrThrow6;
                            i6 = columnIndexOrThrow7;
                            localMediaFolder = localMediaFolder3;
                            if (!cursorQuery.moveToNext()) {
                                break;
                            }
                            localMediaFolder2 = localMediaFolder;
                            columnIndexOrThrow = i8;
                            columnIndexOrThrow3 = i10;
                            columnIndexOrThrow4 = i;
                            columnIndexOrThrow5 = i2;
                            columnIndexOrThrow10 = i3;
                            columnIndexOrThrow8 = i4;
                            columnIndexOrThrow6 = i5;
                            columnIndexOrThrow7 = i6;
                        } else {
                            strA = str;
                        }
                        if ((this.f21385c.R || !strA.startsWith(jv2.t())) && (this.f21385c.S || !strA.startsWith(jv2.p()))) {
                            int i11 = cursorQuery.getInt(columnIndexOrThrow4);
                            int i12 = cursorQuery.getInt(columnIndexOrThrow5);
                            long j2 = cursorQuery.getLong(columnIndexOrThrow6);
                            i = columnIndexOrThrow4;
                            long j3 = cursorQuery.getLong(columnIndexOrThrow7);
                            i2 = columnIndexOrThrow5;
                            String string3 = cursorQuery.getString(columnIndexOrThrow8);
                            String string4 = cursorQuery.getString(columnIndexOrThrow9);
                            long j4 = cursorQuery.getLong(columnIndexOrThrow10);
                            i3 = columnIndexOrThrow10;
                            float f2 = this.f21385c.G;
                            i4 = columnIndexOrThrow8;
                            if (f2 <= 0.0f || j3 <= f2 * 1048576.0f) {
                                if (jv2.j(strA)) {
                                    PictureSelectionConfig pictureSelectionConfig = this.f21385c;
                                    int i13 = pictureSelectionConfig.w;
                                    i5 = columnIndexOrThrow6;
                                    i6 = columnIndexOrThrow7;
                                    if (i13 <= 0) {
                                        int i14 = pictureSelectionConfig.v;
                                        if ((i14 > 0 && j2 > i14) || j2 == 0 || j3 <= 0) {
                                            localMediaFolder = localMediaFolder3;
                                            if (!cursorQuery.moveToNext()) {
                                            }
                                        }
                                    } else {
                                        if (j2 >= i13) {
                                        }
                                        localMediaFolder = localMediaFolder3;
                                        if (!cursorQuery.moveToNext()) {
                                        }
                                    }
                                } else {
                                    i5 = columnIndexOrThrow6;
                                    i6 = columnIndexOrThrow7;
                                }
                                LocalMedia localMedia = new LocalMedia(j, strD, string, string4, string3, j2, this.f21385c.f13110a, strA, i11, i12, j3, j4);
                                LocalMediaFolder localMediaFolderC = c(strD, string3, arrayList);
                                localMediaFolderC.o(localMedia.b());
                                localMediaFolderC.d().add(localMedia);
                                localMediaFolderC.w(localMediaFolderC.f() + 1);
                                localMediaFolderC.o(localMedia.b());
                                arrayList2.add(localMedia);
                                localMediaFolder = localMediaFolder3;
                                localMediaFolder.w(localMediaFolder3.f() + 1);
                                if (!cursorQuery.moveToNext()) {
                                }
                            }
                        } else {
                            i3 = columnIndexOrThrow10;
                            i4 = columnIndexOrThrow8;
                            i = columnIndexOrThrow4;
                            i2 = columnIndexOrThrow5;
                        }
                        i5 = columnIndexOrThrow6;
                        i6 = columnIndexOrThrow7;
                        localMediaFolder = localMediaFolder3;
                        if (!cursorQuery.moveToNext()) {
                        }
                    }
                    if (arrayList2.size() > 0) {
                        m(arrayList);
                        arrayList.add(0, localMediaFolder);
                        localMediaFolder.u(arrayList2.get(0).o());
                        localMediaFolder.x(this.f21385c.f13110a == jv2.o() ? this.f21383a.getString(R.string.picture_all_audio) : this.f21383a.getString(R.string.picture_camera_roll));
                        localMediaFolder.o(-1L);
                        localMediaFolder.y(this.f21385c.f13110a);
                        localMediaFolder.p(true);
                        localMediaFolder.t(arrayList2);
                    }
                }
                if (!cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
                return arrayList;
            } catch (Exception e2) {
                e2.printStackTrace();
                Log.i(d, "loadAllMedia Data Error: " + e2.getMessage());
                if (cursorQuery.isClosed()) {
                    return null;
                }
                cursorQuery.close();
                return null;
            }
        } catch (Throwable th) {
            if (!cursorQuery.isClosed()) {
                cursorQuery.close();
            }
            throw th;
        }
    }
}
