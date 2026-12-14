package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C3641z implements InterfaceC3640y {
    C3641z() {
    }

    /* JADX INFO: renamed from: d */
    static AbstractC3636u.b m15606d(Object obj, long j10) {
        return (AbstractC3636u.b) AbstractC3621i0.m15386z(obj, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3640y
    /* JADX INFO: renamed from: a */
    public void mo15603a(Object obj, Object obj2, long j10) {
        AbstractC3636u.b bVarM15606d = m15606d(obj, j10);
        AbstractC3636u.b bVarM15606d2 = m15606d(obj2, j10);
        int size = bVarM15606d.size();
        int size2 = bVarM15606d2.size();
        if (size > 0 && size2 > 0) {
            if (!bVarM15606d.mo15069B()) {
                bVarM15606d = bVarM15606d.mo14937j(size2 + size);
            }
            bVarM15606d.addAll(bVarM15606d2);
        }
        if (size > 0) {
            bVarM15606d2 = bVarM15606d;
        }
        AbstractC3621i0.m15358O(obj, j10, bVarM15606d2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3640y
    /* JADX INFO: renamed from: b */
    public void mo15604b(Object obj, long j10) {
        m15606d(obj, j10).mo15071h();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3640y
    /* JADX INFO: renamed from: c */
    public List mo15605c(Object obj, long j10) {
        AbstractC3636u.b bVarM15606d = m15606d(obj, j10);
        if (bVarM15606d.mo15069B()) {
            return bVarM15606d;
        }
        int size = bVarM15606d.size();
        AbstractC3636u.b bVarMo14937j = bVarM15606d.mo14937j(size == 0 ? 10 : size * 2);
        AbstractC3621i0.m15358O(obj, j10, bVarMo14937j);
        return bVarMo14937j;
    }
}
