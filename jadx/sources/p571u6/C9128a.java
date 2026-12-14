package p571u6;

import android.app.Application;
import android.content.res.Configuration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p043D6.InterfaceC0445b;
import p043D6.InterfaceC0450g;

/* JADX INFO: renamed from: u6.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9128a {

    /* JADX INFO: renamed from: a */
    public static final C9128a f34284a = new C9128a();

    /* JADX INFO: renamed from: b */
    private static List f34285b;

    private C9128a() {
    }

    /* JADX INFO: renamed from: a */
    private final List m39254a(Application application) {
        List list = f34285b;
        if (list != null) {
            return list;
        }
        List listM39260a = C9130c.f34286b.m39260a();
        ArrayList arrayList = new ArrayList();
        Iterator it = listM39260a.iterator();
        while (it.hasNext()) {
            List listMo1717d = ((InterfaceC0450g) it.next()).mo1717d(application);
            Intrinsics.checkNotNullExpressionValue(listMo1717d, "createApplicationLifecycleListeners(...)");
            CollectionsKt.m34543C(arrayList, listMo1717d);
        }
        f34285b = arrayList;
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static final void m39255b(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        Iterator it = f34284a.m39254a(application).iterator();
        while (it.hasNext()) {
            ((InterfaceC0445b) it.next()).mo1712a(application);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m39256c(Application application, Configuration newConfig) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        Iterator it = f34284a.m39254a(application).iterator();
        while (it.hasNext()) {
            ((InterfaceC0445b) it.next()).onConfigurationChanged(newConfig);
        }
    }
}
