package p271W6;

import androidx.appcompat.app.AbstractActivityC3325c;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: W6.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2758d implements InterfaceC2755a {

    /* JADX INFO: renamed from: a */
    private final CopyOnWriteArrayList f9802a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b */
    private WeakReference f9803b = new WeakReference(null);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m10699e(InterfaceC2759e interfaceC2759e, AbstractActivityC3325c abstractActivityC3325c) {
        interfaceC2759e.mo10702a(abstractActivityC3325c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m10700g(C2758d c2758d, AbstractActivityC3325c abstractActivityC3325c) {
        Iterator it = c2758d.f9802a.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            ((InterfaceC2759e) it.next()).mo10702a(abstractActivityC3325c);
        }
    }

    @Override // p271W6.InterfaceC2755a
    /* JADX INFO: renamed from: a */
    public void mo10695a(final InterfaceC2759e listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f9802a.add(listener);
        final AbstractActivityC3325c abstractActivityC3325c = (AbstractActivityC3325c) this.f9803b.get();
        if (abstractActivityC3325c != null) {
            abstractActivityC3325c.runOnUiThread(new Runnable() { // from class: W6.b
                @Override // java.lang.Runnable
                public final void run() {
                    C2758d.m10699e(listener, abstractActivityC3325c);
                }
            });
        }
    }

    @Override // p271W6.InterfaceC2755a
    /* JADX INFO: renamed from: b */
    public void mo10696b(InterfaceC2759e listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f9802a.remove(listener);
    }

    /* JADX INFO: renamed from: f */
    public final void m10701f(final AbstractActivityC3325c activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f9803b = new WeakReference(activity);
        activity.runOnUiThread(new Runnable() { // from class: W6.c
            @Override // java.lang.Runnable
            public final void run() {
                C2758d.m10700g(this.f9800a, activity);
            }
        });
    }
}
