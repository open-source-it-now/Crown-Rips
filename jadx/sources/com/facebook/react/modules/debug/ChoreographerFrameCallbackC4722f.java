package com.facebook.react.modules.debug;

import android.view.Choreographer;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p605x3.C9327a;

/* JADX INFO: renamed from: com.facebook.react.modules.debug.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class ChoreographerFrameCallbackC4722f implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: q */
    private static final a f18886q = new a(null);

    /* JADX INFO: renamed from: a */
    private final ReactContext f18887a;

    /* JADX INFO: renamed from: b */
    private Choreographer f18888b;

    /* JADX INFO: renamed from: c */
    private long f18889c;

    /* JADX INFO: renamed from: d */
    private long f18890d;

    /* JADX INFO: renamed from: e */
    private int f18891e;

    /* JADX INFO: renamed from: f */
    private int f18892f;

    /* JADX INFO: renamed from: i */
    private int f18893i;

    /* JADX INFO: renamed from: n */
    private int f18894n;

    /* JADX INFO: renamed from: o */
    private double f18895o;

    /* JADX INFO: renamed from: p */
    private boolean f18896p;

    /* JADX INFO: renamed from: com.facebook.react.modules.debug.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public ChoreographerFrameCallbackC4722f(ReactContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.f18887a = reactContext;
        this.f18889c = -1L;
        this.f18890d = -1L;
        this.f18895o = 60.0d;
        this.f18896p = true;
    }

    /* JADX INFO: renamed from: h */
    private final int m20646h() {
        return this.f18894n - 1;
    }

    /* JADX INFO: renamed from: i */
    private final int m20647i() {
        return (int) ((this.f18890d - this.f18889c) / 1000000.0d);
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m20648m(ChoreographerFrameCallbackC4722f choreographerFrameCallbackC4722f, double d10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = choreographerFrameCallbackC4722f.f18895o;
        }
        choreographerFrameCallbackC4722f.m20658l(d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final void m20649n(ChoreographerFrameCallbackC4722f choreographerFrameCallbackC4722f) {
        Choreographer choreographer = Choreographer.getInstance();
        choreographerFrameCallbackC4722f.f18888b = choreographer;
        if (choreographer != null) {
            choreographer.postFrameCallback(choreographerFrameCallbackC4722f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final void m20650p(ChoreographerFrameCallbackC4722f choreographerFrameCallbackC4722f) {
        Choreographer choreographer = Choreographer.getInstance();
        choreographerFrameCallbackC4722f.f18888b = choreographer;
        if (choreographer != null) {
            choreographer.removeFrameCallback(choreographerFrameCallbackC4722f);
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m20651c() {
        return this.f18893i;
    }

    /* JADX INFO: renamed from: d */
    public final int m20652d() {
        return (int) (((this.f18895o * ((double) m20647i())) / ((double) 1000)) + ((double) 1));
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j10) {
        if (this.f18889c == -1) {
            this.f18889c = j10;
        }
        this.f18890d = j10;
        this.f18891e++;
        int iM20652d = m20652d();
        if ((iM20652d - this.f18892f) - 1 >= 4) {
            this.f18893i++;
        }
        this.f18892f = iM20652d;
        Choreographer choreographer = this.f18888b;
        if (choreographer != null) {
            choreographer.postFrameCallback(this);
        }
    }

    /* JADX INFO: renamed from: e */
    public final double m20653e() {
        if (this.f18890d == this.f18889c) {
            return 0.0d;
        }
        return (((double) m20655g()) * 1.0E9d) / (this.f18890d - this.f18889c);
    }

    /* JADX INFO: renamed from: f */
    public final double m20654f() {
        if (this.f18890d == this.f18889c) {
            return 0.0d;
        }
        return (((double) m20646h()) * 1.0E9d) / (this.f18890d - this.f18889c);
    }

    /* JADX INFO: renamed from: g */
    public final int m20655g() {
        return this.f18891e - 1;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m20656j() {
        return this.f18896p;
    }

    /* JADX INFO: renamed from: k */
    public final void m20657k() {
        this.f18889c = -1L;
        this.f18890d = -1L;
        this.f18891e = 0;
        this.f18893i = 0;
        this.f18894n = 0;
    }

    /* JADX INFO: renamed from: l */
    public final void m20658l(double d10) {
        if (!C9327a.f34966f) {
            this.f18896p = true;
        }
        this.f18895o = d10;
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.modules.debug.d
            @Override // java.lang.Runnable
            public final void run() {
                ChoreographerFrameCallbackC4722f.m20649n(this.f18884a);
            }
        });
    }

    /* JADX INFO: renamed from: o */
    public final void m20659o() {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.modules.debug.e
            @Override // java.lang.Runnable
            public final void run() {
                ChoreographerFrameCallbackC4722f.m20650p(this.f18885a);
            }
        });
    }
}
