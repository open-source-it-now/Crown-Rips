package p456l2;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;
import p111J2.AbstractC1032d;
import p146M1.AbstractC1460a;
import p442k2.C7837c;
import p442k2.InterfaceC7835a;
import p442k2.InterfaceC7838d;
import p479n2.InterfaceC8321a;
import p479n2.InterfaceC8322b;
import p604x2.AbstractC9326d;

/* JADX INFO: renamed from: l2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8157a implements InterfaceC7835a, C7837c.b {

    /* JADX INFO: renamed from: r */
    public static final a f31038r = new a(null);

    /* JADX INFO: renamed from: s */
    private static final Class f31039s = C8157a.class;

    /* JADX INFO: renamed from: a */
    private final AbstractC1032d f31040a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC8158b f31041b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC7838d f31042c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC8159c f31043d;

    /* JADX INFO: renamed from: e */
    private final boolean f31044e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC8321a f31045f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC8322b f31046g;

    /* JADX INFO: renamed from: h */
    private final float[] f31047h;

    /* JADX INFO: renamed from: i */
    private final Bitmap.Config f31048i;

    /* JADX INFO: renamed from: j */
    private final Paint f31049j;

    /* JADX INFO: renamed from: k */
    private Rect f31050k;

    /* JADX INFO: renamed from: l */
    private int f31051l;

    /* JADX INFO: renamed from: m */
    private int f31052m;

    /* JADX INFO: renamed from: n */
    private final Path f31053n;

    /* JADX INFO: renamed from: o */
    private final Matrix f31054o;

    /* JADX INFO: renamed from: p */
    private int f31055p;

    /* JADX INFO: renamed from: q */
    private InterfaceC7835a.a f31056q;

    /* JADX INFO: renamed from: l2.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C8157a(AbstractC1032d platformBitmapFactory, InterfaceC8158b bitmapFrameCache, InterfaceC7838d animationInformation, InterfaceC8159c bitmapFrameRenderer, boolean z10, InterfaceC8321a interfaceC8321a, InterfaceC8322b interfaceC8322b, AbstractC9326d abstractC9326d) {
        Intrinsics.checkNotNullParameter(platformBitmapFactory, "platformBitmapFactory");
        Intrinsics.checkNotNullParameter(bitmapFrameCache, "bitmapFrameCache");
        Intrinsics.checkNotNullParameter(animationInformation, "animationInformation");
        Intrinsics.checkNotNullParameter(bitmapFrameRenderer, "bitmapFrameRenderer");
        this.f31040a = platformBitmapFactory;
        this.f31041b = bitmapFrameCache;
        this.f31042c = animationInformation;
        this.f31043d = bitmapFrameRenderer;
        this.f31044e = z10;
        this.f31045f = interfaceC8321a;
        this.f31046g = interfaceC8322b;
        this.f31047h = null;
        this.f31048i = Bitmap.Config.ARGB_8888;
        this.f31049j = new Paint(6);
        this.f31053n = new Path();
        this.f31054o = new Matrix();
        this.f31055p = -1;
        m35157s();
    }

    /* JADX INFO: renamed from: o */
    private final void m35153o(int i10, Bitmap bitmap, Canvas canvas) {
        Rect rect = this.f31050k;
        if (rect == null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.f31049j);
        } else if (m35158t(i10, bitmap, rect.width(), rect.height())) {
            canvas.drawPath(this.f31053n, this.f31049j);
        } else {
            canvas.drawBitmap(bitmap, (Rect) null, rect, this.f31049j);
        }
    }

    /* JADX INFO: renamed from: p */
    private final boolean m35154p(int i10, AbstractC1460a abstractC1460a, Canvas canvas, int i11) {
        if (abstractC1460a == null || !AbstractC1460a.m5391x0(abstractC1460a)) {
            return false;
        }
        Object objM5392B = abstractC1460a.m5392B();
        Intrinsics.checkNotNullExpressionValue(objM5392B, "get(...)");
        m35153o(i10, (Bitmap) objM5392B, canvas);
        if (i11 == 3 || this.f31044e) {
            return true;
        }
        this.f31041b.mo35160b(i10, abstractC1460a, i11);
        return true;
    }

    /* JADX INFO: renamed from: q */
    private final boolean m35155q(Canvas canvas, int i10, int i11) throws Throwable {
        AbstractC1460a abstractC1460aMo35162d;
        boolean zM35154p;
        AbstractC1460a abstractC1460a = null;
        try {
            boolean z10 = false;
            int i12 = 1;
            if (this.f31044e) {
                InterfaceC8321a interfaceC8321a = this.f31045f;
                AbstractC1460a abstractC1460aMo35830b = interfaceC8321a != null ? interfaceC8321a.mo35830b(i10, canvas.getWidth(), canvas.getHeight()) : null;
                if (abstractC1460aMo35830b != null) {
                    try {
                        if (abstractC1460aMo35830b.mo5394U()) {
                            Object objM5392B = abstractC1460aMo35830b.m5392B();
                            Intrinsics.checkNotNullExpressionValue(objM5392B, "get(...)");
                            m35153o(i10, (Bitmap) objM5392B, canvas);
                            AbstractC1460a.m5390v(abstractC1460aMo35830b);
                            return true;
                        }
                    } catch (Throwable th) {
                        th = th;
                        abstractC1460a = abstractC1460aMo35830b;
                        AbstractC1460a.m5390v(abstractC1460a);
                        throw th;
                    }
                }
                InterfaceC8321a interfaceC8321a2 = this.f31045f;
                if (interfaceC8321a2 != null) {
                    interfaceC8321a2.mo35829a(canvas.getWidth(), canvas.getHeight(), null);
                }
                AbstractC1460a.m5390v(abstractC1460aMo35830b);
                return false;
            }
            if (i11 == 0) {
                abstractC1460aMo35162d = this.f31041b.mo35162d(i10);
                zM35154p = m35154p(i10, abstractC1460aMo35162d, canvas, 0);
            } else if (i11 == 1) {
                abstractC1460aMo35162d = this.f31041b.mo35159a(i10, this.f31051l, this.f31052m);
                if (m35156r(i10, abstractC1460aMo35162d) && m35154p(i10, abstractC1460aMo35162d, canvas, 1)) {
                    z10 = true;
                }
                zM35154p = z10;
                i12 = 2;
            } else if (i11 == 2) {
                try {
                    abstractC1460aMo35162d = this.f31040a.m3999b(this.f31051l, this.f31052m, this.f31048i);
                    if (m35156r(i10, abstractC1460aMo35162d) && m35154p(i10, abstractC1460aMo35162d, canvas, 2)) {
                        z10 = true;
                    }
                    zM35154p = z10;
                    i12 = 3;
                } catch (RuntimeException e10) {
                    AbstractC1026a.m3941C(f31039s, "Failed to create frame bitmap", e10);
                    AbstractC1460a.m5390v(null);
                    return false;
                }
            } else {
                if (i11 != 3) {
                    AbstractC1460a.m5390v(null);
                    return false;
                }
                abstractC1460aMo35162d = this.f31041b.mo35163e(i10);
                zM35154p = m35154p(i10, abstractC1460aMo35162d, canvas, 3);
                i12 = -1;
            }
            AbstractC1460a.m5390v(abstractC1460aMo35162d);
            return (zM35154p || i12 == -1) ? zM35154p : m35155q(canvas, i10, i12);
        } catch (Throwable th2) {
            th = th2;
            AbstractC1460a.m5390v(abstractC1460a);
            throw th;
        }
    }

    /* JADX INFO: renamed from: r */
    private final boolean m35156r(int i10, AbstractC1460a abstractC1460a) {
        if (abstractC1460a == null || !abstractC1460a.mo5394U()) {
            return false;
        }
        InterfaceC8159c interfaceC8159c = this.f31043d;
        Object objM5392B = abstractC1460a.m5392B();
        Intrinsics.checkNotNullExpressionValue(objM5392B, "get(...)");
        boolean zMo35165a = interfaceC8159c.mo35165a(i10, (Bitmap) objM5392B);
        if (!zMo35165a) {
            AbstractC1460a.m5390v(abstractC1460a);
        }
        return zMo35165a;
    }

    /* JADX INFO: renamed from: s */
    private final void m35157s() {
        int iMo35168e = this.f31043d.mo35168e();
        this.f31051l = iMo35168e;
        if (iMo35168e == -1) {
            Rect rect = this.f31050k;
            this.f31051l = rect != null ? rect.width() : -1;
        }
        int iMo35166c = this.f31043d.mo35166c();
        this.f31052m = iMo35166c;
        if (iMo35166c == -1) {
            Rect rect2 = this.f31050k;
            this.f31052m = rect2 != null ? rect2.height() : -1;
        }
    }

    /* JADX INFO: renamed from: t */
    private final boolean m35158t(int i10, Bitmap bitmap, float f10, float f11) {
        if (this.f31047h == null) {
            return false;
        }
        if (i10 == this.f31055p) {
            return true;
        }
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        this.f31054o.setRectToRect(new RectF(0.0f, 0.0f, this.f31051l, this.f31052m), new RectF(0.0f, 0.0f, f10, f11), Matrix.ScaleToFit.FILL);
        bitmapShader.setLocalMatrix(this.f31054o);
        this.f31049j.setShader(bitmapShader);
        this.f31053n.addRoundRect(new RectF(0.0f, 0.0f, f10, f11), this.f31047h, Path.Direction.CW);
        this.f31055p = i10;
        return true;
    }

    @Override // p442k2.InterfaceC7838d
    /* JADX INFO: renamed from: a */
    public int mo34034a() {
        return this.f31042c.mo34034a();
    }

    @Override // p442k2.InterfaceC7838d
    /* JADX INFO: renamed from: b */
    public int mo34035b() {
        return this.f31042c.mo34035b();
    }

    @Override // p442k2.InterfaceC7835a
    /* JADX INFO: renamed from: c */
    public int mo34027c() {
        return this.f31052m;
    }

    @Override // p442k2.InterfaceC7835a
    public void clear() {
        if (!this.f31044e) {
            this.f31041b.clear();
            return;
        }
        InterfaceC8321a interfaceC8321a = this.f31045f;
        if (interfaceC8321a != null) {
            interfaceC8321a.mo35831c();
        }
    }

    @Override // p442k2.InterfaceC7835a
    /* JADX INFO: renamed from: d */
    public void mo34028d(Rect rect) {
        this.f31050k = rect;
        this.f31043d.mo35167d(rect);
        m35157s();
    }

    @Override // p442k2.InterfaceC7835a
    /* JADX INFO: renamed from: e */
    public int mo34029e() {
        return this.f31051l;
    }

    @Override // p442k2.C7837c.b
    /* JADX INFO: renamed from: f */
    public void mo34048f() {
        if (!this.f31044e) {
            clear();
            return;
        }
        InterfaceC8321a interfaceC8321a = this.f31045f;
        if (interfaceC8321a != null) {
            interfaceC8321a.onStop();
        }
    }

    @Override // p442k2.InterfaceC7835a
    /* JADX INFO: renamed from: g */
    public void mo34030g(ColorFilter colorFilter) {
        this.f31049j.setColorFilter(colorFilter);
    }

    @Override // p442k2.InterfaceC7838d
    /* JADX INFO: renamed from: h */
    public int mo34036h() {
        return this.f31042c.mo34036h();
    }

    @Override // p442k2.InterfaceC7838d
    /* JADX INFO: renamed from: i */
    public int mo34037i() {
        return this.f31042c.mo34037i();
    }

    @Override // p442k2.InterfaceC7838d
    /* JADX INFO: renamed from: j */
    public int mo34038j(int i10) {
        return this.f31042c.mo34038j(i10);
    }

    @Override // p442k2.InterfaceC7835a
    /* JADX INFO: renamed from: k */
    public void mo34031k(int i10) {
        this.f31049j.setAlpha(i10);
    }

    @Override // p442k2.InterfaceC7838d
    /* JADX INFO: renamed from: l */
    public int mo34039l() {
        return this.f31042c.mo34039l();
    }

    @Override // p442k2.InterfaceC7835a
    /* JADX INFO: renamed from: m */
    public void mo34032m(InterfaceC7835a.a aVar) {
        this.f31056q = aVar;
    }

    @Override // p442k2.InterfaceC7835a
    /* JADX INFO: renamed from: n */
    public boolean mo34033n(Drawable parent, Canvas canvas, int i10) throws Throwable {
        InterfaceC8322b interfaceC8322b;
        InterfaceC8321a interfaceC8321a;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        boolean zM35155q = m35155q(canvas, i10, 0);
        if (!this.f31044e && (interfaceC8322b = this.f31046g) != null && (interfaceC8321a = this.f31045f) != null) {
            InterfaceC8321a.a.m35838f(interfaceC8321a, interfaceC8322b, this.f31041b, this, i10, null, 16, null);
        }
        return zM35155q;
    }
}
