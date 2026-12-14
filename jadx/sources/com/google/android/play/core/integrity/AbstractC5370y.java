package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.integrity.internal.C5393W;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5370y {

    /* JADX INFO: renamed from: b */
    private final String f21574b;

    /* JADX INFO: renamed from: c */
    private final long f21575c;

    /* JADX INFO: renamed from: e */
    private boolean f21577e;

    /* JADX INFO: renamed from: a */
    private final C5393W f21573a = new C5393W("IntegrityDialogWrapper");

    /* JADX INFO: renamed from: d */
    private final Object f21576d = new Object();

    AbstractC5370y(String str, long j10) {
        this.f21574b = str;
        this.f21575c = j10;
    }

    /* JADX INFO: renamed from: a */
    public final Task m23813a(Activity activity, int i10) {
        synchronized (this.f21576d) {
            try {
                if (this.f21577e) {
                    return Tasks.forResult(0);
                }
                this.f21577e = true;
                this.f21573a.m23834a("checkAndShowDialog(%s)", Integer.valueOf(i10));
                Bundle bundle = new Bundle();
                bundle.putInt("dialog.intent.type", i10);
                bundle.putString("package.name", this.f21574b);
                bundle.putInt("playcore.integrity.version.major", 1);
                bundle.putInt("playcore.integrity.version.minor", 4);
                bundle.putInt("playcore.integrity.version.patch", 0);
                bundle.putLong("request.token.sid", this.f21575c);
                return mo23764b(activity, bundle);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    abstract Task mo23764b(Activity activity, Bundle bundle);
}
