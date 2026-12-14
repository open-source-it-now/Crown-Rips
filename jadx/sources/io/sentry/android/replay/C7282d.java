package io.sentry.android.replay;

import io.sentry.C7730x3;
import java.util.Date;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7282d {

    /* JADX INFO: renamed from: a */
    private final C7300s f28695a;

    /* JADX INFO: renamed from: b */
    private final C7290i f28696b;

    /* JADX INFO: renamed from: c */
    private final Date f28697c;

    /* JADX INFO: renamed from: d */
    private final int f28698d;

    /* JADX INFO: renamed from: e */
    private final long f28699e;

    /* JADX INFO: renamed from: f */
    private final C7730x3.b f28700f;

    /* JADX INFO: renamed from: g */
    private final String f28701g;

    /* JADX INFO: renamed from: h */
    private final List f28702h;

    public C7282d(C7300s recorderConfig, C7290i cache, Date timestamp, int i10, long j10, C7730x3.b replayType, String str, List events) {
        Intrinsics.checkNotNullParameter(recorderConfig, "recorderConfig");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(replayType, "replayType");
        Intrinsics.checkNotNullParameter(events, "events");
        this.f28695a = recorderConfig;
        this.f28696b = cache;
        this.f28697c = timestamp;
        this.f28698d = i10;
        this.f28699e = j10;
        this.f28700f = replayType;
        this.f28701g = str;
        this.f28702h = events;
    }

    /* JADX INFO: renamed from: a */
    public final C7290i m31641a() {
        return this.f28696b;
    }

    /* JADX INFO: renamed from: b */
    public final long m31642b() {
        return this.f28699e;
    }

    /* JADX INFO: renamed from: c */
    public final List m31643c() {
        return this.f28702h;
    }

    /* JADX INFO: renamed from: d */
    public final int m31644d() {
        return this.f28698d;
    }

    /* JADX INFO: renamed from: e */
    public final C7300s m31645e() {
        return this.f28695a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7282d)) {
            return false;
        }
        C7282d c7282d = (C7282d) obj;
        return Intrinsics.m34617b(this.f28695a, c7282d.f28695a) && Intrinsics.m34617b(this.f28696b, c7282d.f28696b) && Intrinsics.m34617b(this.f28697c, c7282d.f28697c) && this.f28698d == c7282d.f28698d && this.f28699e == c7282d.f28699e && this.f28700f == c7282d.f28700f && Intrinsics.m34617b(this.f28701g, c7282d.f28701g) && Intrinsics.m34617b(this.f28702h, c7282d.f28702h);
    }

    /* JADX INFO: renamed from: f */
    public final C7730x3.b m31646f() {
        return this.f28700f;
    }

    /* JADX INFO: renamed from: g */
    public final String m31647g() {
        return this.f28701g;
    }

    /* JADX INFO: renamed from: h */
    public final Date m31648h() {
        return this.f28697c;
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.f28695a.hashCode() * 31) + this.f28696b.hashCode()) * 31) + this.f28697c.hashCode()) * 31) + Integer.hashCode(this.f28698d)) * 31) + Long.hashCode(this.f28699e)) * 31) + this.f28700f.hashCode()) * 31;
        String str = this.f28701g;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f28702h.hashCode();
    }

    public String toString() {
        return "LastSegmentData(recorderConfig=" + this.f28695a + ", cache=" + this.f28696b + ", timestamp=" + this.f28697c + ", id=" + this.f28698d + ", duration=" + this.f28699e + ", replayType=" + this.f28700f + ", screenAtStart=" + this.f28701g + ", events=" + this.f28702h + ')';
    }
}
