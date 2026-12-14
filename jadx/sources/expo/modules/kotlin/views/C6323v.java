package expo.modules.kotlin.views;

import android.content.Context;
import android.view.View;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.uimanager.InterfaceC4830W;
import com.facebook.react.uimanager.ViewManager;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.fabric.NativeStatePropsGetter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p031C6.AbstractC0324a;
import p067F6.C0621d;
import p259V6.AbstractC2678f;
import p259V6.C2688p;
import p345c7.AbstractC4086i;
import p357d7.C6040u;
import p462l8.AbstractC8213r;
import p462l8.C8206k;
import p597w8.AbstractC9303a;

/* JADX INFO: renamed from: expo.modules.kotlin.views.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6323v {

    /* JADX INFO: renamed from: a */
    private C2688p f24007a;

    /* JADX INFO: renamed from: b */
    private final C6321t f24008b;

    /* JADX INFO: renamed from: c */
    private final String f24009c;

    /* JADX INFO: renamed from: d */
    private final boolean f24010d;

    /* JADX INFO: renamed from: expo.modules.kotlin.views.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f24011a;

        static {
            int[] iArr = new int[EnumC6322u.values().length];
            try {
                iArr[EnumC6322u.SIMPLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6322u.GROUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f24011a = iArr;
        }
    }

    public C6323v(C2688p moduleHolder, C6321t definition, String str) {
        Intrinsics.checkNotNullParameter(moduleHolder, "moduleHolder");
        Intrinsics.checkNotNullParameter(definition, "definition");
        this.f24007a = moduleHolder;
        this.f24008b = definition;
        this.f24009c = str;
        Collection collectionValues = definition.m27011g().values();
        boolean z10 = false;
        if (collectionValues == null || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                if (((AbstractC6302a) it.next()).mo26974c()) {
                    z10 = true;
                    break;
                }
            }
        }
        this.f24010d = z10;
    }

    /* JADX INFO: renamed from: a */
    public final View m27018a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.f24008b.m27005a(context, this.f24007a.m10412g().mo29572a());
    }

    /* JADX INFO: renamed from: b */
    public final Map m27019b() {
        String[] strArrM26977a;
        Map mapC = AbstractC7944L.m34327c();
        C6303b c6303bM27007c = this.f24008b.m27007c();
        if (c6303bM27007c != null && (strArrM26977a = c6303bM27007c.m26977a()) != null) {
            for (String str : strArrM26977a) {
                mapC.put(AbstractC4086i.m18480a(str), AbstractC7944L.m34330f(AbstractC8213r.m35247a("registrationName", str)));
            }
        }
        return AbstractC7944L.m34326b(mapC);
    }

    /* JADX INFO: renamed from: c */
    public final C2688p m27020c() {
        return this.f24007a;
    }

    /* JADX INFO: renamed from: d */
    public final String m27021d() {
        String str = this.f24009c;
        if (str != null) {
            return str;
        }
        return this.f24007a.m10413h() + "_" + this.f24008b.m27008d();
    }

    /* JADX INFO: renamed from: e */
    public final Map m27022e() {
        return this.f24008b.m27011g();
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC6320s m27023f() {
        this.f24008b.m27013i();
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final String m27024g() {
        return "ViewManagerAdapter_" + m27021d();
    }

    /* JADX INFO: renamed from: h */
    public final void m27025h(View view) {
        CodedException unexpectedException;
        CodedException codedException;
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            Function1 function1M27009e = this.f24008b.m27009e();
            if (function1M27009e != null) {
                function1M27009e.invoke(view);
            }
        } catch (Throwable th) {
            if (AbstractC6307f.m26980a(view)) {
                return;
            }
            if (th instanceof CodedException) {
                codedException = (CodedException) th;
            } else {
                if (th instanceof AbstractC0324a) {
                    AbstractC0324a abstractC0324a = (AbstractC0324a) th;
                    unexpectedException = new CodedException(abstractC0324a.mo1228a(), abstractC0324a.getMessage(), abstractC0324a.getCause());
                } else {
                    unexpectedException = new UnexpectedException(th);
                }
                codedException = unexpectedException;
            }
            AbstractC2678f.m10379a().m2549b("❌ '" + view + "' wasn't able to destroy itself", codedException);
            this.f24008b.m27016l(view, codedException);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m27026i(View view) {
        CodedException unexpectedException;
        CodedException codedException;
        CodedException codedException2;
        Intrinsics.checkNotNullParameter(view, "view");
        Function1 function1M27010f = this.f24008b.m27010f();
        if (function1M27010f != null) {
            try {
                function1M27010f.invoke(view);
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                try {
                    if (th instanceof CodedException) {
                        codedException2 = (CodedException) th;
                    } else {
                        codedException2 = th instanceof AbstractC0324a ? new CodedException(((AbstractC0324a) th).mo1228a(), ((AbstractC0324a) th).getMessage(), ((AbstractC0324a) th).getCause()) : new UnexpectedException(th);
                    }
                    throw new C6040u(AbstractC9303a.m39845e(view.getClass()), codedException2);
                } catch (Throwable th2) {
                    if (AbstractC6307f.m26980a(view)) {
                        return;
                    }
                    if (th2 instanceof CodedException) {
                        codedException = (CodedException) th2;
                    } else {
                        if (th2 instanceof AbstractC0324a) {
                            AbstractC0324a abstractC0324a = (AbstractC0324a) th2;
                            unexpectedException = new CodedException(abstractC0324a.mo1228a(), abstractC0324a.getMessage(), abstractC0324a.getCause());
                        } else {
                            unexpectedException = new UnexpectedException(th2);
                        }
                        codedException = unexpectedException;
                    }
                    AbstractC2678f.m10379a().m2549b("❌ Error occurred when invoking 'onViewDidUpdateProps' on '" + view.getClass().getSimpleName() + "'", codedException);
                    this.f24008b.m27016l(view, codedException);
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m27027j(C2688p c2688p) {
        Intrinsics.checkNotNullParameter(c2688p, "<set-?>");
        this.f24007a = c2688p;
    }

    /* JADX INFO: renamed from: k */
    public final ViewManager m27028k() {
        int i10 = a.f24011a[this.f24008b.m27014j().ordinal()];
        if (i10 == 1) {
            return new SimpleViewManagerWrapper(this);
        }
        if (i10 == 2) {
            return new GroupViewManagerWrapper(this);
        }
        throw new C8206k();
    }

    /* JADX INFO: renamed from: l */
    public final List m27029l(View view, ReadableMap propsMap) {
        CodedException codedException;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(propsMap, "propsMap");
        Map mapM27022e = m27022e();
        ArrayList arrayList = new ArrayList();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = propsMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            AbstractC6302a abstractC6302a = (AbstractC6302a) mapM27022e.get(strNextKey);
            if (abstractC6302a != null) {
                if (abstractC6302a.mo26974c()) {
                    abstractC6302a = null;
                }
                if (abstractC6302a != null) {
                    try {
                        abstractC6302a.mo26975d(propsMap.getDynamic(strNextKey), view, this.f24007a.m10412g().mo29572a());
                    } catch (Throwable th) {
                        try {
                            if (!AbstractC6307f.m26980a(view)) {
                                if (th instanceof CodedException) {
                                    codedException = (CodedException) th;
                                } else {
                                    codedException = th instanceof AbstractC0324a ? new CodedException(((AbstractC0324a) th).mo1228a(), ((AbstractC0324a) th).getMessage(), ((AbstractC0324a) th).getCause()) : new UnexpectedException(th);
                                }
                                AbstractC2678f.m10379a().m2549b("❌ Cannot set the '" + m27021d() + "' prop on the '" + view + "'", codedException);
                                this.f24008b.m27016l(view, codedException);
                            }
                        } catch (Throwable th2) {
                            arrayList.add(strNextKey);
                            throw th2;
                        }
                    }
                    arrayList.add(strNextKey);
                } else {
                    continue;
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m */
    public final void m27030m(View view) {
        InterfaceC4830W stateWrapper;
        Map<String, Object> stateProps;
        CodedException unexpectedException;
        CodedException codedException;
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.f24010d) {
            AbstractC6310i abstractC6310i = view instanceof AbstractC6310i ? (AbstractC6310i) view : null;
            if (abstractC6310i == null || (stateWrapper = abstractC6310i.getStateWrapper()) == null || (stateProps = new NativeStatePropsGetter().getStateProps(stateWrapper)) == null) {
                return;
            }
            for (Map.Entry<String, Object> entry : stateProps.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                AbstractC6302a abstractC6302a = (AbstractC6302a) m27022e().get(key);
                if (abstractC6302a == null || !abstractC6302a.mo26974c()) {
                    C0621d.m2547i(AbstractC2678f.m10379a(), "⚠️ Tried to set unknown or non-state prop '" + key + "' on '" + view + "'", null, 2, null);
                } else {
                    try {
                        abstractC6302a.mo26976e(value, view, this.f24007a.m10412g().mo29572a());
                    } catch (Throwable th) {
                        if (!AbstractC6307f.m26980a(view)) {
                            if (th instanceof CodedException) {
                                codedException = (CodedException) th;
                            } else {
                                if (th instanceof AbstractC0324a) {
                                    AbstractC0324a abstractC0324a = (AbstractC0324a) th;
                                    unexpectedException = new CodedException(abstractC0324a.mo1228a(), abstractC0324a.getMessage(), abstractC0324a.getCause());
                                } else {
                                    unexpectedException = new UnexpectedException(th);
                                }
                                codedException = unexpectedException;
                            }
                            AbstractC2678f.m10379a().m2549b("❌ Cannot set the '" + key + "' state prop on the '" + view + "'", codedException);
                            this.f24008b.m27016l(view, codedException);
                        }
                    }
                }
            }
        }
    }
}
