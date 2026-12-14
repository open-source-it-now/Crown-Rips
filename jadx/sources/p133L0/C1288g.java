package p133L0;

import android.content.Context;
import p181P0.InterfaceC1894a;

/* JADX INFO: renamed from: L0.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1288g {

    /* JADX INFO: renamed from: e */
    private static C1288g f4270e;

    /* JADX INFO: renamed from: a */
    private C1282a f4271a;

    /* JADX INFO: renamed from: b */
    private C1283b f4272b;

    /* JADX INFO: renamed from: c */
    private C1286e f4273c;

    /* JADX INFO: renamed from: d */
    private C1287f f4274d;

    private C1288g(Context context, InterfaceC1894a interfaceC1894a) {
        Context applicationContext = context.getApplicationContext();
        this.f4271a = new C1282a(applicationContext, interfaceC1894a);
        this.f4272b = new C1283b(applicationContext, interfaceC1894a);
        this.f4273c = new C1286e(applicationContext, interfaceC1894a);
        this.f4274d = new C1287f(applicationContext, interfaceC1894a);
    }

    /* JADX INFO: renamed from: c */
    public static synchronized C1288g m4839c(Context context, InterfaceC1894a interfaceC1894a) {
        try {
            if (f4270e == null) {
                f4270e = new C1288g(context, interfaceC1894a);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f4270e;
    }

    /* JADX INFO: renamed from: a */
    public C1282a m4840a() {
        return this.f4271a;
    }

    /* JADX INFO: renamed from: b */
    public C1283b m4841b() {
        return this.f4272b;
    }

    /* JADX INFO: renamed from: d */
    public C1286e m4842d() {
        return this.f4273c;
    }

    /* JADX INFO: renamed from: e */
    public C1287f m4843e() {
        return this.f4274d;
    }
}
