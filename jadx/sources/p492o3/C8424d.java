package p492o3;

import android.content.ComponentName;
import android.net.Uri;
import androidx.browser.customtabs.AbstractC3477c;
import androidx.browser.customtabs.AbstractServiceConnectionC3479e;
import androidx.browser.customtabs.C3480f;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o3.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8424d extends AbstractServiceConnectionC3479e {

    /* JADX INFO: renamed from: c */
    private static AbstractC3477c f31984c;

    /* JADX INFO: renamed from: d */
    private static C3480f f31985d;

    /* JADX INFO: renamed from: b */
    public static final a f31983b = new a(null);

    /* JADX INFO: renamed from: e */
    private static final ReentrantLock f31986e = new ReentrantLock();

    /* JADX INFO: renamed from: o3.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public final void m36423d() {
            AbstractC3477c abstractC3477c;
            C8424d.f31986e.lock();
            if (C8424d.f31985d == null && (abstractC3477c = C8424d.f31984c) != null) {
                C8424d.f31985d = abstractC3477c.m14058f(null);
            }
            C8424d.f31986e.unlock();
        }

        /* JADX INFO: renamed from: b */
        public final C3480f m36424b() {
            C8424d.f31986e.lock();
            C3480f c3480f = C8424d.f31985d;
            C8424d.f31985d = null;
            C8424d.f31986e.unlock();
            return c3480f;
        }

        /* JADX INFO: renamed from: c */
        public final void m36425c(Uri url) {
            Intrinsics.checkNotNullParameter(url, "url");
            m36423d();
            C8424d.f31986e.lock();
            C3480f c3480f = C8424d.f31985d;
            if (c3480f != null) {
                c3480f.m14084f(url, null, null);
            }
            C8424d.f31986e.unlock();
        }

        private a() {
        }
    }

    @Override // androidx.browser.customtabs.AbstractServiceConnectionC3479e
    /* JADX INFO: renamed from: a */
    public void mo14060a(ComponentName name, AbstractC3477c newClient) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(newClient, "newClient");
        newClient.m14059h(0L);
        f31984c = newClient;
        f31983b.m36423d();
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
    }
}
