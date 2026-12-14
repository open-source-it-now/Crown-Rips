package com.facebook.react.devsupport;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReactContext;
import kotlin.jvm.internal.Intrinsics;
import p016B3.InterfaceC0145f;
import p353d3.AbstractC6007a;
import p431j4.C7758d;
import p555t3.InterfaceC9041g;

/* JADX INFO: renamed from: com.facebook.react.devsupport.k0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4615k0 implements InterfaceC9041g {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0145f f18600a;

    /* JADX INFO: renamed from: b */
    private View f18601b;

    /* JADX INFO: renamed from: c */
    private DialogC4605i0 f18602c;

    public C4615k0(InterfaceC0145f devSupportManager) {
        Intrinsics.checkNotNullParameter(devSupportManager, "devSupportManager");
        this.f18600a = devSupportManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m20380g(C4615k0 c4615k0, DialogInterface dialogInterface) {
        ReactContext reactContextMo595j = c4615k0.f18600a.mo595j();
        if (reactContextMo595j != null) {
            reactContextMo595j.emitDeviceEvent("hardwareBackPress");
        }
    }

    @Override // p555t3.InterfaceC9041g
    /* JADX INFO: renamed from: a */
    public boolean mo20204a() {
        DialogC4605i0 dialogC4605i0 = this.f18602c;
        if (dialogC4605i0 != null) {
            return dialogC4605i0.isShowing();
        }
        return false;
    }

    @Override // p555t3.InterfaceC9041g
    /* JADX INFO: renamed from: b */
    public void mo20205b() {
        DialogC4605i0 dialogC4605i0;
        if (mo20204a() && (dialogC4605i0 = this.f18602c) != null) {
            dialogC4605i0.dismiss();
        }
        View view = this.f18601b;
        ViewGroup viewGroup = (ViewGroup) (view != null ? view.getParent() : null);
        if (viewGroup != null) {
            viewGroup.removeView(this.f18601b);
        }
        this.f18602c = null;
        mo20207d();
    }

    @Override // p555t3.InterfaceC9041g
    /* JADX INFO: renamed from: c */
    public boolean mo20206c() {
        return this.f18601b != null;
    }

    @Override // p555t3.InterfaceC9041g
    /* JADX INFO: renamed from: d */
    public void mo20207d() {
        View view = this.f18601b;
        if (view != null) {
            this.f18600a.mo591f(view);
            this.f18601b = null;
        }
    }

    @Override // p555t3.InterfaceC9041g
    /* JADX INFO: renamed from: e */
    public void mo20208e(String appKey) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        AbstractC6007a.m25536b(Intrinsics.m34617b(appKey, "LogBox"), "This surface manager can only create LogBox React application");
        View viewMo587b = this.f18600a.mo587b("LogBox");
        this.f18601b = viewMo587b;
        if (viewMo587b == null) {
            C7758d.m33784a("Unable to launch logbox because react was unable to create the root view");
        }
    }

    @Override // p555t3.InterfaceC9041g
    public void show() {
        if (mo20204a()) {
            return;
        }
        Activity activityMo586a = this.f18600a.mo586a();
        if (activityMo586a == null || activityMo586a.isFinishing()) {
            C7758d.m33784a("Unable to launch logbox because react activity is not available, here is the error that logbox would've displayed: ");
            return;
        }
        if (!mo20206c()) {
            mo20208e("LogBox");
        }
        if (mo20206c()) {
            DialogC4605i0 dialogC4605i0 = new DialogC4605i0(activityMo586a, this.f18601b);
            this.f18602c = dialogC4605i0;
            dialogC4605i0.setCancelable(true);
            dialogC4605i0.setCanceledOnTouchOutside(false);
            dialogC4605i0.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.facebook.react.devsupport.j0
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    C4615k0.m20380g(this.f18597a, dialogInterface);
                }
            });
            dialogC4605i0.show();
        }
    }
}
