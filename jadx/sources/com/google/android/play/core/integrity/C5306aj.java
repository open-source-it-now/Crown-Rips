package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.integrity.internal.AbstractBinderC5387P;
import com.google.android.play.integrity.internal.AbstractC5378G;
import com.google.android.play.integrity.internal.AbstractC5410j;
import com.google.android.play.integrity.internal.C5393W;
import com.google.android.play.integrity.internal.C5406f;
import com.google.android.play.integrity.internal.InterfaceC5404d0;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.aj */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5306aj {

    /* JADX INFO: renamed from: a */
    final C5406f f21468a;

    /* JADX INFO: renamed from: b */
    private final C5393W f21469b;

    /* JADX INFO: renamed from: c */
    private final String f21470c;

    /* JADX INFO: renamed from: d */
    private final Context f21471d;

    /* JADX INFO: renamed from: e */
    private final C5316at f21472e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC5354k f21473f;

    C5306aj(Context context, C5393W c5393w, C5316at c5316at, InterfaceC5354k interfaceC5354k) {
        this.f21470c = context.getPackageName();
        this.f21469b = c5393w;
        this.f21472e = c5316at;
        this.f21473f = interfaceC5354k;
        this.f21471d = context;
        if (AbstractC5410j.m23869b(context)) {
            this.f21468a = new C5406f(context, c5393w, "IntegrityService", C5307ak.f21474a, new InterfaceC5404d0() { // from class: com.google.android.play.core.integrity.ae
                @Override // com.google.android.play.integrity.internal.InterfaceC5404d0
                /* JADX INFO: renamed from: a */
                public final Object mo23761a(IBinder iBinder) {
                    return AbstractBinderC5387P.m23832y(iBinder);
                }
            }, null);
        } else {
            c5393w.m23835b("Phonesky is not installed.", new Object[0]);
            this.f21468a = null;
        }
    }

    /* JADX INFO: renamed from: a */
    static /* bridge */ /* synthetic */ Bundle m23766a(C5306aj c5306aj, byte[] bArr, Long l10, Parcelable parcelable) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", c5306aj.f21470c);
        bundle.putByteArray("nonce", bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 4);
        bundle.putInt("playcore.integrity.version.patch", 0);
        if (l10 != null) {
            bundle.putLong("cloud.prj", l10.longValue());
        }
        if (parcelable != null) {
            bundle.putParcelable("network", parcelable);
        }
        ArrayList arrayList = new ArrayList();
        AbstractC5378G.m23822b(3, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(AbstractC5378G.m23821a(arrayList)));
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    final Task m23771b(Activity activity, Bundle bundle) {
        if (this.f21468a == null) {
            return Tasks.forException(new IntegrityServiceException(-2, null));
        }
        int i10 = bundle.getInt("dialog.intent.type");
        this.f21469b.m23837d("requestAndShowDialog(%s, %s)", this.f21470c, Integer.valueOf(i10));
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f21468a.m23863t(new C5303ag(this, taskCompletionSource, bundle, activity, taskCompletionSource, i10), taskCompletionSource);
        return taskCompletionSource.getTask();
    }

    /* JADX INFO: renamed from: c */
    public final Task m23772c(IntegrityTokenRequest integrityTokenRequest) {
        if (this.f21468a == null) {
            return Tasks.forException(new IntegrityServiceException(-2, null));
        }
        if (AbstractC5410j.m23868a(this.f21471d) < 82380000) {
            return Tasks.forException(new IntegrityServiceException(-14, null));
        }
        try {
            byte[] bArrDecode = Base64.decode(integrityTokenRequest.nonce(), 10);
            Long lCloudProjectNumber = integrityTokenRequest.cloudProjectNumber();
            if (integrityTokenRequest instanceof C5311ao) {
            }
            this.f21469b.m23837d("requestIntegrityToken(%s)", integrityTokenRequest);
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            this.f21468a.m23863t(new C5302af(this, taskCompletionSource, bArrDecode, lCloudProjectNumber, null, taskCompletionSource, integrityTokenRequest), taskCompletionSource);
            return taskCompletionSource.getTask();
        } catch (IllegalArgumentException e10) {
            return Tasks.forException(new IntegrityServiceException(-13, e10));
        }
    }
}
