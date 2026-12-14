package io.sentry;

/* JADX INFO: renamed from: io.sentry.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7520o implements InterfaceC7347b0 {

    /* JADX INFO: renamed from: a */
    private static final ThreadLocal f29301a = new ThreadLocal();

    /* JADX INFO: renamed from: io.sentry.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a implements InterfaceC7411e0 {

        /* JADX INFO: renamed from: a */
        private final InterfaceC7046a0 f29302a;

        a(InterfaceC7046a0 interfaceC7046a0) {
            this.f29302a = interfaceC7046a0;
        }

        @Override // io.sentry.InterfaceC7411e0, java.lang.AutoCloseable
        public void close() {
            C7520o.f29301a.set(this.f29302a);
        }
    }

    @Override // io.sentry.InterfaceC7347b0
    /* JADX INFO: renamed from: b */
    public InterfaceC7411e0 mo30785b(InterfaceC7046a0 interfaceC7046a0) {
        InterfaceC7046a0 interfaceC7046a1 = get();
        f29301a.set(interfaceC7046a0);
        return new a(interfaceC7046a1);
    }

    @Override // io.sentry.InterfaceC7347b0
    public void close() {
        f29301a.remove();
    }

    @Override // io.sentry.InterfaceC7347b0
    public InterfaceC7046a0 get() {
        return (InterfaceC7046a0) f29301a.get();
    }

    @Override // io.sentry.InterfaceC7347b0
    /* JADX INFO: renamed from: a */
    public void mo30784a() {
    }
}
