package io.sentry;

/* JADX INFO: renamed from: io.sentry.i4 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
interface InterfaceC7463i4 {

    /* JADX INFO: renamed from: io.sentry.i4$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7463i4 {

        /* JADX INFO: renamed from: a */
        private static final a f29179a = new a();

        private a() {
        }

        /* JADX INFO: renamed from: c */
        static InterfaceC7463i4 m32279c() {
            return f29179a;
        }

        @Override // io.sentry.InterfaceC7463i4
        /* JADX INFO: renamed from: a */
        public void mo32277a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
            Thread.setDefaultUncaughtExceptionHandler(uncaughtExceptionHandler);
        }

        @Override // io.sentry.InterfaceC7463i4
        /* JADX INFO: renamed from: b */
        public Thread.UncaughtExceptionHandler mo32278b() {
            return Thread.getDefaultUncaughtExceptionHandler();
        }
    }

    /* JADX INFO: renamed from: a */
    void mo32277a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler);

    /* JADX INFO: renamed from: b */
    Thread.UncaughtExceptionHandler mo32278b();
}
