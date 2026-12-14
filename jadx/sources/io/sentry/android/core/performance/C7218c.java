package io.sentry.android.core.performance;

/* JADX INFO: renamed from: io.sentry.android.core.performance.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7218c implements Comparable {

    /* JADX INFO: renamed from: a */
    private final C7224i f28379a = new C7224i();

    /* JADX INFO: renamed from: b */
    private final C7224i f28380b = new C7224i();

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C7218c c7218c) {
        int iCompare = Long.compare(this.f28379a.m31435l(), c7218c.f28379a.m31435l());
        return iCompare == 0 ? Long.compare(this.f28380b.m31435l(), c7218c.f28380b.m31435l()) : iCompare;
    }

    /* JADX INFO: renamed from: b */
    public final C7224i m31398b() {
        return this.f28379a;
    }

    /* JADX INFO: renamed from: c */
    public final C7224i m31399c() {
        return this.f28380b;
    }
}
