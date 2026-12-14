package androidx.browser.customtabs;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import p326b.InterfaceC3968b;

/* JADX INFO: renamed from: androidx.browser.customtabs.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractServiceConnectionC3479e implements ServiceConnection {

    /* JADX INFO: renamed from: a */
    private Context f12963a;

    /* JADX INFO: renamed from: androidx.browser.customtabs.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC3477c {
        a(InterfaceC3968b interfaceC3968b, ComponentName componentName, Context context) {
            super(interfaceC3968b, componentName, context);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo14060a(ComponentName componentName, AbstractC3477c abstractC3477c);

    /* JADX INFO: renamed from: b */
    void m14078b(Context context) {
        this.f12963a = context;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (this.f12963a == null) {
            throw new IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
        }
        mo14060a(componentName, new a(InterfaceC3968b.a.m18024y(iBinder), componentName, this.f12963a));
    }
}
