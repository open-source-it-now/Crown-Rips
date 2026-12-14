package p253V0;

import android.graphics.PointF;
import java.util.Collections;
import p391g1.C6643a;
import p391g1.C6645c;

/* JADX INFO: renamed from: V0.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2630n extends AbstractC2617a {

    /* JADX INFO: renamed from: i */
    private final PointF f9304i;

    /* JADX INFO: renamed from: j */
    private final PointF f9305j;

    /* JADX INFO: renamed from: k */
    private final AbstractC2617a f9306k;

    /* JADX INFO: renamed from: l */
    private final AbstractC2617a f9307l;

    /* JADX INFO: renamed from: m */
    protected C6645c f9308m;

    /* JADX INFO: renamed from: n */
    protected C6645c f9309n;

    public C2630n(AbstractC2617a abstractC2617a, AbstractC2617a abstractC2617a2) {
        super(Collections.EMPTY_LIST);
        this.f9304i = new PointF();
        this.f9305j = new PointF();
        this.f9306k = abstractC2617a;
        this.f9307l = abstractC2617a2;
        mo10159n(m10152f());
    }

    @Override // p253V0.AbstractC2617a
    /* JADX INFO: renamed from: n */
    public void mo10159n(float f10) {
        this.f9306k.mo10159n(f10);
        this.f9307l.mo10159n(f10);
        this.f9304i.set(((Float) this.f9306k.mo10153h()).floatValue(), ((Float) this.f9307l.mo10153h()).floatValue());
        for (int i10 = 0; i10 < this.f9262a.size(); i10++) {
            ((AbstractC2617a.b) this.f9262a.get(i10)).mo9473a();
        }
    }

    @Override // p253V0.AbstractC2617a
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public PointF mo10153h() {
        return mo10154i(null, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // p253V0.AbstractC2617a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public PointF mo10154i(C6643a c6643a, float f10) {
        Float f11;
        C6643a c6643aM10148b;
        C6643a c6643aM10148b2;
        Float f12 = null;
        if (this.f9308m == null || (c6643aM10148b2 = this.f9306k.m10148b()) == null) {
            f11 = null;
        } else {
            Float f13 = c6643aM10148b2.f25912h;
            C6645c c6645c = this.f9308m;
            float f14 = c6643aM10148b2.f25911g;
            f11 = (Float) c6645c.m29062b(f14, f13 == null ? f14 : f13.floatValue(), (Float) c6643aM10148b2.f25906b, (Float) c6643aM10148b2.f25907c, this.f9306k.m10150d(), this.f9306k.m10151e(), this.f9306k.m10152f());
        }
        if (this.f9309n != null && (c6643aM10148b = this.f9307l.m10148b()) != null) {
            Float f15 = c6643aM10148b.f25912h;
            C6645c c6645c2 = this.f9309n;
            float f16 = c6643aM10148b.f25911g;
            f12 = (Float) c6645c2.m29062b(f16, f15 == null ? f16 : f15.floatValue(), (Float) c6643aM10148b.f25906b, (Float) c6643aM10148b.f25907c, this.f9307l.m10150d(), this.f9307l.m10151e(), this.f9307l.m10152f());
        }
        if (f11 == null) {
            this.f9305j.set(this.f9304i.x, 0.0f);
        } else {
            this.f9305j.set(f11.floatValue(), 0.0f);
        }
        if (f12 == null) {
            PointF pointF = this.f9305j;
            pointF.set(pointF.x, this.f9304i.y);
        } else {
            PointF pointF2 = this.f9305j;
            pointF2.set(pointF2.x, f12.floatValue());
        }
        return this.f9305j;
    }

    /* JADX INFO: renamed from: t */
    public void m10198t(C6645c c6645c) {
        C6645c c6645c2 = this.f9308m;
        if (c6645c2 != null) {
            c6645c2.m29063c(null);
        }
        this.f9308m = c6645c;
        if (c6645c != null) {
            c6645c.m29063c(this);
        }
    }

    /* JADX INFO: renamed from: u */
    public void m10199u(C6645c c6645c) {
        C6645c c6645c2 = this.f9309n;
        if (c6645c2 != null) {
            c6645c2.m29063c(null);
        }
        this.f9309n = c6645c;
        if (c6645c != null) {
            c6645c.m29063c(this);
        }
    }
}
