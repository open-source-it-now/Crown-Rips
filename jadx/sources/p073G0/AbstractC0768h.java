package p073G0;

import android.content.Context;
import androidx.work.AbstractC3953m;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: G0.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0768h {

    /* JADX INFO: renamed from: a */
    private static final String f2479a = AbstractC3953m.m17986f("WrkDbPathHelper");

    /* JADX INFO: renamed from: b */
    private static final String[] f2480b = {"-journal", "-shm", "-wal"};

    /* JADX INFO: renamed from: a */
    public static File m3034a(Context context) {
        return m3036c(context, "androidx.work.workdb");
    }

    /* JADX INFO: renamed from: b */
    public static File m3035b(Context context) {
        return context.getDatabasePath("androidx.work.workdb");
    }

    /* JADX INFO: renamed from: c */
    private static File m3036c(Context context, String str) {
        return new File(context.getNoBackupFilesDir(), str);
    }

    /* JADX INFO: renamed from: d */
    public static String m3037d() {
        return "androidx.work.workdb";
    }

    /* JADX INFO: renamed from: e */
    public static void m3038e(Context context) {
        if (m3035b(context).exists()) {
            AbstractC3953m.m17984c().mo17987a(f2479a, "Migrating WorkDatabase to the no-backup directory", new Throwable[0]);
            Map mapM3039f = m3039f(context);
            for (File file : mapM3039f.keySet()) {
                File file2 = (File) mapM3039f.get(file);
                if (file.exists() && file2 != null) {
                    if (file2.exists()) {
                        AbstractC3953m.m17984c().mo17991h(f2479a, String.format("Over-writing contents of %s", file2), new Throwable[0]);
                    }
                    AbstractC3953m.m17984c().mo17987a(f2479a, file.renameTo(file2) ? String.format("Migrated %s to %s", file, file2) : String.format("Renaming %s to %s failed", file, file2), new Throwable[0]);
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static Map m3039f(Context context) {
        HashMap map = new HashMap();
        File fileM3035b = m3035b(context);
        File fileM3034a = m3034a(context);
        map.put(fileM3035b, fileM3034a);
        for (String str : f2480b) {
            map.put(new File(fileM3035b.getPath() + str), new File(fileM3034a.getPath() + str));
        }
        return map;
    }
}
