package p496o7;

import expo.modules.kotlin.jni.JavaScriptObject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o7.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8477b {

    /* JADX INFO: renamed from: a */
    private Map f32168a = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Unit m36646c(C8477b c8477b, Class cls) {
        c8477b.m36647d(cls);
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: d */
    private final void m36647d(Class cls) {
        this.f32168a.remove(cls);
    }

    /* JADX INFO: renamed from: b */
    public final void m36648b(final Class cls, JavaScriptObject js) {
        Intrinsics.checkNotNullParameter(cls, "native");
        Intrinsics.checkNotNullParameter(js, "js");
        js.m26885b(new Function0() { // from class: o7.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C8477b.m36646c(this.f32166a, cls);
            }
        });
        this.f32168a.put(cls, js);
    }

    /* JADX INFO: renamed from: e */
    public final JavaScriptObject m36649e(Class cls) {
        Intrinsics.checkNotNullParameter(cls, "native");
        return (JavaScriptObject) this.f32168a.get(cls);
    }
}
