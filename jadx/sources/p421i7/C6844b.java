package p421i7;

import expo.modules.kotlin.jni.JNINoArgsFunctionBody;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p523q7.C8751I;

/* JADX INFO: renamed from: i7.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6844b {

    /* JADX INFO: renamed from: a */
    private final String f27107a;

    /* JADX INFO: renamed from: b */
    private final Function0 f27108b;

    public C6844b(String name, Function0 getter) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(getter, "getter");
        this.f27107a = name;
        this.f27108b = getter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Object m29929c(C6844b c6844b) {
        return C8751I.m37501b(C8751I.f32801a, c6844b.f27108b.invoke(), null, false, 6, null);
    }

    /* JADX INFO: renamed from: b */
    public final void m29930b(JSDecoratorsBridgingObject jsObject) {
        Intrinsics.checkNotNullParameter(jsObject, "jsObject");
        jsObject.registerConstant(this.f27107a, new JNINoArgsFunctionBody() { // from class: i7.a
            @Override // expo.modules.kotlin.jni.JNINoArgsFunctionBody
            public final Object invoke() {
                return C6844b.m29929c(this.f27106a);
            }
        });
    }
}
