package p283X6;

import androidx.activity.result.InterfaceC3313b;
import java.io.Serializable;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import p190P9.C2017p;
import p190P9.InterfaceC2013n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: X6.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2834f {

    /* JADX INFO: renamed from: X6.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a implements InterfaceC3313b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC2013n f10170a;

        a(InterfaceC2013n interfaceC2013n) {
            this.f10170a = interfaceC2013n;
        }

        @Override // androidx.activity.result.InterfaceC3313b
        /* JADX INFO: renamed from: a */
        public final void mo11081a(Object obj) {
            if (this.f10170a.isActive()) {
                this.f10170a.resumeWith(C8208m.m35233b(obj));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final Object m11079a(Serializable serializable, InterfaceC8486c interfaceC8486c) {
        C2017p c2017p = new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1);
        c2017p.m7819E();
        mo11080b(serializable, new a(c2017p));
        Object objM7829y = c2017p.m7829y();
        if (objM7829y == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM7829y;
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo11080b(Serializable serializable, InterfaceC3313b interfaceC3313b);
}
