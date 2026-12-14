package p320a7;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReadableArray;
import expo.modules.adapters.react.NativeModulesProxy;
import expo.modules.kotlin.exception.UnexpectedException;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8075o;
import p259V6.AbstractC2692t;
import p259V6.InterfaceC2691s;
import p370e7.C6174f;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p409h8.C6763u;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p523q7.C8770b;
import p523q7.C8772c;
import p523q7.InterfaceC8764W;
import p535r7.AbstractC8887g;
import p535r7.AbstractC8888h;
import p535r7.C8884d;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: a7.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34231d2 = {"La7/d;", "Lh7/c;", "<init>", "()V", "Lh7/e;", "e", "()Lh7/e;", "expo-modules-core_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C3229d extends AbstractC6740c {

    /* JADX INFO: renamed from: a7.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a implements Function0 {
        a() {
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map invoke() {
            NativeModulesProxy nativeModulesProxy;
            Map<String, Object> constants;
            WeakReference weakReferenceM10373u = C3229d.this.mo29572a().m10373u();
            return (weakReferenceM10373u == null || (nativeModulesProxy = (NativeModulesProxy) weakReferenceM10373u.get()) == null || (constants = nativeModulesProxy.getConstants()) == null) ? AbstractC7944L.m34333i() : constants;
        }
    }

    /* JADX INFO: renamed from: a7.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final b f11500a = new b();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: a7.d$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final c f11501a = new c();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: a7.d$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final d f11502a = new d();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(ReadableArray.class);
        }
    }

    /* JADX INFO: renamed from: a7.d$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements Function2 {
        public e() {
        }

        /* JADX INFO: renamed from: a */
        public final void m12550a(Object[] objArr, InterfaceC2691s promise) throws UnexpectedException {
            NativeModulesProxy nativeModulesProxy;
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            ReadableArray readableArray = (ReadableArray) objArr[2];
            String str = (String) obj2;
            String str2 = (String) obj;
            Promise promiseM10448a = AbstractC2692t.m10448a(promise);
            WeakReference weakReferenceM10373u = C3229d.this.mo29572a().m10373u();
            if (weakReferenceM10373u == null || (nativeModulesProxy = (NativeModulesProxy) weakReferenceM10373u.get()) == null) {
                throw new UnexpectedException("The legacy modules proxy holder has been lost");
            }
            nativeModulesProxy.callMethod(str2, str, readableArray, promiseM10448a);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws UnexpectedException {
            m12550a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        Object objM35233b;
        Object objM35233b2;
        Object objM35233b3;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("NativeModulesProxy");
            c6741d.m29943c(new a());
            InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
            C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            Object obj = null;
            if (c8770b == null) {
                try {
                    C8208m.a aVar = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), b.f11500a));
                } catch (Throwable th) {
                    C8208m.a aVar2 = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                }
                if (C8208m.m35237f(objM35233b)) {
                    objM35233b = null;
                }
                C8884d c8884dM38013c = (C8884d) objM35233b;
                if (c8884dM38013c == null) {
                    c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b = new C8770b(c8884dM38013c, interfaceC8764WM29952m);
            }
            C8770b c8770b2 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b2 == null) {
                try {
                    C8208m.a aVar3 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), c.f11501a));
                } catch (Throwable th2) {
                    C8208m.a aVar4 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(AbstractC8209n.m35241a(th2));
                }
                if (C8208m.m35237f(objM35233b2)) {
                    objM35233b2 = null;
                }
                C8884d c8884dM38013c2 = (C8884d) objM35233b2;
                if (c8884dM38013c2 == null) {
                    c8884dM38013c2 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b2 = new C8770b(c8884dM38013c2, interfaceC8764WM29952m);
            }
            C8770b c8770b3 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(ReadableArray.class), Boolean.FALSE));
            if (c8770b3 == null) {
                try {
                    C8208m.a aVar5 = C8208m.f31136b;
                    objM35233b3 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(ReadableArray.class, false, null)), d.f11502a));
                } catch (Throwable th3) {
                    C8208m.a aVar6 = C8208m.f31136b;
                    objM35233b3 = C8208m.m35233b(AbstractC8209n.m35241a(th3));
                }
                if (!C8208m.m35237f(objM35233b3)) {
                    obj = objM35233b3;
                }
                C8884d c8884dM38013c3 = (C8884d) obj;
                if (c8884dM38013c3 == null) {
                    c8884dM38013c3 = AbstractC8887g.m38013c(C8010F.m34609l(ReadableArray.class));
                }
                c8770b3 = new C8770b(c8884dM38013c3, interfaceC8764WM29952m);
            }
            c6741d.m29950k().put("callMethod", new C6174f("callMethod", new C8770b[]{c8770b, c8770b2, c8770b3}, new e()));
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th4) {
            AbstractC9476a.m40300d();
            throw th4;
        }
    }
}
