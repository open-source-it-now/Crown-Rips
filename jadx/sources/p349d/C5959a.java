package p349d;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C5959a {

    /* JADX INFO: renamed from: a */
    private final Set f22756a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: b */
    private volatile Context f22757b;

    /* JADX INFO: renamed from: a */
    public final void m25405a(InterfaceC5960b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Context context = this.f22757b;
        if (context != null) {
            listener.mo12690a(context);
        }
        this.f22756a.add(listener);
    }

    /* JADX INFO: renamed from: b */
    public final void m25406b() {
        this.f22757b = null;
    }

    /* JADX INFO: renamed from: c */
    public final void m25407c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f22757b = context;
        Iterator it = this.f22756a.iterator();
        while (it.hasNext()) {
            ((InterfaceC5960b) it.next()).mo12690a(context);
        }
    }

    /* JADX INFO: renamed from: d */
    public final Context m25408d() {
        return this.f22757b;
    }

    /* JADX INFO: renamed from: e */
    public final void m25409e(InterfaceC5960b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f22756a.remove(listener);
    }
}
