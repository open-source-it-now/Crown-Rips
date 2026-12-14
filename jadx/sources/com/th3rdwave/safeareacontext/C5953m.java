package com.th3rdwave.safeareacontext;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.th3rdwave.safeareacontext.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5953m {

    /* JADX INFO: renamed from: a */
    private final EnumC5952l f22742a;

    /* JADX INFO: renamed from: b */
    private final EnumC5952l f22743b;

    /* JADX INFO: renamed from: c */
    private final EnumC5952l f22744c;

    /* JADX INFO: renamed from: d */
    private final EnumC5952l f22745d;

    public C5953m(EnumC5952l top, EnumC5952l right, EnumC5952l bottom, EnumC5952l left) {
        Intrinsics.checkNotNullParameter(top, "top");
        Intrinsics.checkNotNullParameter(right, "right");
        Intrinsics.checkNotNullParameter(bottom, "bottom");
        Intrinsics.checkNotNullParameter(left, "left");
        this.f22742a = top;
        this.f22743b = right;
        this.f22744c = bottom;
        this.f22745d = left;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5953m)) {
            return false;
        }
        C5953m c5953m = (C5953m) obj;
        return this.f22742a == c5953m.f22742a && this.f22743b == c5953m.f22743b && this.f22744c == c5953m.f22744c && this.f22745d == c5953m.f22745d;
    }

    public int hashCode() {
        return (((((this.f22742a.hashCode() * 31) + this.f22743b.hashCode()) * 31) + this.f22744c.hashCode()) * 31) + this.f22745d.hashCode();
    }

    public String toString() {
        return "SafeAreaViewEdges(top=" + this.f22742a + ", right=" + this.f22743b + ", bottom=" + this.f22744c + ", left=" + this.f22745d + ")";
    }
}
