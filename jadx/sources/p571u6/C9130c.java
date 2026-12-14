package p571u6;

import android.util.Log;
import com.facebook.react.InterfaceC4486M;
import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.adapters.react.C6209b;
import java.util.Comparator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p007A6.C0029a;
import p043D6.InterfaceC0450g;
import p462l8.AbstractC8202g;
import p485n8.AbstractC8343a;

/* JADX INFO: renamed from: u6.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9130c implements InterfaceC4486M {

    /* JADX INFO: renamed from: b */
    public static final a f34286b = new a(null);

    /* JADX INFO: renamed from: c */
    private static final Lazy f34287c = AbstractC8202g.m35228a(new Function0() { // from class: u6.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C9130c.m39259c();
        }
    });

    /* JADX INFO: renamed from: a */
    private final C6209b f34288a = new C6209b(f34286b.m39260a());

    /* JADX INFO: renamed from: u6.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List m39260a() {
            return (List) C9130c.f34287c.getValue();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: u6.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            C0029a c0029a = C0029a.f226a;
            return AbstractC8343a.m35919a(Integer.valueOf(c0029a.m112a(C8010F.m34599b(((InterfaceC0450g) obj2).getClass()).mo2719c())), Integer.valueOf(c0029a.m112a(C8010F.m34599b(((InterfaceC0450g) obj).getClass()).mo2719c())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final List m39259c() {
        try {
            C9131d.a aVar = C9131d.Companion;
            Object objInvoke = C9131d.class.getMethod("getPackageList", null).invoke(null, null);
            Intrinsics.m34620e(objInvoke, "null cannot be cast to non-null type kotlin.collections.List<expo.modules.core.interfaces.Package>");
            return CollectionsKt.m34253K0((List) objInvoke, new b());
        } catch (Exception e10) {
            Log.e("ExpoModulesPackage", "Couldn't get expo package list.", e10);
            return CollectionsKt.m34527m();
        }
    }

    @Override // com.facebook.react.InterfaceC4486M
    public List createNativeModules(ReactApplicationContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        List listCreateNativeModules = this.f34288a.createNativeModules(reactContext);
        Intrinsics.checkNotNullExpressionValue(listCreateNativeModules, "createNativeModules(...)");
        return listCreateNativeModules;
    }

    @Override // com.facebook.react.InterfaceC4486M
    public List createViewManagers(ReactApplicationContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        List listCreateViewManagers = this.f34288a.createViewManagers(reactContext);
        Intrinsics.checkNotNullExpressionValue(listCreateViewManagers, "createViewManagers(...)");
        return listCreateViewManagers;
    }
}
