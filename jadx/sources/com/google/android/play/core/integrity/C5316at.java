package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.C5406f;
import com.google.android.play.integrity.internal.InterfaceC5376E;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.at */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5316at {

    /* JADX INFO: renamed from: a */
    private final InterfaceC5376E f21492a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC5376E f21493b;

    C5316at(InterfaceC5376E interfaceC5376E, InterfaceC5376E interfaceC5376E2) {
        this.f21492a = interfaceC5376E;
        this.f21493b = interfaceC5376E2;
    }

    /* JADX INFO: renamed from: a */
    final BinderC5315as m23775a(Activity activity, TaskCompletionSource taskCompletionSource, C5406f c5406f) {
        Context context = (Context) this.f21492a.mo23759a();
        context.getClass();
        InterfaceC5354k interfaceC5354k = (InterfaceC5354k) this.f21493b.mo23759a();
        interfaceC5354k.getClass();
        activity.getClass();
        c5406f.getClass();
        return new BinderC5315as(context, interfaceC5354k, activity, taskCompletionSource, c5406f);
    }
}
