package com.facebook.login.widget;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p430j3.C7754a;
import p492o3.AbstractC8412M;
import p492o3.AbstractC8413N;
import p492o3.AbstractC8414O;

/* JADX INFO: renamed from: com.facebook.login.widget.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4467i {

    /* JADX INFO: renamed from: i */
    public static final a f18117i = new a(null);

    /* JADX INFO: renamed from: a */
    private final String f18118a;

    /* JADX INFO: renamed from: b */
    private final WeakReference f18119b;

    /* JADX INFO: renamed from: c */
    private final Context f18120c;

    /* JADX INFO: renamed from: d */
    private b f18121d;

    /* JADX INFO: renamed from: e */
    private PopupWindow f18122e;

    /* JADX INFO: renamed from: f */
    private c f18123f;

    /* JADX INFO: renamed from: g */
    private long f18124g;

    /* JADX INFO: renamed from: h */
    private final ViewTreeObserver.OnScrollChangedListener f18125h;

    /* JADX INFO: renamed from: com.facebook.login.widget.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.login.widget.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class b extends FrameLayout {

        /* JADX INFO: renamed from: a */
        private final ImageView f18126a;

        /* JADX INFO: renamed from: b */
        private final ImageView f18127b;

        /* JADX INFO: renamed from: c */
        private final View f18128c;

        /* JADX INFO: renamed from: d */
        private final ImageView f18129d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ C4467i f18130e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C4467i c4467i, Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.f18130e = c4467i;
            LayoutInflater.from(context).inflate(AbstractC8414O.f31883a, this);
            View viewFindViewById = findViewById(AbstractC8413N.f31882e);
            Intrinsics.m34620e(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
            this.f18126a = (ImageView) viewFindViewById;
            View viewFindViewById2 = findViewById(AbstractC8413N.f31880c);
            Intrinsics.m34620e(viewFindViewById2, "null cannot be cast to non-null type android.widget.ImageView");
            this.f18127b = (ImageView) viewFindViewById2;
            View viewFindViewById3 = findViewById(AbstractC8413N.f31878a);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(R.id.com_facebook_body_frame)");
            this.f18128c = viewFindViewById3;
            View viewFindViewById4 = findViewById(AbstractC8413N.f31879b);
            Intrinsics.m34620e(viewFindViewById4, "null cannot be cast to non-null type android.widget.ImageView");
            this.f18129d = (ImageView) viewFindViewById4;
        }

        /* JADX INFO: renamed from: a */
        public final View m19951a() {
            return this.f18128c;
        }

        /* JADX INFO: renamed from: b */
        public final ImageView m19952b() {
            return this.f18127b;
        }

        /* JADX INFO: renamed from: c */
        public final ImageView m19953c() {
            return this.f18126a;
        }

        /* JADX INFO: renamed from: d */
        public final ImageView m19954d() {
            return this.f18129d;
        }

        /* JADX INFO: renamed from: e */
        public final void m19955e() {
            this.f18126a.setVisibility(4);
            this.f18127b.setVisibility(0);
        }

        /* JADX INFO: renamed from: f */
        public final void m19956f() {
            this.f18126a.setVisibility(0);
            this.f18127b.setVisibility(4);
        }
    }

    /* JADX INFO: renamed from: com.facebook.login.widget.i$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum c {
        BLUE,
        BLACK
    }

    public C4467i(String text, View anchor) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        this.f18118a = text;
        this.f18119b = new WeakReference(anchor);
        Context context = anchor.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "anchor.context");
        this.f18120c = context;
        this.f18123f = c.BLUE;
        this.f18124g = 6000L;
        this.f18125h = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.facebook.login.widget.f
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                C4467i.m19942f(this.f18114a);
            }
        };
    }

    /* JADX INFO: renamed from: e */
    private final void m19941e() {
        ViewTreeObserver viewTreeObserver;
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            m19945l();
            View view = (View) this.f18119b.get();
            if (view == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.addOnScrollChangedListener(this.f18125h);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m19942f(C4467i this$0) {
        PopupWindow popupWindow;
        if (C7754a.m33777c(C4467i.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (this$0.f18119b.get() == null || (popupWindow = this$0.f18122e) == null || !popupWindow.isShowing()) {
                return;
            }
            if (popupWindow.isAboveAnchor()) {
                b bVar = this$0.f18121d;
                if (bVar != null) {
                    bVar.m19955e();
                    return;
                }
                return;
            }
            b bVar2 = this$0.f18121d;
            if (bVar2 != null) {
                bVar2.m19956f();
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C4467i.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m19943j(C4467i this$0) {
        if (C7754a.m33777c(C4467i.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.m19947d();
        } catch (Throwable th) {
            C7754a.m33776b(th, C4467i.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m19944k(C4467i this$0, View view) {
        if (C7754a.m33777c(C4467i.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.m19947d();
        } catch (Throwable th) {
            C7754a.m33776b(th, C4467i.class);
        }
    }

    /* JADX INFO: renamed from: l */
    private final void m19945l() {
        ViewTreeObserver viewTreeObserver;
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            View view = (View) this.f18119b.get();
            if (view == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.removeOnScrollChangedListener(this.f18125h);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: m */
    private final void m19946m() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            PopupWindow popupWindow = this.f18122e;
            if (popupWindow == null || !popupWindow.isShowing()) {
                return;
            }
            if (popupWindow.isAboveAnchor()) {
                b bVar = this.f18121d;
                if (bVar != null) {
                    bVar.m19955e();
                    return;
                }
                return;
            }
            b bVar2 = this.f18121d;
            if (bVar2 != null) {
                bVar2.m19956f();
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m19947d() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            m19945l();
            PopupWindow popupWindow = this.f18122e;
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m19948g(long j10) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            this.f18124g = j10;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m19949h(c style) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(style, "style");
            this.f18123f = style;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m19950i() {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            if (this.f18119b.get() != null) {
                b bVar = new b(this, this.f18120c);
                this.f18121d = bVar;
                View viewFindViewById = bVar.findViewById(AbstractC8413N.f31881d);
                Intrinsics.m34620e(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
                ((TextView) viewFindViewById).setText(this.f18118a);
                if (this.f18123f == c.BLUE) {
                    bVar.m19951a().setBackgroundResource(AbstractC8412M.f31874e);
                    bVar.m19952b().setImageResource(AbstractC8412M.f31875f);
                    bVar.m19953c().setImageResource(AbstractC8412M.f31876g);
                    bVar.m19954d().setImageResource(AbstractC8412M.f31877h);
                } else {
                    bVar.m19951a().setBackgroundResource(AbstractC8412M.f31870a);
                    bVar.m19952b().setImageResource(AbstractC8412M.f31871b);
                    bVar.m19953c().setImageResource(AbstractC8412M.f31872c);
                    bVar.m19954d().setImageResource(AbstractC8412M.f31873d);
                }
                Context context = this.f18120c;
                Intrinsics.m34620e(context, "null cannot be cast to non-null type android.app.Activity");
                View decorView = ((Activity) context).getWindow().getDecorView();
                Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
                int width = decorView.getWidth();
                int height = decorView.getHeight();
                m19941e();
                bVar.measure(View.MeasureSpec.makeMeasureSpec(width, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(height, Integer.MIN_VALUE));
                PopupWindow popupWindow = new PopupWindow(bVar, bVar.getMeasuredWidth(), bVar.getMeasuredHeight());
                this.f18122e = popupWindow;
                popupWindow.showAsDropDown((View) this.f18119b.get());
                m19946m();
                if (this.f18124g > 0) {
                    bVar.postDelayed(new Runnable() { // from class: com.facebook.login.widget.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            C4467i.m19943j(this.f18115a);
                        }
                    }, this.f18124g);
                }
                popupWindow.setTouchable(true);
                bVar.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.login.widget.h
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C4467i.m19944k(this.f18116a, view);
                    }
                });
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }
}
