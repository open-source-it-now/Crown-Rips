package p405h4;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: h4.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6722m {

    /* JADX INFO: renamed from: a */
    private final int f26613a;

    /* JADX INFO: renamed from: b */
    private final int f26614b;

    /* JADX INFO: renamed from: c */
    private final int f26615c;

    /* JADX INFO: renamed from: d */
    private final int f26616d;

    public C6722m(int i10, int i11, int i12, int i13) {
        this.f26613a = i10;
        this.f26614b = i11;
        this.f26615c = i12;
        this.f26616d = i13;
    }

    /* JADX INFO: renamed from: a */
    public final int m29504a() {
        return this.f26616d;
    }

    /* JADX INFO: renamed from: b */
    public final int m29505b() {
        return this.f26613a;
    }

    /* JADX INFO: renamed from: c */
    public final int m29506c() {
        return this.f26615c;
    }

    /* JADX INFO: renamed from: d */
    public final int m29507d() {
        return this.f26614b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6722m)) {
            return false;
        }
        C6722m c6722m = (C6722m) obj;
        return this.f26613a == c6722m.f26613a && this.f26614b == c6722m.f26614b && this.f26615c == c6722m.f26615c && this.f26616d == c6722m.f26616d;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.f26613a) * 31) + Integer.hashCode(this.f26614b)) * 31) + Integer.hashCode(this.f26615c)) * 31) + Integer.hashCode(this.f26616d);
    }

    public String toString() {
        return "ColorEdges(left=" + this.f26613a + ", top=" + this.f26614b + ", right=" + this.f26615c + ", bottom=" + this.f26616d + ")";
    }

    public /* synthetic */ C6722m(int i10, int i11, int i12, int i13, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? -16777216 : i10, (i14 & 2) != 0 ? -16777216 : i11, (i14 & 4) != 0 ? -16777216 : i12, (i14 & 8) != 0 ? -16777216 : i13);
    }
}
