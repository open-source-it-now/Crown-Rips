package expo.modules.kotlin.views;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.ReactContext;
import expo.modules.adapters.react.NativeModulesProxy;
import expo.modules.kotlin.exception.CodedException;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p259V6.AbstractC2693u;
import p259V6.C2676d;
import p320a7.C3227b;

/* JADX INFO: renamed from: expo.modules.kotlin.views.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6321t {

    /* JADX INFO: renamed from: a */
    private final Function2 f23994a;

    /* JADX INFO: renamed from: b */
    private final Class f23995b;

    /* JADX INFO: renamed from: c */
    private final Map f23996c;

    /* JADX INFO: renamed from: d */
    private final String f23997d;

    /* JADX INFO: renamed from: e */
    private final Function1 f23998e;

    /* JADX INFO: renamed from: f */
    private final C6303b f23999f;

    /* JADX INFO: renamed from: g */
    private final Function1 f24000g;

    /* JADX INFO: renamed from: h */
    private final List f24001h;

    /* JADX INFO: renamed from: i */
    private final List f24002i;

    public C6321t(Function2 viewFactory, Class viewType, Map props, String name, Function1 function1, C6303b c6303b, AbstractC6320s abstractC6320s, Function1 function2, List asyncFunctions) {
        Intrinsics.checkNotNullParameter(viewFactory, "viewFactory");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(asyncFunctions, "asyncFunctions");
        this.f23994a = viewFactory;
        this.f23995b = viewType;
        this.f23996c = props;
        this.f23997d = name;
        this.f23998e = function1;
        this.f23999f = c6303b;
        this.f24000g = function2;
        this.f24001h = asyncFunctions;
        this.f24002i = CollectionsKt.m34262T0(props.keySet());
    }

    /* JADX INFO: renamed from: a */
    public final View m27005a(Context context, C2676d appContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return (View) this.f23994a.invoke(context, appContext);
    }

    /* JADX INFO: renamed from: b */
    public final List m27006b() {
        return this.f24001h;
    }

    /* JADX INFO: renamed from: c */
    public final C6303b m27007c() {
        return this.f23999f;
    }

    /* JADX INFO: renamed from: d */
    public final String m27008d() {
        return this.f23997d;
    }

    /* JADX INFO: renamed from: e */
    public final Function1 m27009e() {
        return this.f23998e;
    }

    /* JADX INFO: renamed from: f */
    public final Function1 m27010f() {
        return this.f24000g;
    }

    /* JADX INFO: renamed from: g */
    public final Map m27011g() {
        return this.f23996c;
    }

    /* JADX INFO: renamed from: h */
    public final List m27012h() {
        return this.f24002i;
    }

    /* JADX INFO: renamed from: i */
    public final AbstractC6320s m27013i() {
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final EnumC6322u m27014j() {
        return ViewGroup.class.isAssignableFrom(this.f23995b) ? EnumC6322u.GROUP : EnumC6322u.SIMPLE;
    }

    /* JADX INFO: renamed from: k */
    public final Class m27015k() {
        return this.f23995b;
    }

    /* JADX INFO: renamed from: l */
    public final void m27016l(View view, CodedException exception) {
        NativeModulesProxy nativeModulesProxyM10451a;
        C3227b c3227bM10370r;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(exception, "exception");
        Context context = view.getContext();
        ReactContext reactContext = context instanceof ReactContext ? (ReactContext) context : null;
        if (reactContext == null || (nativeModulesProxyM10451a = AbstractC2693u.m10451a(reactContext)) == null || (c3227bM10370r = nativeModulesProxyM10451a.getKotlinInteropModuleRegistry().m10398e().m10370r()) == null) {
            return;
        }
        c3227bM10370r.m12542q(exception);
    }
}
