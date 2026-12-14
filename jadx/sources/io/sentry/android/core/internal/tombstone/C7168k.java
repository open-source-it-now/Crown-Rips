package io.sentry.android.core.internal.tombstone;

import com.google.protobuf.AbstractC5788p;
import com.google.protobuf.InterfaceC5747E;
import com.google.protobuf.InterfaceC5754L;

/* JADX INFO: renamed from: io.sentry.android.core.internal.tombstone.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7168k extends AbstractC5788p implements InterfaceC5747E {

    /* JADX INFO: renamed from: o */
    private static final C7168k f28219o;

    /* JADX INFO: renamed from: p */
    private static volatile InterfaceC5754L f28220p;

    /* JADX INFO: renamed from: e */
    private int f28221e;

    /* JADX INFO: renamed from: i */
    private int f28223i;

    /* JADX INFO: renamed from: f */
    private String f28222f = "";

    /* JADX INFO: renamed from: n */
    private String f28224n = "";

    /* JADX INFO: renamed from: io.sentry.android.core.internal.tombstone.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC5788p.a implements InterfaceC5747E {
        /* synthetic */ a(AbstractC7159b abstractC7159b) {
            this();
        }

        private a() {
            super(C7168k.f28219o);
        }
    }

    static {
        C7168k c7168k = new C7168k();
        f28219o = c7168k;
        AbstractC5788p.m24925C(C7168k.class, c7168k);
    }

    private C7168k() {
    }

    /* JADX INFO: renamed from: I */
    public static C7168k m31223I() {
        return f28219o;
    }

    /* JADX INFO: renamed from: G */
    public int m31224G() {
        return this.f28223i;
    }

    /* JADX INFO: renamed from: H */
    public String m31225H() {
        return this.f28224n;
    }

    /* JADX INFO: renamed from: J */
    public String m31226J() {
        return this.f28222f;
    }

    /* JADX INFO: renamed from: K */
    public int m31227K() {
        return this.f28221e;
    }

    @Override // com.google.protobuf.AbstractC5788p
    /* JADX INFO: renamed from: l */
    protected final Object mo24940l(AbstractC5788p.d dVar, Object obj, Object obj2) {
        InterfaceC5754L bVar;
        int i10 = AbstractC7159b.f28218a[dVar.ordinal()];
        AbstractC7159b abstractC7159b = null;
        switch (i10) {
            case 1:
                return new C7168k();
            case 2:
                return new a(abstractC7159b);
            case 3:
                return AbstractC5788p.m24931y(f28219o, "\u0000\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001\u0004\u0002Ȉ\u0003\u0004\u0004Ȉ\u0005\u0007\u0006\u0004\u0007\u0004\b\u0007\t\u0003\nဉ\u0000", new Object[]{"bitField0_", "number_", "name_", "code_", "codeName_", "hasSender_", "senderUid_", "senderPid_", "hasFaultAddress_", "faultAddress_", "faultAdjacentMetadata_"});
            case 4:
                return f28219o;
            case 5:
                InterfaceC5754L interfaceC5754L = f28220p;
                if (interfaceC5754L != null) {
                    return interfaceC5754L;
                }
                synchronized (C7168k.class) {
                    try {
                        bVar = f28220p;
                        if (bVar == null) {
                            bVar = new AbstractC5788p.b(f28219o);
                            f28220p = bVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
