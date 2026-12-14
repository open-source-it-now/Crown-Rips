package p164N7;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: N7.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1742i {

    /* JADX INFO: renamed from: a */
    private final EnumC1743j f5754a;

    /* JADX INFO: renamed from: b */
    private final C1740g f5755b;

    public C1742i(EnumC1743j validationResult, C1740g c1740g) {
        Intrinsics.checkNotNullParameter(validationResult, "validationResult");
        this.f5754a = validationResult;
        this.f5755b = c1740g;
    }

    /* JADX INFO: renamed from: a */
    public final C1740g m6825a() {
        return this.f5755b;
    }

    /* JADX INFO: renamed from: b */
    public final EnumC1743j m6826b() {
        return this.f5754a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1742i)) {
            return false;
        }
        C1742i c1742i = (C1742i) obj;
        return this.f5754a == c1742i.f5754a && Intrinsics.m34617b(this.f5755b, c1742i.f5755b);
    }

    public int hashCode() {
        int iHashCode = this.f5754a.hashCode() * 31;
        C1740g c1740g = this.f5755b;
        return iHashCode + (c1740g == null ? 0 : c1740g.hashCode());
    }

    public String toString() {
        return "SignatureValidationResult(validationResult=" + this.f5754a + ", expoProjectInformation=" + this.f5755b + ")";
    }
}
