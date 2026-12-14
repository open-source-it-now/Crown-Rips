package com.th3rdwave.safeareacontext;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.th3rdwave.safeareacontext.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5954n {

    /* JADX INFO: renamed from: a */
    private final C5941a f22746a;

    /* JADX INFO: renamed from: b */
    private final EnumC5955o f22747b;

    /* JADX INFO: renamed from: c */
    private final C5953m f22748c;

    public C5954n(C5941a insets, EnumC5955o mode, C5953m edges) {
        Intrinsics.checkNotNullParameter(insets, "insets");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(edges, "edges");
        this.f22746a = insets;
        this.f22747b = mode;
        this.f22748c = edges;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5954n)) {
            return false;
        }
        C5954n c5954n = (C5954n) obj;
        return Intrinsics.m34617b(this.f22746a, c5954n.f22746a) && this.f22747b == c5954n.f22747b && Intrinsics.m34617b(this.f22748c, c5954n.f22748c);
    }

    public int hashCode() {
        return (((this.f22746a.hashCode() * 31) + this.f22747b.hashCode()) * 31) + this.f22748c.hashCode();
    }

    public String toString() {
        return "SafeAreaViewLocalData(insets=" + this.f22746a + ", mode=" + this.f22747b + ", edges=" + this.f22748c + ")";
    }
}
