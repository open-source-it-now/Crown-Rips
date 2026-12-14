package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.a0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C5769a0 extends AbstractC5766Y {
    C5769a0() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.AbstractC5766Y
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void mo24647n(Object obj, C5767Z c5767z) {
        ((AbstractC5788p) obj).f22376c = c5767z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.AbstractC5766Y
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public C5767Z mo24649p(C5767Z c5767z) {
        c5767z.m24659f();
        return c5767z;
    }

    @Override // com.google.protobuf.AbstractC5766Y
    /* JADX INFO: renamed from: h */
    void mo24642h(Object obj) {
        mo24641g(obj).m24659f();
    }

    @Override // com.google.protobuf.AbstractC5766Y
    /* JADX INFO: renamed from: o */
    boolean mo24648o(InterfaceC5759Q interfaceC5759Q) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.AbstractC5766Y
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public void mo24635a(C5767Z c5767z, int i10, int i11) {
        c5767z.m24662l(AbstractC5777e0.m24822c(i10, 5), Integer.valueOf(i11));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.AbstractC5766Y
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void mo24636b(C5767Z c5767z, int i10, long j10) {
        c5767z.m24662l(AbstractC5777e0.m24822c(i10, 1), Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.AbstractC5766Y
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void mo24637c(C5767Z c5767z, int i10, C5767Z c5767z2) {
        c5767z.m24662l(AbstractC5777e0.m24822c(i10, 3), c5767z2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.AbstractC5766Y
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void mo24638d(C5767Z c5767z, int i10, AbstractC5776e abstractC5776e) {
        c5767z.m24662l(AbstractC5777e0.m24822c(i10, 2), abstractC5776e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.AbstractC5766Y
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void mo24639e(C5767Z c5767z, int i10, long j10) {
        c5767z.m24662l(AbstractC5777e0.m24822c(i10, 0), Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.AbstractC5766Y
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public C5767Z mo24640f(Object obj) {
        C5767Z c5767zMo24641g = mo24641g(obj);
        if (c5767zMo24641g != C5767Z.m24651c()) {
            return c5767zMo24641g;
        }
        C5767Z c5767zM24655i = C5767Z.m24655i();
        mo24647n(obj, c5767zM24655i);
        return c5767zM24655i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.AbstractC5766Y
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public C5767Z mo24641g(Object obj) {
        return ((AbstractC5788p) obj).f22376c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.AbstractC5766Y
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public C5767Z mo24643i(C5767Z c5767z, C5767Z c5767z2) {
        if (C5767Z.m24651c().equals(c5767z2)) {
            return c5767z;
        }
        return C5767Z.m24651c().equals(c5767z) ? C5767Z.m24654h(c5767z, c5767z2) : c5767z.m24660g(c5767z2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.AbstractC5766Y
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public C5767Z mo24645l() {
        return C5767Z.m24655i();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.protobuf.AbstractC5766Y
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void mo24646m(Object obj, C5767Z c5767z) {
        mo24647n(obj, c5767z);
    }
}
