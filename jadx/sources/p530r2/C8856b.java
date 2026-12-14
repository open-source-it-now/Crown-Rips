package p530r2;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;
import p278X1.InterfaceC2805a;
import p379f2.C6428d;
import p442k2.InterfaceC7835a;
import p554t2.C9033a;
import p554t2.InterfaceC9034b;

/* JADX INFO: renamed from: r2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C8856b extends Drawable implements Animatable, InterfaceC2805a {

    /* JADX INFO: renamed from: x */
    public static final a f33145x = new a(null);

    /* JADX INFO: renamed from: y */
    private static final Class f33146y = C8856b.class;

    /* JADX INFO: renamed from: z */
    private static final InterfaceC8858d f33147z = new C8859e();

    /* JADX INFO: renamed from: a */
    private InterfaceC7835a f33148a;

    /* JADX INFO: renamed from: b */
    private InterfaceC9034b f33149b;

    /* JADX INFO: renamed from: c */
    private volatile boolean f33150c;

    /* JADX INFO: renamed from: d */
    private long f33151d;

    /* JADX INFO: renamed from: e */
    private long f33152e;

    /* JADX INFO: renamed from: f */
    private long f33153f;

    /* JADX INFO: renamed from: i */
    private int f33154i;

    /* JADX INFO: renamed from: n */
    private long f33155n;

    /* JADX INFO: renamed from: o */
    private long f33156o;

    /* JADX INFO: renamed from: p */
    private int f33157p;

    /* JADX INFO: renamed from: r */
    private long f33159r;

    /* JADX INFO: renamed from: s */
    private int f33160s;

    /* JADX INFO: renamed from: u */
    private final InterfaceC7835a.a f33162u;

    /* JADX INFO: renamed from: v */
    private C6428d f33163v;

    /* JADX INFO: renamed from: w */
    private final Runnable f33164w;

    /* JADX INFO: renamed from: q */
    private long f33158q = 8;

    /* JADX INFO: renamed from: t */
    private volatile InterfaceC8858d f33161t = f33147z;

    /* JADX INFO: renamed from: r2.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final InterfaceC9034b m37870b(InterfaceC7835a interfaceC7835a) {
            if (interfaceC7835a == null) {
                return null;
            }
            return new C9033a(interfaceC7835a);
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: r2.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C8856b.this.unscheduleSelf(this);
            C8856b.this.invalidateSelf();
        }
    }

    public C8856b(InterfaceC7835a interfaceC7835a) {
        this.f33148a = interfaceC7835a;
        InterfaceC7835a.a aVar = new InterfaceC7835a.a() { // from class: r2.a
        };
        this.f33162u = aVar;
        this.f33164w = new b();
        this.f33149b = f33145x.m37870b(this.f33148a);
        InterfaceC7835a interfaceC7835a2 = this.f33148a;
        if (interfaceC7835a2 != null) {
            interfaceC7835a2.mo34032m(aVar);
        }
    }

    /* JADX INFO: renamed from: b */
    private final long m37866b() {
        return SystemClock.uptimeMillis();
    }

    /* JADX INFO: renamed from: c */
    private final void m37867c() {
        this.f33160s++;
        if (AbstractC1026a.m3969t(2)) {
            AbstractC1026a.m3971v(f33146y, "Dropped a frame. Count: %s", Integer.valueOf(this.f33160s));
        }
    }

    /* JADX INFO: renamed from: d */
    private final void m37868d(long j10) {
        long j11 = this.f33151d + j10;
        this.f33153f = j11;
        scheduleSelf(this.f33164w, j11);
    }

    @Override // p278X1.InterfaceC2805a
    /* JADX INFO: renamed from: a */
    public void mo10910a() {
        InterfaceC7835a interfaceC7835a = this.f33148a;
        if (interfaceC7835a != null) {
            interfaceC7835a.clear();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.f33148a == null || this.f33149b == null) {
            return;
        }
        long jM37866b = m37866b();
        long jMax = this.f33150c ? (jM37866b - this.f33151d) + this.f33159r : (long) Math.max(this.f33152e, 0.0d);
        InterfaceC9034b interfaceC9034b = this.f33149b;
        Intrinsics.m34619d(interfaceC9034b);
        int iMo38733b = interfaceC9034b.mo38733b(jMax, this.f33152e);
        if (iMo38733b == -1) {
            InterfaceC7835a interfaceC7835a = this.f33148a;
            Intrinsics.m34619d(interfaceC7835a);
            iMo38733b = interfaceC7835a.mo34034a() - 1;
            this.f33161t.mo37883c(this);
            this.f33150c = false;
        } else if (iMo38733b == 0 && this.f33154i != -1 && jM37866b >= this.f33153f) {
            this.f33161t.mo37881a(this);
        }
        InterfaceC7835a interfaceC7835a2 = this.f33148a;
        Intrinsics.m34619d(interfaceC7835a2);
        boolean zMo34033n = interfaceC7835a2.mo34033n(this, canvas, iMo38733b);
        if (zMo34033n) {
            this.f33161t.mo37884d(this, iMo38733b);
            this.f33154i = iMo38733b;
        }
        if (!zMo34033n) {
            m37867c();
        }
        long jM37866b2 = m37866b();
        if (this.f33150c) {
            InterfaceC9034b interfaceC9034b2 = this.f33149b;
            Intrinsics.m34619d(interfaceC9034b2);
            long jMo38732a = interfaceC9034b2.mo38732a(jM37866b2 - this.f33151d);
            if (jMo38732a != -1) {
                m37868d(jMo38732a + this.f33158q);
            } else {
                this.f33161t.mo37883c(this);
                this.f33150c = false;
            }
        }
        this.f33152e = jMax;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        InterfaceC7835a interfaceC7835a = this.f33148a;
        return interfaceC7835a != null ? interfaceC7835a.mo34027c() : super.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        InterfaceC7835a interfaceC7835a = this.f33148a;
        return interfaceC7835a != null ? interfaceC7835a.mo34029e() : super.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f33150c;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        InterfaceC7835a interfaceC7835a = this.f33148a;
        if (interfaceC7835a != null) {
            interfaceC7835a.mo34028d(bounds);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        if (this.f33150c) {
            return false;
        }
        long j10 = i10;
        if (this.f33152e == j10) {
            return false;
        }
        this.f33152e = j10;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f33163v == null) {
            this.f33163v = new C6428d();
        }
        C6428d c6428d = this.f33163v;
        Intrinsics.m34619d(c6428d);
        c6428d.m27404b(i10);
        InterfaceC7835a interfaceC7835a = this.f33148a;
        if (interfaceC7835a != null) {
            interfaceC7835a.mo34031k(i10);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        if (this.f33163v == null) {
            this.f33163v = new C6428d();
        }
        C6428d c6428d = this.f33163v;
        Intrinsics.m34619d(c6428d);
        c6428d.m27405c(colorFilter);
        InterfaceC7835a interfaceC7835a = this.f33148a;
        if (interfaceC7835a != null) {
            interfaceC7835a.mo34030g(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        InterfaceC7835a interfaceC7835a;
        if (this.f33150c || (interfaceC7835a = this.f33148a) == null) {
            return;
        }
        Intrinsics.m34619d(interfaceC7835a);
        if (interfaceC7835a.mo34034a() <= 1) {
            return;
        }
        this.f33150c = true;
        long jM37866b = m37866b();
        long j10 = jM37866b - this.f33155n;
        this.f33151d = j10;
        this.f33153f = j10;
        this.f33152e = jM37866b - this.f33156o;
        this.f33154i = this.f33157p;
        invalidateSelf();
        this.f33161t.mo37882b(this);
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f33150c) {
            long jM37866b = m37866b();
            this.f33155n = jM37866b - this.f33151d;
            this.f33156o = jM37866b - this.f33152e;
            this.f33157p = this.f33154i;
            this.f33150c = false;
            this.f33151d = 0L;
            this.f33153f = 0L;
            this.f33152e = -1L;
            this.f33154i = -1;
            unscheduleSelf(this.f33164w);
            this.f33161t.mo37883c(this);
        }
    }
}
