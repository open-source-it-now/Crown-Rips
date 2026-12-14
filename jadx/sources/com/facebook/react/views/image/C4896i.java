package com.facebook.react.views.image;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.C4834a;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.C4874v;
import com.facebook.react.uimanager.C4878z;
import com.facebook.react.uimanager.EnumC4875w;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p111J2.AbstractC1032d;
import p124K3.C1219i;
import p135L2.C1306f;
import p146M1.AbstractC1460a;
import p147M2.EnumC1504n;
import p194Q1.AbstractC2064f;
import p207R2.InterfaceC2143m;
import p244U3.C2498b;
import p244U3.EnumC2497a;
import p267W2.C2750a;
import p279X2.AbstractC2806a;
import p279X2.C2807b;
import p279X2.C2808c;
import p279X2.InterfaceC2809d;
import p290Y1.AbstractC2912d;
import p340c2.AbstractC4066b;
import p340c2.C4070f;
import p340c2.InterfaceC4068d;
import p379f2.InterfaceC6441q;
import p379f2.RunnableC6426b;
import p392g2.C6647a;
import p392g2.C6648b;
import p392g2.C6650d;
import p405h4.EnumC6718i;
import p405h4.EnumC6729t;
import p429j2.AbstractC7752d;
import p431j4.C7758d;
import p481n4.C8330a;
import p481n4.C8331b;
import p481n4.C8332c;
import p605x3.C9327a;

/* JADX INFO: renamed from: com.facebook.react.views.image.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4896i extends AbstractC7752d {

    /* JADX INFO: renamed from: H */
    public static final a f19423H = new a(null);

    /* JADX INFO: renamed from: I */
    private static final Matrix f19424I = new Matrix();

    /* JADX INFO: renamed from: A */
    private AbstractC4894g f19425A;

    /* JADX INFO: renamed from: B */
    private InterfaceC4068d f19426B;

    /* JADX INFO: renamed from: C */
    private int f19427C;

    /* JADX INFO: renamed from: D */
    private boolean f19428D;

    /* JADX INFO: renamed from: E */
    private ReadableMap f19429E;

    /* JADX INFO: renamed from: F */
    private float f19430F;

    /* JADX INFO: renamed from: G */
    private EnumC4890c f19431G;

    /* JADX INFO: renamed from: n */
    private final AbstractC4066b f19432n;

    /* JADX INFO: renamed from: o */
    private Object f19433o;

    /* JADX INFO: renamed from: p */
    private final List f19434p;

    /* JADX INFO: renamed from: q */
    private C8330a f19435q;

    /* JADX INFO: renamed from: r */
    private C8330a f19436r;

    /* JADX INFO: renamed from: s */
    private Drawable f19437s;

    /* JADX INFO: renamed from: t */
    private Drawable f19438t;

    /* JADX INFO: renamed from: u */
    private int f19439u;

    /* JADX INFO: renamed from: v */
    private InterfaceC6441q f19440v;

    /* JADX INFO: renamed from: w */
    private Shader.TileMode f19441w;

    /* JADX INFO: renamed from: x */
    private boolean f19442x;

    /* JADX INFO: renamed from: y */
    private b f19443y;

    /* JADX INFO: renamed from: z */
    private C2750a f19444z;

    /* JADX INFO: renamed from: com.facebook.react.views.image.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final C6647a m21330b(Context context) {
            C6648b c6648b = new C6648b(context.getResources());
            C6650d c6650dM29116a = C6650d.m29116a(0.0f);
            c6650dM29116a.m29130o(true);
            C6647a c6647aM29096a = c6648b.m29114t(c6650dM29116a).m29096a();
            Intrinsics.checkNotNullExpressionValue(c6647aM29096a, "build(...)");
            return c6647aM29096a;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.image.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class b extends AbstractC2806a {
        public b() {
        }

        @Override // p279X2.AbstractC2806a, p279X2.InterfaceC2809d
        /* JADX INFO: renamed from: a */
        public AbstractC1460a mo10912a(Bitmap source, AbstractC1032d bitmapFactory) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(bitmapFactory, "bitmapFactory");
            Rect rect = new Rect(0, 0, C4896i.this.getWidth(), C4896i.this.getHeight());
            C4896i.this.f19440v.mo27459a(C4896i.f19424I, rect, source.getWidth(), source.getHeight(), 0.0f, 0.0f);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            BitmapShader bitmapShader = new BitmapShader(source, C4896i.this.f19441w, C4896i.this.f19441w);
            bitmapShader.setLocalMatrix(C4896i.f19424I);
            paint.setShader(bitmapShader);
            AbstractC1460a abstractC1460aM3998a = bitmapFactory.m3998a(C4896i.this.getWidth(), C4896i.this.getHeight());
            Intrinsics.checkNotNullExpressionValue(abstractC1460aM3998a, "createBitmap(...)");
            try {
                new Canvas((Bitmap) abstractC1460aM3998a.m5392B()).drawRect(rect, paint);
                AbstractC1460a abstractC1460aClone = abstractC1460aM3998a.clone();
                Intrinsics.checkNotNullExpressionValue(abstractC1460aClone, "clone(...)");
                return abstractC1460aClone;
            } finally {
                AbstractC1460a.m5390v(abstractC1460aM3998a);
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.image.i$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f19446a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f19447b;

        static {
            int[] iArr = new int[EnumC2497a.values().length];
            try {
                iArr[EnumC2497a.ONLY_IF_CACHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f19446a = iArr;
            int[] iArr2 = new int[EnumC4890c.values().length];
            try {
                iArr2[EnumC4890c.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[EnumC4890c.RESIZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            f19447b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.image.i$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends AbstractC4894g {

        /* JADX INFO: renamed from: f */
        final /* synthetic */ EventDispatcher f19448f;

        /* JADX INFO: renamed from: i */
        final /* synthetic */ C4896i f19449i;

        d(EventDispatcher eventDispatcher, C4896i c4896i) {
            this.f19448f = eventDispatcher;
            this.f19449i = c4896i;
        }

        @Override // p340c2.InterfaceC4068d
        /* JADX INFO: renamed from: i */
        public void mo18457i(String id, Throwable throwable) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            EventDispatcher eventDispatcher = this.f19448f;
            if (eventDispatcher == null) {
                return;
            }
            eventDispatcher.mo21136b(C4889b.f19402p.m21301a(C4837b0.m21113f(this.f19449i), this.f19449i.getId(), throwable));
        }

        @Override // p340c2.InterfaceC4068d
        /* JADX INFO: renamed from: p */
        public void mo18459p(String id, Object obj) {
            Intrinsics.checkNotNullParameter(id, "id");
            EventDispatcher eventDispatcher = this.f19448f;
            if (eventDispatcher == null) {
                return;
            }
            eventDispatcher.mo21136b(C4889b.f19402p.m21304d(C4837b0.m21113f(this.f19449i), this.f19449i.getId()));
        }

        @Override // com.facebook.react.views.image.AbstractC4894g
        /* JADX INFO: renamed from: x */
        public void mo21314x(int i10, int i11) {
            if (this.f19448f == null || this.f19449i.getImageSource$ReactAndroid_release() == null) {
                return;
            }
            EventDispatcher eventDispatcher = this.f19448f;
            C4889b.a aVar = C4889b.f19402p;
            int iM21113f = C4837b0.m21113f(this.f19449i);
            int id = this.f19449i.getId();
            C8330a imageSource$ReactAndroid_release = this.f19449i.getImageSource$ReactAndroid_release();
            eventDispatcher.mo21136b(aVar.m21305e(iM21113f, id, imageSource$ReactAndroid_release != null ? imageSource$ReactAndroid_release.m35871e() : null, i10, i11));
        }

        @Override // p340c2.InterfaceC4068d
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public void mo18453f(String id, InterfaceC2143m interfaceC2143m, Animatable animatable) {
            EventDispatcher eventDispatcher;
            Intrinsics.checkNotNullParameter(id, "id");
            if (interfaceC2143m == null || this.f19449i.getImageSource$ReactAndroid_release() == null || (eventDispatcher = this.f19448f) == null) {
                return;
            }
            C4889b.a aVar = C4889b.f19402p;
            int iM21113f = C4837b0.m21113f(this.f19449i);
            int id2 = this.f19449i.getId();
            C8330a imageSource$ReactAndroid_release = this.f19449i.getImageSource$ReactAndroid_release();
            eventDispatcher.mo21136b(aVar.m21303c(iM21113f, id2, imageSource$ReactAndroid_release != null ? imageSource$ReactAndroid_release.m35871e() : null, interfaceC2143m.getWidth(), interfaceC2143m.getHeight()));
            this.f19448f.mo21136b(aVar.m21302b(C4837b0.m21113f(this.f19449i), this.f19449i.getId()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4896i(Context context, AbstractC4066b draweeControllerBuilder, InterfaceC4888a interfaceC4888a, Object obj) {
        super(context, f19423H.m21330b(context));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(draweeControllerBuilder, "draweeControllerBuilder");
        this.f19432n = draweeControllerBuilder;
        this.f19433o = obj;
        this.f19434p = new ArrayList();
        this.f19440v = C4891d.m21310b();
        this.f19441w = C4891d.m21309a();
        this.f19427C = -1;
        this.f19430F = 1.0f;
        this.f19431G = EnumC4890c.AUTO;
        setLegacyVisibilityHandlingEnabled(true);
    }

    private final C1306f getResizeOptions() {
        int iRound = Math.round(getWidth() * this.f19430F);
        int iRound2 = Math.round(getHeight() * this.f19430F);
        if (iRound <= 0 || iRound2 <= 0) {
            return null;
        }
        return new C1306f(iRound, iRound2, 0.0f, 0.0f, 12, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0010, code lost:
    
        if (r1.equals("default") == false) goto L21;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final EnumC2497a m21319k(String str) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1564134880:
                    if (str.equals("force-cache")) {
                        return EnumC2497a.FORCE_CACHE;
                    }
                    return EnumC2497a.DEFAULT;
                case -934641255:
                    if (str.equals("reload")) {
                        return EnumC2497a.RELOAD;
                    }
                    return EnumC2497a.DEFAULT;
                case 706834161:
                    if (str.equals("only-if-cached")) {
                        return EnumC2497a.ONLY_IF_CACHED;
                    }
                    return EnumC2497a.DEFAULT;
                case 1544803905:
                    break;
                default:
                    return EnumC2497a.DEFAULT;
            }
        }
        return EnumC2497a.DEFAULT;
    }

    /* JADX INFO: renamed from: l */
    private final C2807b.c m21320l(EnumC2497a enumC2497a) {
        return c.f19446a[enumC2497a.ordinal()] == 1 ? C2807b.c.DISK_CACHE : C2807b.c.FULL_FETCH;
    }

    /* JADX INFO: renamed from: m */
    private final boolean m21321m() {
        return this.f19434p.size() > 1;
    }

    /* JADX INFO: renamed from: n */
    private final boolean m21322n() {
        return this.f19441w != Shader.TileMode.CLAMP;
    }

    /* JADX INFO: renamed from: p */
    private final void m21323p(boolean z10) {
        C8330a c8330a = this.f19435q;
        if (c8330a == null) {
            return;
        }
        Uri uriM35872f = c8330a.m35872f();
        EnumC2497a enumC2497aM35869c = c8330a.m35869c();
        C2807b.c cVarM21320l = m21320l(enumC2497aM35869c);
        ArrayList arrayList = new ArrayList();
        C2750a c2750a = this.f19444z;
        if (c2750a != null) {
            arrayList.add(c2750a);
        }
        b bVar = this.f19443y;
        if (bVar != null) {
            arrayList.add(bVar);
        }
        InterfaceC2809d interfaceC2809dM21313a = C4892e.f19418b.m21313a(arrayList);
        C1306f resizeOptions = z10 ? getResizeOptions() : null;
        if (enumC2497aM35869c == EnumC2497a.RELOAD) {
            AbstractC2912d.m11388a().m5579g(uriM35872f);
        }
        C2808c c2808cM10954I = C2808c.m10946x(uriM35872f).m10955J(interfaceC2809dM21313a).m10959N(resizeOptions).m10987y(true).m10956K(this.f19428D).m10954I(cVarM21320l);
        EnumC4890c enumC4890c = this.f19431G;
        EnumC4890c enumC4890c2 = EnumC4890c.NONE;
        if (enumC4890c == enumC4890c2) {
            c2808cM10954I.m10950E(EnumC1504n.NEVER);
        }
        C2498b.a aVar = C2498b.f8784D;
        Intrinsics.m34619d(c2808cM10954I);
        C2498b c2498bM9630a = aVar.m9630a(c2808cM10954I, this.f19429E, enumC2497aM35869c);
        AbstractC4066b abstractC4066b = this.f19432n;
        Intrinsics.m34620e(abstractC4066b, "null cannot be cast to non-null type com.facebook.drawee.controller.AbstractDraweeControllerBuilder<*, com.facebook.imagepipeline.request.ImageRequest, com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage>, com.facebook.imagepipeline.image.ImageInfo>");
        abstractC4066b.m18450x();
        abstractC4066b.m18427B(c2498bM9630a).m18451y(true).m18429D(getController());
        Object obj = this.f19433o;
        if (obj != null) {
            Intrinsics.checkNotNullExpressionValue(abstractC4066b.m18452z(obj), "setCallerContext(...)");
        }
        C8330a c8330a2 = this.f19436r;
        if (c8330a2 != null) {
            C2808c c2808cM10956K = C2808c.m10946x(c8330a2.m35872f()).m10955J(interfaceC2809dM21313a).m10959N(resizeOptions).m10987y(true).m10956K(this.f19428D);
            if (this.f19431G == enumC4890c2) {
                c2808cM10956K.m10950E(EnumC1504n.NEVER);
            }
            Intrinsics.checkNotNullExpressionValue(abstractC4066b.m18428C(c2808cM10956K.m10966a()), "setLowResImageRequest(...)");
        }
        AbstractC4894g abstractC4894g = this.f19425A;
        if (abstractC4894g == null || this.f19426B == null) {
            InterfaceC4068d interfaceC4068d = this.f19426B;
            if (interfaceC4068d != null) {
                abstractC4066b.m18426A(interfaceC4068d);
            } else if (abstractC4894g != null) {
                abstractC4066b.m18426A(abstractC4894g);
            }
        } else {
            C4070f c4070f = new C4070f();
            c4070f.m18462a(this.f19425A);
            c4070f.m18462a(this.f19426B);
            abstractC4066b.m18426A(c4070f);
        }
        if (this.f19425A != null) {
            ((C6647a) getHierarchy()).m29092y(this.f19425A);
        }
        setController(abstractC4066b.m18431a());
        abstractC4066b.m18450x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final Unit m21324q(C4896i c4896i, Canvas canvas) {
        try {
            super.onDraw(canvas);
        } catch (RuntimeException e10) {
            if (c4896i.f19425A != null) {
                Context context = c4896i.getContext();
                Intrinsics.m34620e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
                EventDispatcher eventDispatcherM21109b = C4837b0.m21109b((ReactContext) context);
                if (eventDispatcherM21109b != null) {
                    eventDispatcherM21109b.mo21136b(C4889b.f19402p.m21301a(C4837b0.m21113f(c4896i), c4896i.getId(), e10));
                }
            }
        }
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: r */
    private final void m21325r() {
        this.f19435q = null;
        if (this.f19434p.isEmpty()) {
            List list = this.f19434p;
            C8330a.a aVar = C8330a.f31567f;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            list.add(aVar.m35874a(context));
        } else if (m21321m()) {
            C8331b.a aVarM35875a = C8331b.m35875a(getWidth(), getHeight(), this.f19434p);
            this.f19435q = aVarM35875a.f31574a;
            this.f19436r = aVarM35875a.f31575b;
            return;
        }
        this.f19435q = (C8330a) this.f19434p.get(0);
    }

    /* JADX INFO: renamed from: s */
    private final boolean m21326s(C8330a c8330a) {
        int i10 = c.f19447b[this.f19431G.ordinal()];
        if (i10 != 1) {
            return i10 == 2;
        }
        return AbstractC2064f.m7942k(c8330a.m35872f()) || AbstractC2064f.m7943l(c8330a.m35872f());
    }

    /* JADX INFO: renamed from: t */
    private final void m21327t(String str) {
        if (!C9327a.f34962b || C1219i.m4569a()) {
            return;
        }
        Context context = getContext();
        Intrinsics.m34620e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        C7758d.m33787d((ReactContext) context, "ReactImageView: Image source \"" + str + "\" doesn't exist");
    }

    public final C8330a getImageSource$ReactAndroid_release() {
        return this.f19435q;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final void m21328o() {
        if (this.f19442x) {
            if (!m21321m() || (getWidth() > 0 && getHeight() > 0)) {
                m21325r();
                C8330a c8330a = this.f19435q;
                if (c8330a == null) {
                    return;
                }
                boolean zM21326s = m21326s(c8330a);
                if (!zM21326s || (getWidth() > 0 && getHeight() > 0)) {
                    if (!m21322n() || (getWidth() > 0 && getHeight() > 0)) {
                        C6647a c6647a = (C6647a) getHierarchy();
                        c6647a.m29089t(this.f19440v);
                        Drawable drawable = this.f19437s;
                        if (drawable != null) {
                            c6647a.m29091w(drawable, this.f19440v);
                        }
                        Drawable drawable2 = this.f19438t;
                        if (drawable2 != null) {
                            c6647a.m29091w(drawable2, InterfaceC6441q.f24885g);
                        }
                        C6650d c6650dM29088o = c6647a.m29088o();
                        if (c6650dM29088o != null) {
                            int i10 = this.f19439u;
                            if (i10 != 0) {
                                c6650dM29088o.m29129n(i10);
                            } else {
                                c6650dM29088o.m29131p(C6650d.a.BITMAP_ONLY);
                            }
                            c6647a.m29093z(c6650dM29088o);
                        }
                        int i11 = this.f19427C;
                        if (i11 < 0) {
                            i11 = c8330a.m35873g() ? 0 : 300;
                        }
                        c6647a.m29090v(i11);
                        m21323p(zM21326s);
                        this.f19442x = false;
                    }
                }
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(final Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        C4834a.m21081b(this, canvas, new Function0() { // from class: com.facebook.react.views.image.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4896i.m21324q(this.f19421a, canvas);
            }
        });
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 <= 0 || i11 <= 0) {
            return;
        }
        this.f19442x = this.f19442x || m21321m() || m21322n();
        m21328o();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        C4834a.m21093o(this, Integer.valueOf(i10));
    }

    public final void setBlurRadius(float f10) {
        int iM21287b = ((int) C4878z.f19384a.m21287b(f10)) / 2;
        this.f19444z = iM21287b == 0 ? null : new C2750a(2, iM21287b);
        this.f19442x = true;
    }

    public final void setBorderColor(int i10) {
        C4834a.m21098t(this, EnumC6729t.ALL, Integer.valueOf(i10));
    }

    public final void setBorderRadius(float f10) {
        C4834a.m21099u(this, EnumC6718i.BORDER_RADIUS, Float.isNaN(f10) ? null : new C4874v(C4878z.f19384a.m21289e(f10), EnumC4875w.POINT));
    }

    public final void setBorderWidth(float f10) {
        C4834a.m21101w(this, EnumC6729t.ALL, Float.valueOf(f10));
    }

    public final void setControllerListener(InterfaceC4068d interfaceC4068d) {
        this.f19426B = interfaceC4068d;
        this.f19442x = true;
        m21328o();
    }

    public final void setDefaultSource(String str) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Drawable drawableM35879c = C8332c.m35879c(context, str);
        if (Intrinsics.m34617b(this.f19437s, drawableM35879c)) {
            return;
        }
        this.f19437s = drawableM35879c;
        this.f19442x = true;
    }

    public final void setFadeDuration(int i10) {
        this.f19427C = i10;
    }

    public final void setHeaders(ReadableMap readableMap) {
        this.f19429E = readableMap;
    }

    public final void setImageSource$ReactAndroid_release(C8330a c8330a) {
        this.f19435q = c8330a;
    }

    public final void setLoadingIndicatorSource(String str) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Drawable drawableM35879c = C8332c.m35879c(context, str);
        RunnableC6426b runnableC6426b = drawableM35879c != null ? new RunnableC6426b(drawableM35879c, 1000) : null;
        if (Intrinsics.m34617b(this.f19438t, runnableC6426b)) {
            return;
        }
        this.f19438t = runnableC6426b;
        this.f19442x = true;
    }

    public final void setOverlayColor(int i10) {
        if (this.f19439u != i10) {
            this.f19439u = i10;
            this.f19442x = true;
        }
    }

    public final void setProgressiveRenderingEnabled(boolean z10) {
        this.f19428D = z10;
    }

    public final void setResizeMethod(EnumC4890c resizeMethod) {
        Intrinsics.checkNotNullParameter(resizeMethod, "resizeMethod");
        if (this.f19431G != resizeMethod) {
            this.f19431G = resizeMethod;
            this.f19442x = true;
        }
    }

    public final void setResizeMultiplier(float f10) {
        if (Math.abs(this.f19430F - f10) > 9.999999747378752E-5d) {
            this.f19430F = f10;
            this.f19442x = true;
        }
    }

    public final void setScaleType(InterfaceC6441q scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        if (this.f19440v != scaleType) {
            this.f19440v = scaleType;
            this.f19442x = true;
        }
    }

    public final void setShouldNotifyLoadEvents(boolean z10) {
        if (z10 == (this.f19425A != null)) {
            return;
        }
        if (z10) {
            Context context = getContext();
            Intrinsics.m34620e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            this.f19425A = new d(C4837b0.m21109b((ReactContext) context), this);
        } else {
            this.f19425A = null;
        }
        this.f19442x = true;
    }

    public final void setSource(ReadableArray readableArray) {
        ArrayList arrayList = new ArrayList();
        if (readableArray == null || readableArray.size() == 0) {
            C8330a.a aVar = C8330a.f31567f;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            arrayList.add(aVar.m35874a(context));
        } else {
            if (readableArray.size() == 1) {
                ReadableMap map = readableArray.getMap(0);
                if (map == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                EnumC2497a enumC2497aM21319k = m21319k(map.getString("cache"));
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                C8330a c8330a = new C8330a(context2, map.getString("uri"), 0.0d, 0.0d, enumC2497aM21319k, 12, null);
                if (Intrinsics.m34617b(Uri.EMPTY, c8330a.m35872f())) {
                    m21327t(map.getString("uri"));
                    C8330a.a aVar2 = C8330a.f31567f;
                    Context context3 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    c8330a = aVar2.m35874a(context3);
                }
                arrayList.add(c8330a);
            } else {
                int size = readableArray.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ReadableMap map2 = readableArray.getMap(i10);
                    if (map2 != null) {
                        EnumC2497a enumC2497aM21319k2 = m21319k(map2.getString("cache"));
                        Context context4 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        C8330a c8330a2 = new C8330a(context4, map2.getString("uri"), map2.getDouble("width"), map2.getDouble("height"), enumC2497aM21319k2);
                        if (Intrinsics.m34617b(Uri.EMPTY, c8330a2.m35872f())) {
                            m21327t(map2.getString("uri"));
                            C8330a.a aVar3 = C8330a.f31567f;
                            Context context5 = getContext();
                            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                            c8330a2 = aVar3.m35874a(context5);
                        }
                        arrayList.add(c8330a2);
                    }
                }
            }
        }
        if (Intrinsics.m34617b(this.f19434p, arrayList)) {
            return;
        }
        this.f19434p.clear();
        this.f19434p.addAll(arrayList);
        this.f19442x = true;
    }

    public final void setTileMode(Shader.TileMode tileMode) {
        Intrinsics.checkNotNullParameter(tileMode, "tileMode");
        if (this.f19441w != tileMode) {
            this.f19441w = tileMode;
            this.f19443y = m21322n() ? new b() : null;
            this.f19442x = true;
        }
    }
}
