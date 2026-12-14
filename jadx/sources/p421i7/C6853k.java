package p421i7;

import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JNIFunctionBody;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;
import p370e7.C6186r;
import p523q7.C8751I;

/* JADX INFO: renamed from: i7.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6853k {

    /* JADX INFO: renamed from: a */
    private final String f27148a;

    /* JADX INFO: renamed from: b */
    private final C6186r f27149b;

    /* JADX INFO: renamed from: c */
    private final C6186r f27150c;

    public C6853k(String name, C6186r c6186r, C6186r c6186r2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f27148a = name;
        this.f27149b = c6186r;
        this.f27150c = c6186r2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Object m29971d(C6853k c6853k, C2676d c2676d, Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return C8751I.m37501b(C8751I.f32801a, c6853k.f27149b.m26493o(args, c2676d), null, true, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final Object m29972e(C6853k c6853k, C2676d c2676d, Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        c6853k.f27150c.m26493o(args, c2676d);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m29973c(final C2676d appContext, JSDecoratorsBridgingObject jsObject) {
        ExpectedType[] expectedTypeArr;
        ExpectedType[] expectedTypeArr2;
        List listM26466e;
        List listM26466e2;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(jsObject, "jsObject");
        JNIFunctionBody jNIFunctionBody = this.f27149b != null ? new JNIFunctionBody() { // from class: i7.i
            @Override // expo.modules.kotlin.jni.JNIFunctionBody
            public final Object invoke(Object[] objArr) {
                return C6853k.m29971d(this.f27144a, appContext, objArr);
            }
        } : null;
        JNIFunctionBody jNIFunctionBody2 = this.f27150c != null ? new JNIFunctionBody() { // from class: i7.j
            @Override // expo.modules.kotlin.jni.JNIFunctionBody
            public final Object invoke(Object[] objArr) {
                return C6853k.m29972e(this.f27146a, appContext, objArr);
            }
        } : null;
        String str = this.f27148a;
        C6186r c6186r = this.f27149b;
        boolean z10 = c6186r != null && c6186r.m26470i();
        C6186r c6186r2 = this.f27149b;
        if (c6186r2 == null || (listM26466e2 = c6186r2.m26466e()) == null || (expectedTypeArr = (ExpectedType[]) listM26466e2.toArray(new ExpectedType[0])) == null) {
            expectedTypeArr = new ExpectedType[0];
        }
        ExpectedType[] expectedTypeArr3 = expectedTypeArr;
        C6186r c6186r3 = this.f27150c;
        boolean z11 = c6186r3 != null && c6186r3.m26470i();
        C6186r c6186r4 = this.f27150c;
        if (c6186r4 == null || (listM26466e = c6186r4.m26466e()) == null || (expectedTypeArr2 = (ExpectedType[]) listM26466e.toArray(new ExpectedType[0])) == null) {
            expectedTypeArr2 = new ExpectedType[0];
        }
        jsObject.registerProperty(str, z10, expectedTypeArr3, jNIFunctionBody, z11, expectedTypeArr2, jNIFunctionBody2);
    }
}
