package p382f5;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import p024C.AbstractC0225d;

/* JADX INFO: renamed from: f5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6479a {

    /* JADX INFO: renamed from: i */
    private static final int[] f25002i = new int[3];

    /* JADX INFO: renamed from: j */
    private static final float[] f25003j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k */
    private static final int[] f25004k = new int[4];

    /* JADX INFO: renamed from: l */
    private static final float[] f25005l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a */
    private final Paint f25006a;

    /* JADX INFO: renamed from: b */
    private final Paint f25007b;

    /* JADX INFO: renamed from: c */
    private final Paint f25008c;

    /* JADX INFO: renamed from: d */
    private int f25009d;

    /* JADX INFO: renamed from: e */
    private int f25010e;

    /* JADX INFO: renamed from: f */
    private int f25011f;

    /* JADX INFO: renamed from: g */
    private final Path f25012g;

    /* JADX INFO: renamed from: h */
    private final Paint f25013h;

    public C6479a() {
        this(-16777216);
    }

    /* JADX INFO: renamed from: a */
    public void m27574a(Canvas canvas, Matrix matrix, RectF rectF, int i10, float f10, float f11) {
        float f12;
        boolean z10 = f11 < 0.0f;
        Path path = this.f25012g;
        if (z10) {
            int[] iArr = f25004k;
            iArr[0] = 0;
            iArr[1] = this.f25011f;
            iArr[2] = this.f25010e;
            iArr[3] = this.f25009d;
            f12 = f10;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            f12 = f10;
            path.arcTo(rectF, f12, f11);
            path.close();
            float f13 = -i10;
            rectF.inset(f13, f13);
            int[] iArr2 = f25004k;
            iArr2[0] = 0;
            iArr2[1] = this.f25009d;
            iArr2[2] = this.f25010e;
            iArr2[3] = this.f25011f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f14 = 1.0f - (i10 / fWidth);
        float[] fArr = f25005l;
        fArr[1] = f14;
        fArr[2] = ((1.0f - f14) / 2.0f) + f14;
        this.f25007b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, f25004k, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z10) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f25013h);
        }
        canvas.drawArc(rectF, f12, f11, true, this.f25007b);
        canvas.restore();
    }

    /* JADX INFO: renamed from: b */
    public void m27575b(Canvas canvas, Matrix matrix, RectF rectF, int i10) {
        rectF.bottom += i10;
        rectF.offset(0.0f, -i10);
        int[] iArr = f25002i;
        iArr[0] = this.f25011f;
        iArr[1] = this.f25010e;
        iArr[2] = this.f25009d;
        Paint paint = this.f25008c;
        float f10 = rectF.left;
        paint.setShader(new LinearGradient(f10, rectF.top, f10, rectF.bottom, iArr, f25003j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f25008c);
        canvas.restore();
    }

    /* JADX INFO: renamed from: c */
    public Paint m27576c() {
        return this.f25006a;
    }

    /* JADX INFO: renamed from: d */
    public void m27577d(int i10) {
        this.f25009d = AbstractC0225d.m887k(i10, 68);
        this.f25010e = AbstractC0225d.m887k(i10, 20);
        this.f25011f = AbstractC0225d.m887k(i10, 0);
        this.f25006a.setColor(this.f25009d);
    }

    public C6479a(int i10) {
        this.f25012g = new Path();
        Paint paint = new Paint();
        this.f25013h = paint;
        this.f25006a = new Paint();
        m27577d(i10);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f25007b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f25008c = new Paint(paint2);
    }
}
