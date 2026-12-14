package p299Ya;

import p575ub.AbstractC9176g;

/* JADX INFO: renamed from: Ya.j */
/* JADX INFO: loaded from: classes.dex */
final class C3080j extends AbstractC3085o {

    /* JADX INFO: renamed from: e */
    private final int f11009e;

    /* JADX INFO: renamed from: f */
    private final int f11010f;

    /* JADX INFO: renamed from: g */
    private final int f11011g;

    private C3080j(b bVar) {
        super(bVar);
        this.f11009e = bVar.f11012e;
        this.f11010f = bVar.f11013f;
        this.f11011g = bVar.f11014g;
    }

    @Override // p299Ya.AbstractC3085o
    /* JADX INFO: renamed from: d */
    protected byte[] mo11937d() {
        byte[] bArrMo11937d = super.mo11937d();
        AbstractC9176g.m39396c(this.f11009e, bArrMo11937d, 16);
        AbstractC9176g.m39396c(this.f11010f, bArrMo11937d, 20);
        AbstractC9176g.m39396c(this.f11011g, bArrMo11937d, 24);
        return bArrMo11937d;
    }

    /* JADX INFO: renamed from: e */
    protected int m11962e() {
        return this.f11010f;
    }

    /* JADX INFO: renamed from: f */
    protected int m11963f() {
        return this.f11011g;
    }

    /* JADX INFO: renamed from: g */
    protected int m11964g() {
        return this.f11009e;
    }

    /* JADX INFO: renamed from: Ya.j$b */
    protected static class b extends AbstractC3085o.a {

        /* JADX INFO: renamed from: e */
        private int f11012e;

        /* JADX INFO: renamed from: f */
        private int f11013f;

        /* JADX INFO: renamed from: g */
        private int f11014g;

        protected b() {
            super(0);
            this.f11012e = 0;
            this.f11013f = 0;
            this.f11014g = 0;
        }

        /* JADX INFO: renamed from: l */
        protected AbstractC3085o m11968l() {
            return new C3080j(this);
        }

        /* JADX INFO: renamed from: n */
        protected b m11970n(int i10) {
            this.f11013f = i10;
            return this;
        }

        /* JADX INFO: renamed from: o */
        protected b m11971o(int i10) {
            this.f11014g = i10;
            return this;
        }

        /* JADX INFO: renamed from: p */
        protected b m11972p(int i10) {
            this.f11012e = i10;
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
