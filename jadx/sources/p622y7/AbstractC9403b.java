package p622y7;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.C4834a;
import com.facebook.react.uimanager.C4874v;
import com.facebook.react.uimanager.EnumC4875w;
import expo.modules.kotlin.views.C6304c;
import expo.modules.kotlin.views.C6319r;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import p405h4.C6721l;
import p405h4.EnumC6718i;
import p405h4.EnumC6720k;
import p405h4.EnumC6729t;
import p409h8.C6763u;
import p462l8.AbstractC8209n;
import p462l8.AbstractC8213r;
import p462l8.C8208m;
import p523q7.C8770b;
import p523q7.C8772c;
import p535r7.AbstractC8887g;
import p535r7.AbstractC8888h;
import p535r7.C8884d;
import p610x8.InterfaceC9350n;

/* JADX INFO: renamed from: y7.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9403b {

    /* JADX INFO: renamed from: y7.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Function2 {
        /* JADX INFO: renamed from: a */
        public final void m40061a(View view, Integer num) {
            Intrinsics.checkNotNullParameter(view, "view");
            C4834a.m21093o(view, num);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m40061a((View) obj, (Integer) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: y7.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements InterfaceC9350n {
        /* JADX INFO: renamed from: a */
        public final void m40062a(View view, int i10, Integer num) {
            Intrinsics.checkNotNullParameter(view, "view");
            C4834a.m21098t(view, EnumC6729t.f26641a.m29534a(i10), num);
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: k */
        public /* bridge */ /* synthetic */ Object mo741k(Object obj, Object obj2, Object obj3) {
            m40062a((View) obj, ((Number) obj2).intValue(), (Integer) obj3);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: y7.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Function2 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC9350n f35269a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Object f35270b;

        public c(InterfaceC9350n interfaceC9350n, Object obj) {
            this.f35269a = interfaceC9350n;
            this.f35270b = obj;
        }

        /* JADX INFO: renamed from: a */
        public final void m40063a(View view, Object obj) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.f35269a.mo741k(view, this.f35270b, obj);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m40063a((View) obj, obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: y7.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements InterfaceC9350n {
        /* JADX INFO: renamed from: a */
        public final void m40064a(View view, int i10, Float f10) {
            Intrinsics.checkNotNullParameter(view, "view");
            C4834a.m21099u(view, (EnumC6718i) EnumC6718i.m29489b().get(i10), f10 != null ? new C4874v(f10.floatValue(), EnumC4875w.POINT) : null);
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: k */
        public /* bridge */ /* synthetic */ Object mo741k(Object obj, Object obj2, Object obj3) {
            m40064a((View) obj, ((Number) obj2).intValue(), (Float) obj3);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: y7.b$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements Function2 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC9350n f35271a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f35272b;

        public e(InterfaceC9350n interfaceC9350n, int i10) {
            this.f35271a = interfaceC9350n;
            this.f35272b = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m40065a(View view, Object obj) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.f35271a.mo741k(view, Integer.valueOf(this.f35272b), obj);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m40065a((View) obj, obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: y7.b$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f implements Function2 {
        /* JADX INFO: renamed from: a */
        public final void m40066a(View view, String str) {
            Intrinsics.checkNotNullParameter(view, "view");
            C4834a.m21100v(view, str != null ? EnumC6720k.f26599a.m29496a(str) : null);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m40066a((View) obj, (String) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: y7.b$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g implements InterfaceC9350n {
        /* JADX INFO: renamed from: a */
        public final void m40067a(View view, int i10, Float f10) {
            Intrinsics.checkNotNullParameter(view, "view");
            C4834a.m21101w(view, (EnumC6729t) EnumC6729t.m29532b().get(i10), f10);
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: k */
        public /* bridge */ /* synthetic */ Object mo741k(Object obj, Object obj2, Object obj3) {
            m40067a((View) obj, ((Number) obj2).intValue(), (Float) obj3);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: y7.b$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h implements Function2 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC9350n f35273a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f35274b;

        public h(InterfaceC9350n interfaceC9350n, int i10) {
            this.f35273a = interfaceC9350n;
            this.f35274b = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m40068a(View view, Object obj) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.f35273a.mo741k(view, Integer.valueOf(this.f35274b), obj);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m40068a((View) obj, obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: y7.b$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class i implements Function2 {
        /* JADX INFO: renamed from: a */
        public final void m40069a(View view, ReadableArray readableArray) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (readableArray == null) {
                C4834a.m21103y(view, CollectionsKt.m34527m());
                return;
            }
            ArrayList arrayList = new ArrayList();
            int size = readableArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                C6721l.a aVar = C6721l.f26605g;
                ReadableMap map = readableArray.getMap(i10);
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C6721l c6721lM29503a = aVar.m29503a(map, context);
                if (c6721lM29503a != null) {
                    arrayList.add(c6721lM29503a);
                }
            }
            C4834a.m21103y(view, arrayList);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m40069a((View) obj, (ReadableArray) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: a */
    private static final void m40054a(C6319r c6319r) {
        Object objM35233b;
        a aVar = new a();
        C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(Integer.class), Boolean.TRUE));
        if (c8770b == null) {
            try {
                C8208m.a aVar2 = C8208m.f31136b;
                objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26764c), C9402a.f35268a));
            } catch (Throwable th) {
                C8208m.a aVar3 = C8208m.f31136b;
                objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
            }
            if (C8208m.m35237f(objM35233b)) {
                objM35233b = null;
            }
            C8884d c8884dM38013c = (C8884d) objM35233b;
            if (c8884dM38013c == null) {
                c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34602e(Integer.class));
            }
            c8770b = new C8770b(c8884dM38013c, null);
        }
        c6319r.m27002h().put("backgroundColor", new C6304c("backgroundColor", c8770b, aVar));
    }

    /* JADX INFO: renamed from: b */
    private static final void m40055b(C6319r c6319r) {
        Object objM35233b;
        Pair[] pairArr = {AbstractC8213r.m35247a("borderColor", 8), AbstractC8213r.m35247a("borderLeftColor", 0), AbstractC8213r.m35247a("borderRightColor", 2), AbstractC8213r.m35247a("borderTopColor", 1), AbstractC8213r.m35247a("borderBottomColor", 3), AbstractC8213r.m35247a("borderStartColor", 4), AbstractC8213r.m35247a("borderEndColor", 5), AbstractC8213r.m35247a("borderBlockColor", 9), AbstractC8213r.m35247a("borderBlockEndColor", 10), AbstractC8213r.m35247a("borderBlockStartColor", 11)};
        b bVar = new b();
        for (int i10 = 0; i10 < 10; i10++) {
            Pair pair = pairArr[i10];
            String str = (String) pair.getFirst();
            c cVar = new c(bVar, pair.getSecond());
            C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(Integer.class), Boolean.TRUE));
            if (c8770b == null) {
                try {
                    C8208m.a aVar = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26764c), C9404c.f35275a));
                } catch (Throwable th) {
                    C8208m.a aVar2 = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                }
                if (C8208m.m35237f(objM35233b)) {
                    objM35233b = null;
                }
                C8884d c8884dM38013c = (C8884d) objM35233b;
                if (c8884dM38013c == null) {
                    c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34602e(Integer.class));
                }
                c8770b = new C8770b(c8884dM38013c, null);
            }
            c6319r.m27002h().put(str, new C6304c(str, c8770b, cVar));
        }
    }

    /* JADX INFO: renamed from: c */
    private static final void m40056c(C6319r c6319r) {
        Object objM35233b;
        String[] strArr = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius", "borderTopStartRadius", "borderTopEndRadius", "borderBottomStartRadius", "borderBottomEndRadius", "borderEndEndRadius", "borderEndStartRadius", "borderStartEndRadius", "borderStartStartRadius"};
        d dVar = new d();
        int i10 = 0;
        int i11 = 0;
        while (i11 < 13) {
            String str = strArr[i11];
            int i12 = i10 + 1;
            e eVar = new e(dVar, i10);
            C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(Float.class), Boolean.TRUE));
            if (c8770b == null) {
                try {
                    C8208m.a aVar = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26768g), C9405d.f35276a));
                } catch (Throwable th) {
                    C8208m.a aVar2 = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                }
                if (C8208m.m35237f(objM35233b)) {
                    objM35233b = null;
                }
                C8884d c8884dM38013c = (C8884d) objM35233b;
                if (c8884dM38013c == null) {
                    c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34602e(Float.class));
                }
                c8770b = new C8770b(c8884dM38013c, null);
            }
            c6319r.m27002h().put(str, new C6304c(str, c8770b, eVar));
            i11++;
            i10 = i12;
        }
    }

    /* JADX INFO: renamed from: d */
    private static final void m40057d(C6319r c6319r) {
        Object objM35233b;
        f fVar = new f();
        C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.TRUE));
        if (c8770b == null) {
            try {
                C8208m.a aVar = C8208m.f31136b;
                objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26774m), C9406e.f35277a));
            } catch (Throwable th) {
                C8208m.a aVar2 = C8208m.f31136b;
                objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
            }
            if (C8208m.m35237f(objM35233b)) {
                objM35233b = null;
            }
            C8884d c8884dM38013c = (C8884d) objM35233b;
            if (c8884dM38013c == null) {
                c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34602e(String.class));
            }
            c8770b = new C8770b(c8884dM38013c, null);
        }
        c6319r.m27002h().put("borderStyle", new C6304c("borderStyle", c8770b, fVar));
    }

    /* JADX INFO: renamed from: e */
    private static final void m40058e(C6319r c6319r) {
        Object objM35233b;
        String[] strArr = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth", "borderStartWidth", "borderEndWidth"};
        g gVar = new g();
        int i10 = 0;
        int i11 = 0;
        while (i11 < 7) {
            String str = strArr[i11];
            int i12 = i10 + 1;
            h hVar = new h(gVar, i10);
            C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(Float.class), Boolean.TRUE));
            if (c8770b == null) {
                try {
                    C8208m.a aVar = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26768g), C9407f.f35278a));
                } catch (Throwable th) {
                    C8208m.a aVar2 = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                }
                if (C8208m.m35237f(objM35233b)) {
                    objM35233b = null;
                }
                C8884d c8884dM38013c = (C8884d) objM35233b;
                if (c8884dM38013c == null) {
                    c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34602e(Float.class));
                }
                c8770b = new C8770b(c8884dM38013c, null);
            }
            c6319r.m27002h().put(str, new C6304c(str, c8770b, hVar));
            i11++;
            i10 = i12;
        }
    }

    /* JADX INFO: renamed from: f */
    private static final void m40059f(C6319r c6319r) {
        Object objM35233b;
        i iVar = new i();
        C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(ReadableArray.class), Boolean.TRUE));
        if (c8770b == null) {
            try {
                C8208m.a aVar = C8208m.f31136b;
                objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(ReadableArray.class, true, null)), C9408g.f35279a));
            } catch (Throwable th) {
                C8208m.a aVar2 = C8208m.f31136b;
                objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
            }
            if (C8208m.m35237f(objM35233b)) {
                objM35233b = null;
            }
            C8884d c8884dM38013c = (C8884d) objM35233b;
            if (c8884dM38013c == null) {
                c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34602e(ReadableArray.class));
            }
            c8770b = new C8770b(c8884dM38013c, null);
        }
        c6319r.m27002h().put("boxShadow", new C6304c("boxShadow", c8770b, iVar));
    }

    /* JADX INFO: renamed from: g */
    public static final void m40060g(C6319r c6319r) {
        Intrinsics.checkNotNullParameter(c6319r, "<this>");
        m40055b(c6319r);
        m40058e(c6319r);
        m40056c(c6319r);
        m40057d(c6319r);
        m40054a(c6319r);
        m40059f(c6319r);
    }
}
