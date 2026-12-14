package p250U9;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlin.sequences.AbstractC8092j;
import p190P9.AbstractC1951L0;

/* JADX INFO: renamed from: U9.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2605t {

    /* JADX INFO: renamed from: a */
    public static final C2605t f9199a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC1951L0 f9200b;

    static {
        C2605t c2605t = new C2605t();
        f9199a = c2605t;
        AbstractC2572F.m10007f("kotlinx.coroutines.fast.service.loader", true);
        f9200b = c2605t.m10130a();
    }

    private C2605t() {
    }

    /* JADX INFO: renamed from: a */
    private final AbstractC1951L0 m10130a() {
        Object next;
        AbstractC1951L0 abstractC1951L0M10135e;
        try {
            List listQ = AbstractC8092j.m34803Q(AbstractC8092j.m34774g(ServiceLoader.load(InterfaceC2604s.class, InterfaceC2604s.class.getClassLoader()).iterator()));
            Iterator it = listQ.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iMo8107c = ((InterfaceC2604s) next).mo8107c();
                    do {
                        Object next2 = it.next();
                        int iMo8107c2 = ((InterfaceC2604s) next2).mo8107c();
                        if (iMo8107c < iMo8107c2) {
                            next = next2;
                            iMo8107c = iMo8107c2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            InterfaceC2604s interfaceC2604s = (InterfaceC2604s) next;
            if (interfaceC2604s != null && (abstractC1951L0M10135e = AbstractC2606u.m10135e(interfaceC2604s, listQ)) != null) {
                return abstractC1951L0M10135e;
            }
            AbstractC2606u.m10132b(null, null, 3, null);
            return null;
        } catch (Throwable th) {
            AbstractC2606u.m10132b(th, null, 2, null);
            return null;
        }
    }
}
