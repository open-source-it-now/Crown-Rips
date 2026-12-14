package p530r2;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import p278X1.InterfaceC2805a;
import p379f2.C6428d;
import p442k2.InterfaceC7835a;
import p554t2.C9033a;

/* JADX INFO: renamed from: r2.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C8860f extends Drawable implements Animatable, InterfaceC2805a {

    /* JADX INFO: renamed from: a */
    private InterfaceC7835a f33178a;

    /* JADX INFO: renamed from: b */
    private final C8857c f33179b;

    /* JADX INFO: renamed from: c */
    private InterfaceC8858d f33180c;

    /* JADX INFO: renamed from: d */
    private final C6428d f33181d;

    /* JADX INFO: renamed from: e */
    private final a f33182e;

    /* JADX INFO: renamed from: r2.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C8860f.this.unscheduleSelf(this);
            C8860f.this.invalidateSelf();
        }
    }

    public C8860f(InterfaceC7835a animationBackend) {
        Intrinsics.checkNotNullParameter(animationBackend, "animationBackend");
        this.f33178a = animationBackend;
        this.f33179b = new C8857c(new C9033a(this.f33178a));
        this.f33180c = new C8859e();
        C6428d c6428d = new C6428d();
        c6428d.m27403a(this);
        this.f33181d = c6428d;
        this.f33182e = new a();
    }

    @Override // p278X1.InterfaceC2805a
    /* JADX INFO: renamed from: a */
    public void mo10910a() {
        this.f33178a.clear();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int iM37872a = this.f33179b.m37872a();
        if (iM37872a == -1) {
            iM37872a = this.f33178a.mo34034a() - 1;
            this.f33179b.m37877g(false);
            this.f33180c.mo37883c(this);
        } else if (iM37872a == 0 && this.f33179b.m37878h()) {
            this.f33180c.mo37881a(this);
        }
        if (this.f33178a.mo34033n(this, canvas, iM37872a)) {
            this.f33180c.mo37884d(this, iM37872a);
            this.f33179b.m37876f(iM37872a);
        } else {
            this.f33179b.m37875e();
        }
        long jM37874c = this.f33179b.m37874c();
        if (jM37874c != -1) {
            scheduleSelf(this.f33182e, jM37874c);
        } else {
            this.f33180c.mo37883c(this);
            this.f33179b.m37877g(false);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f33178a.mo34027c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f33178a.mo34029e();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f33179b.m37873b();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        this.f33178a.mo34028d(bounds);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f33181d.m27404b(i10);
        this.f33178a.mo34031k(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f33181d.m27405c(colorFilter);
        this.f33178a.mo34030g(colorFilter);
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.f33178a.mo34034a() <= 0) {
            return;
        }
        this.f33179b.m37879i();
        this.f33180c.mo37882b(this);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f33179b.m37880j();
        this.f33180c.mo37883c(this);
        unscheduleSelf(this.f33182e);
    }
}
