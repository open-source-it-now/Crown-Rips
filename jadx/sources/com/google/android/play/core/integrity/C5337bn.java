package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.play.integrity.internal.AbstractBinderC5382K;
import com.google.android.play.integrity.internal.AbstractC5378G;
import com.google.android.play.integrity.internal.C5393W;
import com.google.android.play.integrity.internal.C5406f;
import com.google.android.play.integrity.internal.InterfaceC5404d0;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.bn */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5337bn {

    /* JADX INFO: renamed from: a */
    final C5406f f21530a;

    /* JADX INFO: renamed from: b */
    private final C5393W f21531b;

    /* JADX INFO: renamed from: c */
    private final String f21532c;

    /* JADX INFO: renamed from: d */
    private final TaskCompletionSource f21533d;

    /* JADX INFO: renamed from: e */
    private final C5316at f21534e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC5354k f21535f;

    C5337bn(Context context, C5393W c5393w, C5316at c5316at, InterfaceC5354k interfaceC5354k) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f21533d = taskCompletionSource;
        this.f21532c = context.getPackageName();
        this.f21531b = c5393w;
        this.f21534e = c5316at;
        this.f21535f = interfaceC5354k;
        C5406f c5406f = new C5406f(context, c5393w, "ExpressIntegrityService", C5338bo.f21536a, new InterfaceC5404d0() { // from class: com.google.android.play.core.integrity.bd
            @Override // com.google.android.play.integrity.internal.InterfaceC5404d0
            /* JADX INFO: renamed from: a */
            public final Object mo23761a(IBinder iBinder) {
                return AbstractBinderC5382K.m23829y(iBinder);
            }
        }, null);
        this.f21530a = c5406f;
        c5406f.m23861c().post(new C5328be(this, taskCompletionSource, context));
    }

    /* JADX INFO: renamed from: a */
    static /* bridge */ /* synthetic */ Bundle m23790a(C5337bn c5337bn, StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequest, long j10, long j11, int i10) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", c5337bn.f21532c);
        bundle.putLong("cloud.prj", j10);
        bundle.putString("nonce", standardIntegrityTokenRequest.requestHash());
        bundle.putLong("warm.up.sid", j11);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 4);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", 0);
        bundle.putIntegerArrayList("request.verdict.opt.out", new ArrayList<>(standardIntegrityTokenRequest.verdictOptOut()));
        ArrayList arrayList = new ArrayList();
        AbstractC5378G.m23822b(5, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(AbstractC5378G.m23821a(arrayList)));
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    static /* bridge */ /* synthetic */ Bundle m23791b(C5337bn c5337bn, long j10, int i10) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", c5337bn.f21532c);
        bundle.putLong("cloud.prj", j10);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 4);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", 0);
        ArrayList arrayList = new ArrayList();
        AbstractC5378G.m23822b(4, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(AbstractC5378G.m23821a(arrayList)));
        return bundle;
    }

    /* JADX INFO: renamed from: k */
    static /* bridge */ /* synthetic */ boolean m23797k(C5337bn c5337bn, int i10) {
        return c5337bn.f21533d.getTask().isSuccessful() && ((Integer) c5337bn.f21533d.getTask().getResult()).intValue() < 83420000;
    }

    /* JADX INFO: renamed from: l */
    static /* bridge */ /* synthetic */ boolean m23798l(C5337bn c5337bn) {
        return c5337bn.f21533d.getTask().isSuccessful() && ((Integer) c5337bn.f21533d.getTask().getResult()).intValue() == 0;
    }

    /* JADX INFO: renamed from: c */
    final Task m23799c(Activity activity, Bundle bundle) {
        int i10 = bundle.getInt("dialog.intent.type");
        this.f21531b.m23837d("requestAndShowDialog(%s)", Integer.valueOf(i10));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f21530a.m23863t(new C5331bh(this, taskCompletionSource, bundle, activity, taskCompletionSource, i10), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: d */
    public final Task m23800d(StandardIntegrityManager.StandardIntegrityTokenRequest standardIntegrityTokenRequest, long j10, long j11, int i10) {
        this.f21531b.m23837d("requestExpressIntegrityToken(%s)", Long.valueOf(j11));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f21530a.m23863t(new C5330bg(this, taskCompletionSource, 0, standardIntegrityTokenRequest, j10, j11, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: e */
    public final Task m23801e(long j10, int i10) {
        this.f21531b.m23837d("warmUpIntegrityToken(%s)", Long.valueOf(j10));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f21530a.m23863t(new C5329bf(this, taskCompletionSource, 0, j10, taskCompletionSource), taskCompletionSource);
        return taskCompletionSource.getTask();
    }
}
