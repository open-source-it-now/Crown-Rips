package p013B0;

import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;

/* JADX INFO: renamed from: B0.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0117m {

    /* JADX INFO: renamed from: a */
    private final Executor f461a;

    /* JADX INFO: renamed from: b */
    private final boolean f462b;

    /* JADX INFO: renamed from: c */
    private final Set f463c;

    /* JADX INFO: renamed from: B0.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final Executor f464a;

        /* JADX INFO: renamed from: b */
        private boolean f465b = true;

        /* JADX INFO: renamed from: c */
        private Set f466c = null;

        public a(Executor executor) {
            this.f464a = executor;
        }

        /* JADX INFO: renamed from: a */
        public C0117m m504a() {
            Set set = this.f466c;
            if (set == null || this.f465b) {
                return new C0117m(this.f464a, this.f465b, set);
            }
            throw new IllegalStateException("Can't specify profiles to load without running UI thread startup tasks");
        }
    }

    C0117m(Executor executor, boolean z10, Set set) {
        this.f461a = executor;
        this.f462b = z10;
        this.f463c = set;
    }

    /* JADX INFO: renamed from: a */
    public void m500a(BiConsumer biConsumer) {
        biConsumer.accept(0, this.f461a);
        if (!this.f462b) {
            biConsumer.accept(1, Boolean.FALSE);
        }
        if (this.f463c != null) {
            biConsumer.accept(2, this.f463c);
        }
    }

    /* JADX INFO: renamed from: b */
    public Executor m501b() {
        return this.f461a;
    }

    /* JADX INFO: renamed from: c */
    public Set m502c() {
        return this.f463c;
    }

    /* JADX INFO: renamed from: d */
    public boolean m503d() {
        return this.f462b;
    }
}
