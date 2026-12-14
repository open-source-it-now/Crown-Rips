package com.google.protobuf;

import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C5798z implements InterfaceC5797y {
    C5798z() {
    }

    /* JADX INFO: renamed from: h */
    private static C5796x m25015h(Object obj, Object obj2) {
        C5796x c5796xM25007n = (C5796x) obj;
        C5796x c5796x = (C5796x) obj2;
        if (!c5796x.isEmpty()) {
            if (!c5796xM25007n.m25004k()) {
                c5796xM25007n = c5796xM25007n.m25007n();
            }
            c5796xM25007n.m25006m(c5796x);
        }
        return c5796xM25007n;
    }

    @Override // com.google.protobuf.InterfaceC5797y
    /* JADX INFO: renamed from: a */
    public Object mo25008a(Object obj, Object obj2) {
        return m25015h(obj, obj2);
    }

    @Override // com.google.protobuf.InterfaceC5797y
    /* JADX INFO: renamed from: b */
    public Object mo25009b(Object obj) {
        ((C5796x) obj).m25005l();
        return obj;
    }

    @Override // com.google.protobuf.InterfaceC5797y
    /* JADX INFO: renamed from: c */
    public C5795w.a mo25010c(Object obj) {
        return ((C5795w) obj).m24996a();
    }

    @Override // com.google.protobuf.InterfaceC5797y
    /* JADX INFO: renamed from: d */
    public Map mo25011d(Object obj) {
        return (C5796x) obj;
    }

    @Override // com.google.protobuf.InterfaceC5797y
    /* JADX INFO: renamed from: e */
    public Object mo25012e(Object obj) {
        return C5796x.m25000e().m25007n();
    }

    @Override // com.google.protobuf.InterfaceC5797y
    /* JADX INFO: renamed from: f */
    public boolean mo25013f(Object obj) {
        return !((C5796x) obj).m25004k();
    }

    @Override // com.google.protobuf.InterfaceC5797y
    /* JADX INFO: renamed from: g */
    public Map mo25014g(Object obj) {
        return (C5796x) obj;
    }
}
