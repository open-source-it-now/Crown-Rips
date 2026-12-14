package p587vb;

/* JADX INFO: renamed from: vb.a */
/* JADX INFO: loaded from: classes.dex */
public class C9278a extends IllegalStateException {

    /* JADX INFO: renamed from: a */
    private Throwable f34849a;

    C9278a(String str, Throwable th) {
        super(str);
        this.f34849a = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f34849a;
    }
}
