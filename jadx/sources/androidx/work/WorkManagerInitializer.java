package androidx.work;

import android.content.Context;
import java.util.Collections;
import java.util.List;
import p602x0.InterfaceC9319a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class WorkManagerInitializer implements InterfaceC9319a {

    /* JADX INFO: renamed from: a */
    private static final String f16013a = AbstractC3953m.m17986f("WrkMgrInitializer");

    @Override // p602x0.InterfaceC9319a
    /* JADX INFO: renamed from: a */
    public List mo15607a() {
        return Collections.EMPTY_LIST;
    }

    @Override // p602x0.InterfaceC9319a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public AbstractC3964x mo15608b(Context context) {
        AbstractC3953m.m17984c().mo17987a(f16013a, "Initializing WorkManager with default configuration.", new Throwable[0]);
        AbstractC3964x.m18002h(context, new C3923b.b().m17808a());
        return AbstractC3964x.m18001g(context);
    }
}
