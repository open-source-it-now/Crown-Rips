package io.sentry.android.core;

import android.net.TrafficStats;
import io.sentry.InterfaceC7429g0;

/* JADX INFO: renamed from: io.sentry.android.core.N */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7084N implements InterfaceC7429g0 {

    /* JADX INFO: renamed from: a */
    private static final C7084N f27954a = new C7084N();

    private C7084N() {
    }

    /* JADX INFO: renamed from: c */
    public static C7084N m30993c() {
        return f27954a;
    }

    @Override // io.sentry.InterfaceC7429g0
    /* JADX INFO: renamed from: a */
    public void mo30994a() {
        TrafficStats.clearThreadStatsTag();
    }

    @Override // io.sentry.InterfaceC7429g0
    /* JADX INFO: renamed from: b */
    public void mo30995b() {
        TrafficStats.setThreadStatsTag(61441);
    }
}
