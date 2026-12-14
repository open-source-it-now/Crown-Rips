package p299Ya;

import p575ub.AbstractC9176g;

/* JADX INFO: renamed from: Ya.g */
/* JADX INFO: loaded from: classes.dex */
final class C3077g extends AbstractC3085o {

    /* JADX INFO: renamed from: e */
    private final int f10996e;

    /* JADX INFO: renamed from: f */
    private final int f10997f;

    /* JADX INFO: renamed from: g */
    private final int f10998g;

    private C3077g(b bVar) {
        super(bVar);
        this.f10996e = 0;
        this.f10997f = bVar.f10999e;
        this.f10998g = bVar.f11000f;
    }

    @Override // p299Ya.AbstractC3085o
    /* JADX INFO: renamed from: d */
    protected byte[] mo11937d() {
        byte[] bArrMo11937d = super.mo11937d();
        AbstractC9176g.m39396c(this.f10996e, bArrMo11937d, 16);
        AbstractC9176g.m39396c(this.f10997f, bArrMo11937d, 20);
        AbstractC9176g.m39396c(this.f10998g, bArrMo11937d, 24);
        return bArrMo11937d;
    }

    /* JADX INFO: renamed from: e */
    protected int m11938e() {
        return this.f10997f;
    }

    /* JADX INFO: renamed from: f */
    protected int m11939f() {
        return this.f10998g;
    }

    /* JADX INFO: renamed from: Ya.g$b */
    protected static class b extends AbstractC3085o.a {

        /* JADX INFO: renamed from: e */
        private int f10999e;

        /* JADX INFO: renamed from: f */
        private int f11000f;

        protected b() {
            super(2);
            this.f10999e = 0;
            this.f11000f = 0;
        }

        /* JADX INFO: renamed from: k */
        protected AbstractC3085o m11943k() {
            return new C3077g(this);
        }

        /* JADX INFO: renamed from: m */
        protected b m11945m(int i10) {
            this.f10999e = i10;
            return this;
        }

        /* JADX INFO: renamed from: n */
        protected b m11946n(int i10) {
            this.f11000f = i10;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p299Ya.AbstractC3085o.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public b mo11942e() {
            return this;
        }
    }
}
