package p153M8;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p449k9.C7919c;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: M8.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC1548h extends Iterable, InterfaceC9409a {

    /* JADX INFO: renamed from: g */
    public static final a f5150g = a.f5151a;

    /* JADX INFO: renamed from: M8.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ a f5151a = new a();

        /* JADX INFO: renamed from: b */
        private static final InterfaceC1548h f5152b = new C9525a();

        /* JADX INFO: renamed from: M8.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9525a implements InterfaceC1548h {
            C9525a() {
            }

            @Override // p153M8.InterfaceC1548h
            /* JADX INFO: renamed from: C0 */
            public boolean mo188C0(C7919c c7919c) {
                return b.m5839b(this, c7919c);
            }

            /* JADX INFO: renamed from: a */
            public Void m5837a(C7919c fqName) {
                Intrinsics.checkNotNullParameter(fqName, "fqName");
                return null;
            }

            @Override // p153M8.InterfaceC1548h
            /* JADX INFO: renamed from: c */
            public /* bridge */ /* synthetic */ InterfaceC1543c mo189c(C7919c c7919c) {
                return (InterfaceC1543c) m5837a(c7919c);
            }

            @Override // p153M8.InterfaceC1548h
            public boolean isEmpty() {
                return true;
            }

            @Override // java.lang.Iterable
            public Iterator iterator() {
                return CollectionsKt.m34527m().iterator();
            }

            public String toString() {
                return "EMPTY";
            }
        }

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC1548h m5835a(List annotations) {
            Intrinsics.checkNotNullParameter(annotations, "annotations");
            return annotations.isEmpty() ? f5152b : new C1549i(annotations);
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC1548h m5836b() {
            return f5152b;
        }
    }

    /* JADX INFO: renamed from: M8.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static InterfaceC1543c m5838a(InterfaceC1548h interfaceC1548h, C7919c fqName) {
            Object next;
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            Iterator it = interfaceC1548h.iterator();
            while (it.hasNext()) {
                next = it.next();
                if (Intrinsics.m34617b(((InterfaceC1543c) next).mo5825d(), fqName)) {
                    return (InterfaceC1543c) next;
                }
            }
            next = null;
            return (InterfaceC1543c) next;
        }

        /* JADX INFO: renamed from: b */
        public static boolean m5839b(InterfaceC1548h interfaceC1548h, C7919c fqName) {
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            return interfaceC1548h.mo189c(fqName) != null;
        }
    }

    /* JADX INFO: renamed from: C0 */
    boolean mo188C0(C7919c c7919c);

    /* JADX INFO: renamed from: c */
    InterfaceC1543c mo189c(C7919c c7919c);

    boolean isEmpty();
}
