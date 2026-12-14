package io.sentry.android.core.internal.tombstone;

import com.google.protobuf.AbstractC5788p;
import com.google.protobuf.AbstractC5789q;
import com.google.protobuf.InterfaceC5747E;
import com.google.protobuf.InterfaceC5754L;
import java.util.List;

/* JADX INFO: renamed from: io.sentry.android.core.internal.tombstone.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7169l extends AbstractC5788p implements InterfaceC5747E {

    /* JADX INFO: renamed from: r */
    private static final C7169l f28225r;

    /* JADX INFO: renamed from: s */
    private static volatile InterfaceC5754L f28226s;

    /* JADX INFO: renamed from: e */
    private int f28227e;

    /* JADX INFO: renamed from: f */
    private String f28228f = "";

    /* JADX INFO: renamed from: i */
    private AbstractC5789q.b f28229i = AbstractC5788p.m24927m();

    /* JADX INFO: renamed from: n */
    private AbstractC5789q.b f28230n = AbstractC5788p.m24927m();

    /* JADX INFO: renamed from: o */
    private AbstractC5789q.b f28231o = AbstractC5788p.m24927m();

    /* JADX INFO: renamed from: p */
    private AbstractC5789q.b f28232p = AbstractC5788p.m24927m();

    /* JADX INFO: renamed from: q */
    private AbstractC5789q.b f28233q = AbstractC5788p.m24927m();

    /* JADX INFO: renamed from: io.sentry.android.core.internal.tombstone.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC5788p.a implements InterfaceC5747E {
        /* synthetic */ a(AbstractC7159b abstractC7159b) {
            this();
        }

        private a() {
            super(C7169l.f28225r);
        }
    }

    static {
        C7169l c7169l = new C7169l();
        f28225r = c7169l;
        AbstractC5788p.m24925C(C7169l.class, c7169l);
    }

    private C7169l() {
    }

    /* JADX INFO: renamed from: H */
    public static C7169l m31229H() {
        return f28225r;
    }

    /* JADX INFO: renamed from: G */
    public List m31230G() {
        return this.f28232p;
    }

    /* JADX INFO: renamed from: I */
    public int m31231I() {
        return this.f28227e;
    }

    /* JADX INFO: renamed from: J */
    public String m31232J() {
        return this.f28228f;
    }

    /* JADX INFO: renamed from: K */
    public List m31233K() {
        return this.f28229i;
    }

    @Override // com.google.protobuf.AbstractC5788p
    /* JADX INFO: renamed from: l */
    protected final Object mo24940l(AbstractC5788p.d dVar, Object obj, Object obj2) {
        InterfaceC5754L bVar;
        int i10 = AbstractC7159b.f28218a[dVar.ordinal()];
        AbstractC7159b abstractC7159b = null;
        switch (i10) {
            case 1:
                return new C7169l();
            case 2:
                return new a(abstractC7159b);
            case 3:
                return AbstractC5788p.m24931y(f28225r, "\u0000\t\u0000\u0000\u0001\t\t\u0000\u0005\u0000\u0001\u0004\u0002Ȉ\u0003\u001b\u0004\u001b\u0005\u001b\u0006\u0002\u0007Ț\b\u0002\tȚ", new Object[]{"id_", "name_", "registers_", AbstractC7167j.class, "currentBacktrace_", AbstractC7160c.class, "memoryDump_", AbstractC7165h.class, "taggedAddrCtrl_", "backtraceNote_", "pacEnabledKeys_", "unreadableElfFiles_"});
            case 4:
                return f28225r;
            case 5:
                InterfaceC5754L interfaceC5754L = f28226s;
                if (interfaceC5754L != null) {
                    return interfaceC5754L;
                }
                synchronized (C7169l.class) {
                    try {
                        bVar = f28226s;
                        if (bVar == null) {
                            bVar = new AbstractC5788p.b(f28225r);
                            f28226s = bVar;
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
