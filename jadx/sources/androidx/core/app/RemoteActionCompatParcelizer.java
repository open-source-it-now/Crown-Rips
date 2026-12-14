package androidx.core.app;

import android.app.PendingIntent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.AbstractC3917a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(AbstractC3917a abstractC3917a) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        remoteActionCompat.f13879a = (IconCompat) abstractC3917a.m17766v(remoteActionCompat.f13879a, 1);
        remoteActionCompat.f13880b = abstractC3917a.m17756l(remoteActionCompat.f13880b, 2);
        remoteActionCompat.f13881c = abstractC3917a.m17756l(remoteActionCompat.f13881c, 3);
        remoteActionCompat.f13882d = (PendingIntent) abstractC3917a.m17762r(remoteActionCompat.f13882d, 4);
        remoteActionCompat.f13883e = abstractC3917a.m17752h(remoteActionCompat.f13883e, 5);
        remoteActionCompat.f13884f = abstractC3917a.m17752h(remoteActionCompat.f13884f, 6);
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, AbstractC3917a abstractC3917a) {
        abstractC3917a.m17768x(false, false);
        abstractC3917a.m17747M(remoteActionCompat.f13879a, 1);
        abstractC3917a.m17738D(remoteActionCompat.f13880b, 2);
        abstractC3917a.m17738D(remoteActionCompat.f13881c, 3);
        abstractC3917a.m17742H(remoteActionCompat.f13882d, 4);
        abstractC3917a.m17770z(remoteActionCompat.f13883e, 5);
        abstractC3917a.m17770z(remoteActionCompat.f13884f, 6);
    }
}
