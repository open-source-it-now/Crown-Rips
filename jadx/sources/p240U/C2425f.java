package p240U;

/* JADX INFO: renamed from: U.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2425f extends AbstractC2412D {

    /* JADX INFO: renamed from: b */
    private final Object f8312b;

    /* JADX INFO: renamed from: c */
    private final int f8313c;

    public C2425f(Object obj, int i10, int i11) {
        super(i11, null);
        this.f8312b = obj;
        this.f8313c = i10;
    }

    /* JADX INFO: renamed from: b */
    public final void m9381b() {
        Object obj = this.f8312b;
        if ((obj != null ? obj.hashCode() : 0) != this.f8313c) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
        }
    }

    /* JADX INFO: renamed from: c */
    public final Object m9382c() {
        return this.f8312b;
    }
}
