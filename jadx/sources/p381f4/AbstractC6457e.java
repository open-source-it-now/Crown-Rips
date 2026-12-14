package p381f4;

import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.uimanager.events.RCTModernEventEmitter;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p555t3.C9043i;

/* JADX INFO: renamed from: f4.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6457e {

    /* JADX INFO: renamed from: g */
    private static final a f24906g = new a(null);

    /* JADX INFO: renamed from: h */
    private static int f24907h;

    /* JADX INFO: renamed from: a */
    private boolean f24908a;

    /* JADX INFO: renamed from: b */
    private int f24909b;

    /* JADX INFO: renamed from: c */
    private int f24910c;

    /* JADX INFO: renamed from: d */
    private long f24911d;

    /* JADX INFO: renamed from: e */
    private final int f24912e;

    /* JADX INFO: renamed from: f */
    private b f24913f;

    /* JADX INFO: renamed from: f4.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: f4.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        boolean mo27480a(int i10, String str);
    }

    /* JADX INFO: renamed from: f4.e$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements b {
        c() {
        }

        @Override // p381f4.AbstractC6457e.b
        /* JADX INFO: renamed from: a */
        public boolean mo27480a(int i10, String eventNameRhs) {
            Intrinsics.checkNotNullParameter(eventNameRhs, "eventNameRhs");
            return AbstractC6457e.this.m27472m() == i10 && Intrinsics.m34617b(AbstractC6457e.this.m27479t(), eventNameRhs);
        }
    }

    protected AbstractC6457e() {
        int i10 = f24907h;
        f24907h = i10 + 1;
        this.f24912e = i10;
    }

    /* JADX INFO: renamed from: a */
    public boolean mo18476a() {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void mo27464b(RCTEventEmitter rctEventEmitter) {
        Intrinsics.checkNotNullParameter(rctEventEmitter, "rctEventEmitter");
        rctEventEmitter.receiveEvent(this.f24910c, m27479t(), mo4909i());
    }

    /* JADX INFO: renamed from: c */
    public void mo27465c(RCTModernEventEmitter rctEventEmitter) {
        Intrinsics.checkNotNullParameter(rctEventEmitter, "rctEventEmitter");
        int i10 = this.f24909b;
        if (i10 != -1) {
            rctEventEmitter.receiveEvent(i10, this.f24910c, m27479t(), mo18476a(), mo18477f(), mo4909i(), mo27469h());
        } else {
            mo27464b(rctEventEmitter);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m27466d() {
        this.f24908a = false;
        mo21610u();
    }

    /* JADX INFO: renamed from: e */
    protected boolean mo27467e() {
        return false;
    }

    /* JADX INFO: renamed from: f */
    public short mo18477f() {
        return (short) 0;
    }

    /* JADX INFO: renamed from: g */
    public b mo27468g() {
        if (this.f24913f == null) {
            this.f24913f = new c();
        }
        return this.f24913f;
    }

    /* JADX INFO: renamed from: h */
    protected int mo27469h() {
        return 2;
    }

    /* JADX INFO: renamed from: i */
    protected WritableMap mo4909i() {
        return null;
    }

    /* JADX INFO: renamed from: j */
    public abstract String mo4910j();

    /* JADX INFO: renamed from: k */
    public final int m27470k() {
        return this.f24909b;
    }

    /* JADX INFO: renamed from: l */
    public final long m27471l() {
        return this.f24911d;
    }

    /* JADX INFO: renamed from: m */
    public final int m27472m() {
        return this.f24910c;
    }

    /* JADX INFO: renamed from: n */
    protected final void m27473n(int i10) {
        m27474o(-1, i10);
    }

    /* JADX INFO: renamed from: o */
    protected final void m27474o(int i10, int i11) {
        m27475p(i10, i11, C9043i.m38762c());
    }

    /* JADX INFO: renamed from: p */
    protected final void m27475p(int i10, int i11, long j10) {
        this.f24909b = i10;
        this.f24910c = i11;
        this.f24911d = j10;
        this.f24908a = true;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m27476q() {
        return mo27467e();
    }

    /* JADX INFO: renamed from: r */
    public final int m27477r() {
        return mo27469h();
    }

    /* JADX INFO: renamed from: s */
    public final WritableMap m27478s() {
        return mo4909i();
    }

    /* JADX INFO: renamed from: t */
    public final String m27479t() {
        return mo4910j();
    }

    protected AbstractC6457e(int i10) {
        int i11 = f24907h;
        f24907h = i11 + 1;
        this.f24912e = i11;
        m27473n(i10);
    }

    protected AbstractC6457e(int i10, int i11) {
        int i12 = f24907h;
        f24907h = i12 + 1;
        this.f24912e = i12;
        m27474o(i10, i11);
    }

    /* JADX INFO: renamed from: u */
    public void mo21610u() {
    }
}
