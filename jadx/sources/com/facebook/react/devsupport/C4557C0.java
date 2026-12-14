package com.facebook.react.devsupport;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.facebook.fbreact.specs.NativeRedBoxSpec;
import com.facebook.react.AbstractC4775o;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p016B3.InterfaceC0145f;
import p024C.C0226e;
import p110J1.AbstractC1026a;
import p156N.AbstractC1618W;
import p156N.C1669x0;
import p156N.InterfaceC1593F;
import p555t3.InterfaceC9041g;

/* JADX INFO: renamed from: com.facebook.react.devsupport.C0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4557C0 implements InterfaceC9041g {

    /* JADX INFO: renamed from: e */
    public static final a f18416e = new a(null);

    /* JADX INFO: renamed from: a */
    private final InterfaceC0145f f18417a;

    /* JADX INFO: renamed from: b */
    private final C4595d0 f18418b;

    /* JADX INFO: renamed from: c */
    private Dialog f18419c;

    /* JADX INFO: renamed from: d */
    private C4645z0 f18420d;

    /* JADX INFO: renamed from: com.facebook.react.devsupport.C0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final void m20210b(ReactContext reactContext, Runnable runnable) {
            reactContext.addLifecycleEventListener(new C9573a(runnable, reactContext));
        }

        private a() {
        }

        /* JADX INFO: renamed from: com.facebook.react.devsupport.C0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9573a implements LifecycleEventListener {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Runnable f18421a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ ReactContext f18422b;

            C9573a(Runnable runnable, ReactContext reactContext) {
                this.f18421a = runnable;
                this.f18422b = reactContext;
            }

            @Override // com.facebook.react.bridge.LifecycleEventListener
            public void onHostResume() {
                this.f18421a.run();
                this.f18422b.removeLifecycleEventListener(this);
            }

            @Override // com.facebook.react.bridge.LifecycleEventListener
            public void onHostDestroy() {
            }

            @Override // com.facebook.react.bridge.LifecycleEventListener
            public void onHostPause() {
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.C0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends Dialog {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4557C0 f18423a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Activity activity, C4557C0 c4557c0, int i10) {
            super(activity, i10);
            this.f18423a = c4557c0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static final C1669x0 m20212b(int i10, View view, C1669x0 windowInsetsCompat) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsetsCompat");
            C0226e c0226eM6400f = windowInsetsCompat.m6400f(i10);
            Intrinsics.checkNotNullExpressionValue(c0226eM6400f, "getInsets(...)");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.m34620e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            ((FrameLayout.LayoutParams) layoutParams).setMargins(c0226eM6400f.f886a, c0226eM6400f.f887b, c0226eM6400f.f888c, c0226eM6400f.f889d);
            return C1669x0.f5461b;
        }

        @Override // android.app.Dialog
        protected void onCreate(Bundle bundle) {
            Window window = getWindow();
            if (window == null) {
                throw new IllegalStateException("Required value was null.");
            }
            window.setBackgroundDrawable(new ColorDrawable(-16777216));
            final int iM6462h = C1669x0.o.m6462h() | C1669x0.o.m6456b();
            C4645z0 c4645z0 = this.f18423a.f18420d;
            if (c4645z0 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            AbstractC1618W.m6128u0(c4645z0, new InterfaceC1593F() { // from class: com.facebook.react.devsupport.D0
                @Override // p156N.InterfaceC1593F
                /* JADX INFO: renamed from: a */
                public final C1669x0 mo1123a(View view, C1669x0 c1669x0) {
                    return C4557C0.b.m20212b(iM6462h, view, c1669x0);
                }
            });
        }

        @Override // android.app.Dialog, android.view.KeyEvent.Callback
        public boolean onKeyUp(int i10, KeyEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            if (i10 == 82) {
                this.f18423a.f18417a.mo584E();
                return true;
            }
            if (this.f18423a.f18418b.m20352b(i10, getCurrentFocus())) {
                this.f18423a.f18417a.mo603r();
            }
            return super.onKeyUp(i10, event);
        }
    }

    public C4557C0(InterfaceC0145f devSupportManager) {
        Intrinsics.checkNotNullParameter(devSupportManager, "devSupportManager");
        this.f18417a = devSupportManager;
        this.f18418b = new C4595d0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m20202k(C4557C0 c4557c0) {
        c4557c0.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final void m20203l(C4557C0 c4557c0, DialogInterface dialogInterface) {
        c4557c0.f18417a.mo601p();
    }

    @Override // p555t3.InterfaceC9041g
    /* JADX INFO: renamed from: a */
    public boolean mo20204a() {
        Dialog dialog = this.f18419c;
        return dialog != null && dialog.isShowing();
    }

    @Override // p555t3.InterfaceC9041g
    /* JADX INFO: renamed from: b */
    public void mo20205b() {
        try {
            Dialog dialog = this.f18419c;
            if (dialog != null) {
                dialog.dismiss();
            }
        } catch (IllegalArgumentException e10) {
            AbstractC1026a.m3960k("ReactNative", "RedBoxDialogSurfaceDelegate: error while dismissing dialog: ", e10);
        }
        mo20207d();
        this.f18419c = null;
    }

    @Override // p555t3.InterfaceC9041g
    /* JADX INFO: renamed from: c */
    public boolean mo20206c() {
        return this.f18420d != null;
    }

    @Override // p555t3.InterfaceC9041g
    /* JADX INFO: renamed from: d */
    public void mo20207d() {
        this.f18420d = null;
    }

    @Override // p555t3.InterfaceC9041g
    /* JADX INFO: renamed from: e */
    public void mo20208e(String appKey) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        this.f18417a.mo580A();
        Activity activityMo586a = this.f18417a.mo586a();
        if (activityMo586a != null && !activityMo586a.isFinishing()) {
            C4645z0 c4645z0 = new C4645z0(activityMo586a, this.f18417a, null);
            c4645z0.m20453d();
            this.f18420d = c4645z0;
            return;
        }
        String strMo597l = this.f18417a.mo597l();
        if (strMo597l == null) {
            strMo597l = "N/A";
        }
        AbstractC1026a.m3959j("ReactNative", "Unable to launch redbox because react activity is not available, here is the error that redbox would've displayed: " + strMo597l);
    }

    @Override // p555t3.InterfaceC9041g
    public void show() {
        String strMo597l = this.f18417a.mo597l();
        Activity activityMo586a = this.f18417a.mo586a();
        if (activityMo586a == null || activityMo586a.isFinishing()) {
            ReactContext reactContextMo595j = this.f18417a.mo595j();
            if (reactContextMo595j != null) {
                f18416e.m20210b(reactContextMo595j, new Runnable() { // from class: com.facebook.react.devsupport.A0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4557C0.m20202k(this.f18412a);
                    }
                });
                return;
            }
            if (strMo597l == null) {
                strMo597l = "N/A";
            }
            AbstractC1026a.m3959j("ReactNative", "Unable to launch redbox because react activity and react context is not available, here is the error that redbox would've displayed: " + strMo597l);
            return;
        }
        C4645z0 c4645z0 = this.f18420d;
        if ((c4645z0 != null ? c4645z0.getContext() : null) != activityMo586a) {
            mo20208e(NativeRedBoxSpec.NAME);
        }
        C4645z0 c4645z1 = this.f18420d;
        if (c4645z1 != null) {
            c4645z1.m20454g();
        }
        if (this.f18419c == null) {
            b bVar = new b(activityMo586a, this, AbstractC4775o.f19025c);
            bVar.requestWindowFeature(1);
            C4645z0 c4645z2 = this.f18420d;
            if (c4645z2 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            bVar.setContentView(c4645z2);
            bVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.facebook.react.devsupport.B0
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    C4557C0.m20203l(this.f18414a, dialogInterface);
                }
            });
            this.f18419c = bVar;
        }
        Dialog dialog = this.f18419c;
        if (dialog != null) {
            dialog.show();
        }
    }
}
