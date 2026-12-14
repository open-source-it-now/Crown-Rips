package com.facebook.react.devsupport;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.facebook.react.AbstractC4682j;
import com.facebook.react.AbstractC4683k;
import com.facebook.react.AbstractC4685m;
import com.facebook.react.AbstractC4775o;
import com.facebook.react.bridge.UiThreadUtil;
import kotlin.jvm.internal.Intrinsics;
import p016B3.InterfaceC0145f;
import p016B3.InterfaceC0148i;
import p144M.InterfaceC1457h;

/* JADX INFO: renamed from: com.facebook.react.devsupport.t0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4633t0 implements InterfaceC0148i {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1457h f18642a;

    /* JADX INFO: renamed from: b */
    private Dialog f18643b;

    public C4633t0(InterfaceC1457h contextSupplier) {
        Intrinsics.checkNotNullParameter(contextSupplier, "contextSupplier");
        this.f18642a = contextSupplier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m20410d(C4633t0 c4633t0) {
        Dialog dialog = c4633t0.f18643b;
        if (dialog != null) {
            dialog.dismiss();
        }
        c4633t0.f18643b = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m20411f(C4633t0 c4633t0, String str, final InterfaceC0145f.a aVar) {
        Dialog dialog = c4633t0.f18643b;
        if (dialog != null) {
            dialog.dismiss();
        }
        Context context = (Context) c4633t0.f18642a.get();
        if (context == null) {
            return;
        }
        View viewInflate = LayoutInflater.from(context).inflate(AbstractC4685m.f18819d, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        viewInflate.findViewById(AbstractC4683k.f18801m).setOnClickListener(new View.OnClickListener() { // from class: com.facebook.react.devsupport.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C4633t0.m20412g(aVar, view);
            }
        });
        ((TextView) viewInflate.findViewById(AbstractC4683k.f18802n)).setText(str);
        Dialog dialog2 = new Dialog(context, AbstractC4775o.f19023a);
        dialog2.setContentView(viewInflate);
        dialog2.setCancelable(false);
        c4633t0.f18643b = dialog2;
        Window window = dialog2.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            Intrinsics.checkNotNullExpressionValue(attributes, "getAttributes(...)");
            attributes.dimAmount = 0.2f;
            window.setAttributes(attributes);
            window.addFlags(2);
            window.setGravity(48);
            window.setElevation(0.0f);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setBackgroundDrawableResource(AbstractC4682j.f18778b);
        }
        Dialog dialog3 = c4633t0.f18643b;
        if (dialog3 != null) {
            dialog3.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m20412g(InterfaceC0145f.a aVar, View view) {
        aVar.onResume();
    }

    @Override // p016B3.InterfaceC0148i
    /* JADX INFO: renamed from: e */
    public void mo614e(final String message, final InterfaceC0145f.a listener) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(listener, "listener");
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.q0
            @Override // java.lang.Runnable
            public final void run() {
                C4633t0.m20411f(this.f18631a, message, listener);
            }
        });
    }

    @Override // p016B3.InterfaceC0148i
    /* JADX INFO: renamed from: h */
    public void mo615h() {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: com.facebook.react.devsupport.r0
            @Override // java.lang.Runnable
            public final void run() {
                C4633t0.m20410d(this.f18635a);
            }
        });
    }
}
