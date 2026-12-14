package androidx.datastore.preferences.protobuf;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3604a implements InterfaceC3588J {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class a implements InterfaceC3588J.a {
        /* JADX INFO: renamed from: e */
        protected static void m14984e(Iterable iterable, List list) {
            AbstractC3636u.m15580a(iterable);
            m14985f(iterable, list);
        }

        /* JADX INFO: renamed from: f */
        private static void m14985f(Iterable iterable, List list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (Object obj : iterable) {
                if (obj == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(obj);
            }
        }

        /* JADX INFO: renamed from: h */
        protected static C3613e0 m14986h(InterfaceC3588J interfaceC3588J) {
            return new C3613e0(interfaceC3588J);
        }
    }

    /* JADX INFO: renamed from: e */
    protected static void m14980e(Iterable iterable, List list) {
        a.m14984e(iterable, list);
    }

    /* JADX INFO: renamed from: f */
    abstract int mo14981f(InterfaceC3602Y interfaceC3602Y);

    /* JADX INFO: renamed from: h */
    C3613e0 m14982h() {
        return new C3613e0(this);
    }

    /* JADX INFO: renamed from: i */
    public void m14983i(OutputStream outputStream) {
        AbstractC3620i abstractC3620iM15259Y = AbstractC3620i.m15259Y(outputStream, AbstractC3620i.m15240C(mo14841c()));
        mo14842d(abstractC3620iM15259Y);
        abstractC3620iM15259Y.mo15302V();
    }
}
