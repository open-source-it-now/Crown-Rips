package p328b1;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import p217S0.C2250L;
import p217S0.InterfaceC2257T;
import p229T0.C2355a;
import p253V0.AbstractC2617a;
import p253V0.C2636t;
import p378f1.C6404b;
import p391g1.C6645c;

/* JADX INFO: renamed from: b1.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3977h extends AbstractC3971b {

    /* JADX INFO: renamed from: D */
    private final RectF f16426D;

    /* JADX INFO: renamed from: E */
    private final Paint f16427E;

    /* JADX INFO: renamed from: F */
    private final float[] f16428F;

    /* JADX INFO: renamed from: G */
    private final Path f16429G;

    /* JADX INFO: renamed from: H */
    private final C3974e f16430H;

    /* JADX INFO: renamed from: I */
    private AbstractC2617a f16431I;

    /* JADX INFO: renamed from: J */
    private AbstractC2617a f16432J;

    C3977h(C2250L c2250l, C3974e c3974e) {
        super(c2250l, c3974e);
        this.f16426D = new RectF();
        C2355a c2355a = new C2355a();
        this.f16427E = c2355a;
        this.f16428F = new float[8];
        this.f16429G = new Path();
        this.f16430H = c3974e;
        c2355a.setAlpha(0);
        c2355a.setStyle(Paint.Style.FILL);
        c2355a.setColor(c3974e.m18141p());
    }

    @Override // p328b1.AbstractC3971b, p289Y0.InterfaceC2905f
    /* JADX INFO: renamed from: e */
    public void mo9476e(Object obj, C6645c c6645c) {
        super.mo9476e(obj, c6645c);
        if (obj == InterfaceC2257T.f7668N) {
            if (c6645c == null) {
                this.f16431I = null;
                return;
            } else {
                this.f16431I = new C2636t(c6645c);
                return;
            }
        }
        if (obj == InterfaceC2257T.f7674a) {
            if (c6645c != null) {
                this.f16432J = new C2636t(c6645c);
            } else {
                this.f16432J = null;
                this.f16427E.setColor(this.f16430H.m18141p());
            }
        }
    }

    @Override // p328b1.AbstractC3971b, p241U0.InterfaceC2450e
    /* JADX INFO: renamed from: f */
    public void mo9477f(RectF rectF, Matrix matrix, boolean z10) {
        super.mo9477f(rectF, matrix, z10);
        this.f16426D.set(0.0f, 0.0f, this.f16430H.m18143r(), this.f16430H.m18142q());
        this.f16348o.mapRect(this.f16426D);
        rectF.set(this.f16426D);
    }

    @Override // p328b1.AbstractC3971b
    /* JADX INFO: renamed from: v */
    public void mo18119v(Canvas canvas, Matrix matrix, int i10, C6404b c6404b) {
        int iAlpha = Color.alpha(this.f16430H.m18141p());
        if (iAlpha == 0) {
            return;
        }
        AbstractC2617a abstractC2617a = this.f16432J;
        Integer num = abstractC2617a == null ? null : (Integer) abstractC2617a.mo10153h();
        if (num != null) {
            this.f16427E.setColor(num.intValue());
        } else {
            this.f16427E.setColor(this.f16430H.m18141p());
        }
        int iIntValue = (int) ((i10 / 255.0f) * (((iAlpha / 255.0f) * (this.f16357x.m10213k() == null ? 100 : ((Integer) this.f16357x.m10213k().mo10153h()).intValue())) / 100.0f) * 255.0f);
        this.f16427E.setAlpha(iIntValue);
        if (c6404b != null) {
            c6404b.m27289a(this.f16427E);
        } else {
            this.f16427E.clearShadowLayer();
        }
        AbstractC2617a abstractC2617a2 = this.f16431I;
        if (abstractC2617a2 != null) {
            this.f16427E.setColorFilter((ColorFilter) abstractC2617a2.mo10153h());
        }
        if (iIntValue > 0) {
            float[] fArr = this.f16428F;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.f16430H.m18143r();
            float[] fArr2 = this.f16428F;
            fArr2[3] = 0.0f;
            fArr2[4] = this.f16430H.m18143r();
            this.f16428F[5] = this.f16430H.m18142q();
            float[] fArr3 = this.f16428F;
            fArr3[6] = 0.0f;
            fArr3[7] = this.f16430H.m18142q();
            matrix.mapPoints(this.f16428F);
            this.f16429G.reset();
            Path path = this.f16429G;
            float[] fArr4 = this.f16428F;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.f16429G;
            float[] fArr5 = this.f16428F;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.f16429G;
            float[] fArr6 = this.f16428F;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.f16429G;
            float[] fArr7 = this.f16428F;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.f16429G;
            float[] fArr8 = this.f16428F;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.f16429G.close();
            canvas.drawPath(this.f16429G, this.f16427E);
        }
    }
}
