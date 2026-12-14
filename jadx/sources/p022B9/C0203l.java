package p022B9;

/* JADX INFO: renamed from: B9.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C0203l {

    /* JADX INFO: renamed from: a */
    private final Object f731a;

    /* JADX INFO: renamed from: b */
    private final Thread f732b = Thread.currentThread();

    C0203l(Object obj) {
        this.f731a = obj;
    }

    /* JADX INFO: renamed from: a */
    public Object m806a() {
        if (m807b()) {
            return this.f731a;
        }
        throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
    }

    /* JADX INFO: renamed from: b */
    public boolean m807b() {
        return this.f732b == Thread.currentThread();
    }
}
