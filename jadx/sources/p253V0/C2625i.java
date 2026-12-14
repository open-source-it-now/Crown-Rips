package p253V0;

import android.graphics.Path;
import android.graphics.PointF;
import p217S0.C2277k;
import p378f1.AbstractC6418p;
import p391g1.C6643a;

/* JADX INFO: renamed from: V0.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2625i extends C6643a {

    /* JADX INFO: renamed from: q */
    private Path f9290q;

    /* JADX INFO: renamed from: r */
    private final C6643a f9291r;

    public C2625i(C2277k c2277k, C6643a c6643a) {
        super(c2277k, (PointF) c6643a.f25906b, (PointF) c6643a.f25907c, c6643a.f25908d, c6643a.f25909e, c6643a.f25910f, c6643a.f25911g, c6643a.f25912h);
        this.f9291r = c6643a;
        m10188j();
    }

    /* JADX INFO: renamed from: j */
    public void m10188j() {
        Object obj;
        Object obj2;
        Object obj3 = this.f25907c;
        boolean z10 = (obj3 == null || (obj2 = this.f25906b) == null || !((PointF) obj2).equals(((PointF) obj3).x, ((PointF) obj3).y)) ? false : true;
        Object obj4 = this.f25906b;
        if (obj4 == null || (obj = this.f25907c) == null || z10) {
            return;
        }
        C6643a c6643a = this.f9291r;
        this.f9290q = AbstractC6418p.m27374d((PointF) obj4, (PointF) obj, c6643a.f25919o, c6643a.f25920p);
    }

    /* JADX INFO: renamed from: k */
    Path m10189k() {
        return this.f9290q;
    }
}
