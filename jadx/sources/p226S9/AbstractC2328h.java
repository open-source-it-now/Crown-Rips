package p226S9;

import p214R9.EnumC2203a;
import p238T9.C2388h;
import p238T9.InterfaceC2391k;

/* JADX INFO: renamed from: S9.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract /* synthetic */ class AbstractC2328h {
    /* JADX INFO: renamed from: a */
    public static final InterfaceC2322b m9124a(InterfaceC2322b interfaceC2322b, int i10, EnumC2203a enumC2203a) {
        if (i10 < 0 && i10 != -2 && i10 != -1) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i10).toString());
        }
        if (i10 == -1 && enumC2203a != EnumC2203a.SUSPEND) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i10 == -1) {
            enumC2203a = EnumC2203a.DROP_OLDEST;
            i10 = 0;
        }
        int i11 = i10;
        EnumC2203a enumC2203a2 = enumC2203a;
        if (interfaceC2322b instanceof InterfaceC2391k) {
            return InterfaceC2391k.a.m9335a((InterfaceC2391k) interfaceC2322b, null, i11, enumC2203a2, 1, null);
        }
        return new C2388h(interfaceC2322b, null, i11, enumC2203a2, 2, null);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ InterfaceC2322b m9125b(InterfaceC2322b interfaceC2322b, int i10, EnumC2203a enumC2203a, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -2;
        }
        if ((i11 & 2) != 0) {
            enumC2203a = EnumC2203a.SUSPEND;
        }
        return AbstractC2324d.m9107b(interfaceC2322b, i10, enumC2203a);
    }

    /* JADX INFO: renamed from: c */
    public static final InterfaceC2322b m9126c(InterfaceC2322b interfaceC2322b) {
        return m9125b(interfaceC2322b, -1, null, 2, null);
    }
}
