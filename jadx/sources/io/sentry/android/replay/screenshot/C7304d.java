package io.sentry.android.replay.screenshot;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.View;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC7411e0;
import io.sentry.android.replay.C7300s;
import io.sentry.android.replay.InterfaceC7267b;
import io.sentry.android.replay.InterfaceC7299r;
import io.sentry.android.replay.util.RunnableC7331l;
import io.sentry.util.AbstractC7691n;
import io.sentry.util.C7678a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8202g;
import p462l8.EnumC8205j;
import p585v8.AbstractC9251a;

/* JADX INFO: renamed from: io.sentry.android.replay.screenshot.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7304d implements InterfaceC7310j {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7267b f28773a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7299r f28774b;

    /* JADX INFO: renamed from: c */
    private final C7725w3 f28775c;

    /* JADX INFO: renamed from: d */
    private final C7300s f28776d;

    /* JADX INFO: renamed from: e */
    private volatile Bitmap f28777e;

    /* JADX INFO: renamed from: f */
    private AtomicReference f28778f;

    /* JADX INFO: renamed from: g */
    private final C7678a f28779g;

    /* JADX INFO: renamed from: h */
    private final Lazy f28780h;

    /* JADX INFO: renamed from: i */
    private final AtomicBoolean f28781i;

    /* JADX INFO: renamed from: j */
    private final C7317q f28782j;

    /* JADX INFO: renamed from: k */
    private final AtomicBoolean f28783k;

    /* JADX INFO: renamed from: l */
    private final SurfaceTexture f28784l;

    /* JADX INFO: renamed from: m */
    private final Surface f28785m;

    /* JADX INFO: renamed from: n */
    private final Runnable f28786n;

    /* JADX INFO: renamed from: io.sentry.android.replay.screenshot.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8033o implements Function0 {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Matrix invoke() {
            Matrix matrix = new Matrix();
            C7304d c7304d = C7304d.this;
            matrix.preScale(c7304d.f28776d.m31719e(), c7304d.f28776d.m31720f());
            return matrix;
        }
    }

    public C7304d(InterfaceC7267b executor, InterfaceC7299r interfaceC7299r, C7725w3 options, C7300s config) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(config, "config");
        this.f28773a = executor;
        this.f28774b = interfaceC7299r;
        this.f28775c = options;
        this.f28776d = config;
        this.f28778f = new AtomicReference(null);
        this.f28779g = new C7678a();
        this.f28780h = AbstractC8202g.m35229b(EnumC8205j.NONE, new a());
        this.f28781i = new AtomicBoolean(false);
        this.f28782j = new C7317q();
        this.f28783k = new AtomicBoolean(false);
        SurfaceTexture surfaceTexture = new SurfaceTexture(false);
        surfaceTexture.setDefaultBufferSize(config.m31718d(), config.m31717c());
        this.f28784l = surfaceTexture;
        this.f28785m = new Surface(surfaceTexture);
        AbstractC7691n.m33412a("ReplayCanvasStrategy");
        this.f28786n = new Runnable() { // from class: io.sentry.android.replay.screenshot.a
            @Override // java.lang.Runnable
            public final void run() {
                C7304d.m31729j(this.f28770a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m31727h(C7304d c7304d) {
        Bitmap bitmap = c7304d.f28777e;
        if (bitmap != null) {
            synchronized (bitmap) {
                try {
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    Unit unit = Unit.f30640a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        c7304d.f28785m.release();
        c7304d.f28784l.release();
    }

    /* JADX INFO: renamed from: i */
    private final Matrix m31728i() {
        return (Matrix) this.f28780h.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m31729j(final C7304d c7304d) {
        if (c7304d.f28783k.get()) {
            c7304d.f28775c.getLogger().mo30530c(EnumC7422f3.DEBUG, "Canvas Strategy already closed, skipping picture render", new Object[0]);
            return;
        }
        Picture picture = (Picture) c7304d.f28778f.getAndSet(null);
        if (picture == null) {
            return;
        }
        try {
            Canvas canvasLockHardwareCanvas = c7304d.f28785m.lockHardwareCanvas();
            try {
                canvasLockHardwareCanvas.drawColor(-16777216, PorterDuff.Mode.CLEAR);
                picture.draw(canvasLockHardwareCanvas);
                c7304d.f28785m.unlockCanvasAndPost(canvasLockHardwareCanvas);
                if (c7304d.f28777e == null) {
                    InterfaceC7411e0 interfaceC7411e0M33360a = c7304d.f28779g.m33360a();
                    try {
                        if (c7304d.f28777e == null) {
                            c7304d.f28777e = Bitmap.createBitmap(c7304d.f28776d.m31718d(), c7304d.f28776d.m31717c(), Bitmap.Config.ARGB_8888);
                        }
                        Unit unit = Unit.f30640a;
                        AbstractC9251a.m39692a(interfaceC7411e0M33360a, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC9251a.m39692a(interfaceC7411e0M33360a, th);
                            throw th2;
                        }
                    }
                }
                if (c7304d.f28783k.get()) {
                    c7304d.f28775c.getLogger().mo30530c(EnumC7422f3.DEBUG, "Canvas Strategy already closed, skipping pixel copy request", new Object[0]);
                    return;
                }
                Surface surface = c7304d.f28785m;
                Bitmap bitmap = c7304d.f28777e;
                Intrinsics.m34619d(bitmap);
                PixelCopy.request(surface, bitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: io.sentry.android.replay.screenshot.c
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public final void onPixelCopyFinished(int i10) {
                        C7304d.m31730k(this.f28772a, i10);
                    }
                }, c7304d.f28773a.mo31548g());
            } catch (Throwable th3) {
                c7304d.f28785m.unlockCanvasAndPost(canvasLockHardwareCanvas);
                throw th3;
            }
        } catch (Throwable th4) {
            c7304d.f28775c.getLogger().mo30529b(EnumC7422f3.ERROR, "Canvas Strategy: picture render failed", th4);
            c7304d.f28781i.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m31730k(C7304d c7304d, int i10) {
        InterfaceC7299r interfaceC7299r;
        if (c7304d.f28783k.get()) {
            c7304d.f28775c.getLogger().mo30530c(EnumC7422f3.DEBUG, "CanvasStrategy is closed, ignoring capture result", new Object[0]);
            return;
        }
        if (i10 == 0) {
            c7304d.f28781i.set(true);
            Bitmap bitmap = c7304d.f28777e;
            if (bitmap == null || bitmap.isRecycled() || (interfaceC7299r = c7304d.f28774b) == null) {
                return;
            }
            interfaceC7299r.mo31523v(bitmap);
            return;
        }
        c7304d.f28775c.getLogger().mo30530c(EnumC7422f3.ERROR, "Canvas Strategy: PixelCopy failed with code " + i10, new Object[0]);
        c7304d.f28781i.set(false);
    }

    @Override // io.sentry.android.replay.screenshot.InterfaceC7310j
    /* JADX INFO: renamed from: a */
    public boolean mo31731a() {
        return this.f28781i.get();
    }

    @Override // io.sentry.android.replay.screenshot.InterfaceC7310j
    /* JADX INFO: renamed from: b */
    public void mo31732b(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        if (this.f28783k.get()) {
            return;
        }
        Picture picture = new Picture();
        Canvas canvasBeginRecording = picture.beginRecording(this.f28776d.m31718d(), this.f28776d.m31717c());
        Intrinsics.checkNotNullExpressionValue(canvasBeginRecording, "beginRecording(...)");
        this.f28782j.m31770e(canvasBeginRecording);
        this.f28782j.setMatrix(m31728i());
        root.draw(this.f28782j);
        picture.endRecording();
        if (this.f28783k.get()) {
            return;
        }
        this.f28778f.set(picture);
        m31734l(this.f28773a.mo31548g(), new RunnableC7331l("screenshot_recorder.canvas", this.f28786n));
    }

    @Override // io.sentry.android.replay.screenshot.InterfaceC7310j
    /* JADX INFO: renamed from: c */
    public void mo31733c() {
        Bitmap bitmap;
        InterfaceC7299r interfaceC7299r;
        if (!mo31731a() || (bitmap = this.f28777e) == null || bitmap.isRecycled() || (interfaceC7299r = this.f28774b) == null) {
            return;
        }
        interfaceC7299r.mo31523v(bitmap);
    }

    @Override // io.sentry.android.replay.screenshot.InterfaceC7310j
    public void close() {
        this.f28783k.set(true);
        m31734l(this.f28773a.mo31548g(), new RunnableC7331l("CanvasStrategy.close", new Runnable() { // from class: io.sentry.android.replay.screenshot.b
            @Override // java.lang.Runnable
            public final void run() {
                C7304d.m31727h(this.f28771a);
            }
        }));
        this.f28778f.getAndSet(null);
    }

    /* JADX INFO: renamed from: l */
    public final void m31734l(Handler handler, RunnableC7331l runnable) {
        Intrinsics.checkNotNullParameter(handler, "<this>");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        try {
            handler.post(runnable);
        } catch (Throwable th) {
            this.f28775c.getLogger().mo30529b(EnumC7422f3.ERROR, "Canvas Strategy: failed to post runnable " + runnable.m31797a(), th);
        }
    }

    @Override // io.sentry.android.replay.screenshot.InterfaceC7310j
    public void onContentChanged() {
    }
}
