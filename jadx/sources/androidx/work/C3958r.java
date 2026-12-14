package androidx.work;

import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: androidx.work.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3958r extends AbstractC3965y {
    C3958r(a aVar) {
        super(aVar.f16262b, aVar.f16263c, aVar.f16264d);
    }

    /* JADX INFO: renamed from: androidx.work.r$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC3965y.a {
        public a(Class cls, long j10, TimeUnit timeUnit, long j11, TimeUnit timeUnit2) {
            super(cls);
            this.f16263c.m6512e(timeUnit.toMillis(j10), timeUnit2.toMillis(j11));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.work.AbstractC3965y.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public C3958r mo17993c() {
            if (this.f16261a && this.f16263c.f5528j.m17816h()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new C3958r(this);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.work.AbstractC3965y.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public a mo17994d() {
            return this;
        }
    }
}
