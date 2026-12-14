package androidx.work;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import p157N0.C1689p;

/* JADX INFO: renamed from: androidx.work.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3965y {

    /* JADX INFO: renamed from: a */
    private UUID f16258a;

    /* JADX INFO: renamed from: b */
    private C1689p f16259b;

    /* JADX INFO: renamed from: c */
    private Set f16260c;

    /* JADX INFO: renamed from: androidx.work.y$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class a {

        /* JADX INFO: renamed from: c */
        C1689p f16263c;

        /* JADX INFO: renamed from: e */
        Class f16265e;

        /* JADX INFO: renamed from: a */
        boolean f16261a = false;

        /* JADX INFO: renamed from: d */
        Set f16264d = new HashSet();

        /* JADX INFO: renamed from: b */
        UUID f16262b = UUID.randomUUID();

        a(Class cls) {
            this.f16265e = cls;
            this.f16263c = new C1689p(this.f16262b.toString(), cls.getName());
            m18008a(cls.getName());
        }

        /* JADX INFO: renamed from: a */
        public final a m18008a(String str) {
            this.f16264d.add(str);
            return mo17994d();
        }

        /* JADX INFO: renamed from: b */
        public final AbstractC3965y m18009b() {
            AbstractC3965y abstractC3965yMo17993c = mo17993c();
            C3924c c3924c = this.f16263c.f5528j;
            boolean z10 = c3924c.m17813e() || c3924c.m17814f() || c3924c.m17815g() || c3924c.m17816h();
            if (this.f16263c.f5535q && z10) {
                throw new IllegalArgumentException("Expedited jobs only support network and storage constraints");
            }
            this.f16262b = UUID.randomUUID();
            C1689p c1689p = new C1689p(this.f16263c);
            this.f16263c = c1689p;
            c1689p.f5519a = this.f16262b.toString();
            return abstractC3965yMo17993c;
        }

        /* JADX INFO: renamed from: c */
        abstract AbstractC3965y mo17993c();

        /* JADX INFO: renamed from: d */
        abstract a mo17994d();

        /* JADX INFO: renamed from: e */
        public final a m18010e(C3924c c3924c) {
            this.f16263c.f5528j = c3924c;
            return mo17994d();
        }

        /* JADX INFO: renamed from: f */
        public a m18011f(long j10, TimeUnit timeUnit) {
            this.f16263c.f5525g = timeUnit.toMillis(j10);
            if (Long.MAX_VALUE - System.currentTimeMillis() > this.f16263c.f5525g) {
                return mo17994d();
            }
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }

        /* JADX INFO: renamed from: g */
        public final a m18012g(C3926e c3926e) {
            this.f16263c.f5523e = c3926e;
            return mo17994d();
        }
    }

    protected AbstractC3965y(UUID uuid, C1689p c1689p, Set set) {
        this.f16258a = uuid;
        this.f16259b = c1689p;
        this.f16260c = set;
    }

    /* JADX INFO: renamed from: a */
    public String m18005a() {
        return this.f16258a.toString();
    }

    /* JADX INFO: renamed from: b */
    public Set m18006b() {
        return this.f16260c;
    }

    /* JADX INFO: renamed from: c */
    public C1689p m18007c() {
        return this.f16259b;
    }
}
