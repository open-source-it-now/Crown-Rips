package p156N;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.google.android.gms.common.api.Api;

/* JADX INFO: renamed from: N.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1650o {

    /* JADX INFO: renamed from: a */
    private final Context f5440a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1652p f5441b;

    /* JADX INFO: renamed from: c */
    private final b f5442c;

    /* JADX INFO: renamed from: d */
    private final a f5443d;

    /* JADX INFO: renamed from: e */
    private VelocityTracker f5444e;

    /* JADX INFO: renamed from: f */
    private float f5445f;

    /* JADX INFO: renamed from: g */
    private int f5446g;

    /* JADX INFO: renamed from: h */
    private int f5447h;

    /* JADX INFO: renamed from: i */
    private int f5448i;

    /* JADX INFO: renamed from: j */
    private final int[] f5449j;

    /* JADX INFO: renamed from: N.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface a {
        /* JADX INFO: renamed from: a */
        float mo6345a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10);
    }

    /* JADX INFO: renamed from: N.o$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface b {
        /* JADX INFO: renamed from: a */
        void mo6343a(Context context, int[] iArr, MotionEvent motionEvent, int i10);
    }

    public C1650o(Context context, InterfaceC1652p interfaceC1652p) {
        this(context, interfaceC1652p, new b() { // from class: N.m
            @Override // p156N.C1650o.b
            /* JADX INFO: renamed from: a */
            public final void mo6343a(Context context2, int[] iArr, MotionEvent motionEvent, int i10) {
                C1650o.m6349c(context2, iArr, motionEvent, i10);
            }
        }, new a() { // from class: N.n
            @Override // p156N.C1650o.a
            /* JADX INFO: renamed from: a */
            public final float mo6345a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
                return C1650o.m6352f(velocityTracker, motionEvent, i10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static void m6349c(Context context, int[] iArr, MotionEvent motionEvent, int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = AbstractC1621Z.m6207g(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
        iArr[1] = AbstractC1621Z.m6206f(context, viewConfiguration, motionEvent.getDeviceId(), i10, motionEvent.getSource());
    }

    /* JADX INFO: renamed from: d */
    private boolean m6350d(MotionEvent motionEvent, int i10) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f5447h == source && this.f5448i == deviceId && this.f5446g == i10) {
            return false;
        }
        this.f5442c.mo6343a(this.f5440a, this.f5449j, motionEvent, i10);
        this.f5447h = source;
        this.f5448i = deviceId;
        this.f5446g = i10;
        return true;
    }

    /* JADX INFO: renamed from: e */
    private float m6351e(MotionEvent motionEvent, int i10) {
        if (this.f5444e == null) {
            this.f5444e = VelocityTracker.obtain();
        }
        return this.f5443d.mo6345a(this.f5444e, motionEvent, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static float m6352f(VelocityTracker velocityTracker, MotionEvent motionEvent, int i10) {
        AbstractC1615T.m6046a(velocityTracker, motionEvent);
        AbstractC1615T.m6047b(velocityTracker, 1000);
        return AbstractC1615T.m6049d(velocityTracker, i10);
    }

    /* JADX INFO: renamed from: g */
    public void m6353g(MotionEvent motionEvent, int i10) {
        boolean zM6350d = m6350d(motionEvent, i10);
        if (this.f5449j[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f5444e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f5444e = null;
                return;
            }
            return;
        }
        float fM6351e = m6351e(motionEvent, i10) * this.f5441b.mo6356b();
        float fSignum = Math.signum(fM6351e);
        if (zM6350d || (fSignum != Math.signum(this.f5445f) && fSignum != 0.0f)) {
            this.f5441b.mo6357c();
        }
        float fAbs = Math.abs(fM6351e);
        int[] iArr = this.f5449j;
        if (fAbs < iArr[0]) {
            return;
        }
        int i11 = iArr[1];
        float fMax = Math.max(-i11, Math.min(fM6351e, i11));
        this.f5445f = this.f5441b.mo6355a(fMax) ? fMax : 0.0f;
    }

    C1650o(Context context, InterfaceC1652p interfaceC1652p, b bVar, a aVar) {
        this.f5446g = -1;
        this.f5447h = -1;
        this.f5448i = -1;
        this.f5449j = new int[]{Api.BaseClientBuilder.API_PRIORITY_OTHER, 0};
        this.f5440a = context;
        this.f5441b = interfaceC1652p;
        this.f5442c = bVar;
        this.f5443d = aVar;
    }
}
