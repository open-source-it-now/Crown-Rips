package p509p5;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import p521q5.AbstractBinderC8725g;
import p521q5.C8727i;
import p521q5.C8738t;

/* JADX INFO: renamed from: p5.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractBinderC8606k extends AbstractBinderC8725g {

    /* JADX INFO: renamed from: a */
    final C8727i f32446a;

    /* JADX INFO: renamed from: b */
    final TaskCompletionSource f32447b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C8608m f32448c;

    AbstractBinderC8606k(C8608m c8608m, C8727i c8727i, TaskCompletionSource taskCompletionSource) {
        this.f32448c = c8608m;
        this.f32446a = c8727i;
        this.f32447b = taskCompletionSource;
    }

    @Override // p521q5.InterfaceC8726h
    public void zzb(Bundle bundle) {
        C8738t c8738t = this.f32448c.f32451a;
        if (c8738t != null) {
            c8738t.m37453r(this.f32447b);
        }
        this.f32446a.m37430d("onGetLaunchReviewFlowInfo", new Object[0]);
    }
}
