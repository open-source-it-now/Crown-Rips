package p308Z7;

import expo.modules.updates.reloadscreen.SpinnerSize;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Z7.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3158f {

    /* JADX INFO: renamed from: a */
    private final boolean f11262a;

    /* JADX INFO: renamed from: b */
    private final int f11263b;

    /* JADX INFO: renamed from: c */
    private final SpinnerSize f11264c;

    public C3158f(boolean z10, int i10, SpinnerSize size) {
        Intrinsics.checkNotNullParameter(size, "size");
        this.f11262a = z10;
        this.f11263b = i10;
        this.f11264c = size;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C3158f m12292b(C3158f c3158f, boolean z10, int i10, SpinnerSize spinnerSize, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = c3158f.f11262a;
        }
        if ((i11 & 2) != 0) {
            i10 = c3158f.f11263b;
        }
        if ((i11 & 4) != 0) {
            spinnerSize = c3158f.f11264c;
        }
        return c3158f.m12293a(z10, i10, spinnerSize);
    }

    /* JADX INFO: renamed from: a */
    public final C3158f m12293a(boolean z10, int i10, SpinnerSize size) {
        Intrinsics.checkNotNullParameter(size, "size");
        return new C3158f(z10, i10, size);
    }

    /* JADX INFO: renamed from: c */
    public final int m12294c() {
        return this.f11263b;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m12295d() {
        return this.f11262a;
    }

    /* JADX INFO: renamed from: e */
    public final SpinnerSize m12296e() {
        return this.f11264c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3158f)) {
            return false;
        }
        C3158f c3158f = (C3158f) obj;
        return this.f11262a == c3158f.f11262a && this.f11263b == c3158f.f11263b && this.f11264c == c3158f.f11264c;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.f11262a) * 31) + Integer.hashCode(this.f11263b)) * 31) + this.f11264c.hashCode();
    }

    public String toString() {
        return "SpinnerConfiguration(enabled=" + this.f11262a + ", color=" + this.f11263b + ", size=" + this.f11264c + ")";
    }
}
