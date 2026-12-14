package p387fa;

/* JADX INFO: renamed from: fa.x */
/* JADX INFO: loaded from: classes3.dex */
public class C6619x extends IllegalStateException {

    /* JADX INFO: renamed from: a */
    private Throwable f25871a;

    public C6619x(String str) {
        super(str);
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.f25871a;
    }

    public C6619x(String str, Throwable th) {
        super(str);
        this.f25871a = th;
    }
}
