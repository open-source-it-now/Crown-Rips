package p370e7;

import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.jni.JNIFunctionBody;
import expo.modules.kotlin.jni.decorators.JSDecoratorsBridgingObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p031C6.AbstractC0324a;
import p259V6.C2676d;
import p357d7.C6033n;
import p523q7.C8760S;
import p523q7.C8770b;

/* JADX INFO: renamed from: e7.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6186r extends AbstractC6169a {

    /* JADX INFO: renamed from: g */
    private final C8760S f23580g;

    /* JADX INFO: renamed from: h */
    private final Function1 f23581h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6186r(String name, C8770b[] argTypes, C8760S returnType, Function1 body) {
        super(name, argTypes);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(argTypes, "argTypes");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(body, "body");
        this.f23580g = returnType;
        this.f23581h = body;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final Object m26492q(C6186r c6186r, String str, C2676d c2676d, Object[] args) throws C6033n {
        CodedException unexpectedException;
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            return c6186r.f23580g.m37527a(c6186r.m26493o(args, c2676d));
        } catch (Throwable th) {
            if (th instanceof CodedException) {
                unexpectedException = (CodedException) th;
            } else if (th instanceof AbstractC0324a) {
                AbstractC0324a abstractC0324a = (AbstractC0324a) th;
                unexpectedException = new CodedException(abstractC0324a.mo1228a(), abstractC0324a.getMessage(), abstractC0324a.getCause());
            } else {
                unexpectedException = new UnexpectedException(th);
            }
            throw new C6033n(c6186r.m26468g(), str, unexpectedException);
        }
    }

    @Override // p370e7.AbstractC6169a
    /* JADX INFO: renamed from: a */
    public void mo26463a(C2676d appContext, JSDecoratorsBridgingObject jsObject, String moduleName) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(jsObject, "jsObject");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        jsObject.registerSyncFunction(m26468g(), m26470i(), m26471j(), (ExpectedType[]) m26466e().toArray(new ExpectedType[0]), this.f23580g.m37528b().m27605b(), m26494p(moduleName, appContext));
    }

    /* JADX INFO: renamed from: o */
    public final Object m26493o(Object[] args, C2676d c2676d) {
        Intrinsics.checkNotNullParameter(args, "args");
        return this.f23581h.invoke(AbstractC6169a.m26462c(this, args, c2676d, false, 4, null));
    }

    /* JADX INFO: renamed from: p */
    public final JNIFunctionBody m26494p(final String moduleName, final C2676d c2676d) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        return new JNIFunctionBody() { // from class: e7.q
            @Override // expo.modules.kotlin.jni.JNIFunctionBody
            public final Object invoke(Object[] objArr) {
                return C6186r.m26492q(this.f23577a, moduleName, c2676d, objArr);
            }
        };
    }
}
