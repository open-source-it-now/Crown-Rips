package io.sentry.android.replay;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7291j {

    /* JADX INFO: renamed from: a */
    private final File f28737a;

    /* JADX INFO: renamed from: b */
    private final long f28738b;

    /* JADX INFO: renamed from: c */
    private final String f28739c;

    public C7291j(File screenshot, long j10, String str) {
        Intrinsics.checkNotNullParameter(screenshot, "screenshot");
        this.f28737a = screenshot;
        this.f28738b = j10;
        this.f28739c = str;
    }

    /* JADX INFO: renamed from: a */
    public final String m31680a() {
        return this.f28739c;
    }

    /* JADX INFO: renamed from: b */
    public final File m31681b() {
        return this.f28737a;
    }

    /* JADX INFO: renamed from: c */
    public final long m31682c() {
        return this.f28738b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7291j)) {
            return false;
        }
        C7291j c7291j = (C7291j) obj;
        return Intrinsics.m34617b(this.f28737a, c7291j.f28737a) && this.f28738b == c7291j.f28738b && Intrinsics.m34617b(this.f28739c, c7291j.f28739c);
    }

    public int hashCode() {
        int iHashCode = ((this.f28737a.hashCode() * 31) + Long.hashCode(this.f28738b)) * 31;
        String str = this.f28739c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ReplayFrame(screenshot=" + this.f28737a + ", timestamp=" + this.f28738b + ", screen=" + this.f28739c + ')';
    }
}
