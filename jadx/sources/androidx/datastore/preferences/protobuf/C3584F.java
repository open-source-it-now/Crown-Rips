package androidx.datastore.preferences.protobuf;

import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.F */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C3584F implements InterfaceC3583E {
    C3584F() {
    }

    /* JADX INFO: renamed from: i */
    private static int m14832i(int i10, Object obj, Object obj2) {
        C3582D c3582d = (C3582D) obj;
        C3581C c3581c = (C3581C) obj2;
        int iM14811a = 0;
        if (c3582d.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : c3582d.entrySet()) {
            iM14811a += c3581c.m14811a(i10, entry.getKey(), entry.getValue());
        }
        return iM14811a;
    }

    /* JADX INFO: renamed from: j */
    private static C3582D m14833j(Object obj, Object obj2) {
        C3582D c3582dM14823n = (C3582D) obj;
        C3582D c3582d = (C3582D) obj2;
        if (!c3582d.isEmpty()) {
            if (!c3582dM14823n.m14820k()) {
                c3582dM14823n = c3582dM14823n.m14823n();
            }
            c3582dM14823n.m14822m(c3582d);
        }
        return c3582dM14823n;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3583E
    /* JADX INFO: renamed from: a */
    public Object mo14824a(Object obj, Object obj2) {
        return m14833j(obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3583E
    /* JADX INFO: renamed from: b */
    public Object mo14825b(Object obj) {
        ((C3582D) obj).m14821l();
        return obj;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3583E
    /* JADX INFO: renamed from: c */
    public C3581C.a mo14826c(Object obj) {
        return ((C3581C) obj).m14812c();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3583E
    /* JADX INFO: renamed from: d */
    public Map mo14827d(Object obj) {
        return (C3582D) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3583E
    /* JADX INFO: renamed from: e */
    public Object mo14828e(Object obj) {
        return C3582D.m14816e().m14823n();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3583E
    /* JADX INFO: renamed from: f */
    public boolean mo14829f(Object obj) {
        return !((C3582D) obj).m14820k();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3583E
    /* JADX INFO: renamed from: g */
    public Map mo14830g(Object obj) {
        return (C3582D) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3583E
    /* JADX INFO: renamed from: h */
    public int mo14831h(int i10, Object obj, Object obj2) {
        return m14832i(i10, obj, obj2);
    }
}
