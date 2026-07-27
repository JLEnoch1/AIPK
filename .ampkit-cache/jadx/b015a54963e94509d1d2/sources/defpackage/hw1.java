package defpackage;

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
import com.luck.picture.lib.thread.PictureThreadUtils;
import com.umeng.analytics.pro.bx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class hw1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f22012c = "hw1";
    private static final Uri d = MediaStore.Files.getContentUri("external");
    private static final String[] e = {String.valueOf(1), String.valueOf(3)};
    private static final String[] f = {bx.d, "bucket_id", "bucket_display_name", "mime_type"};
    private static final String[] g = {bx.d, "_data", "bucket_id", "bucket_display_name", "mime_type", "COUNT(*) AS count"};
    private static final String[] h = {bx.d, "_data", "mime_type", MediaFormat.KEY_WIDTH, MediaFormat.KEY_HEIGHT, "duration", "_size", "bucket_display_name", "_display_name", "bucket_id"};
    private static hw1 i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f22013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PictureSelectionConfig f22014b = PictureSelectionConfig.c();

    class a extends PictureThreadUtils.d<f32> {
        final /* synthetic */ long f;
        final /* synthetic */ int g;
        final /* synthetic */ int h;
        final /* synthetic */ int i;
        final /* synthetic */ um2 j;

        a(long j, int i, int i2, int i3, um2 um2Var) {
            this.f = j;
            this.g = i;
            this.h = i2;
            this.i = i3;
            this.j = um2Var;
        }

        /* JADX WARN: Not initialized variable reg: 4, insn: 0x02a3: MOVE (r2 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]) (LINE:676), block:B:115:0x02a3 */
        /* JADX WARN: Removed duplicated region for block: B:127:0x0242 A[EDGE_INSN: B:127:0x0242->B:84:0x0242 BREAK  A[LOOP:0: B:24:0x0117->B:85:0x0243], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:47:0x0178 A[Catch: Exception -> 0x0262, all -> 0x02a2, PHI: r3
          0x0178: PHI (r3v12 java.lang.String) = (r3v11 java.lang.String), (r3v15 java.lang.String), (r3v15 java.lang.String) binds: [B:37:0x0156, B:43:0x016f, B:45:0x0175] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x02a2, blocks: (B:21:0x009a, B:23:0x00a6, B:24:0x0117, B:26:0x0125, B:28:0x012e, B:30:0x0138, B:82:0x023c, B:33:0x0142, B:35:0x014c, B:36:0x0150, B:38:0x0158, B:40:0x015e, B:42:0x0167, B:44:0x0171, B:41:0x0163, B:47:0x0178, B:49:0x0182, B:52:0x018d, B:54:0x0197, B:57:0x01a2, B:59:0x01ce, B:63:0x01e4, B:65:0x01ea, B:67:0x01f4, B:70:0x0202, B:72:0x020c, B:81:0x0226, B:86:0x024a, B:90:0x0255, B:107:0x0276), top: B:121:0x0003 }] */
        /* JADX WARN: Removed duplicated region for block: B:85:0x0243 A[LOOP:0: B:24:0x0117->B:85:0x0243, LOOP_END] */
        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public f32 d() throws Throwable {
            Cursor cursor;
            Cursor cursor2;
            Cursor cursorQuery;
            int i;
            String str;
            Cursor cursor3 = null;
            try {
                try {
                    if (md3.b()) {
                        try {
                            cursorQuery = hw1.this.f22013a.getContentResolver().query(hw1.d, hw1.h, q62.b(hw1.this.v(this.f), hw1.this.w(this.f), this.g, (this.h - 1) * this.i), null);
                        } catch (Exception e) {
                            e = e;
                            cursor = null;
                            e.printStackTrace();
                            Log.i(hw1.f22012c, "loadMedia Page Data Error: " + e.getMessage());
                            return cursor == null ? null : null;
                        } catch (Throwable th) {
                            th = th;
                            if (cursor3 != null && !cursor3.isClosed()) {
                                cursor3.close();
                            }
                            throw th;
                        }
                    } else {
                        if (this.h == -1) {
                            str = "_id DESC";
                        } else {
                            str = "_id DESC limit " + this.g + " offset " + ((this.h - 1) * this.i);
                        }
                        cursorQuery = hw1.this.f22013a.getContentResolver().query(hw1.d, hw1.h, hw1.this.v(this.f), hw1.this.w(this.f), str);
                    }
                    cursor = cursorQuery;
                    if (cursor == null) {
                        if (cursor == null || cursor.isClosed()) {
                            return null;
                        }
                        cursor.close();
                        return null;
                    }
                    try {
                        ArrayList arrayList = new ArrayList();
                        if (cursor.getCount() > 0) {
                            int columnIndexOrThrow = cursor.getColumnIndexOrThrow(hw1.h[0]);
                            int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow(hw1.h[1]);
                            int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow(hw1.h[2]);
                            int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow(hw1.h[3]);
                            int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow(hw1.h[4]);
                            int columnIndexOrThrow6 = cursor.getColumnIndexOrThrow(hw1.h[5]);
                            int columnIndexOrThrow7 = cursor.getColumnIndexOrThrow(hw1.h[6]);
                            int columnIndexOrThrow8 = cursor.getColumnIndexOrThrow(hw1.h[7]);
                            int columnIndexOrThrow9 = cursor.getColumnIndexOrThrow(hw1.h[8]);
                            int columnIndexOrThrow10 = cursor.getColumnIndexOrThrow(hw1.h[9]);
                            cursor.moveToFirst();
                            while (true) {
                                long j = cursor.getLong(columnIndexOrThrow);
                                String string = cursor.getString(columnIndexOrThrow2);
                                String strX = md3.a() ? hw1.x(j) : string;
                                if (!hw1.this.f22014b.Y0 || cv2.s(string)) {
                                    String string2 = cursor.getString(columnIndexOrThrow3);
                                    if (TextUtils.isEmpty(string2)) {
                                        string2 = jv2.r();
                                    }
                                    if (string2.endsWith("image/*")) {
                                        string2 = jv2.e(strX) ? jv2.a(string) : jv2.a(strX);
                                        if (hw1.this.f22014b.Q || !jv2.f(string2)) {
                                        }
                                        i = columnIndexOrThrow;
                                        if (!cursor.moveToNext()) {
                                        }
                                    } else if ((hw1.this.f22014b.R || !string2.startsWith(jv2.t())) && (hw1.this.f22014b.S || !string2.startsWith(jv2.p()))) {
                                        int i2 = cursor.getInt(columnIndexOrThrow4);
                                        int i3 = cursor.getInt(columnIndexOrThrow5);
                                        long j2 = cursor.getLong(columnIndexOrThrow6);
                                        String str2 = string2;
                                        long j3 = cursor.getLong(columnIndexOrThrow7);
                                        String string3 = cursor.getString(columnIndexOrThrow8);
                                        String string4 = cursor.getString(columnIndexOrThrow9);
                                        long j4 = cursor.getLong(columnIndexOrThrow10);
                                        if (hw1.this.f22014b.G > 0.0f) {
                                            i = columnIndexOrThrow;
                                            if (j3 > hw1.this.f22014b.G * 1048576.0f) {
                                            }
                                            if (!cursor.moveToNext()) {
                                                break;
                                            }
                                            columnIndexOrThrow = i;
                                        } else {
                                            i = columnIndexOrThrow;
                                        }
                                        if (!jv2.j(str2) || ((hw1.this.f22014b.w <= 0 || j2 >= hw1.this.f22014b.w) && ((hw1.this.f22014b.v <= 0 || j2 <= hw1.this.f22014b.v) && j2 != 0 && j3 > 0))) {
                                            arrayList.add(new LocalMedia(j, strX, string, string4, string3, j2, hw1.this.f22014b.f13110a, str2, i2, i3, j3, j4));
                                        }
                                        if (!cursor.moveToNext()) {
                                        }
                                    } else {
                                        i = columnIndexOrThrow;
                                        if (!cursor.moveToNext()) {
                                        }
                                    }
                                } else {
                                    i = columnIndexOrThrow;
                                    if (!cursor.moveToNext()) {
                                    }
                                }
                            }
                        }
                        f32 f32Var = new f32(cursor.getCount() > 0, arrayList);
                        if (!cursor.isClosed()) {
                            cursor.close();
                        }
                        return f32Var;
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                        Log.i(hw1.f22012c, "loadMedia Page Data Error: " + e.getMessage());
                        if (cursor == null && !cursor.isClosed()) {
                            cursor.close();
                            return null;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor3 = cursor2;
                }
            } catch (Exception e3) {
                e = e3;
                cursor = null;
            } catch (Throwable th3) {
                th = th3;
                cursor3 = null;
            }
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void i(f32 f32Var) {
            um2 um2Var = this.j;
            if (um2Var == null || f32Var == null) {
                return;
            }
            um2Var.a(f32Var.f20680b, this.h, f32Var.f20679a);
        }
    }

    class b extends PictureThreadUtils.d<List<LocalMediaFolder>> {
        final /* synthetic */ um2 f;

        b(um2 um2Var) {
            this.f = um2Var;
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public List<LocalMediaFolder> d() {
            int i;
            Cursor cursorQuery = hw1.this.f22013a.getContentResolver().query(hw1.d, md3.a() ? hw1.f : hw1.g, hw1.this.y(), hw1.this.z(), "_id DESC");
            if (cursorQuery != null) {
                try {
                    try {
                        int count = cursorQuery.getCount();
                        ArrayList arrayList = new ArrayList();
                        if (count > 0) {
                            if (md3.a()) {
                                HashMap map = new HashMap();
                                while (cursorQuery.moveToNext()) {
                                    long j = cursorQuery.getLong(cursorQuery.getColumnIndex("bucket_id"));
                                    Long l = (Long) map.get(Long.valueOf(j));
                                    map.put(Long.valueOf(j), l == null ? 1L : Long.valueOf(l.longValue() + 1));
                                }
                                if (cursorQuery.moveToFirst()) {
                                    HashSet hashSet = new HashSet();
                                    i = 0;
                                    do {
                                        long j2 = cursorQuery.getLong(cursorQuery.getColumnIndex("bucket_id"));
                                        if (!hashSet.contains(Long.valueOf(j2))) {
                                            LocalMediaFolder localMediaFolder = new LocalMediaFolder();
                                            localMediaFolder.o(j2);
                                            String string = cursorQuery.getString(cursorQuery.getColumnIndex("bucket_display_name"));
                                            long jLongValue = ((Long) map.get(Long.valueOf(j2))).longValue();
                                            long j3 = cursorQuery.getLong(cursorQuery.getColumnIndex(bx.d));
                                            localMediaFolder.x(string);
                                            localMediaFolder.w(h64.a(Long.valueOf(jLongValue)));
                                            localMediaFolder.u(hw1.x(j3));
                                            arrayList.add(localMediaFolder);
                                            hashSet.add(Long.valueOf(j2));
                                            i = (int) (((long) i) + jLongValue);
                                        }
                                    } while (cursorQuery.moveToNext());
                                } else {
                                    i = 0;
                                }
                            } else {
                                cursorQuery.moveToFirst();
                                int i2 = 0;
                                do {
                                    LocalMediaFolder localMediaFolder2 = new LocalMediaFolder();
                                    long j4 = cursorQuery.getLong(cursorQuery.getColumnIndex("bucket_id"));
                                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("bucket_display_name"));
                                    int i3 = cursorQuery.getInt(cursorQuery.getColumnIndex("count"));
                                    localMediaFolder2.o(j4);
                                    localMediaFolder2.u(cursorQuery.getString(cursorQuery.getColumnIndex("_data")));
                                    localMediaFolder2.x(string2);
                                    localMediaFolder2.w(i3);
                                    arrayList.add(localMediaFolder2);
                                    i2 += i3;
                                } while (cursorQuery.moveToNext());
                                i = i2;
                            }
                            hw1.this.K(arrayList);
                            LocalMediaFolder localMediaFolder3 = new LocalMediaFolder();
                            localMediaFolder3.w(i);
                            localMediaFolder3.q(true);
                            localMediaFolder3.o(-1L);
                            if (cursorQuery.moveToFirst()) {
                                localMediaFolder3.u(md3.a() ? hw1.s(cursorQuery) : hw1.t(cursorQuery));
                            }
                            localMediaFolder3.x(hw1.this.f22014b.f13110a == jv2.o() ? hw1.this.f22013a.getString(R.string.picture_all_audio) : hw1.this.f22013a.getString(R.string.picture_camera_roll));
                            localMediaFolder3.y(hw1.this.f22014b.f13110a);
                            localMediaFolder3.p(true);
                            arrayList.add(0, localMediaFolder3);
                            if (!cursorQuery.isClosed()) {
                                cursorQuery.close();
                            }
                            return arrayList;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Log.i(hw1.f22012c, "loadAllMedia Data Error: " + e.getMessage());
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
            if (cursorQuery != null && !cursorQuery.isClosed()) {
                cursorQuery.close();
            }
            return new ArrayList();
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.e
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void i(List<LocalMediaFolder> list) {
            um2 um2Var = this.f;
            if (um2Var == null || list == null) {
                return;
            }
            um2Var.a(list, 1, false);
        }
    }

    public hw1(Context context) {
        this.f22013a = context;
    }

    private static String A(String str, boolean z) {
        if (md3.a()) {
            StringBuilder sb = new StringBuilder();
            sb.append("(media_type=?");
            sb.append(z ? "" : " AND mime_type!='image/gif' AND mime_type!='image/*'");
            sb.append(" OR ");
            sb.append("media_type");
            sb.append("=? AND ");
            sb.append(str);
            sb.append(") AND ");
            sb.append("_size");
            sb.append(">0");
            return sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(media_type=?");
        sb2.append(z ? "" : " AND mime_type!='image/gif' AND mime_type!='image/*'");
        sb2.append(" OR ");
        sb2.append("media_type=? AND ");
        sb2.append(str);
        sb2.append(") AND ");
        sb2.append("_size");
        sb2.append(">0)");
        sb2.append(" GROUP BY (bucket_id");
        return sb2.toString();
    }

    private static String[] B(int i2, long j) {
        return j == -1 ? new String[]{String.valueOf(i2)} : new String[]{String.valueOf(i2), h64.e(Long.valueOf(j))};
    }

    private static String C(String str) {
        if (md3.a()) {
            return "media_type=? AND _size>0 AND " + str;
        }
        return "(media_type=?) AND _size>0 AND " + str + ") GROUP BY (bucket_id";
    }

    private static String[] D(int i2) {
        return new String[]{String.valueOf(i2)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int E(LocalMediaFolder localMediaFolder, LocalMediaFolder localMediaFolder2) {
        if (localMediaFolder.d() == null || localMediaFolder2.d() == null) {
            return 0;
        }
        return Integer.compare(localMediaFolder2.f(), localMediaFolder.f());
    }

    public static void J() {
        i = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(List<LocalMediaFolder> list) {
        Collections.sort(list, new Comparator() { // from class: gw1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return hw1.E((LocalMediaFolder) obj, (LocalMediaFolder) obj2);
            }
        });
    }

    private String q(long j, long j2) {
        int i2 = this.f22014b.v;
        long jMin = i2 == 0 ? LocationRequestCompat.PASSIVE_INTERVAL : i2;
        if (j != 0) {
            jMin = Math.min(jMin, j);
        }
        Locale locale = Locale.CHINA;
        Object[] objArr = new Object[3];
        objArr[0] = Long.valueOf(Math.max(j2, this.f22014b.w));
        objArr[1] = Math.max(j2, (long) this.f22014b.w) == 0 ? "" : ContainerUtils.KEY_VALUE_DELIMITER;
        objArr[2] = Long.valueOf(jMin);
        return String.format(locale, "%d <%s duration and duration <= %d", objArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String s(Cursor cursor) {
        return x(cursor.getLong(cursor.getColumnIndex(bx.d)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String t(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndex("_data"));
    }

    public static hw1 u(Context context) {
        if (i == null) {
            synchronized (hw1.class) {
                if (i == null) {
                    i = new hw1(context.getApplicationContext());
                }
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String v(long j) {
        String strQ = q(0L, 0L);
        boolean z = !TextUtils.isEmpty(this.f22014b.i);
        int i2 = this.f22014b.f13110a;
        String str = "";
        if (i2 == 0) {
            if (j == -1) {
                StringBuilder sb = new StringBuilder();
                sb.append("(media_type=?");
                sb.append(this.f22014b.Q ? "" : " AND mime_type!='image/gif' AND mime_type!='image/*'");
                sb.append(" OR ");
                sb.append("media_type");
                sb.append("=? AND ");
                sb.append(strQ);
                sb.append(") AND ");
                sb.append("_size");
                sb.append(">0");
                return sb.toString();
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("(media_type=?");
            sb2.append(this.f22014b.Q ? "" : " AND mime_type!='image/gif' AND mime_type!='image/*'");
            sb2.append(" OR ");
            sb2.append("media_type");
            sb2.append("=? AND ");
            sb2.append(strQ);
            sb2.append(") AND ");
            sb2.append("bucket_id");
            sb2.append("=? AND ");
            sb2.append("_size");
            sb2.append(">0");
            return sb2.toString();
        }
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                return null;
            }
            if (j == -1) {
                if (!z) {
                    return "(media_type=? AND " + strQ + ") AND _size>0";
                }
                return "(media_type=? AND mime_type='" + this.f22014b.i + "' AND " + strQ + ") AND _size>0";
            }
            if (!z) {
                return "(media_type=? AND " + strQ + ") AND bucket_id=? AND _size>0";
            }
            return "(media_type=? AND mime_type='" + this.f22014b.i + "' AND " + strQ + ") AND bucket_id=? AND _size>0";
        }
        if (j == -1) {
            if (!z) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("(media_type=?");
                sb3.append(this.f22014b.Q ? "" : " AND mime_type!='image/gif' AND mime_type!='image/*'");
                sb3.append(") AND ");
                sb3.append("_size");
                sb3.append(">0");
                return sb3.toString();
            }
            return "(media_type=? AND mime_type='" + this.f22014b.i + "') AND _size>0";
        }
        if (!z) {
            StringBuilder sb4 = new StringBuilder();
            sb4.append("(media_type=?");
            sb4.append(this.f22014b.Q ? "" : " AND mime_type!='image/gif' AND mime_type!='image/*'");
            sb4.append(") AND ");
            sb4.append("bucket_id");
            sb4.append("=? AND ");
            sb4.append("_size");
            sb4.append(">0");
            return sb4.toString();
        }
        StringBuilder sb5 = new StringBuilder();
        sb5.append("(media_type=?");
        if (!this.f22014b.Q) {
            str = " AND mime_type!='image/gif' AND mime_type!='image/*' AND mime_type='" + this.f22014b.i + "'";
        }
        sb5.append(str);
        sb5.append(") AND ");
        sb5.append("bucket_id");
        sb5.append("=? AND ");
        sb5.append("_size");
        sb5.append(">0");
        return sb5.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String[] w(long j) {
        int i2 = this.f22014b.f13110a;
        if (i2 == 0) {
            return j == -1 ? new String[]{String.valueOf(1), String.valueOf(3)} : new String[]{String.valueOf(1), String.valueOf(3), h64.e(Long.valueOf(j))};
        }
        if (i2 == 1) {
            return B(1, j);
        }
        if (i2 == 2) {
            return B(3, j);
        }
        if (i2 != 3) {
            return null;
        }
        return B(2, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String x(long j) {
        return d.buildUpon().appendPath(h64.e(Long.valueOf(j))).build().toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String y() {
        PictureSelectionConfig pictureSelectionConfig = this.f22014b;
        int i2 = pictureSelectionConfig.f13110a;
        if (i2 == 0) {
            return A(q(0L, 0L), this.f22014b.Q);
        }
        if (i2 == 1) {
            if (TextUtils.isEmpty(pictureSelectionConfig.i)) {
                return md3.a() ? this.f22014b.Q ? "media_type=?  AND _size>0" : "media_type=? AND mime_type!='image/gif' AND mime_type!='image/*' AND _size>0" : this.f22014b.Q ? "(media_type=? ) AND _size>0) GROUP BY (bucket_id" : "(media_type=? AND mime_type!='image/gif' AND mime_type!='image/*') AND _size>0) GROUP BY (bucket_id";
            }
            if (md3.a()) {
                return "media_type=? AND mime_type='" + this.f22014b.i + "' AND _size>0";
            }
            return "(media_type=? AND mime_type='" + this.f22014b.i + "') AND _size>0) GROUP BY (bucket_id";
        }
        if (i2 == 2) {
            if (TextUtils.isEmpty(pictureSelectionConfig.i)) {
                return C(q(0L, 0L));
            }
            if (md3.a()) {
                return "media_type=? AND mime_type='" + this.f22014b.i + "' AND _size>0";
            }
            return "(media_type=? AND mime_type='" + this.f22014b.i + "') AND _size>0) GROUP BY (bucket_id";
        }
        if (i2 != 3) {
            return null;
        }
        if (TextUtils.isEmpty(pictureSelectionConfig.i)) {
            return C(q(0L, 500L));
        }
        if (md3.a()) {
            return "media_type=? AND mime_type='" + this.f22014b.i + "' AND _size>0";
        }
        return "(media_type=? AND mime_type='" + this.f22014b.i + "') AND _size>0) GROUP BY (bucket_id";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String[] z() {
        int i2 = this.f22014b.f13110a;
        if (i2 == 0) {
            return e;
        }
        if (i2 == 1) {
            return D(1);
        }
        if (i2 == 2) {
            return D(3);
        }
        if (i2 != 3) {
            return null;
        }
        return D(2);
    }

    public void F(um2<LocalMediaFolder> um2Var) {
        PictureThreadUtils.h(new b(um2Var));
    }

    public void G(long j, int i2, int i3, int i4, um2<LocalMedia> um2Var) {
        PictureThreadUtils.h(new a(j, i3, i2, i4, um2Var));
    }

    public void H(long j, int i2, int i3, um2 um2Var) {
        G(j, i2, i3, this.f22014b.W0, um2Var);
    }

    public void I(long j, int i2, um2<LocalMedia> um2Var) {
        int i3 = this.f22014b.W0;
        G(j, i2, i3, i3, um2Var);
    }

    public String r(long j) throws Throwable {
        Cursor cursor;
        Cursor cursor2 = null;
        try {
            Cursor cursorQuery = md3.b() ? this.f22013a.getContentResolver().query(d, new String[]{bx.d, "_data"}, q62.b(v(j), w(j), 1, 0), null) : this.f22013a.getContentResolver().query(d, new String[]{bx.d, "_data"}, v(j), w(j), "_id DESC limit 1 offset 0");
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        if (!cursorQuery.moveToFirst()) {
                            if (!cursorQuery.isClosed()) {
                                cursorQuery.close();
                            }
                            return null;
                        }
                        String strX = md3.a() ? x(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow(bx.d))) : cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                        if (!cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                        return strX;
                    }
                } catch (Exception e2) {
                    cursor = cursorQuery;
                    e = e2;
                    try {
                        e.printStackTrace();
                        if (cursor != null && !cursor.isClosed()) {
                            cursor.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor2 = cursor;
                        if (cursor2 != null && !cursor2.isClosed()) {
                            cursor2.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    cursor2 = cursorQuery;
                    th = th2;
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null && !cursorQuery.isClosed()) {
                cursorQuery.close();
            }
        } catch (Exception e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
        return null;
    }
}
