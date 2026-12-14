package io.sentry.android.replay.video;

import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.video.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7338a {

    /* JADX INFO: renamed from: a */
    private final File f28865a;

    /* JADX INFO: renamed from: b */
    private int f28866b;

    /* JADX INFO: renamed from: c */
    private int f28867c;

    /* JADX INFO: renamed from: d */
    private final int f28868d;

    /* JADX INFO: renamed from: e */
    private final int f28869e;

    /* JADX INFO: renamed from: f */
    private final String f28870f;

    public C7338a(File file, int i10, int i11, int i12, int i13, String mimeType) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        this.f28865a = file;
        this.f28866b = i10;
        this.f28867c = i11;
        this.f28868d = i12;
        this.f28869e = i13;
        this.f28870f = mimeType;
    }

    /* JADX INFO: renamed from: a */
    public final int m31821a() {
        return this.f28869e;
    }

    /* JADX INFO: renamed from: b */
    public final File m31822b() {
        return this.f28865a;
    }

    /* JADX INFO: renamed from: c */
    public final int m31823c() {
        return this.f28868d;
    }

    /* JADX INFO: renamed from: d */
    public final String m31824d() {
        return this.f28870f;
    }

    /* JADX INFO: renamed from: e */
    public final int m31825e() {
        return this.f28867c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7338a)) {
            return false;
        }
        C7338a c7338a = (C7338a) obj;
        return Intrinsics.m34617b(this.f28865a, c7338a.f28865a) && this.f28866b == c7338a.f28866b && this.f28867c == c7338a.f28867c && this.f28868d == c7338a.f28868d && this.f28869e == c7338a.f28869e && Intrinsics.m34617b(this.f28870f, c7338a.f28870f);
    }

    /* JADX INFO: renamed from: f */
    public final int m31826f() {
        return this.f28866b;
    }

    public int hashCode() {
        return (((((((((this.f28865a.hashCode() * 31) + Integer.hashCode(this.f28866b)) * 31) + Integer.hashCode(this.f28867c)) * 31) + Integer.hashCode(this.f28868d)) * 31) + Integer.hashCode(this.f28869e)) * 31) + this.f28870f.hashCode();
    }

    public String toString() {
        return "MuxerConfig(file=" + this.f28865a + ", recordingWidth=" + this.f28866b + ", recordingHeight=" + this.f28867c + ", frameRate=" + this.f28868d + ", bitRate=" + this.f28869e + ", mimeType=" + this.f28870f + ')';
    }

    public /* synthetic */ C7338a(File file, int i10, int i11, int i12, int i13, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, i10, i11, i12, i13, (i14 & 32) != 0 ? "video/avc" : str);
    }
}
