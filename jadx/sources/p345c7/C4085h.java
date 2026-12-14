package p345c7;

import android.os.Bundle;
import expo.modules.kotlin.jni.JNIUtils;
import expo.modules.kotlin.jni.JavaScriptModuleObject_;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.Intrinsics;
import p055E6.InterfaceC0527a;
import p259V6.C2688p;
import p472m7.AbstractC8276b;
import p523q7.AbstractC8750H;

/* JADX INFO: renamed from: c7.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4085h extends C4084g {

    /* JADX INFO: renamed from: c */
    private final C2688p f16790c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4085h(C2688p moduleHolder, InterfaceC0527a legacyEventEmitter, WeakReference reactContextHolder) {
        super(legacyEventEmitter, reactContextHolder);
        Intrinsics.checkNotNullParameter(moduleHolder, "moduleHolder");
        Intrinsics.checkNotNullParameter(legacyEventEmitter, "legacyEventEmitter");
        Intrinsics.checkNotNullParameter(reactContextHolder, "reactContextHolder");
        this.f16790c = moduleHolder;
    }

    /* JADX INFO: renamed from: e */
    private final void m18478e(String str) {
        String[] strArrM18473a;
        C4083f c4083fM29582d = this.f16790c.m10410e().m29582d();
        if (c4083fM29582d == null || (strArrM18473a = c4083fM29582d.m18473a()) == null || !AbstractC7967j.m34436C(strArrM18473a, str)) {
            throw new IllegalArgumentException(("Unsupported event: " + str + ".").toString());
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m18479f(String str, Map map) throws Exception {
        AbstractC8276b abstractC8276bM29574g = this.f16790c.m10412g().m29574g();
        JavaScriptModuleObject_ javaScriptModuleObject_M10414i = this.f16790c.m10414i();
        if (javaScriptModuleObject_M10414i == null) {
            return;
        }
        try {
            JNIUtils.INSTANCE.m26866a(javaScriptModuleObject_M10414i, abstractC8276bM29574g.mo35370d(), str, map);
        } catch (Exception e10) {
            if (javaScriptModuleObject_M10414i.m26880a()) {
                throw e10;
            }
        }
    }

    @Override // p345c7.C4084g, p345c7.InterfaceC4079b
    /* JADX INFO: renamed from: a */
    public void mo18469a(String eventName, Map map) throws Exception {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        m18478e(eventName);
        m18479f(eventName, map != null ? AbstractC8750H.m37499x(map) : null);
    }

    @Override // p345c7.C4084g, p055E6.InterfaceC0527a
    /* JADX INFO: renamed from: d */
    public void mo2119d(String eventName, Bundle bundle) throws Exception {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        m18478e(eventName);
        m18479f(eventName, bundle != null ? AbstractC8750H.m37498w(bundle) : null);
    }
}
