package p378f1;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import com.facebook.imageutils.JfifUtil;

/* JADX INFO: renamed from: f1.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C6404b {

    /* JADX INFO: renamed from: a */
    private float f24679a;

    /* JADX INFO: renamed from: b */
    private float f24680b;

    /* JADX INFO: renamed from: c */
    private float f24681c;

    /* JADX INFO: renamed from: d */
    private int f24682d;

    /* JADX INFO: renamed from: e */
    private float[] f24683e = null;

    public C6404b(float f10, float f11, float f12, int i10) {
        this.f24679a = f10;
        this.f24680b = f11;
        this.f24681c = f12;
        this.f24682d = i10;
    }

    /* JADX INFO: renamed from: a */
    public void m27289a(Paint paint) {
        if (Color.alpha(this.f24682d) > 0) {
            paint.setShadowLayer(Math.max(this.f24679a, Float.MIN_VALUE), this.f24680b, this.f24681c, this.f24682d);
        } else {
            paint.clearShadowLayer();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m27290b(C6416n.b bVar) {
        if (Color.alpha(this.f24682d) > 0) {
            bVar.f24740d = this;
        } else {
            bVar.f24740d = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m27291c(int i10, Paint paint) {
        int iM27382l = AbstractC6418p.m27382l(Color.alpha(this.f24682d), AbstractC6412j.m27338c(i10, 0, JfifUtil.MARKER_FIRST_BYTE));
        if (iM27382l <= 0) {
            paint.clearShadowLayer();
        } else {
            paint.setShadowLayer(Math.max(this.f24679a, Float.MIN_VALUE), this.f24680b, this.f24681c, Color.argb(iM27382l, Color.red(this.f24682d), Color.green(this.f24682d), Color.blue(this.f24682d)));
        }
    }

    /* JADX INFO: renamed from: d */
    public void m27292d(int i10, C6416n.b bVar) {
        C6404b c6404b = new C6404b(this);
        bVar.f24740d = c6404b;
        c6404b.m27297i(i10);
    }

    /* JADX INFO: renamed from: e */
    public int m27293e() {
        return this.f24682d;
    }

    /* JADX INFO: renamed from: f */
    public float m27294f() {
        return this.f24680b;
    }

    /* JADX INFO: renamed from: g */
    public float m27295g() {
        return this.f24681c;
    }

    /* JADX INFO: renamed from: h */
    public float m27296h() {
        return this.f24679a;
    }

    /* JADX INFO: renamed from: i */
    public void m27297i(int i10) {
        this.f24682d = Color.argb(Math.round((Color.alpha(this.f24682d) * AbstractC6412j.m27338c(i10, 0, JfifUtil.MARKER_FIRST_BYTE)) / 255.0f), Color.red(this.f24682d), Color.green(this.f24682d), Color.blue(this.f24682d));
    }

    /* JADX INFO: renamed from: j */
    public boolean m27298j(C6404b c6404b) {
        return this.f24679a == c6404b.f24679a && this.f24680b == c6404b.f24680b && this.f24681c == c6404b.f24681c && this.f24682d == c6404b.f24682d;
    }

    /* JADX INFO: renamed from: k */
    public void m27299k(Matrix matrix) {
        if (this.f24683e == null) {
            this.f24683e = new float[2];
        }
        float[] fArr = this.f24683e;
        fArr[0] = this.f24680b;
        fArr[1] = this.f24681c;
        matrix.mapVectors(fArr);
        float[] fArr2 = this.f24683e;
        this.f24680b = fArr2[0];
        this.f24681c = fArr2[1];
        this.f24679a = matrix.mapRadius(this.f24679a);
    }

    public C6404b(C6404b c6404b) {
        this.f24679a = 0.0f;
        this.f24680b = 0.0f;
        this.f24681c = 0.0f;
        this.f24682d = 0;
        this.f24679a = c6404b.f24679a;
        this.f24680b = c6404b.f24680b;
        this.f24681c = c6404b.f24681c;
        this.f24682d = c6404b.f24682d;
    }
}
