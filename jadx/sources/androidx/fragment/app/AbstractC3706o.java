package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import androidx.core.app.AbstractC3537a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p144M.AbstractC1455f;
import p627z.AbstractC9471b;

/* JADX INFO: renamed from: androidx.fragment.app.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3706o extends AbstractC3703l {

    /* JADX INFO: renamed from: a */
    private final Activity f14742a;

    /* JADX INFO: renamed from: b */
    private final Context f14743b;

    /* JADX INFO: renamed from: c */
    private final Handler f14744c;

    /* JADX INFO: renamed from: d */
    private final int f14745d;

    /* JADX INFO: renamed from: e */
    final AbstractC3714w f14746e;

    AbstractC3706o(AbstractActivityC3701j abstractActivityC3701j) {
        this(abstractActivityC3701j, abstractActivityC3701j, new Handler(), 0);
    }

    /* JADX INFO: renamed from: e */
    Activity m15983e() {
        return this.f14742a;
    }

    /* JADX INFO: renamed from: f */
    Context m15984f() {
        return this.f14743b;
    }

    /* JADX INFO: renamed from: g */
    public Handler m15985g() {
        return this.f14744c;
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo15953h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    /* JADX INFO: renamed from: i */
    public abstract Object mo15954i();

    /* JADX INFO: renamed from: j */
    public abstract LayoutInflater mo15955j();

    /* JADX INFO: renamed from: l */
    public abstract boolean mo15956l(String str);

    /* JADX INFO: renamed from: m */
    public void m15987m(Fragment fragment, Intent intent, int i10, Bundle bundle) {
        if (i10 != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        AbstractC9471b.m40267p(this.f14743b, intent, bundle);
    }

    /* JADX INFO: renamed from: n */
    public void m15988n(Fragment fragment, IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        if (i10 != -1) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
        AbstractC3537a.m14449A(this.f14742a, intentSender, i10, intent, i11, i12, i13, bundle);
    }

    /* JADX INFO: renamed from: o */
    public abstract void mo15957o();

    AbstractC3706o(Activity activity, Context context, Handler handler, int i10) {
        this.f14746e = new C3715x();
        this.f14742a = activity;
        this.f14743b = (Context) AbstractC1455f.m5378h(context, "context == null");
        this.f14744c = (Handler) AbstractC1455f.m5378h(handler, "handler == null");
        this.f14745d = i10;
    }

    /* JADX INFO: renamed from: k */
    public void m15986k(Fragment fragment, String[] strArr, int i10) {
    }
}
