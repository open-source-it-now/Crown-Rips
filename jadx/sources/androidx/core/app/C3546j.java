package androidx.core.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import p144M.AbstractC1455f;

/* JADX INFO: renamed from: androidx.core.app.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3546j {

    /* JADX INFO: renamed from: a */
    final String f13888a;

    /* JADX INFO: renamed from: b */
    CharSequence f13889b;

    /* JADX INFO: renamed from: c */
    int f13890c;

    /* JADX INFO: renamed from: d */
    String f13891d;

    /* JADX INFO: renamed from: e */
    String f13892e;

    /* JADX INFO: renamed from: i */
    boolean f13896i;

    /* JADX INFO: renamed from: k */
    boolean f13898k;

    /* JADX INFO: renamed from: l */
    long[] f13899l;

    /* JADX INFO: renamed from: m */
    String f13900m;

    /* JADX INFO: renamed from: n */
    String f13901n;

    /* JADX INFO: renamed from: f */
    boolean f13893f = true;

    /* JADX INFO: renamed from: g */
    Uri f13894g = Settings.System.DEFAULT_NOTIFICATION_URI;

    /* JADX INFO: renamed from: j */
    int f13897j = 0;

    /* JADX INFO: renamed from: h */
    AudioAttributes f13895h = Notification.AUDIO_ATTRIBUTES_DEFAULT;

    /* JADX INFO: renamed from: androidx.core.app.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        static NotificationChannel m14491a(String str, CharSequence charSequence, int i10) {
            return new NotificationChannel(str, charSequence, i10);
        }

        /* JADX INFO: renamed from: b */
        static void m14492b(NotificationChannel notificationChannel, boolean z10) {
            notificationChannel.enableLights(z10);
        }

        /* JADX INFO: renamed from: c */
        static void m14493c(NotificationChannel notificationChannel, boolean z10) {
            notificationChannel.enableVibration(z10);
        }

        /* JADX INFO: renamed from: d */
        static void m14494d(NotificationChannel notificationChannel, String str) {
            notificationChannel.setDescription(str);
        }

        /* JADX INFO: renamed from: e */
        static void m14495e(NotificationChannel notificationChannel, String str) {
            notificationChannel.setGroup(str);
        }

        /* JADX INFO: renamed from: f */
        static void m14496f(NotificationChannel notificationChannel, int i10) {
            notificationChannel.setLightColor(i10);
        }

        /* JADX INFO: renamed from: g */
        static void m14497g(NotificationChannel notificationChannel, boolean z10) {
            notificationChannel.setShowBadge(z10);
        }

        /* JADX INFO: renamed from: h */
        static void m14498h(NotificationChannel notificationChannel, Uri uri, AudioAttributes audioAttributes) {
            notificationChannel.setSound(uri, audioAttributes);
        }

        /* JADX INFO: renamed from: i */
        static void m14499i(NotificationChannel notificationChannel, long[] jArr) {
            notificationChannel.setVibrationPattern(jArr);
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.j$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {
        /* JADX INFO: renamed from: a */
        static void m14500a(NotificationChannel notificationChannel, String str, String str2) {
            notificationChannel.setConversationId(str, str2);
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.j$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c {

        /* JADX INFO: renamed from: a */
        private final C3546j f13902a;

        public c(String str, int i10) {
            this.f13902a = new C3546j(str, i10);
        }

        /* JADX INFO: renamed from: a */
        public C3546j m14501a() {
            return this.f13902a;
        }

        /* JADX INFO: renamed from: b */
        public c m14502b(CharSequence charSequence) {
            this.f13902a.f13889b = charSequence;
            return this;
        }
    }

    C3546j(String str, int i10) {
        this.f13888a = (String) AbstractC1455f.m5377g(str);
        this.f13890c = i10;
    }

    /* JADX INFO: renamed from: a */
    NotificationChannel m14490a() {
        String str;
        String str2;
        int i10 = Build.VERSION.SDK_INT;
        NotificationChannel notificationChannelM14491a = a.m14491a(this.f13888a, this.f13889b, this.f13890c);
        a.m14494d(notificationChannelM14491a, this.f13891d);
        a.m14495e(notificationChannelM14491a, this.f13892e);
        a.m14497g(notificationChannelM14491a, this.f13893f);
        a.m14498h(notificationChannelM14491a, this.f13894g, this.f13895h);
        a.m14492b(notificationChannelM14491a, this.f13896i);
        a.m14496f(notificationChannelM14491a, this.f13897j);
        a.m14499i(notificationChannelM14491a, this.f13899l);
        a.m14493c(notificationChannelM14491a, this.f13898k);
        if (i10 >= 30 && (str = this.f13900m) != null && (str2 = this.f13901n) != null) {
            b.m14500a(notificationChannelM14491a, str, str2);
        }
        return notificationChannelM14491a;
    }
}
