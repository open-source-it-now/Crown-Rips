package io.sentry.transport;

/* JADX INFO: renamed from: io.sentry.transport.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7636B {

    /* JADX INFO: renamed from: io.sentry.transport.B$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b extends AbstractC7636B {

        /* JADX INFO: renamed from: a */
        private final int f29768a;

        b(int i10) {
            super();
            this.f29768a = i10;
        }

        @Override // io.sentry.transport.AbstractC7636B
        /* JADX INFO: renamed from: c */
        public int mo33265c() {
            return this.f29768a;
        }

        @Override // io.sentry.transport.AbstractC7636B
        /* JADX INFO: renamed from: d */
        public boolean mo33266d() {
            return false;
        }
    }

    /* JADX INFO: renamed from: io.sentry.transport.B$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c extends AbstractC7636B {

        /* JADX INFO: renamed from: a */
        static final c f29769a = new c();

        private c() {
            super();
        }

        @Override // io.sentry.transport.AbstractC7636B
        /* JADX INFO: renamed from: c */
        public int mo33265c() {
            return -1;
        }

        @Override // io.sentry.transport.AbstractC7636B
        /* JADX INFO: renamed from: d */
        public boolean mo33266d() {
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC7636B m33262a() {
        return m33263b(-1);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC7636B m33263b(int i10) {
        return new b(i10);
    }

    /* JADX INFO: renamed from: e */
    public static AbstractC7636B m33264e() {
        return c.f29769a;
    }

    /* JADX INFO: renamed from: c */
    public abstract int mo33265c();

    /* JADX INFO: renamed from: d */
    public abstract boolean mo33266d();

    private AbstractC7636B() {
    }
}
