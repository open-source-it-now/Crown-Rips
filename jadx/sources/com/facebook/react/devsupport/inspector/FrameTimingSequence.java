package com.facebook.react.devsupport.inspector;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class FrameTimingSequence {

    /* JADX INFO: renamed from: a */
    private final int f18571a;

    /* JADX INFO: renamed from: b */
    private final int f18572b;

    /* JADX INFO: renamed from: c */
    private final long f18573c;

    /* JADX INFO: renamed from: d */
    private final long f18574d;

    /* JADX INFO: renamed from: e */
    private final byte[] f18575e;

    public FrameTimingSequence(int i10, int i11, long j10, long j11, byte[] bArr) {
        this.f18571a = i10;
        this.f18572b = i11;
        this.f18573c = j10;
        this.f18574d = j11;
        this.f18575e = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FrameTimingSequence)) {
            return false;
        }
        FrameTimingSequence frameTimingSequence = (FrameTimingSequence) obj;
        return this.f18571a == frameTimingSequence.f18571a && this.f18572b == frameTimingSequence.f18572b && this.f18573c == frameTimingSequence.f18573c && this.f18574d == frameTimingSequence.f18574d && Intrinsics.m34617b(this.f18575e, frameTimingSequence.f18575e);
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.f18571a) * 31) + Integer.hashCode(this.f18572b)) * 31) + Long.hashCode(this.f18573c)) * 31) + Long.hashCode(this.f18574d)) * 31;
        byte[] bArr = this.f18575e;
        return iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr));
    }

    public String toString() {
        return "FrameTimingSequence(id=" + this.f18571a + ", threadId=" + this.f18572b + ", beginTimestamp=" + this.f18573c + ", endTimestamp=" + this.f18574d + ", screenshot=" + Arrays.toString(this.f18575e) + ")";
    }
}
