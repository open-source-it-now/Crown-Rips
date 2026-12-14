package p250U9;

import java.util.List;
import p190P9.AbstractC1951L0;
import p462l8.C8199d;

/* JADX INFO: renamed from: U9.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2606u {
    /* JADX INFO: renamed from: a */
    private static final AbstractC2607v m10131a(Throwable th, String str) throws Throwable {
        if (th != null) {
            throw th;
        }
        m10134d();
        throw new C8199d();
    }

    /* JADX INFO: renamed from: b */
    static /* synthetic */ AbstractC2607v m10132b(Throwable th, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            th = null;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        return m10131a(th, str);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m10133c(AbstractC1951L0 abstractC1951L0) {
        return abstractC1951L0.mo7648k1() instanceof AbstractC2607v;
    }

    /* JADX INFO: renamed from: d */
    public static final Void m10134d() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    /* JADX INFO: renamed from: e */
    public static final AbstractC1951L0 m10135e(InterfaceC2604s interfaceC2604s, List list) {
        try {
            return interfaceC2604s.mo8106b(list);
        } catch (Throwable th) {
            return m10131a(th, interfaceC2604s.mo8105a());
        }
    }
}
