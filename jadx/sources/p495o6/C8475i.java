package p495o6;

/* JADX INFO: renamed from: o6.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8475i {

    /* JADX INFO: renamed from: a */
    private final int f32163a;

    /* JADX INFO: renamed from: b */
    private final boolean f32164b;

    /* JADX INFO: renamed from: c */
    private final boolean f32165c;

    public C8475i(int i10, boolean z10, boolean z11) {
        this.f32163a = i10;
        this.f32164b = z10;
        this.f32165c = z11;
    }

    /* JADX INFO: renamed from: a */
    public final int m36642a() {
        return this.f32163a;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m36643b() {
        return this.f32165c;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m36644c() {
        return this.f32164b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8475i)) {
            return false;
        }
        C8475i c8475i = (C8475i) obj;
        return this.f32163a == c8475i.f32163a && this.f32164b == c8475i.f32164b && this.f32165c == c8475i.f32165c;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f32163a) * 31) + Boolean.hashCode(this.f32164b)) * 31) + Boolean.hashCode(this.f32165c);
    }

    public String toString() {
        return "KeystoreDetail(code=" + this.f32163a + ", transient=" + this.f32164b + ", systemError=" + this.f32165c + ")";
    }
}
