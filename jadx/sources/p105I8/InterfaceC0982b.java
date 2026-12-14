package p105I8;

import java.util.ServiceLoader;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p022B9.InterfaceC0205n;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1374O;
import p165N8.InterfaceC1744a;
import p165N8.InterfaceC1746c;
import p462l8.AbstractC8202g;
import p462l8.EnumC8205j;

/* JADX INFO: renamed from: I8.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC0982b {

    /* JADX INFO: renamed from: a */
    public static final a f3047a = a.f3048a;

    /* JADX INFO: renamed from: I8.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ a f3048a = new a();

        /* JADX INFO: renamed from: b */
        private static final Lazy f3049b = AbstractC8202g.m35229b(EnumC8205j.PUBLICATION, C0981a.f3046a);

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final InterfaceC0982b m3682a() {
            ServiceLoader serviceLoaderLoad = ServiceLoader.load(InterfaceC0982b.class, InterfaceC0982b.class.getClassLoader());
            Intrinsics.m34619d(serviceLoaderLoad);
            InterfaceC0982b interfaceC0982b = (InterfaceC0982b) CollectionsKt.m34289k0(serviceLoaderLoad);
            if (interfaceC0982b != null) {
                return interfaceC0982b;
            }
            throw new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
        }

        /* JADX INFO: renamed from: c */
        public final InterfaceC0982b m3684c() {
            return (InterfaceC0982b) f3049b.getValue();
        }
    }

    /* JADX INFO: renamed from: a */
    InterfaceC1374O mo3681a(InterfaceC0205n interfaceC0205n, InterfaceC1367H interfaceC1367H, Iterable iterable, InterfaceC1746c interfaceC1746c, InterfaceC1744a interfaceC1744a, boolean z10);
}
