package p445k5;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import p470m5.InterfaceC8263a;

/* JADX INFO: renamed from: k5.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7884l implements InterfaceC7874b {

    /* JADX INFO: renamed from: a */
    private final C7893u f30425a;

    /* JADX INFO: renamed from: b */
    private final C7881i f30426b;

    /* JADX INFO: renamed from: c */
    private final Context f30427c;

    /* JADX INFO: renamed from: d */
    private final Handler f30428d = new Handler(Looper.getMainLooper());

    C7884l(C7893u c7893u, C7881i c7881i, Context context) {
        this.f30425a = c7893u;
        this.f30426b = c7881i;
        this.f30427c = context;
    }

    @Override // p445k5.InterfaceC7874b
    /* JADX INFO: renamed from: a */
    public final Task mo34075a() {
        return this.f30425a.m34099c(this.f30427c.getPackageName());
    }

    @Override // p445k5.InterfaceC7874b
    /* JADX INFO: renamed from: b */
    public final boolean mo34076b(C7873a c7873a, Activity activity, AbstractC7876d abstractC7876d, int i10) {
        if (activity == null) {
            return false;
        }
        return m34086c(c7873a, new C7883k(this, activity), abstractC7876d, i10);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m34086c(C7873a c7873a, InterfaceC8263a interfaceC8263a, AbstractC7876d abstractC7876d, int i10) {
        if (c7873a == null || interfaceC8263a == null || abstractC7876d == null || !c7873a.m34070c(abstractC7876d) || c7873a.m34074h()) {
            return false;
        }
        c7873a.m34073g();
        interfaceC8263a.mo34085a(c7873a.m34072e(abstractC7876d).getIntentSender(), i10, null, 0, 0, 0, null);
        return true;
    }
}
