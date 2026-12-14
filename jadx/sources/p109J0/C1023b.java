package p109J0;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: renamed from: J0.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1023b {

    /* JADX INFO: renamed from: a */
    private boolean f3381a;

    /* JADX INFO: renamed from: b */
    private boolean f3382b;

    /* JADX INFO: renamed from: c */
    private boolean f3383c;

    /* JADX INFO: renamed from: d */
    private boolean f3384d;

    public C1023b(boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f3381a = z10;
        this.f3382b = z11;
        this.f3383c = z12;
        this.f3384d = z13;
    }

    /* JADX INFO: renamed from: a */
    public boolean m3930a() {
        return this.f3381a;
    }

    /* JADX INFO: renamed from: b */
    public boolean m3931b() {
        return this.f3383c;
    }

    /* JADX INFO: renamed from: c */
    public boolean m3932c() {
        return this.f3384d;
    }

    /* JADX INFO: renamed from: d */
    public boolean m3933d() {
        return this.f3382b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1023b)) {
            return false;
        }
        C1023b c1023b = (C1023b) obj;
        return this.f3381a == c1023b.f3381a && this.f3382b == c1023b.f3382b && this.f3383c == c1023b.f3383c && this.f3384d == c1023b.f3384d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public int hashCode() {
        ?? r10 = this.f3381a;
        int i10 = r10;
        if (this.f3382b) {
            i10 = r10 + 16;
        }
        int i11 = i10;
        if (this.f3383c) {
            i11 = i10 + UserVerificationMethods.USER_VERIFY_HANDPRINT;
        }
        return this.f3384d ? i11 + 4096 : i11;
    }

    public String toString() {
        return String.format("[ Connected=%b Validated=%b Metered=%b NotRoaming=%b ]", Boolean.valueOf(this.f3381a), Boolean.valueOf(this.f3382b), Boolean.valueOf(this.f3383c), Boolean.valueOf(this.f3384d));
    }
}
