package io.sentry.android.replay;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7268c {

    /* JADX INFO: renamed from: a */
    private final File f28554a;

    /* JADX INFO: renamed from: b */
    private final int f28555b;

    /* JADX INFO: renamed from: c */
    private final long f28556c;

    public C7268c(File video, int i10, long j10) {
        Intrinsics.checkNotNullParameter(video, "video");
        this.f28554a = video;
        this.f28555b = i10;
        this.f28556c = j10;
    }

    /* JADX INFO: renamed from: a */
    public final File m31550a() {
        return this.f28554a;
    }

    /* JADX INFO: renamed from: b */
    public final int m31551b() {
        return this.f28555b;
    }

    /* JADX INFO: renamed from: c */
    public final long m31552c() {
        return this.f28556c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7268c)) {
            return false;
        }
        C7268c c7268c = (C7268c) obj;
        return Intrinsics.m34617b(this.f28554a, c7268c.f28554a) && this.f28555b == c7268c.f28555b && this.f28556c == c7268c.f28556c;
    }

    public int hashCode() {
        return (((this.f28554a.hashCode() * 31) + Integer.hashCode(this.f28555b)) * 31) + Long.hashCode(this.f28556c);
    }

    public String toString() {
        return "GeneratedVideo(video=" + this.f28554a + ", frameCount=" + this.f28555b + ", duration=" + this.f28556c + ')';
    }
}
