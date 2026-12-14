package io.sentry.android.core.internal.tombstone;

import com.google.protobuf.AbstractC5777e0;
import com.google.protobuf.AbstractC5788p;
import com.google.protobuf.AbstractC5789q;
import com.google.protobuf.C5795w;
import com.google.protobuf.C5796x;
import com.google.protobuf.InterfaceC5747E;
import com.google.protobuf.InterfaceC5754L;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.sentry.android.core.internal.tombstone.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7170m extends AbstractC5788p implements InterfaceC5747E {

    /* JADX INFO: renamed from: B */
    private static final C7170m f28234B;

    /* JADX INFO: renamed from: C */
    private static volatile InterfaceC5754L f28235C;

    /* JADX INFO: renamed from: e */
    private int f28237e;

    /* JADX INFO: renamed from: o */
    private int f28241o;

    /* JADX INFO: renamed from: p */
    private int f28242p;

    /* JADX INFO: renamed from: s */
    private C7168k f28245s;

    /* JADX INFO: renamed from: w */
    private C5796x f28249w = C5796x.m25000e();

    /* JADX INFO: renamed from: x */
    private C5796x f28250x = C5796x.m25000e();

    /* JADX INFO: renamed from: f */
    private String f28238f = "";

    /* JADX INFO: renamed from: i */
    private String f28239i = "";

    /* JADX INFO: renamed from: n */
    private String f28240n = "";

    /* JADX INFO: renamed from: q */
    private String f28243q = "";

    /* JADX INFO: renamed from: r */
    private AbstractC5789q.b f28244r = AbstractC5788p.m24927m();

    /* JADX INFO: renamed from: t */
    private String f28246t = "";

    /* JADX INFO: renamed from: u */
    private AbstractC5789q.b f28247u = AbstractC5788p.m24927m();

    /* JADX INFO: renamed from: v */
    private AbstractC5789q.b f28248v = AbstractC5788p.m24927m();

    /* JADX INFO: renamed from: y */
    private AbstractC5789q.b f28251y = AbstractC5788p.m24927m();

    /* JADX INFO: renamed from: z */
    private AbstractC5789q.b f28252z = AbstractC5788p.m24927m();

    /* JADX INFO: renamed from: A */
    private AbstractC5789q.b f28236A = AbstractC5788p.m24927m();

    /* JADX INFO: renamed from: io.sentry.android.core.internal.tombstone.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC5788p.a implements InterfaceC5747E {
        /* synthetic */ a(AbstractC7159b abstractC7159b) {
            this();
        }

        private a() {
            super(C7170m.f28234B);
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.core.internal.tombstone.m$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        static final C5795w f28253a = C5795w.m24995b(AbstractC5777e0.b.f22317u, 0, AbstractC5777e0.b.f22315s, C7169l.m31229H());
    }

    /* JADX INFO: renamed from: io.sentry.android.core.internal.tombstone.m$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c {

        /* JADX INFO: renamed from: a */
        static final C5795w f28254a = C5795w.m24995b(AbstractC5777e0.b.f22317u, 0, AbstractC5777e0.b.f22315s, C7169l.m31229H());
    }

    static {
        C7170m c7170m = new C7170m();
        f28234B = c7170m;
        AbstractC5788p.m24925C(C7170m.class, c7170m);
    }

    private C7170m() {
    }

    /* JADX INFO: renamed from: O */
    private C5796x m31235O() {
        return this.f28249w;
    }

    /* JADX INFO: renamed from: P */
    public static C7170m m31236P(InputStream inputStream) {
        return (C7170m) AbstractC5788p.m24923A(f28234B, inputStream);
    }

    /* JADX INFO: renamed from: G */
    public String m31237G() {
        return this.f28246t;
    }

    /* JADX INFO: renamed from: H */
    public List m31238H() {
        return this.f28244r;
    }

    /* JADX INFO: renamed from: I */
    public List m31239I() {
        return this.f28251y;
    }

    /* JADX INFO: renamed from: J */
    public int m31240J() {
        return this.f28241o;
    }

    /* JADX INFO: renamed from: K */
    public C7168k m31241K() {
        C7168k c7168k = this.f28245s;
        return c7168k == null ? C7168k.m31223I() : c7168k;
    }

    /* JADX INFO: renamed from: L */
    public Map m31242L() {
        return Collections.unmodifiableMap(m31235O());
    }

    /* JADX INFO: renamed from: M */
    public int m31243M() {
        return this.f28242p;
    }

    /* JADX INFO: renamed from: N */
    public boolean m31244N() {
        return (this.f28237e & 1) != 0;
    }

    @Override // com.google.protobuf.AbstractC5788p
    /* JADX INFO: renamed from: l */
    protected final Object mo24940l(AbstractC5788p.d dVar, Object obj, Object obj2) {
        InterfaceC5754L bVar;
        AbstractC7159b abstractC7159b = null;
        switch (AbstractC7159b.f28218a[dVar.ordinal()]) {
            case 1:
                return new C7170m();
            case 2:
                return new a(abstractC7159b);
            case 3:
                return AbstractC5788p.m24931y(f28234B, "\u0000\u0017\u0000\u0001\u0001\u001a\u0017\u0002\u0006\u0000\u0001\f\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005\u000b\u0006\u000b\u0007\u000b\bȈ\tȚ\nဉ\u0000\u000eȈ\u000f\u001b\u00102\u0011\u001b\u0012\u001b\u0013\u001b\u0014\u000b\u0015\u001b\u0016\u000b\u0017\u0007\u0018\f\u00192\u001aဉ\u0001", new Object[]{"bitField0_", "arch_", "buildFingerprint_", "revision_", "timestamp_", "pid_", "tid_", "uid_", "selinuxLabel_", "commandLine_", "signalInfo_", "abortMessage_", "causes_", AbstractC7161d.class, "threads_", c.f28254a, "memoryMappings_", AbstractC7166i.class, "logBuffers_", AbstractC7164g.class, "openFds_", AbstractC7163f.class, "processUptime_", "crashDetails_", AbstractC7162e.class, "pageSize_", "hasBeen16KbMode_", "guestArch_", "guestThreads_", b.f28253a, "stackHistoryBuffer_"});
            case 4:
                return f28234B;
            case 5:
                InterfaceC5754L interfaceC5754L = f28235C;
                if (interfaceC5754L != null) {
                    return interfaceC5754L;
                }
                synchronized (C7170m.class) {
                    try {
                        bVar = f28235C;
                        if (bVar == null) {
                            bVar = new AbstractC5788p.b(f28234B);
                            f28235C = bVar;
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
