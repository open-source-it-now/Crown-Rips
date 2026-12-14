package p516q0;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import p565u0.InterfaceC9097k;

/* JADX INFO: renamed from: q0.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8666h extends AbstractC8682x {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC8666h(AbstractC8675q database) {
        super(database);
        Intrinsics.checkNotNullParameter(database, "database");
    }

    /* JADX INFO: renamed from: i */
    protected abstract void mo7436i(InterfaceC9097k interfaceC9097k, Object obj);

    /* JADX INFO: renamed from: j */
    public final int m37286j(Object obj) {
        InterfaceC9097k interfaceC9097kM37368b = m37368b();
        try {
            mo7436i(interfaceC9097kM37368b, obj);
            return interfaceC9097kM37368b.mo37276R();
        } finally {
            m37370h(interfaceC9097kM37368b);
        }
    }

    /* JADX INFO: renamed from: k */
    public final int m37287k(Iterable entities) {
        Intrinsics.checkNotNullParameter(entities, "entities");
        InterfaceC9097k interfaceC9097kM37368b = m37368b();
        try {
            Iterator it = entities.iterator();
            int iMo37276R = 0;
            while (it.hasNext()) {
                mo7436i(interfaceC9097kM37368b, it.next());
                iMo37276R += interfaceC9097kM37368b.mo37276R();
            }
            m37370h(interfaceC9097kM37368b);
            return iMo37276R;
        } catch (Throwable th) {
            m37370h(interfaceC9097kM37368b);
            throw th;
        }
    }
}
