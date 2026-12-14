package androidx.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.AbstractC3729K;
import androidx.lifecycle.AbstractC3745f;
import androidx.lifecycle.C3754o;
import androidx.lifecycle.InterfaceC3752m;
import androidx.savedstate.C3874a;
import kotlin.jvm.internal.Intrinsics;
import p552t0.AbstractC9023e;
import p552t0.C9021c;
import p552t0.InterfaceC9022d;

/* JADX INFO: renamed from: androidx.activity.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class DialogC3299k extends Dialog implements InterfaceC3752m, InterfaceC3305q, InterfaceC9022d {

    /* JADX INFO: renamed from: a */
    private C3754o f11635a;

    /* JADX INFO: renamed from: b */
    private final C9021c f11636b;

    /* JADX INFO: renamed from: c */
    private final OnBackPressedDispatcher f11637c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC3299k(Context context, int i10) {
        super(context, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11636b = C9021c.f33842d.m38668a(this);
        this.f11637c = new OnBackPressedDispatcher(new Runnable() { // from class: androidx.activity.j
            @Override // java.lang.Runnable
            public final void run() {
                DialogC3299k.m12694g(this.f11634a);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    private final C3754o m12693d() {
        C3754o c3754o = this.f11635a;
        if (c3754o != null) {
            return c3754o;
        }
        C3754o c3754o2 = new C3754o(this);
        this.f11635a = c3754o2;
        return c3754o2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m12694g(DialogC3299k this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        super.onBackPressed();
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        m12695f();
        super.addContentView(view, layoutParams);
    }

    /* JADX INFO: renamed from: f */
    public void m12695f() {
        Window window = getWindow();
        Intrinsics.m34619d(window);
        View decorView = window.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "window!!.decorView");
        AbstractC3729K.m16204a(decorView, this);
        Window window2 = getWindow();
        Intrinsics.m34619d(window2);
        View decorView2 = window2.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView2, "window!!.decorView");
        AbstractC3318t.m12743a(decorView2, this);
        Window window3 = getWindow();
        Intrinsics.m34619d(window3);
        View decorView3 = window3.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView3, "window!!.decorView");
        AbstractC9023e.m38669a(decorView3, this);
    }

    @Override // androidx.lifecycle.InterfaceC3752m
    public AbstractC3745f getLifecycle() {
        return m12693d();
    }

    @Override // androidx.activity.InterfaceC3305q
    public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
        return this.f11637c;
    }

    @Override // p552t0.InterfaceC9022d
    public C3874a getSavedStateRegistry() {
        return this.f11636b.m38664b();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.f11637c.m12669k();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackPressedDispatcher onBackPressedDispatcher = this.f11637c;
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            Intrinsics.checkNotNullExpressionValue(onBackInvokedDispatcher, "onBackInvokedDispatcher");
            onBackPressedDispatcher.m12670n(onBackInvokedDispatcher);
        }
        this.f11636b.m38666d(bundle);
        m12693d().m16284i(AbstractC3745f.a.ON_CREATE);
    }

    @Override // android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        Intrinsics.checkNotNullExpressionValue(bundleOnSaveInstanceState, "super.onSaveInstanceState()");
        this.f11636b.m38667e(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        m12693d().m16284i(AbstractC3745f.a.ON_RESUME);
    }

    @Override // android.app.Dialog
    protected void onStop() {
        m12693d().m16284i(AbstractC3745f.a.ON_DESTROY);
        this.f11635a = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i10) {
        m12695f();
        super.setContentView(i10);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        m12695f();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        m12695f();
        super.setContentView(view, layoutParams);
    }
}
