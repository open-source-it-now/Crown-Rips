package androidx.work;

/* JADX INFO: renamed from: androidx.work.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3956p {

    /* JADX INFO: renamed from: a */
    public static final b.c f16244a;

    /* JADX INFO: renamed from: b */
    public static final b.C9565b f16245b;

    /* JADX INFO: renamed from: androidx.work.p$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class b {

        /* JADX INFO: renamed from: androidx.work.p$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a extends b {

            /* JADX INFO: renamed from: a */
            private final Throwable f16246a;

            public a(Throwable th) {
                this.f16246a = th;
            }

            /* JADX INFO: renamed from: a */
            public Throwable m17997a() {
                return this.f16246a;
            }

            public String toString() {
                return String.format("FAILURE (%s)", this.f16246a.getMessage());
            }
        }

        /* JADX INFO: renamed from: androidx.work.p$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9565b extends b {
            public String toString() {
                return "IN_PROGRESS";
            }

            private C9565b() {
            }
        }

        /* JADX INFO: renamed from: androidx.work.p$b$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class c extends b {
            public String toString() {
                return "SUCCESS";
            }

            private c() {
            }
        }

        b() {
        }
    }

    static {
        f16244a = new b.c();
        f16245b = new b.C9565b();
    }
}
