package com.facebook.react.uimanager;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: com.facebook.react.uimanager.g0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4847g0 {

    /* JADX INFO: renamed from: a */
    public static final C4847g0 f19304a = new C4847g0();

    /* JADX INFO: renamed from: b */
    private static final Map f19305b = new HashMap();

    /* JADX INFO: renamed from: c */
    private static final Map f19306c = new HashMap();

    /* JADX INFO: renamed from: com.facebook.react.uimanager.g0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a implements e {

        /* JADX INFO: renamed from: a */
        private final Map f19307a;

        public a(Class shadowNodeClass) {
            Intrinsics.checkNotNullParameter(shadowNodeClass, "shadowNodeClass");
            Map mapM21203h = AbstractC4867q0.m21203h(shadowNodeClass);
            Intrinsics.checkNotNullExpressionValue(mapM21203h, "getNativePropSettersForShadowNodeClass(...)");
            this.f19307a = mapM21203h;
        }

        @Override // com.facebook.react.uimanager.C4847g0.d
        /* JADX INFO: renamed from: a */
        public void mo21147a(Map props) {
            Intrinsics.checkNotNullParameter(props, "props");
            for (AbstractC4867q0.m mVar : this.f19307a.values()) {
                props.put(mVar.m21207a(), mVar.m21208b());
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.g0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b implements f {

        /* JADX INFO: renamed from: a */
        private final Map f19308a;

        public b(Class viewManagerClass) {
            Intrinsics.checkNotNullParameter(viewManagerClass, "viewManagerClass");
            Map mapM21204i = AbstractC4867q0.m21204i(viewManagerClass);
            Intrinsics.checkNotNullExpressionValue(mapM21204i, "getNativePropSettersForViewManagerClass(...)");
            this.f19308a = mapM21204i;
        }

        @Override // com.facebook.react.uimanager.C4847g0.d
        /* JADX INFO: renamed from: a */
        public void mo21147a(Map props) {
            Intrinsics.checkNotNullParameter(props, "props");
            for (AbstractC4867q0.m mVar : this.f19308a.values()) {
                props.put(mVar.m21207a(), mVar.m21208b());
            }
        }

        @Override // com.facebook.react.uimanager.C4847g0.f
        /* JADX INFO: renamed from: b */
        public void mo21148b(ViewManager manager, View view, String name, Object obj) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(name, "name");
            AbstractC4867q0.m mVar = (AbstractC4867q0.m) this.f19308a.get(name);
            if (mVar != null) {
                mVar.m21209d(manager, view, obj);
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.g0$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements InterfaceC4845f0 {

        /* JADX INFO: renamed from: a */
        private final ViewManager f19309a;

        /* JADX INFO: renamed from: b */
        private final f f19310b;

        public c(ViewManager manager) {
            Intrinsics.checkNotNullParameter(manager, "manager");
            this.f19309a = manager;
            this.f19310b = C4847g0.f19304a.m21144d(manager.getClass());
        }

        @Override // com.facebook.react.uimanager.InterfaceC4845f0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo21117b(View view, String commandName, ReadableArray args) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(commandName, "commandName");
            Intrinsics.checkNotNullParameter(args, "args");
        }

        @Override // com.facebook.react.uimanager.InterfaceC4845f0
        /* JADX INFO: renamed from: d */
        public void mo21118d(View view, String propName, Object obj) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(propName, "propName");
            this.f19310b.mo21148b(this.f19309a, view, propName, obj);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.g0$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo21147a(Map map);
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.g0$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface e extends d {
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.g0$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface f extends d {
        /* JADX INFO: renamed from: b */
        void mo21148b(ViewManager viewManager, View view, String str, Object obj);
    }

    private C4847g0() {
    }

    /* JADX INFO: renamed from: b */
    public static final void m21142b() {
        AbstractC4867q0.m21197b();
        f19305b.clear();
        f19306c.clear();
    }

    /* JADX INFO: renamed from: c */
    private final Object m21143c(Class cls) {
        String name = cls.getName();
        try {
            return Class.forName(name + "$$PropsSetter").newInstance();
        } catch (ClassNotFoundException unused) {
            AbstractC1026a.m3944F("ViewManagerPropertyUpdater", "Could not find generated setter for " + cls);
            return null;
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Unable to instantiate methods getter for " + name, e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException("Unable to instantiate methods getter for " + name, e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final f m21144d(Class cls) {
        Map map = f19305b;
        f fVar = (f) map.get(cls);
        if (fVar != null) {
            return fVar;
        }
        f bVar = (f) m21143c(cls);
        if (bVar == null) {
            bVar = new b(cls);
        }
        map.put(cls, bVar);
        return bVar;
    }

    /* JADX INFO: renamed from: e */
    private final e m21145e(Class cls) {
        Map map = f19306c;
        e eVar = (e) map.get(cls);
        if (eVar != null) {
            return eVar;
        }
        e aVar = (e) m21143c(cls);
        if (aVar == null) {
            Intrinsics.m34620e(cls, "null cannot be cast to non-null type java.lang.Class<kotlin.Nothing>");
            aVar = new a(cls);
        }
        map.put(cls, aVar);
        return aVar;
    }

    /* JADX INFO: renamed from: f */
    public static final Map m21146f(Class viewManagerTopClass, Class cls) {
        Intrinsics.checkNotNullParameter(viewManagerTopClass, "viewManagerTopClass");
        HashMap map = new HashMap();
        C4847g0 c4847g0 = f19304a;
        c4847g0.m21144d(viewManagerTopClass).mo21147a(map);
        if (cls != null) {
            c4847g0.m21145e(cls).mo21147a(map);
        }
        return map;
    }
}
