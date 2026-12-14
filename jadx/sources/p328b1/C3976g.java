package p328b1;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import java.util.Collections;
import java.util.List;
import p217S0.C2250L;
import p217S0.C2277k;
import p217S0.InterfaceC2257T;
import p241U0.C2449d;
import p253V0.C2619c;
import p289Y0.C2904e;
import p314a1.C3179a;
import p314a1.C3195q;
import p378f1.C6404b;
import p391g1.C6645c;

/* JADX INFO: renamed from: b1.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3976g extends AbstractC3971b {

    /* JADX INFO: renamed from: D */
    private final C2449d f16423D;

    /* JADX INFO: renamed from: E */
    private final C3972c f16424E;

    /* JADX INFO: renamed from: F */
    private C2619c f16425F;

    C3976g(C2250L c2250l, C3974e c3974e, C3972c c3972c, C2277k c2277k) {
        super(c2250l, c3974e);
        this.f16424E = c3972c;
        C2449d c2449d = new C2449d(c2250l, this, new C3195q("__container", c3974e.m18140o(), false), c2277k);
        this.f16423D = c2449d;
        List list = Collections.EMPTY_LIST;
        c2449d.mo9474c(list, list);
        if (m18108A() != null) {
            this.f16425F = new C2619c(this, this, m18108A());
        }
    }

    @Override // p328b1.AbstractC3971b
    /* JADX INFO: renamed from: J */
    protected void mo18113J(C2904e c2904e, int i10, List list, C2904e c2904e2) {
        this.f16423D.mo9478i(c2904e, i10, list, c2904e2);
    }

    @Override // p328b1.AbstractC3971b, p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: e */
    public void mo9476e(Object obj, C6645c c6645c) {
        C2619c c2619c;
        C2619c c2619c2;
        C2619c c2619c3;
        C2619c c2619c4;
        C2619c c2619c5;
        super.mo9476e(obj, c6645c);
        if (obj == InterfaceC2257T.f7678e && (c2619c5 = this.f16425F) != null) {
            c2619c5.m10172c(c6645c);
            return;
        }
        if (obj == InterfaceC2257T.f7664J && (c2619c4 = this.f16425F) != null) {
            c2619c4.m10175f(c6645c);
            return;
        }
        if (obj == InterfaceC2257T.f7665K && (c2619c3 = this.f16425F) != null) {
            c2619c3.m10173d(c6645c);
            return;
        }
        if (obj == InterfaceC2257T.f7666L && (c2619c2 = this.f16425F) != null) {
            c2619c2.m10174e(c6645c);
        } else {
            if (obj != InterfaceC2257T.f7667M || (c2619c = this.f16425F) == null) {
                return;
            }
            c2619c.m10176g(c6645c);
        }
    }

    @Override // p328b1.AbstractC3971b, p241U0.InterfaceC2450e
    /* JADX INFO: renamed from: f */
    public void mo9477f(RectF rectF, Matrix matrix, boolean z10) {
        super.mo9477f(rectF, matrix, z10);
        this.f16423D.mo9477f(rectF, this.f16348o, z10);
    }

    @Override // p328b1.AbstractC3971b
    /* JADX INFO: renamed from: v */
    void mo18119v(Canvas canvas, Matrix matrix, int i10, C6404b c6404b) {
        C2619c c2619c = this.f16425F;
        if (c2619c != null) {
            c6404b = c2619c.m10171b(matrix, i10);
        }
        this.f16423D.mo9475d(canvas, matrix, i10, c6404b);
    }

    @Override // p328b1.AbstractC3971b
    /* JADX INFO: renamed from: y */
    public C3179a mo18121y() {
        C3179a c3179aMo18121y = super.mo18121y();
        return c3179aMo18121y != null ? c3179aMo18121y : this.f16424E.mo18121y();
    }
}
