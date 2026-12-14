package p133L0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.work.AbstractC3953m;
import p181P0.InterfaceC1894a;

/* JADX INFO: renamed from: L0.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1284c extends AbstractC1285d {

    /* JADX INFO: renamed from: h */
    private static final String f4252h = AbstractC3953m.m17986f("BrdcstRcvrCnstrntTrckr");

    /* JADX INFO: renamed from: g */
    private final BroadcastReceiver f4253g;

    /* JADX INFO: renamed from: L0.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                AbstractC1284c.this.mo4826h(context, intent);
            }
        }
    }

    public AbstractC1284c(Context context, InterfaceC1894a interfaceC1894a) {
        super(context, interfaceC1894a);
        this.f4253g = new a();
    }

    @Override // p133L0.AbstractC1285d
    /* JADX INFO: renamed from: e */
    public void mo4829e() {
        AbstractC3953m.m17984c().mo17987a(f4252h, String.format("%s: registering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f4257b.registerReceiver(this.f4253g, mo4825g());
    }

    @Override // p133L0.AbstractC1285d
    /* JADX INFO: renamed from: f */
    public void mo4830f() {
        AbstractC3953m.m17984c().mo17987a(f4252h, String.format("%s: unregistering receiver", getClass().getSimpleName()), new Throwable[0]);
        this.f4257b.unregisterReceiver(this.f4253g);
    }

    /* JADX INFO: renamed from: g */
    public abstract IntentFilter mo4825g();

    /* JADX INFO: renamed from: h */
    public abstract void mo4826h(Context context, Intent intent);
}
