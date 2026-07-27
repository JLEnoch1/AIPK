package com.mob.commons.eventrecoder;

import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.commons.o;
import com.mob.commons.p;
import com.mob.tools.MobLog;
import com.mob.tools.proguard.PublicMemberKeeper;
import com.mob.tools.utils.FileLocker;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes4.dex */
public final class EventRecorder implements PublicMemberKeeper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static File f13427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static FileOutputStream f13428b;

    public static final synchronized void addBegin(String str, String str2) {
        a(str + " " + str2 + " 0\n");
    }

    public static final synchronized void addEnd(String str, String str2) {
        a(str + " " + str2 + " 1\n");
    }

    public static final synchronized String checkRecord(final String str) {
        final LinkedList linkedList = new LinkedList();
        a(new o() { // from class: com.mob.commons.eventrecoder.EventRecorder.3
            @Override // com.mob.commons.o
            public boolean a(FileLocker fileLocker) {
                int iIndexOf;
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(EventRecorder.f13427a), "utf-8"));
                    for (String line = bufferedReader.readLine(); !TextUtils.isEmpty(line); line = bufferedReader.readLine()) {
                        String[] strArrSplit = line.split(" ");
                        if (str.equals(strArrSplit[0])) {
                            if ("0".equals(strArrSplit[2])) {
                                linkedList.add(strArrSplit[1]);
                            } else if ("1".equals(strArrSplit[2]) && (iIndexOf = linkedList.indexOf(strArrSplit[1])) != -1) {
                                linkedList.remove(iIndexOf);
                            }
                        }
                    }
                    bufferedReader.close();
                } catch (Throwable th) {
                    MobLog.getInstance().d(th);
                }
                return false;
            }
        });
        if (linkedList.size() <= 0) {
            return null;
        }
        return (String) linkedList.get(0);
    }

    public static final synchronized void clear() {
        a(new o() { // from class: com.mob.commons.eventrecoder.EventRecorder.4
            @Override // com.mob.commons.o
            public boolean a(FileLocker fileLocker) {
                try {
                    EventRecorder.f13428b.close();
                    EventRecorder.f13427a.delete();
                    File unused = EventRecorder.f13427a = new File(MobSDK.getContext().getFilesDir(), ".mrecord");
                    EventRecorder.f13427a.createNewFile();
                    FileOutputStream unused2 = EventRecorder.f13428b = new FileOutputStream(EventRecorder.f13427a, true);
                    return false;
                } catch (Throwable th) {
                    MobLog.getInstance().w(th);
                    return false;
                }
            }
        });
    }

    public static final synchronized void prepare() {
        a(new o() { // from class: com.mob.commons.eventrecoder.EventRecorder.1
            @Override // com.mob.commons.o
            public boolean a(FileLocker fileLocker) {
                try {
                    File unused = EventRecorder.f13427a = new File(MobSDK.getContext().getFilesDir(), ".mrecord");
                    if (!EventRecorder.f13427a.exists()) {
                        EventRecorder.f13427a.createNewFile();
                    }
                    FileOutputStream unused2 = EventRecorder.f13428b = new FileOutputStream(EventRecorder.f13427a, true);
                    return false;
                } catch (Throwable th) {
                    MobLog.getInstance().w(th);
                    return false;
                }
            }
        });
    }

    private static final void a(o oVar) {
        p.a(new File(MobSDK.getContext().getFilesDir(), p.f13477a), oVar);
    }

    private static final void a(final String str) {
        a(new o() { // from class: com.mob.commons.eventrecoder.EventRecorder.2
            @Override // com.mob.commons.o
            public boolean a(FileLocker fileLocker) {
                try {
                    EventRecorder.f13428b.write(str.getBytes("utf-8"));
                    EventRecorder.f13428b.flush();
                    return false;
                } catch (Throwable th) {
                    MobLog.getInstance().w(th);
                    return false;
                }
            }
        });
    }
}
