package p415i1;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import com.facebook.C4322M;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p566u1.C9105h;

/* JADX INFO: renamed from: i1.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6809d {

    /* JADX INFO: renamed from: a */
    public static final C6809d f27023a = new C6809d();

    /* JADX INFO: renamed from: b */
    private static final String f27024b = C6809d.class.getSimpleName();

    /* JADX INFO: renamed from: c */
    private static final ReentrantReadWriteLock f27025c = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: d */
    private static String f27026d;

    /* JADX INFO: renamed from: e */
    private static volatile boolean f27027e;

    private C6809d() {
    }

    /* JADX INFO: renamed from: c */
    public static final String m29773c() {
        if (!f27027e) {
            Log.w(f27024b, "initStore should have been called before calling setUserID");
            f27023a.m29774d();
        }
        f27025c.readLock().lock();
        try {
            return f27026d;
        } finally {
            f27025c.readLock().unlock();
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m29774d() {
        if (f27027e) {
            return;
        }
        f27025c.writeLock().lock();
        try {
            if (!f27027e) {
                f27026d = PreferenceManager.getDefaultSharedPreferences(C4322M.m19014m()).getString("com.facebook.appevents.AnalyticsUserIDStore.userID", null);
                f27027e = true;
            }
        } finally {
            f27025c.writeLock().unlock();
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m29775e() {
        if (f27027e) {
            return;
        }
        C6797P.f26979b.m29729c().execute(new Runnable() { // from class: i1.c
            @Override // java.lang.Runnable
            public final void run() {
                C6809d.m29776f();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m29776f() {
        f27023a.m29774d();
    }

    /* JADX INFO: renamed from: g */
    public static final void m29777g(final String str) {
        C9105h.m39157b();
        if (!f27027e) {
            Log.w(f27024b, "initStore should have been called before calling setUserID");
            f27023a.m29774d();
        }
        C6797P.f26979b.m29729c().execute(new Runnable() { // from class: i1.b
            @Override // java.lang.Runnable
            public final void run() {
                C6809d.m29778h(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m29778h(String str) {
        f27025c.writeLock().lock();
        try {
            f27026d = str;
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(C4322M.m19014m()).edit();
            editorEdit.putString("com.facebook.appevents.AnalyticsUserIDStore.userID", f27026d);
            editorEdit.apply();
        } finally {
            f27025c.writeLock().unlock();
        }
    }
}
