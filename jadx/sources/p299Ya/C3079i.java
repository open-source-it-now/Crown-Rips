package p299Ya;

import p575ub.AbstractC9176g;

/* JADX INFO: renamed from: Ya.i */
/* JADX INFO: loaded from: classes.dex */
final class C3079i extends AbstractC3085o {

    /* JADX INFO: renamed from: e */
    private final int f11003e;

    /* JADX INFO: renamed from: f */
    private final int f11004f;

    /* JADX INFO: renamed from: g */
    private final int f11005g;

    private C3079i(b bVar) {
        super(bVar);
        this.f11003e = bVar.f11006e;
        this.f11004f = bVar.f11007f;
        this.f11005g = bVar.f11008g;
    }

    @Override // p299Ya.AbstractC3085o
    /* JADX INFO: renamed from: d */
    protected byte[] mo11937d() {
        byte[] bArrMo11937d = super.mo11937d();
        AbstractC9176g.m39396c(this.f11003e, bArrMo11937d, 16);
        AbstractC9176g.m39396c(this.f11004f, bArrMo11937d, 20);
        AbstractC9176g.m39396c(this.f11005g, bArrMo11937d, 24);
        return bArrMo11937d;
    }

    /* JADX INFO: renamed from: e */
    protected int m11951e() {
        return this.f11003e;
    }

    /* JADX INFO: renamed from: f */
    protected int m11952f() {
        return this.f11004f;
    }

    /* JADX INFO: renamed from: g */
    protected int m11953g() {
        return this.f11005g;
    }

    /* JADX INFO: renamed from: Ya.i$b */
    protected static class b extends AbstractC3085o.a {

        /* JADX INFO: renamed from: e */
        private int f11006e;

        /* JADX INFO: renamed from: f */
        private int f11007f;

        /* JADX INFO: renamed from: g */
        private int f11008g;

        protected b() {
            super(1);
            this.f11006e = 0;
            this.f11007f = 0;
            this.f11008g = 0;
        }

        /* JADX INFO: renamed from: l */
        protected AbstractC3085o m11957l() {
            return new C3079i(this);
        }

        /* JADX INFO: renamed from: n */
        protected b m11959n(int i10) {
            this.f11006e = i10;
            return this;
        }

        /* JADX INFO: renamed from: o */
        protected b m11960o(int i10) {
            this.f11007f = i10;
            return this;
        }

        /* JADX INFO: renamed from: p */
        protected b m11961p(int i10) {
            this.f11008g = i10;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p299Ya.AbstractC3085o.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public b mo11942e() {
            return this;
        }
    }
}
