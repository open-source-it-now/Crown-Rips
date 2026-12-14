package p379f2;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import com.facebook.imageutils.JfifUtil;
import java.util.Arrays;
import p098I1.AbstractC0924k;
import p579v2.InterfaceC9225m;

/* JADX INFO: renamed from: f2.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C6430f extends AbstractC6425a {

    /* JADX INFO: renamed from: A */
    private InterfaceC9225m f24775A;

    /* JADX INFO: renamed from: B */
    private boolean f24776B;

    /* JADX INFO: renamed from: C */
    private boolean f24777C;

    /* JADX INFO: renamed from: D */
    private boolean f24778D;

    /* JADX INFO: renamed from: o */
    private final Drawable[] f24779o;

    /* JADX INFO: renamed from: p */
    private final boolean f24780p;

    /* JADX INFO: renamed from: q */
    private final int f24781q;

    /* JADX INFO: renamed from: r */
    private final int f24782r;

    /* JADX INFO: renamed from: s */
    int f24783s;

    /* JADX INFO: renamed from: t */
    int f24784t;

    /* JADX INFO: renamed from: u */
    long f24785u;

    /* JADX INFO: renamed from: v */
    int[] f24786v;

    /* JADX INFO: renamed from: w */
    int[] f24787w;

    /* JADX INFO: renamed from: x */
    int f24788x;

    /* JADX INFO: renamed from: y */
    boolean[] f24789y;

    /* JADX INFO: renamed from: z */
    int f24790z;

    public C6430f(Drawable[] drawableArr, boolean z10, int i10) {
        super(drawableArr);
        this.f24778D = true;
        AbstractC0924k.m3505j(drawableArr.length >= 1, "At least one layer required!");
        this.f24779o = drawableArr;
        this.f24786v = new int[drawableArr.length];
        this.f24787w = new int[drawableArr.length];
        this.f24788x = JfifUtil.MARKER_FIRST_BYTE;
        this.f24789y = new boolean[drawableArr.length];
        this.f24790z = 0;
        this.f24780p = z10;
        this.f24781q = z10 ? 255 : 0;
        this.f24782r = i10;
        m27417t();
    }

    /* JADX INFO: renamed from: i */
    private void m27413i(Canvas canvas, Drawable drawable, int i10) {
        if (drawable == null || i10 <= 0) {
            return;
        }
        this.f24790z++;
        if (this.f24778D) {
            drawable.mutate();
        }
        drawable.setAlpha(i10);
        this.f24790z--;
        drawable.draw(canvas);
    }

    /* JADX INFO: renamed from: q */
    private void m27414q() {
        if (this.f24776B) {
            this.f24776B = false;
            InterfaceC9225m interfaceC9225m = this.f24775A;
            if (interfaceC9225m != null) {
                interfaceC9225m.m39635c();
            }
        }
    }

    /* JADX INFO: renamed from: r */
    private void m27415r() {
        int i10;
        if (!this.f24776B && (i10 = this.f24782r) >= 0) {
            boolean[] zArr = this.f24789y;
            if (i10 < zArr.length && zArr[i10]) {
                this.f24776B = true;
                InterfaceC9225m interfaceC9225m = this.f24775A;
                if (interfaceC9225m != null) {
                    interfaceC9225m.m39633a();
                }
            }
        }
    }

    /* JADX INFO: renamed from: s */
    private void m27416s() {
        if (this.f24777C && this.f24783s == 2 && this.f24789y[this.f24782r]) {
            InterfaceC9225m interfaceC9225m = this.f24775A;
            if (interfaceC9225m != null) {
                interfaceC9225m.m39634b();
            }
            this.f24777C = false;
        }
    }

    /* JADX INFO: renamed from: t */
    private void m27417t() {
        this.f24783s = 2;
        Arrays.fill(this.f24786v, this.f24781q);
        this.f24786v[0] = 255;
        Arrays.fill(this.f24787w, this.f24781q);
        this.f24787w[0] = 255;
        Arrays.fill(this.f24789y, this.f24780p);
        this.f24789y[0] = true;
    }

    /* JADX INFO: renamed from: v */
    private boolean m27418v(float f10) {
        boolean z10 = true;
        for (int i10 = 0; i10 < this.f24779o.length; i10++) {
            boolean z11 = this.f24789y[i10];
            int i11 = z11 ? 1 : -1;
            int[] iArr = this.f24787w;
            int i12 = (int) (this.f24786v[i10] + (i11 * JfifUtil.MARKER_FIRST_BYTE * f10));
            iArr[i10] = i12;
            if (i12 < 0) {
                iArr[i10] = 0;
            }
            if (iArr[i10] > 255) {
                iArr[i10] = 255;
            }
            if (z11 && iArr[i10] < 255) {
                z10 = false;
            }
            if (!z11 && iArr[i10] > 0) {
                z10 = false;
            }
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0057 A[LOOP:0: B:25:0x0052->B:27:0x0057, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0074  */
    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    /* JADX WARN: Code duplicated, block: B:33:0x0072 A[EDGE_INSN: B:33:0x0072->B:28:0x0072 BREAK  A[LOOP:0: B:25:0x0052->B:27:0x0057], SYNTHETIC] */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean zM27418v;
        Drawable[] drawableArr;
        int i10 = this.f24783s;
        int i11 = 0;
        boolean z10 = true;
        if (i10 != 0) {
            if (i10 == 1) {
                AbstractC0924k.m3504i(this.f24784t > 0);
                zM27418v = m27418v((m27425p() - this.f24785u) / this.f24784t);
                this.f24783s = zM27418v ? 2 : 1;
            }
            while (true) {
                drawableArr = this.f24779o;
                if (i11 < drawableArr.length) {
                    break;
                }
                m27413i(canvas, drawableArr[i11], (int) Math.ceil(((double) (this.f24787w[i11] * this.f24788x)) / 255.0d));
                i11++;
            }
            if (z10) {
                invalidateSelf();
            } else {
                m27414q();
                m27416s();
            }
        }
        System.arraycopy(this.f24787w, 0, this.f24786v, 0, this.f24779o.length);
        this.f24785u = m27425p();
        zM27418v = m27418v(this.f24784t == 0 ? 1.0f : 0.0f);
        m27415r();
        this.f24783s = zM27418v ? 2 : 1;
        z10 = zM27418v;
        while (true) {
            drawableArr = this.f24779o;
            if (i11 < drawableArr.length) {
                break;
                break;
            } else {
                m27413i(canvas, drawableArr[i11], (int) Math.ceil(((double) (this.f24787w[i11] * this.f24788x)) / 255.0d));
                i11++;
            }
        }
        if (z10) {
            invalidateSelf();
        } else {
            m27414q();
            m27416s();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f24788x;
    }

    /* JADX INFO: renamed from: h */
    public void m27419h() {
        this.f24790z++;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.f24790z == 0) {
            super.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: j */
    public void m27420j() {
        this.f24790z--;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: k */
    public void m27421k() {
        this.f24783s = 0;
        Arrays.fill(this.f24789y, true);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: l */
    public void m27422l(int i10) {
        this.f24783s = 0;
        this.f24789y[i10] = true;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: m */
    public void m27423m(int i10) {
        this.f24783s = 0;
        this.f24789y[i10] = false;
        invalidateSelf();
    }

    /* JADX INFO: renamed from: o */
    public void m27424o() {
        this.f24783s = 2;
        for (int i10 = 0; i10 < this.f24779o.length; i10++) {
            this.f24787w[i10] = this.f24789y[i10] ? JfifUtil.MARKER_FIRST_BYTE : 0;
        }
        invalidateSelf();
    }

    /* JADX INFO: renamed from: p */
    protected long m27425p() {
        return SystemClock.uptimeMillis();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f24788x != i10) {
            this.f24788x = i10;
            invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: u */
    public void m27426u(int i10) {
        this.f24784t = i10;
        if (this.f24783s == 1) {
            this.f24783s = 0;
        }
    }
}
