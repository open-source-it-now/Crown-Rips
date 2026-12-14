package androidx.core.app;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: androidx.core.app.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3550n {

    /* JADX INFO: renamed from: c */
    private static final Object f13984c = new Object();

    /* JADX INFO: renamed from: d */
    private static Set f13985d = new HashSet();

    /* JADX INFO: renamed from: e */
    private static final Object f13986e = new Object();

    /* JADX INFO: renamed from: a */
    private final Context f13987a;

    /* JADX INFO: renamed from: b */
    private final NotificationManager f13988b;

    /* JADX INFO: renamed from: androidx.core.app.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        static boolean m14607a(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.n$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {
        /* JADX INFO: renamed from: a */
        static void m14608a(NotificationManager notificationManager, NotificationChannel notificationChannel) {
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }

    private C3550n(Context context) {
        this.f13987a = context;
        this.f13988b = (NotificationManager) context.getSystemService("notification");
    }

    /* JADX INFO: renamed from: d */
    public static C3550n m14603d(Context context) {
        return new C3550n(context);
    }

    /* JADX INFO: renamed from: a */
    public boolean m14604a() {
        return a.m14607a(this.f13988b);
    }

    /* JADX INFO: renamed from: b */
    public void m14605b(NotificationChannel notificationChannel) {
        b.m14608a(this.f13988b, notificationChannel);
    }

    /* JADX INFO: renamed from: c */
    public void m14606c(C3546j c3546j) {
        m14605b(c3546j.m14490a());
    }
}
