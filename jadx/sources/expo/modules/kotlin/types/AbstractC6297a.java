package expo.modules.kotlin.types;

import p259V6.C2676d;
import p357d7.C6039t;

/* JADX INFO: renamed from: expo.modules.kotlin.types.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6297a implements InterfaceC6298b {
    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: a */
    public Object mo26960a(Object obj, C2676d c2676d, boolean z10) throws C6039t {
        if (obj != null) {
            return mo26962d(obj, c2676d, z10);
        }
        throw new C6039t();
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: b */
    public boolean mo26961b() {
        return InterfaceC6298b.a.m26965b(this);
    }

    /* JADX INFO: renamed from: d */
    public abstract Object mo26962d(Object obj, C2676d c2676d, boolean z10);
}
