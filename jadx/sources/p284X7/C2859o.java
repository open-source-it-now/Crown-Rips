package p284X7;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X7.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2859o {

    /* JADX INFO: renamed from: a */
    private final String f10253a;

    public C2859o(String str) {
        this.f10253a = str;
    }

    /* JADX INFO: renamed from: a */
    public final String m11172a() {
        return this.f10253a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2859o) && Intrinsics.m34617b(this.f10253a, ((C2859o) obj).f10253a);
    }

    public int hashCode() {
        String str = this.f10253a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return "ResponsePartHeaderData(signature=" + this.f10253a + ")";
    }
}
