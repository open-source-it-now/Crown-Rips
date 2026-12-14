package p378f1;

import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import com.facebook.imageutils.JfifUtil;
import p024C.AbstractC0227f;
import p024C.EnumC0222a;
import p229T0.C2355a;

/* JADX INFO: renamed from: f1.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C6416n {

    /* JADX INFO: renamed from: B */
    private static final Matrix f24708B = new Matrix();

    /* JADX INFO: renamed from: A */
    private C6404b f24709A;

    /* JADX INFO: renamed from: a */
    private Canvas f24710a;

    /* JADX INFO: renamed from: b */
    private b f24711b;

    /* JADX INFO: renamed from: c */
    private c f24712c;

    /* JADX INFO: renamed from: d */
    private RectF f24713d;

    /* JADX INFO: renamed from: e */
    private RectF f24714e;

    /* JADX INFO: renamed from: f */
    private Rect f24715f;

    /* JADX INFO: renamed from: g */
    private RectF f24716g;

    /* JADX INFO: renamed from: h */
    private RectF f24717h;

    /* JADX INFO: renamed from: i */
    private Rect f24718i;

    /* JADX INFO: renamed from: j */
    private RectF f24719j;

    /* JADX INFO: renamed from: k */
    private Paint f24720k;

    /* JADX INFO: renamed from: l */
    private Bitmap f24721l;

    /* JADX INFO: renamed from: m */
    private Canvas f24722m;

    /* JADX INFO: renamed from: n */
    private Rect f24723n;

    /* JADX INFO: renamed from: o */
    private C2355a f24724o;

    /* JADX INFO: renamed from: p */
    Matrix f24725p;

    /* JADX INFO: renamed from: q */
    float[] f24726q;

    /* JADX INFO: renamed from: r */
    private Bitmap f24727r;

    /* JADX INFO: renamed from: s */
    private Bitmap f24728s;

    /* JADX INFO: renamed from: t */
    private Canvas f24729t;

    /* JADX INFO: renamed from: u */
    private Canvas f24730u;

    /* JADX INFO: renamed from: v */
    private C2355a f24731v;

    /* JADX INFO: renamed from: w */
    private BlurMaskFilter f24732w;

    /* JADX INFO: renamed from: x */
    private float f24733x = 0.0f;

    /* JADX INFO: renamed from: y */
    private RenderNode f24734y;

    /* JADX INFO: renamed from: z */
    private RenderNode f24735z;

    /* JADX INFO: renamed from: f1.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f24736a;

        static {
            int[] iArr = new int[c.values().length];
            f24736a = iArr;
            try {
                iArr[c.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24736a[c.SAVE_LAYER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24736a[c.BITMAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24736a[c.RENDER_NODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: f1.n$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class b {

        /* JADX INFO: renamed from: a */
        public int f24737a;

        /* JADX INFO: renamed from: b */
        public EnumC0222a f24738b;

        /* JADX INFO: renamed from: c */
        public ColorFilter f24739c;

        /* JADX INFO: renamed from: d */
        public C6404b f24740d;

        public b() {
            m27365f();
        }

        /* JADX INFO: renamed from: a */
        public boolean m27360a() {
            EnumC0222a enumC0222a = this.f24738b;
            return (enumC0222a == null || enumC0222a == EnumC0222a.SRC_OVER) ? false : true;
        }

        /* JADX INFO: renamed from: b */
        public boolean m27361b() {
            return this.f24739c != null;
        }

        /* JADX INFO: renamed from: c */
        public boolean m27362c() {
            return this.f24740d != null;
        }

        /* JADX INFO: renamed from: d */
        public boolean m27363d() {
            return (m27364e() || m27360a() || m27362c() || m27361b()) ? false : true;
        }

        /* JADX INFO: renamed from: e */
        public boolean m27364e() {
            return this.f24737a < 255;
        }

        /* JADX INFO: renamed from: f */
        public void m27365f() {
            this.f24737a = JfifUtil.MARKER_FIRST_BYTE;
            this.f24738b = null;
            this.f24739c = null;
            this.f24740d = null;
        }
    }

    /* JADX INFO: renamed from: f1.n$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected enum c {
        DIRECT,
        SAVE_LAYER,
        BITMAP,
        RENDER_NODE
    }

    /* JADX INFO: renamed from: a */
    private Bitmap m27350a(RectF rectF, Bitmap.Config config) {
        return Bitmap.createBitmap(Math.max((int) Math.ceil(((double) rectF.width()) * 1.05d), 1), Math.max((int) Math.ceil(((double) rectF.height()) * 1.05d), 1), config);
    }

    /* JADX INFO: renamed from: b */
    private RectF m27351b(RectF rectF, C6404b c6404b) {
        if (this.f24714e == null) {
            this.f24714e = new RectF();
        }
        if (this.f24716g == null) {
            this.f24716g = new RectF();
        }
        this.f24714e.set(rectF);
        this.f24714e.offsetTo(rectF.left + c6404b.m27294f(), rectF.top + c6404b.m27295g());
        this.f24714e.inset(-c6404b.m27296h(), -c6404b.m27296h());
        this.f24716g.set(rectF);
        this.f24714e.union(this.f24716g);
        return this.f24714e;
    }

    /* JADX INFO: renamed from: c */
    private c m27352c(Canvas canvas, b bVar) {
        if (bVar.m27363d()) {
            return c.DIRECT;
        }
        if (!bVar.m27362c()) {
            return c.SAVE_LAYER;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (canvas.isHardwareAccelerated()) {
            return i10 <= 31 ? c.BITMAP : c.RENDER_NODE;
        }
        return c.BITMAP;
    }

    /* JADX INFO: renamed from: d */
    private void m27353d(Bitmap bitmap) {
        bitmap.recycle();
    }

    /* JADX INFO: renamed from: g */
    private boolean m27354g(Bitmap bitmap, RectF rectF) {
        return bitmap == null || rectF.width() >= ((float) bitmap.getWidth()) || rectF.height() >= ((float) bitmap.getHeight()) || rectF.width() < ((float) bitmap.getWidth()) * 0.75f || rectF.height() < ((float) bitmap.getHeight()) * 0.75f;
    }

    /* JADX INFO: renamed from: h */
    private void m27355h(Canvas canvas, C6404b c6404b) {
        C2355a c2355a;
        RectF rectF = this.f24713d;
        if (rectF == null || this.f24721l == null) {
            throw new IllegalStateException("Cannot render to bitmap outside a start()/finish() block");
        }
        RectF rectFM27351b = m27351b(rectF, c6404b);
        if (this.f24715f == null) {
            this.f24715f = new Rect();
        }
        this.f24715f.set((int) Math.floor(rectFM27351b.left), (int) Math.floor(rectFM27351b.top), (int) Math.ceil(rectFM27351b.right), (int) Math.ceil(rectFM27351b.bottom));
        float[] fArr = this.f24726q;
        float f10 = fArr != null ? fArr[0] : 1.0f;
        float f11 = fArr != null ? fArr[4] : 1.0f;
        if (this.f24717h == null) {
            this.f24717h = new RectF();
        }
        this.f24717h.set(rectFM27351b.left * f10, rectFM27351b.top * f11, rectFM27351b.right * f10, rectFM27351b.bottom * f11);
        if (this.f24718i == null) {
            this.f24718i = new Rect();
        }
        this.f24718i.set(0, 0, Math.round(this.f24717h.width()), Math.round(this.f24717h.height()));
        if (m27354g(this.f24727r, this.f24717h)) {
            Bitmap bitmap = this.f24727r;
            if (bitmap != null) {
                m27353d(bitmap);
            }
            Bitmap bitmap2 = this.f24728s;
            if (bitmap2 != null) {
                m27353d(bitmap2);
            }
            this.f24727r = m27350a(this.f24717h, Bitmap.Config.ARGB_8888);
            this.f24728s = m27350a(this.f24717h, Bitmap.Config.ALPHA_8);
            this.f24729t = new Canvas(this.f24727r);
            this.f24730u = new Canvas(this.f24728s);
        } else {
            Canvas canvas2 = this.f24729t;
            if (canvas2 == null || this.f24730u == null || (c2355a = this.f24724o) == null) {
                throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas and bitmap ready");
            }
            canvas2.drawRect(this.f24718i, c2355a);
            this.f24730u.drawRect(this.f24718i, this.f24724o);
        }
        if (this.f24728s == null) {
            throw new IllegalStateException("Expected to have allocated a shadow mask bitmap");
        }
        if (this.f24731v == null) {
            this.f24731v = new C2355a(1);
        }
        RectF rectF2 = this.f24713d;
        this.f24730u.drawBitmap(this.f24721l, Math.round((rectF2.left - rectFM27351b.left) * f10), Math.round((rectF2.top - rectFM27351b.top) * f11), (Paint) null);
        if (this.f24732w == null || this.f24733x != c6404b.m27296h()) {
            float fM27296h = (c6404b.m27296h() * (f10 + f11)) / 2.0f;
            if (fM27296h > 0.0f) {
                this.f24732w = new BlurMaskFilter(fM27296h, BlurMaskFilter.Blur.NORMAL);
            } else {
                this.f24732w = null;
            }
            this.f24733x = c6404b.m27296h();
        }
        this.f24731v.setColor(c6404b.m27293e());
        if (c6404b.m27296h() > 0.0f) {
            this.f24731v.setMaskFilter(this.f24732w);
        } else {
            this.f24731v.setMaskFilter(null);
        }
        this.f24731v.setFilterBitmap(true);
        this.f24729t.drawBitmap(this.f24728s, Math.round(c6404b.m27294f() * f10), Math.round(c6404b.m27295g() * f11), this.f24731v);
        canvas.drawBitmap(this.f24727r, this.f24718i, this.f24715f, this.f24720k);
    }

    /* JADX INFO: renamed from: i */
    private void m27356i(Canvas canvas, C6404b c6404b) {
        if (this.f24734y == null || this.f24735z == null) {
            throw new IllegalStateException("Cannot render to render node outside a start()/finish() block");
        }
        if (Build.VERSION.SDK_INT < 31) {
            throw new RuntimeException("RenderEffect is not supported on API level <31");
        }
        float[] fArr = this.f24726q;
        float f10 = fArr != null ? fArr[0] : 1.0f;
        float f11 = fArr != null ? fArr[4] : 1.0f;
        C6404b c6404b2 = this.f24709A;
        if (c6404b2 == null || !c6404b.m27298j(c6404b2)) {
            RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new PorterDuffColorFilter(c6404b.m27293e(), PorterDuff.Mode.SRC_IN));
            if (c6404b.m27296h() > 0.0f) {
                float fM27296h = (c6404b.m27296h() * (f10 + f11)) / 2.0f;
                renderEffectCreateColorFilterEffect = RenderEffect.createBlurEffect(fM27296h, fM27296h, renderEffectCreateColorFilterEffect, Shader.TileMode.CLAMP);
            }
            this.f24735z.setRenderEffect(renderEffectCreateColorFilterEffect);
            this.f24709A = c6404b;
        }
        RectF rectFM27351b = m27351b(this.f24713d, c6404b);
        RectF rectF = new RectF(rectFM27351b.left * f10, rectFM27351b.top * f11, rectFM27351b.right * f10, rectFM27351b.bottom * f11);
        this.f24735z.setPosition(0, 0, (int) rectF.width(), (int) rectF.height());
        RecordingCanvas recordingCanvasBeginRecording = this.f24735z.beginRecording((int) rectF.width(), (int) rectF.height());
        recordingCanvasBeginRecording.translate((-rectF.left) + (c6404b.m27294f() * f10), (-rectF.top) + (c6404b.m27295g() * f11));
        recordingCanvasBeginRecording.drawRenderNode(this.f24734y);
        this.f24735z.endRecording();
        canvas.save();
        canvas.translate(rectF.left, rectF.top);
        canvas.drawRenderNode(this.f24735z);
        canvas.restore();
    }

    /* JADX INFO: renamed from: e */
    public void m27357e() {
        if (this.f24710a == null || this.f24711b == null || this.f24726q == null || this.f24713d == null) {
            throw new IllegalStateException("OffscreenBitmap: finish() call without matching start()");
        }
        int i10 = a.f24736a[this.f24712c.ordinal()];
        if (i10 == 1 || i10 == 2) {
            this.f24710a.restore();
        } else if (i10 != 3) {
            if (i10 == 4) {
                if (this.f24734y == null) {
                    throw new IllegalStateException("RenderNode is not ready; should've been initialized at start() time");
                }
                this.f24710a.save();
                Canvas canvas = this.f24710a;
                float[] fArr = this.f24726q;
                canvas.scale(1.0f / fArr[0], 1.0f / fArr[4]);
                this.f24734y.endRecording();
                if (this.f24711b.m27362c()) {
                    m27356i(this.f24710a, this.f24711b.f24740d);
                }
                this.f24710a.drawRenderNode(this.f24734y);
                this.f24710a.restore();
            }
        } else {
            if (this.f24721l == null) {
                throw new IllegalStateException("Bitmap is not ready; should've been initialized at start() time");
            }
            if (this.f24711b.m27362c()) {
                m27355h(this.f24710a, this.f24711b.f24740d);
            }
            if (this.f24723n == null) {
                this.f24723n = new Rect();
            }
            this.f24723n.set(0, 0, (int) (this.f24713d.width() * this.f24726q[0]), (int) (this.f24713d.height() * this.f24726q[4]));
            this.f24710a.drawBitmap(this.f24721l, this.f24723n, this.f24713d, this.f24720k);
        }
        this.f24710a = null;
    }

    /* JADX INFO: renamed from: f */
    public boolean m27358f() {
        return this.f24712c == c.RENDER_NODE;
    }

    /* JADX INFO: renamed from: j */
    public Canvas m27359j(Canvas canvas, RectF rectF, b bVar) {
        if (this.f24710a != null) {
            throw new IllegalStateException("Cannot nest start() calls on a single OffscreenBitmap - call finish() first");
        }
        if (this.f24726q == null) {
            this.f24726q = new float[9];
        }
        if (this.f24725p == null) {
            this.f24725p = new Matrix();
        }
        canvas.getMatrix(this.f24725p);
        this.f24725p.getValues(this.f24726q);
        float[] fArr = this.f24726q;
        float f10 = fArr[0];
        float f11 = fArr[4];
        if (this.f24719j == null) {
            this.f24719j = new RectF();
        }
        this.f24719j.set(rectF.left * f10, rectF.top * f11, rectF.right * f10, rectF.bottom * f11);
        this.f24710a = canvas;
        this.f24711b = bVar;
        this.f24712c = m27352c(canvas, bVar);
        if (this.f24713d == null) {
            this.f24713d = new RectF();
        }
        this.f24713d.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        if (this.f24720k == null) {
            this.f24720k = new C2355a();
        }
        this.f24720k.reset();
        int i10 = a.f24736a[this.f24712c.ordinal()];
        if (i10 == 1) {
            canvas.save();
            return canvas;
        }
        if (i10 == 2) {
            this.f24720k.setAlpha(bVar.f24737a);
            this.f24720k.setColorFilter(bVar.f24739c);
            if (bVar.m27360a()) {
                AbstractC0227f.m895b(this.f24720k, bVar.f24738b);
            }
            AbstractC6418p.m27384n(canvas, rectF, this.f24720k);
            return canvas;
        }
        if (i10 == 3) {
            if (this.f24724o == null) {
                C2355a c2355a = new C2355a();
                this.f24724o = c2355a;
                c2355a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            }
            if (m27354g(this.f24721l, this.f24719j)) {
                Bitmap bitmap = this.f24721l;
                if (bitmap != null) {
                    m27353d(bitmap);
                }
                this.f24721l = m27350a(this.f24719j, Bitmap.Config.ARGB_8888);
                this.f24722m = new Canvas(this.f24721l);
            } else {
                Canvas canvas2 = this.f24722m;
                if (canvas2 == null) {
                    throw new IllegalStateException("If needNewBitmap() returns true, we should have a canvas ready");
                }
                canvas2.setMatrix(f24708B);
                this.f24722m.drawRect(-1.0f, -1.0f, this.f24719j.width() + 1.0f, this.f24719j.height() + 1.0f, this.f24724o);
            }
            AbstractC0227f.m895b(this.f24720k, bVar.f24738b);
            this.f24720k.setColorFilter(bVar.f24739c);
            this.f24720k.setAlpha(bVar.f24737a);
            Canvas canvas3 = this.f24722m;
            canvas3.scale(f10, f11);
            canvas3.translate(-rectF.left, -rectF.top);
            return canvas3;
        }
        if (i10 != 4) {
            throw new RuntimeException("Invalid render strategy for OffscreenLayer");
        }
        if (this.f24734y == null) {
            this.f24734y = new RenderNode("OffscreenLayer.main");
        }
        if (bVar.m27362c() && this.f24735z == null) {
            this.f24735z = new RenderNode("OffscreenLayer.shadow");
            this.f24709A = null;
        }
        if (bVar.m27360a() || bVar.m27361b()) {
            if (this.f24720k == null) {
                this.f24720k = new C2355a();
            }
            this.f24720k.reset();
            AbstractC0227f.m895b(this.f24720k, bVar.f24738b);
            this.f24720k.setColorFilter(bVar.f24739c);
            this.f24734y.setUseCompositingLayer(true, this.f24720k);
            if (bVar.m27362c()) {
                RenderNode renderNode = this.f24735z;
                if (renderNode == null) {
                    throw new IllegalStateException("Must initialize shadowRenderNode when we have shadow");
                }
                renderNode.setUseCompositingLayer(true, this.f24720k);
            }
        }
        this.f24734y.setAlpha(bVar.f24737a / 255.0f);
        if (bVar.m27362c()) {
            RenderNode renderNode2 = this.f24735z;
            if (renderNode2 == null) {
                throw new IllegalStateException("Must initialize shadowRenderNode when we have shadow");
            }
            renderNode2.setAlpha(bVar.f24737a / 255.0f);
        }
        this.f24734y.setHasOverlappingRendering(true);
        RenderNode renderNode3 = this.f24734y;
        RectF rectF2 = this.f24719j;
        renderNode3.setPosition((int) rectF2.left, (int) rectF2.top, (int) rectF2.right, (int) rectF2.bottom);
        RecordingCanvas recordingCanvasBeginRecording = this.f24734y.beginRecording((int) this.f24719j.width(), (int) this.f24719j.height());
        recordingCanvasBeginRecording.setMatrix(f24708B);
        recordingCanvasBeginRecording.scale(f10, f11);
        recordingCanvasBeginRecording.translate(-rectF.left, -rectF.top);
        return recordingCanvasBeginRecording;
    }
}
