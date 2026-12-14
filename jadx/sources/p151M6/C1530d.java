package p151M6;

import kotlin.jvm.internal.Intrinsics;
import p175O6.InterfaceC1820g;

/* JADX INFO: renamed from: M6.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1530d {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1820g f5091a;

    /* JADX INFO: renamed from: b */
    private final boolean f5092b;

    /* JADX INFO: renamed from: c */
    private final boolean f5093c;

    public C1530d(InterfaceC1820g path, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.f5091a = path;
        this.f5092b = z10;
        this.f5093c = z11;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m5804a() {
        return this.f5092b;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5805b() {
        return this.f5093c;
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC1528b m5806c(InterfaceC1820g source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return this.f5091a.mo7043K().mo5793f(source, this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1530d)) {
            return false;
        }
        C1530d c1530d = (C1530d) obj;
        return Intrinsics.m34617b(this.f5091a, c1530d.f5091a) && this.f5092b == c1530d.f5092b && this.f5093c == c1530d.f5093c;
    }

    public int hashCode() {
        return (((this.f5091a.hashCode() * 31) + Boolean.hashCode(this.f5092b)) * 31) + Boolean.hashCode(this.f5093c);
    }

    public String toString() {
        return "DestinationSpec(path=" + this.f5091a + ", overwrite=" + this.f5092b + ", isDirectory=" + this.f5093c + ")";
    }
}
