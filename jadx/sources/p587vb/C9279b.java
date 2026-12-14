package p587vb;

/* JADX INFO: renamed from: vb.b */
/* JADX INFO: loaded from: classes.dex */
public class C9279b extends IllegalStateException {

    /* JADX INFO: renamed from: a */
    private Throwable f34850a;

    C9279b(String str, Throwable th) {
        super(str);
        this.f34850a = th;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f34850a;
    }
}
