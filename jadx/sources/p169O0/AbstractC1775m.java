package p169O0;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.AbstractC3953m;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: O0.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1775m {

    /* JADX INFO: renamed from: a */
    private static final String f5853a = AbstractC3953m.m17986f("WakeLocks");

    /* JADX INFO: renamed from: b */
    private static final WeakHashMap f5854b = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    public static void m7006a() {
        HashMap map = new HashMap();
        WeakHashMap weakHashMap = f5854b;
        synchronized (weakHashMap) {
            map.putAll(weakHashMap);
        }
        for (PowerManager.WakeLock wakeLock : map.keySet()) {
            if (wakeLock != null && wakeLock.isHeld()) {
                AbstractC3953m.m17984c().mo17991h(f5853a, String.format("WakeLock held for %s", map.get(wakeLock)), new Throwable[0]);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static PowerManager.WakeLock m7007b(Context context, String str) {
        String str2 = "WorkManager: " + str;
        PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getApplicationContext().getSystemService("power")).newWakeLock(1, str2);
        WeakHashMap weakHashMap = f5854b;
        synchronized (weakHashMap) {
            weakHashMap.put(wakeLockNewWakeLock, str2);
        }
        return wakeLockNewWakeLock;
    }
}
