package p525q9;

import kotlin.jvm.internal.Intrinsics;
import p449k9.C7918b;

/* JADX INFO: renamed from: q9.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8813f {

    /* JADX INFO: renamed from: a */
    private final C7918b f32983a;

    /* JADX INFO: renamed from: b */
    private final int f32984b;

    public C8813f(C7918b classId, int i10) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        this.f32983a = classId;
        this.f32984b = i10;
    }

    /* JADX INFO: renamed from: a */
    public final C7918b m37698a() {
        return this.f32983a;
    }

    /* JADX INFO: renamed from: b */
    public final int m37699b() {
        return this.f32984b;
    }

    /* JADX INFO: renamed from: c */
    public final int m37700c() {
        return this.f32984b;
    }

    /* JADX INFO: renamed from: d */
    public final C7918b m37701d() {
        return this.f32983a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8813f)) {
            return false;
        }
        C8813f c8813f = (C8813f) obj;
        return Intrinsics.m34617b(this.f32983a, c8813f.f32983a) && this.f32984b == c8813f.f32984b;
    }

    public int hashCode() {
        return (this.f32983a.hashCode() * 31) + Integer.hashCode(this.f32984b);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        int i10 = this.f32984b;
        for (int i11 = 0; i11 < i10; i11++) {
            sb2.append("kotlin/Array<");
        }
        sb2.append(this.f32983a);
        int i12 = this.f32984b;
        for (int i13 = 0; i13 < i12; i13++) {
            sb2.append(">");
        }
        return sb2.toString();
    }
}
