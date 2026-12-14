package androidx.work;

/* JADX INFO: renamed from: androidx.work.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3955o extends AbstractC3965y {
    C3955o(a aVar) {
        super(aVar.f16262b, aVar.f16263c, aVar.f16264d);
    }

    /* JADX INFO: renamed from: d */
    public static C3955o m17992d(Class cls) {
        return (C3955o) new a(cls).m18009b();
    }

    /* JADX INFO: renamed from: androidx.work.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC3965y.a {
        public a(Class cls) {
            super(cls);
            this.f16263c.f5522d = OverwritingInputMerger.class.getName();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.work.AbstractC3965y.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public C3955o mo17993c() {
            if (this.f16261a && this.f16263c.f5528j.m17816h()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new C3955o(this);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.work.AbstractC3965y.a
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public a mo17994d() {
            return this;
        }
    }
}
