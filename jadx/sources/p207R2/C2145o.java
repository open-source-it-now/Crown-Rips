package p207R2;

import com.google.android.gms.common.api.Api;

/* JADX INFO: renamed from: R2.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2145o implements InterfaceC2146p {

    /* JADX INFO: renamed from: d */
    public static final InterfaceC2146p f7309d = m8218d(Api.BaseClientBuilder.API_PRIORITY_OTHER, true, true);

    /* JADX INFO: renamed from: a */
    int f7310a;

    /* JADX INFO: renamed from: b */
    boolean f7311b;

    /* JADX INFO: renamed from: c */
    boolean f7312c;

    private C2145o(int i10, boolean z10, boolean z11) {
        this.f7310a = i10;
        this.f7311b = z10;
        this.f7312c = z11;
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC2146p m8218d(int i10, boolean z10, boolean z11) {
        return new C2145o(i10, z10, z11);
    }

    @Override // p207R2.InterfaceC2146p
    /* JADX INFO: renamed from: a */
    public boolean mo8219a() {
        return this.f7312c;
    }

    @Override // p207R2.InterfaceC2146p
    /* JADX INFO: renamed from: b */
    public boolean mo8220b() {
        return this.f7311b;
    }

    @Override // p207R2.InterfaceC2146p
    /* JADX INFO: renamed from: c */
    public int mo8221c() {
        return this.f7310a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2145o)) {
            return false;
        }
        C2145o c2145o = (C2145o) obj;
        return this.f7310a == c2145o.f7310a && this.f7311b == c2145o.f7311b && this.f7312c == c2145o.f7312c;
    }

    public int hashCode() {
        return (this.f7310a ^ (this.f7311b ? 4194304 : 0)) ^ (this.f7312c ? 8388608 : 0);
    }
}
