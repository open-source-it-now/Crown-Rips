package p571u6;

import expo.modules.adapters.react.ReactAdapterPackage;
import expo.modules.constants.ConstantsService;
import expo.modules.core.BasePackage;
import expo.modules.crypto.C6215a;
import expo.modules.kotlin.edgeToEdge.EdgeToEdgePackage;
import expo.modules.kotlin.services.Service;
import expo.modules.logbox.ExpoLogBoxPackage;
import expo.modules.navigationbar.NavigationBarPackage;
import expo.modules.statusbar.StatusBarPackage;
import expo.modules.systemui.SystemUIPackage;
import expo.modules.updates.UpdatesModule;
import expo.modules.updates.UpdatesPackage;
import expo.modules.webbrowser.WebBrowserPackage;
import java.util.List;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p008A7.C0034b;
import p020B7.C0188i;
import p043D6.InterfaceC0450g;
import p056E7.C0530b;
import p056E7.C0532d;
import p056E7.C0535g;
import p056E7.C0539k;
import p056E7.C0541m;
import p056E7.C0543o;
import p056E7.C0545q;
import p056E7.C0548t;
import p068F7.C0638f;
import p091H6.C0874b;
import p092H7.C0884e;
import p115J6.C1094c;
import p116J7.C1096b;
import p127K6.C1230e;
import p139L6.C1346n;
import p140L7.C1359a;
import p163N6.C1726k;
import p187P6.C1916b;
import p187P6.C1917c;
import p199Q6.C2075a;
import p247U6.C2516e;
import p259V6.InterfaceC2690r;
import p371e8.C6199l;
import p385f8.C6502f;
import p408h7.AbstractC6740c;
import p462l8.AbstractC8213r;
import p483n6.C8341h;
import p495o6.C8474h;
import p510p6.C8620k;
import p522q6.C8742a;
import p534r6.C8879b;
import p547s6.C8998e;
import p608x6.C9330a;
import p621y6.C9395b;
import p634z6.C9497a;

/* JADX INFO: renamed from: u6.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9131d implements InterfaceC2690r {
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: a */
    private static final List f34289a = CollectionsKt.m34530p(new ExpoLogBoxPackage(), new ReactAdapterPackage(), new BasePackage(), new EdgeToEdgePackage(), new NavigationBarPackage(), new StatusBarPackage(), new SystemUIPackage(), new UpdatesPackage(), new WebBrowserPackage());

    /* JADX INFO: renamed from: b */
    private static final Map f34290b = AbstractC7944L.m34336l(AbstractC8213r.m35247a(C6502f.class, null), AbstractC8213r.m35247a(C1230e.class, null), AbstractC8213r.m35247a(C9330a.class, null), AbstractC8213r.m35247a(C9395b.class, null), AbstractC8213r.m35247a(C9497a.class, null), AbstractC8213r.m35247a(C6215a.class, null), AbstractC8213r.m35247a(C0874b.class, null), AbstractC8213r.m35247a(C1094c.class, null), AbstractC8213r.m35247a(C1346n.class, null), AbstractC8213r.m35247a(C1726k.class, null), AbstractC8213r.m35247a(C1916b.class, null), AbstractC8213r.m35247a(C1917c.class, null), AbstractC8213r.m35247a(C2075a.class, null), AbstractC8213r.m35247a(C2516e.class, null), AbstractC8213r.m35247a(C0034b.class, null), AbstractC8213r.m35247a(C0188i.class, null), AbstractC8213r.m35247a(C0530b.class, null), AbstractC8213r.m35247a(C0532d.class, null), AbstractC8213r.m35247a(C0539k.class, null), AbstractC8213r.m35247a(C0541m.class, null), AbstractC8213r.m35247a(C0535g.class, null), AbstractC8213r.m35247a(C0543o.class, null), AbstractC8213r.m35247a(C0545q.class, null), AbstractC8213r.m35247a(C0548t.class, null), AbstractC8213r.m35247a(C0638f.class, null), AbstractC8213r.m35247a(C0884e.class, null), AbstractC8213r.m35247a(C1096b.class, null), AbstractC8213r.m35247a(C1359a.class, null), AbstractC8213r.m35247a(UpdatesModule.class, null), AbstractC8213r.m35247a(C6199l.class, null), AbstractC8213r.m35247a(C8341h.class, null), AbstractC8213r.m35247a(C8474h.class, null), AbstractC8213r.m35247a(C8620k.class, null), AbstractC8213r.m35247a(C8742a.class, null), AbstractC8213r.m35247a(C8879b.class, null), AbstractC8213r.m35247a(C8998e.class, null));

    /* JADX INFO: renamed from: u6.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List m39261a() {
            return m39262b();
        }

        /* JADX INFO: renamed from: b */
        public final List m39262b() {
            return C9131d.f34289a;
        }

        private a() {
        }
    }

    public static final List<InterfaceC0450g> getPackageList() {
        return Companion.m39261a();
    }

    @Override // p259V6.InterfaceC2690r
    public Map<Class<? extends AbstractC6740c>, String> getModulesMap() {
        return f34290b;
    }

    @Override // p259V6.InterfaceC2690r
    public List<Class<? extends Service>> getServices() {
        return CollectionsKt.m34519e(ConstantsService.class);
    }
}
