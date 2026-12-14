package io.sentry.android.replay.screenshot;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.android.replay.AbstractC7345y;
import io.sentry.android.replay.C7300s;
import io.sentry.android.replay.InterfaceC7267b;
import io.sentry.android.replay.InterfaceC7299r;
import io.sentry.android.replay.util.AbstractC7336q;
import io.sentry.android.replay.util.C7323d;
import io.sentry.android.replay.util.C7327h;
import io.sentry.android.replay.util.InterfaceC7335p;
import io.sentry.android.replay.util.RunnableC7331l;
import io.sentry.android.replay.viewhierarchy.AbstractC7342b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8202g;
import p462l8.AbstractC8213r;
import p462l8.EnumC8205j;

/* JADX INFO: renamed from: io.sentry.android.replay.screenshot.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7309i implements InterfaceC7310j {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7299r f28797a;

    /* JADX INFO: renamed from: b */
    private final C7725w3 f28798b;

    /* JADX INFO: renamed from: c */
    private final C7300s f28799c;

    /* JADX INFO: renamed from: d */
    private final C7323d f28800d;

    /* JADX INFO: renamed from: e */
    private final ScheduledExecutorService f28801e;

    /* JADX INFO: renamed from: f */
    private final C7327h f28802f;

    /* JADX INFO: renamed from: g */
    private final Lazy f28803g;

    /* JADX INFO: renamed from: h */
    private final Bitmap f28804h;

    /* JADX INFO: renamed from: i */
    private final Lazy f28805i;

    /* JADX INFO: renamed from: j */
    private final Lazy f28806j;

    /* JADX INFO: renamed from: k */
    private final AtomicBoolean f28807k;

    /* JADX INFO: renamed from: l */
    private final Lazy f28808l;

    /* JADX INFO: renamed from: m */
    private final AtomicBoolean f28809m;

    /* JADX INFO: renamed from: n */
    private final AtomicBoolean f28810n;

    /* JADX INFO: renamed from: io.sentry.android.replay.screenshot.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8033o implements Function1 {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ List f28812b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Canvas f28813c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(List list, Canvas canvas) {
            super(1);
            this.f28812b = list;
            this.f28813c = canvas;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(AbstractC7342b node) {
            Pair pairM35247a;
            Integer numM31864i;
            Intrinsics.checkNotNullParameter(node, "node");
            if (node.m31853c() && node.m31855e() > 0 && node.m31852b() > 0) {
                if (node.m31854d() == null) {
                    return Boolean.FALSE;
                }
                if (node instanceof AbstractC7342b.c) {
                    List listE = CollectionsKt.m34519e(node.m31854d());
                    C7309i c7309i = C7309i.this;
                    pairM35247a = AbstractC8213r.m35247a(listE, Integer.valueOf(c7309i.m31750r(c7309i.f28804h, node.m31854d())));
                } else {
                    if (node instanceof AbstractC7342b.d) {
                        AbstractC7342b.d dVar = (AbstractC7342b.d) node;
                        InterfaceC7335p interfaceC7335pM31865j = dVar.m31865j();
                        pairM35247a = AbstractC8213r.m35247a(AbstractC7336q.m31806d(dVar.m31865j(), node.m31854d(), dVar.m31866k(), dVar.m31867l()), Integer.valueOf(((interfaceC7335pM31865j == null || (numM31864i = interfaceC7335pM31865j.mo31778f()) == null) && (numM31864i = dVar.m31864i()) == null) ? -16777216 : numM31864i.intValue()));
                    } else {
                        pairM35247a = AbstractC8213r.m35247a(CollectionsKt.m34519e(node.m31854d()), -16777216);
                    }
                }
                List list = (List) pairM35247a.getFirst();
                C7309i.this.m31751s().setColor(((Number) pairM35247a.getSecond()).intValue());
                Canvas canvas = this.f28813c;
                C7309i c7309i2 = C7309i.this;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    canvas.drawRoundRect(new RectF((Rect) it.next()), 10.0f, 10.0f, c7309i2.m31751s());
                }
                if (C7309i.this.f28798b.getReplayController().mo30635p()) {
                    this.f28812b.addAll(list);
                }
            }
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.screenshot.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC8033o implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final b f28814a = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Paint invoke() {
            return new Paint();
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.screenshot.i$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends AbstractC8033o implements Function0 {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Matrix invoke() {
            Matrix matrix = new Matrix();
            C7309i c7309i = C7309i.this;
            matrix.preScale(c7309i.f28799c.m31719e(), c7309i.f28799c.m31720f());
            return matrix;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.screenshot.i$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class d extends AbstractC8033o implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final d f28816a = new d();

        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Bitmap invoke() {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            return bitmapCreateBitmap;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.screenshot.i$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class e extends AbstractC8033o implements Function0 {
        e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Canvas invoke() {
            return new Canvas(C7309i.this.m31753u());
        }
    }

    public C7309i(InterfaceC7267b executorProvider, InterfaceC7299r interfaceC7299r, C7725w3 options, C7300s config, C7323d debugOverlayDrawable) {
        Intrinsics.checkNotNullParameter(executorProvider, "executorProvider");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(debugOverlayDrawable, "debugOverlayDrawable");
        this.f28797a = interfaceC7299r;
        this.f28798b = options;
        this.f28799c = config;
        this.f28800d = debugOverlayDrawable;
        this.f28801e = executorProvider.mo31547c();
        this.f28802f = executorProvider.mo31549i();
        EnumC8205j enumC8205j = EnumC8205j.NONE;
        this.f28803g = AbstractC8202g.m35229b(enumC8205j, d.f28816a);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(config.m31718d(), config.m31717c(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        this.f28804h = bitmapCreateBitmap;
        this.f28805i = AbstractC8202g.m35229b(enumC8205j, new e());
        this.f28806j = AbstractC8202g.m35229b(enumC8205j, new c());
        this.f28807k = new AtomicBoolean(false);
        this.f28808l = AbstractC8202g.m35229b(enumC8205j, b.f28814a);
        this.f28809m = new AtomicBoolean(false);
        this.f28810n = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final void m31746n(final C7309i c7309i, final View view, int i10) {
        if (c7309i.f28810n.get()) {
            c7309i.f28798b.getLogger().mo30530c(EnumC7422f3.DEBUG, "PixelCopyStrategy is closed, ignoring capture result", new Object[0]);
            return;
        }
        if (i10 != 0) {
            c7309i.f28798b.getLogger().mo30530c(EnumC7422f3.INFO, "Failed to capture replay recording: %d", Integer.valueOf(i10));
            c7309i.f28807k.set(false);
        } else if (c7309i.f28809m.get()) {
            c7309i.f28798b.getLogger().mo30530c(EnumC7422f3.INFO, "Failed to determine view hierarchy, not capturing", new Object[0]);
            c7309i.f28807k.set(false);
        } else {
            final AbstractC7342b abstractC7342bM31863a = AbstractC7342b.f28894m.m31863a(view, null, 0, c7309i.f28798b);
            AbstractC7336q.m31813k(view, abstractC7342bM31863a, c7309i.f28798b);
            c7309i.f28801e.submit(new RunnableC7331l("screenshot_recorder.mask", new Runnable() { // from class: io.sentry.android.replay.screenshot.g
                @Override // java.lang.Runnable
                public final void run() {
                    C7309i.m31747o(this.f28791a, abstractC7342bM31863a, view);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m31747o(final C7309i c7309i, AbstractC7342b abstractC7342b, final View view) {
        if (c7309i.f28810n.get() || c7309i.f28804h.isRecycled()) {
            c7309i.f28798b.getLogger().mo30530c(EnumC7422f3.DEBUG, "PixelCopyStrategy is closed, skipping masking", new Object[0]);
            return;
        }
        final ArrayList arrayList = new ArrayList();
        Canvas canvas = new Canvas(c7309i.f28804h);
        canvas.setMatrix(c7309i.m31752t());
        abstractC7342b.m31858h(c7309i.new a(arrayList, canvas));
        if (c7309i.f28798b.getReplayController().mo30635p()) {
            c7309i.f28802f.m31788b(new Runnable() { // from class: io.sentry.android.replay.screenshot.h
                @Override // java.lang.Runnable
                public final void run() {
                    C7309i.m31748p(this.f28794a, view, arrayList);
                }
            });
        }
        InterfaceC7299r interfaceC7299r = c7309i.f28797a;
        if (interfaceC7299r != null) {
            interfaceC7299r.mo31523v(c7309i.f28804h);
        }
        c7309i.f28807k.set(true);
        c7309i.f28809m.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final void m31748p(C7309i c7309i, View view, List list) {
        if (c7309i.f28800d.getCallback() == null) {
            view.getOverlay().add(c7309i.f28800d);
        }
        c7309i.f28800d.m31783b(list);
        view.postInvalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final void m31749q(C7309i c7309i) {
        if (!c7309i.f28804h.isRecycled()) {
            synchronized (c7309i.f28804h) {
                try {
                    if (!c7309i.f28804h.isRecycled()) {
                        c7309i.f28804h.recycle();
                    }
                    Unit unit = Unit.f30640a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (c7309i.m31753u().isRecycled()) {
            return;
        }
        c7309i.m31753u().recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final int m31750r(Bitmap bitmap, Rect rect) {
        if (this.f28810n.get() || bitmap.isRecycled() || m31753u().isRecycled()) {
            return -16777216;
        }
        Rect rect2 = new Rect(rect);
        RectF rectF = new RectF(rect2);
        m31752t().mapRect(rectF);
        rectF.round(rect2);
        m31754v().drawBitmap(bitmap, rect2, new Rect(0, 0, 1, 1), (Paint) null);
        return m31753u().getPixel(0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public final Paint m31751s() {
        return (Paint) this.f28808l.getValue();
    }

    /* JADX INFO: renamed from: t */
    private final Matrix m31752t() {
        return (Matrix) this.f28806j.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public final Bitmap m31753u() {
        return (Bitmap) this.f28803g.getValue();
    }

    /* JADX INFO: renamed from: v */
    private final Canvas m31754v() {
        return (Canvas) this.f28805i.getValue();
    }

    @Override // io.sentry.android.replay.screenshot.InterfaceC7310j
    /* JADX INFO: renamed from: a */
    public boolean mo31731a() {
        return this.f28807k.get();
    }

    @Override // io.sentry.android.replay.screenshot.InterfaceC7310j
    /* JADX INFO: renamed from: b */
    public void mo31732b(final View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        Window windowM31885a = AbstractC7345y.m31885a(root);
        if (windowM31885a == null) {
            this.f28798b.getLogger().mo30530c(EnumC7422f3.DEBUG, "Window is invalid, not capturing screenshot", new Object[0]);
            return;
        }
        if (this.f28810n.get()) {
            this.f28798b.getLogger().mo30530c(EnumC7422f3.DEBUG, "PixelCopyStrategy is closed, not capturing screenshot", new Object[0]);
            return;
        }
        try {
            this.f28809m.set(false);
            PixelCopy.request(windowM31885a, this.f28804h, new PixelCopy.OnPixelCopyFinishedListener() { // from class: io.sentry.android.replay.screenshot.e
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i10) {
                    C7309i.m31746n(this.f28788a, root, i10);
                }
            }, this.f28802f.m31787a());
        } catch (Throwable th) {
            this.f28798b.getLogger().mo30529b(EnumC7422f3.WARNING, "Failed to capture replay recording", th);
            this.f28807k.set(false);
        }
    }

    @Override // io.sentry.android.replay.screenshot.InterfaceC7310j
    /* JADX INFO: renamed from: c */
    public void mo31733c() {
        InterfaceC7299r interfaceC7299r;
        if (!mo31731a() || this.f28804h.isRecycled() || (interfaceC7299r = this.f28797a) == null) {
            return;
        }
        interfaceC7299r.mo31523v(this.f28804h);
    }

    @Override // io.sentry.android.replay.screenshot.InterfaceC7310j
    public void close() {
        this.f28810n.set(true);
        this.f28801e.submit(new RunnableC7331l("PixelCopyStrategy.close", new Runnable() { // from class: io.sentry.android.replay.screenshot.f
            @Override // java.lang.Runnable
            public final void run() {
                C7309i.m31749q(this.f28790a);
            }
        }));
    }

    @Override // io.sentry.android.replay.screenshot.InterfaceC7310j
    public void onContentChanged() {
        this.f28809m.set(true);
    }
}
