package p127K6;

import android.content.Context;
import android.util.Log;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.modules.blob.BlobModule;
import com.google.android.gms.common.internal.ImagesContract;
import expo.modules.fetch.C6228b;
import expo.modules.fetch.NativeRequest;
import expo.modules.fetch.NativeRequestInit;
import expo.modules.fetch.NativeResponse;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.exception.UnexpectedException;
import expo.modules.kotlin.jni.NativeArrayBuffer;
import java.net.URL;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import kotlin.reflect.InterfaceC8075o;
import kotlin.text.Charsets;
import okhttp3.CookieJar;
import okhttp3.JavaNetCookieJar;
import okhttp3.OkHttpClient;
import p031C6.AbstractC0324a;
import p031C6.C0328e;
import p190P9.AbstractC1958P;
import p190P9.C1954N;
import p190P9.InterfaceC1956O;
import p256V3.C2646d;
import p256V3.C2648f;
import p256V3.InterfaceC2643a;
import p259V6.C2676d;
import p259V6.InterfaceC2691s;
import p307Z6.C3151c;
import p345c7.C4078a;
import p345c7.EnumC4082e;
import p357d7.C6029j;
import p370e7.C6174f;
import p370e7.C6176h;
import p370e7.C6177i;
import p370e7.C6178j;
import p370e7.C6180l;
import p370e7.C6182n;
import p370e7.C6186r;
import p370e7.C6187s;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p409h8.C6763u;
import p421i7.C6855m;
import p462l8.AbstractC8202g;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p523q7.AbstractC8761T;
import p523q7.C8760S;
import p523q7.C8762U;
import p523q7.C8770b;
import p523q7.C8772c;
import p523q7.InterfaceC8749G;
import p523q7.InterfaceC8764W;
import p535r7.AbstractC8887g;
import p535r7.AbstractC8888h;
import p535r7.C8884d;
import p597w8.AbstractC9303a;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: K6.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0010\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\t\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\t\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001e\u001a\u00020\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, m34231d2 = {"LK6/e;", "Lh7/c;", "<init>", "()V", "Lh7/e;", "e", "()Lh7/e;", "Lokhttp3/OkHttpClient;", "d", "Lkotlin/Lazy;", "z", "()Lokhttp3/OkHttpClient;", "client", "LV3/d;", "A", "()LV3/d;", "cookieHandler", "LV3/a;", "f", "B", "()LV3/a;", "cookieJarContainer", "LP9/O;", "i", "C", "()LP9/O;", "moduleCoroutineScope", "Lcom/facebook/react/bridge/ReactContext;", "D", "()Lcom/facebook/react/bridge/ReactContext;", "reactContext", "n", "a", "expo_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C1230e extends AbstractC6740c {

    /* JADX INFO: renamed from: o */
    private static final String f4039o = C1230e.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy client = AbstractC8202g.m35228a(new Function0() { // from class: K6.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C1230e.m4611w(this.f4034a);
        }
    });

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Lazy cookieHandler = AbstractC8202g.m35228a(new Function0() { // from class: K6.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C1230e.m4612x(this.f4035a);
        }
    });

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lazy cookieJarContainer = AbstractC8202g.m35228a(new Function0() { // from class: K6.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C1230e.m4613y(this.f4036a);
        }
    });

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Lazy moduleCoroutineScope = AbstractC8202g.m35228a(new Function0() { // from class: K6.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C1230e.m4600E(this.f4037a);
        }
    });

    /* JADX INFO: renamed from: K6.e$A */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class A implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            String strM4657e;
            Intrinsics.checkNotNullParameter(it, "it");
            C1239n c1239nM26693M1 = ((NativeResponse) it[0]).getResponseInit();
            return (c1239nM26693M1 == null || (strM4657e = c1239nM26693M1.m4657e()) == null) ? "" : strM4657e;
        }
    }

    /* JADX INFO: renamed from: K6.e$B */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class B implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C1239n c1239nM26693M1 = ((NativeResponse) it[0]).getResponseInit();
            return Boolean.valueOf(c1239nM26693M1 != null ? c1239nM26693M1.m4654b() : false);
        }
    }

    /* JADX INFO: renamed from: K6.e$C */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C implements Function2 {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m4617a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            ((NativeRequest) promise).m26673f1();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m4617a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: K6.e$D */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class D implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final D f4044a = new D();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(NativeRequest.class);
        }
    }

    /* JADX INFO: renamed from: K6.e$E */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class E implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            ((NativeRequest) objArr[0]).m26673f1();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: K6.e$F */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class F implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final F f4045a = new F();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(NativeRequest.class);
        }
    }

    /* JADX INFO: renamed from: K6.e$G */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class G implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final G f4046a = new G();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(URL.class);
        }
    }

    /* JADX INFO: renamed from: K6.e$H */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class H implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final H f4047a = new H();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(NativeRequestInit.class);
        }
    }

    /* JADX INFO: renamed from: K6.e$I */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class I implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final I f4048a = new I();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(byte[].class);
        }
    }

    /* JADX INFO: renamed from: K6.e$J */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class J implements Function2 {
        public J() {
        }

        /* JADX INFO: renamed from: a */
        public final void m4624a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            Object obj3 = objArr[2];
            byte[] bArr = (byte[]) objArr[3];
            NativeRequest nativeRequest = (NativeRequest) obj;
            OkHttpClient okHttpClientM4614z = C1230e.this.m4614z();
            nativeRequest.m26675k1(okHttpClientM4614z, (URL) obj2, (NativeRequestInit) obj3, bArr);
            nativeRequest.getResponse().m26698W1(CollectionsKt.m34530p(EnumC1242q.RESPONSE_RECEIVED, EnumC1242q.ERROR_RECEIVED), new C9676d(promise, nativeRequest));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m4624a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: K6.e$K */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class K implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final K f4050a = new K();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(NativeResponse.class);
        }
    }

    /* JADX INFO: renamed from: K6.e$L */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class L implements Function1 {
        public L() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            return new NativeRequest(C1230e.this.mo29572a(), (NativeResponse) objArr[0]);
        }
    }

    /* JADX INFO: renamed from: K6.e$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C9674b implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ NativeResponse f4052a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC2691s f4053b;

        C9674b(NativeResponse nativeResponse, InterfaceC2691s interfaceC2691s) {
            this.f4052a = nativeResponse;
            this.f4053b = interfaceC2691s;
        }

        /* JADX INFO: renamed from: a */
        public final void m4627a(EnumC1242q it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f4053b.resolve(new NativeArrayBuffer(this.f4052a.getSink().m4660b(true)));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m4627a((EnumC1242q) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: K6.e$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C9675c implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ NativeResponse f4054a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC2691s f4055b;

        C9675c(NativeResponse nativeResponse, InterfaceC2691s interfaceC2691s) {
            this.f4054a = nativeResponse;
            this.f4055b = interfaceC2691s;
        }

        /* JADX INFO: renamed from: a */
        public final void m4628a(EnumC1242q it) {
            Intrinsics.checkNotNullParameter(it, "it");
            byte[] bArrArray = this.f4054a.getSink().m4660b(false).array();
            Intrinsics.m34619d(bArrArray);
            this.f4055b.resolve(new String(bArrArray, Charsets.UTF_8));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m4628a((EnumC1242q) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: K6.e$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C9676d implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC2691s f4056a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ NativeRequest f4057b;

        C9676d(InterfaceC2691s interfaceC2691s, NativeRequest nativeRequest) {
            this.f4056a = interfaceC2691s;
            this.f4057b = nativeRequest;
        }

        /* JADX INFO: renamed from: a */
        public final void m4629a(EnumC1242q state) {
            CodedException c1235j;
            CodedException unexpectedException;
            Intrinsics.checkNotNullParameter(state, "state");
            if (state == EnumC1242q.RESPONSE_RECEIVED) {
                this.f4056a.mo10386b();
                return;
            }
            if (state == EnumC1242q.ERROR_RECEIVED) {
                InterfaceC2691s interfaceC2691s = this.f4056a;
                Exception excM26692L1 = this.f4057b.getResponse().getCom.google.firebase.messaging.Constants.IPC_BUNDLE_KEY_SEND_ERROR java.lang.String();
                if (excM26692L1 == null) {
                    c1235j = new C1235j();
                } else if (excM26692L1 instanceof CodedException) {
                    c1235j = (CodedException) excM26692L1;
                } else {
                    if (excM26692L1 instanceof AbstractC0324a) {
                        AbstractC0324a abstractC0324a = (AbstractC0324a) excM26692L1;
                        unexpectedException = new CodedException(abstractC0324a.mo1228a(), abstractC0324a.getMessage(), abstractC0324a.getCause());
                    } else {
                        unexpectedException = new UnexpectedException(excM26692L1);
                    }
                    c1235j = unexpectedException;
                }
                interfaceC2691s.mo10391g(c1235j);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m4629a((EnumC1242q) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: K6.e$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9677e implements Function2 {
        public C9677e() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m4630a(Object[] objArr, InterfaceC2691s promise) throws C1232g {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            byte[] bArr = (byte[]) promise;
            BlobModule blobModule = (BlobModule) C1230e.this.m4599D().getNativeModule(BlobModule.class);
            if (blobModule == null) {
                throw new C1232g();
            }
            blobModule.store(bArr);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws C1232g {
            m4630a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: K6.e$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9678f implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9678f f4059a = new C9678f();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(byte[].class);
        }
    }

    /* JADX INFO: renamed from: K6.e$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9679g implements Function1 {
        public C9679g() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C1232g {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            byte[] bArr = (byte[]) objArr[0];
            BlobModule blobModule = (BlobModule) C1230e.this.m4599D().getNativeModule(BlobModule.class);
            if (blobModule != null) {
                return blobModule.store(bArr);
            }
            throw new C1232g();
        }
    }

    /* JADX INFO: renamed from: K6.e$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9680h implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9680h f4061a = new C9680h();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(NativeResponse.class);
        }
    }

    /* JADX INFO: renamed from: K6.e$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9681i implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9681i f4062a = new C9681i();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(NativeRequest.class);
        }
    }

    /* JADX INFO: renamed from: K6.e$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9682j implements Function0 {
        public C9682j() {
        }

        /* JADX INFO: renamed from: a */
        public final void m4635a() {
            C1230e.this.m4597B().mo10228b(new JavaNetCookieJar(C1230e.this.m4596A()));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m4635a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: K6.e$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9683k implements Function0 {
        public C9683k() {
        }

        /* JADX INFO: renamed from: a */
        public final void m4636a() {
            C1230e.this.m4596A().m10235f();
            C1230e.this.m4597B().mo10227a();
            try {
                AbstractC1958P.m7656c(C1230e.this.m4598C(), new C0328e(null, 1, null));
            } catch (IllegalStateException unused) {
                Log.e(C1230e.f4039o, "The scope does not have a job in it");
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m4636a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: K6.e$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9684l implements Function2 {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m4637a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            ((NativeResponse) promise).m26697V1();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m4637a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: K6.e$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class m implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final m f4065a = new m();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(NativeResponse.class);
        }
    }

    /* JADX INFO: renamed from: K6.e$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class n implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            return ((NativeResponse) objArr[0]).m26697V1();
        }
    }

    /* JADX INFO: renamed from: K6.e$o */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class o implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final o f4066a = new o();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(NativeResponse.class);
        }
    }

    /* JADX INFO: renamed from: K6.e$p */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class p implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final p f4067a = new p();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: K6.e$q */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class q implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            ((NativeResponse) obj).m26689H1();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: K6.e$r */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class r implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final r f4068a = new r();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(NativeResponse.class);
        }
    }

    /* JADX INFO: renamed from: K6.e$s */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class s implements Function2 {
        /* JADX INFO: renamed from: a */
        public final void m4644a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            NativeResponse nativeResponse = (NativeResponse) objArr[0];
            nativeResponse.m26698W1(CollectionsKt.m34519e(EnumC1242q.BODY_COMPLETED), new C9674b(nativeResponse, promise));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m4644a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: K6.e$t */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class t implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final t f4069a = new t();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(NativeResponse.class);
        }
    }

    /* JADX INFO: renamed from: K6.e$u */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class u implements Function2 {
        /* JADX INFO: renamed from: a */
        public final void m4646a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            NativeResponse nativeResponse = (NativeResponse) objArr[0];
            nativeResponse.m26698W1(CollectionsKt.m34519e(EnumC1242q.BODY_COMPLETED), new C9675c(nativeResponse, promise));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m4646a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: K6.e$v */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class v implements Function1 {
        public v() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new NativeResponse(C1230e.this.mo29572a(), C1230e.this.m4598C());
        }
    }

    /* JADX INFO: renamed from: K6.e$w */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class w implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.valueOf(((NativeResponse) it[0]).m26691K1());
        }
    }

    /* JADX INFO: renamed from: K6.e$x */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class x implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            List listM4653a;
            Intrinsics.checkNotNullParameter(it, "it");
            C1239n c1239nM26693M1 = ((NativeResponse) it[0]).getResponseInit();
            return (c1239nM26693M1 == null || (listM4653a = c1239nM26693M1.m4653a()) == null) ? CollectionsKt.m34527m() : listM4653a;
        }
    }

    /* JADX INFO: renamed from: K6.e$y */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class y implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C1239n c1239nM26693M1 = ((NativeResponse) it[0]).getResponseInit();
            return Integer.valueOf(c1239nM26693M1 != null ? c1239nM26693M1.m4655c() : -1);
        }
    }

    /* JADX INFO: renamed from: K6.e$z */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class z implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            String strM4656d;
            Intrinsics.checkNotNullParameter(it, "it");
            C1239n c1239nM26693M1 = ((NativeResponse) it[0]).getResponseInit();
            return (c1239nM26693M1 == null || (strM4656d = c1239nM26693M1.m4656d()) == null) ? "" : strM4656d;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public final C2646d m4596A() {
        return (C2646d) this.cookieHandler.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public final InterfaceC2643a m4597B() {
        return (InterfaceC2643a) this.cookieJarContainer.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public final InterfaceC1956O m4598C() {
        return (InterfaceC1956O) this.moduleCoroutineScope.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public final ReactContext m4599D() throws C6029j {
        Context contextM10378z = mo29572a().m10378z();
        ReactContext reactContext = contextM10378z instanceof ReactContext ? (ReactContext) contextM10378z : null;
        if (reactContext != null) {
            return reactContext;
        }
        throw new C6029j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static final InterfaceC1956O m4600E(C1230e c1230e) {
        return AbstractC1958P.m7654a(c1230e.mo29572a().m10375w().getCoroutineContext().plus(new C1954N("expo.modules.fetch.CoroutineScope")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final OkHttpClient m4611w(C1230e c1230e) {
        return C2648f.m10250b(c1230e.m4599D()).newBuilder().addInterceptor(new C6228b(c1230e.m4599D())).addInterceptor(C1243r.f4092a).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final C2646d m4612x(C1230e c1230e) {
        return new C2646d(c1230e.m4599D());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final InterfaceC2643a m4613y(C1230e c1230e) {
        CookieJar cookieJar = c1230e.m4614z().cookieJar();
        Intrinsics.m34620e(cookieJar, "null cannot be cast to non-null type com.facebook.react.modules.network.CookieJarContainer");
        return (InterfaceC2643a) cookieJar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public final OkHttpClient m4614z() {
        return (OkHttpClient) this.client.getValue();
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        Object objM35233b;
        C6187s c6182n;
        Object c6174f;
        Object objM35233b2;
        C8770b c8770b;
        C3151c c3151c;
        Object objM35233b3;
        Object c6187s;
        Object objM35233b4;
        C8770b c8770b2;
        Object objM35233b5;
        C6187s c6182n2;
        Object objM35233b6;
        Object objM35233b7;
        Class cls;
        Object objM35233b8;
        C8770b c8770b3;
        Object objM35233b9;
        Object objM35233b10;
        C8770b c8770b4;
        Class cls2;
        Object objM35233b11;
        C8770b c8770b5;
        Class cls3;
        Object objM35233b12;
        C8770b c8770b6;
        Class cls4;
        Object objM35233b13;
        Object obj;
        Object objM35233b14;
        C6187s c6182n3;
        Object c6174f2;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("ExpoFetchModule");
            Map mapM29566v = c6741d.m29566v();
            EnumC4082e enumC4082e = EnumC4082e.MODULE_CREATE;
            mapM29566v.put(enumC4082e, new C4078a(enumC4082e, new C9682j()));
            boolean zM34617b = Intrinsics.m34617b(byte[].class, InterfaceC2691s.class);
            Class cls5 = Float.TYPE;
            Class cls6 = Double.TYPE;
            Class cls7 = Boolean.TYPE;
            Class cls8 = Integer.TYPE;
            if (zM34617b) {
                c6174f = new C6174f("unstable_createBlobData", new C8770b[0], new C9677e());
            } else {
                InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
                C8770b c8770b7 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(byte[].class), Boolean.FALSE));
                if (c8770b7 == null) {
                    try {
                        C8208m.a aVar = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(byte[].class, false, null)), C9678f.f4059a));
                    } catch (Throwable th) {
                        C8208m.a aVar2 = C8208m.f31136b;
                        objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                    if (C8208m.m35237f(objM35233b)) {
                        objM35233b = null;
                    }
                    C8884d c8884dM38013c = (C8884d) objM35233b;
                    if (c8884dM38013c == null) {
                        c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34609l(byte[].class));
                    }
                    c8770b7 = new C8770b(c8884dM38013c, interfaceC8764WM29952m);
                }
                C8770b[] c8770bArr = {c8770b7};
                C9679g c9679g = new C9679g();
                if (Intrinsics.m34617b(String.class, cls8)) {
                    c6182n = new C6180l("unstable_createBlobData", c8770bArr, c9679g);
                } else if (Intrinsics.m34617b(String.class, cls7)) {
                    c6182n = new C6176h("unstable_createBlobData", c8770bArr, c9679g);
                } else if (Intrinsics.m34617b(String.class, cls6)) {
                    c6182n = new C6177i("unstable_createBlobData", c8770bArr, c9679g);
                } else if (Intrinsics.m34617b(String.class, cls5)) {
                    c6182n = new C6178j("unstable_createBlobData", c8770bArr, c9679g);
                } else {
                    c6182n = Intrinsics.m34617b(String.class, String.class) ? new C6182n("unstable_createBlobData", c8770bArr, c9679g) : new C6187s("unstable_createBlobData", c8770bArr, c9679g);
                }
                c6174f = c6182n;
            }
            c6741d.m29950k().put("unstable_createBlobData", c6174f);
            Map mapM29566v2 = c6741d.m29566v();
            EnumC4082e enumC4082e2 = EnumC4082e.MODULE_DESTROY;
            mapM29566v2.put(enumC4082e2, new C4078a(enumC4082e2, new C9683k()));
            InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(NativeResponse.class);
            AbstractC6740c abstractC6740cM29567w = c6741d.m29567w();
            if (abstractC6740cM29567w == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            C2676d c2676dMo29572a = abstractC6740cM29567w.mo29572a();
            String simpleName = AbstractC9303a.m39842b(interfaceC8064dM34599b).getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            C8770b c8770b8 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(NativeResponse.class), Boolean.FALSE));
            if (c8770b8 != null) {
                c8770b = c8770b8;
            } else {
                try {
                    C8208m.a aVar3 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(NativeResponse.class, false, null)), C9680h.f4061a));
                } catch (Throwable th2) {
                    C8208m.a aVar4 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(AbstractC8209n.m35241a(th2));
                }
                if (C8208m.m35237f(objM35233b2)) {
                    objM35233b2 = null;
                }
                C8884d c8884dM38013c2 = (C8884d) objM35233b2;
                if (c8884dM38013c2 == null) {
                    c8884dM38013c2 = AbstractC8887g.m38013c(C8010F.m34609l(NativeResponse.class));
                }
                c8770b = new C8770b(c8884dM38013c2, null);
            }
            C3151c c3151c2 = new C3151c(c2676dMo29572a, simpleName, interfaceC8064dM34599b, c8770b, c6741d.m29952m());
            C8770b[] c8770bArr2 = new C8770b[0];
            C8762U c8762u = C8762U.f32813a;
            C8760S c8760s = (C8760S) c8762u.m37531a().get(Object.class);
            if (c8760s == null) {
                InterfaceC8749G interfaceC8749GM37529a = AbstractC8761T.m37529a(Object.class);
                if (interfaceC8749GM37529a == null) {
                    interfaceC8749GM37529a = AbstractC8761T.m37530b(Object.class, null);
                }
                C8760S c8760s2 = new C8760S(interfaceC8749GM37529a);
                c8762u.m37531a().put(Object.class, c8760s2);
                c8760s = c8760s2;
            }
            c3151c2.m12258z(new C6186r("constructor", c8770bArr2, c8760s, new v()));
            if (Intrinsics.m34617b(NativeResponse.class, InterfaceC2691s.class)) {
                c3151c = c3151c2;
                c6187s = new C6174f("startStreaming", new C8770b[0], new C9684l());
            } else {
                c3151c = c3151c2;
                InterfaceC8764W interfaceC8764WM29952m2 = c3151c.m29952m();
                C8770b c8770b9 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(NativeResponse.class), Boolean.FALSE));
                if (c8770b9 == null) {
                    try {
                        C8208m.a aVar5 = C8208m.f31136b;
                        objM35233b3 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(NativeResponse.class, false, null)), m.f4065a));
                    } catch (Throwable th3) {
                        C8208m.a aVar6 = C8208m.f31136b;
                        objM35233b3 = C8208m.m35233b(AbstractC8209n.m35241a(th3));
                    }
                    if (C8208m.m35237f(objM35233b3)) {
                        objM35233b3 = null;
                    }
                    C8884d c8884dM38013c3 = (C8884d) objM35233b3;
                    if (c8884dM38013c3 == null) {
                        c8884dM38013c3 = AbstractC8887g.m38013c(C8010F.m34609l(NativeResponse.class));
                    }
                    c8770b9 = new C8770b(c8884dM38013c3, interfaceC8764WM29952m2);
                }
                c6187s = new C6187s("startStreaming", new C8770b[]{c8770b9}, new n());
            }
            c3151c.m29950k().put("startStreaming", c6187s);
            InterfaceC8764W interfaceC8764WM29952m3 = c3151c.m29952m();
            C8770b c8770b10 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(NativeResponse.class), Boolean.FALSE));
            if (c8770b10 != null) {
                c8770b2 = c8770b10;
            } else {
                try {
                    C8208m.a aVar7 = C8208m.f31136b;
                    objM35233b4 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(NativeResponse.class, false, null)), o.f4066a));
                } catch (Throwable th4) {
                    C8208m.a aVar8 = C8208m.f31136b;
                    objM35233b4 = C8208m.m35233b(AbstractC8209n.m35241a(th4));
                }
                if (C8208m.m35237f(objM35233b4)) {
                    objM35233b4 = null;
                }
                C8884d c8884dM38013c4 = (C8884d) objM35233b4;
                if (c8884dM38013c4 == null) {
                    c8884dM38013c4 = AbstractC8887g.m38013c(C8010F.m34609l(NativeResponse.class));
                }
                c8770b2 = new C8770b(c8884dM38013c4, interfaceC8764WM29952m3);
            }
            C8770b c8770b11 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b11 == null) {
                try {
                    C8208m.a aVar9 = C8208m.f31136b;
                    objM35233b5 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), p.f4067a));
                } catch (Throwable th5) {
                    C8208m.a aVar10 = C8208m.f31136b;
                    objM35233b5 = C8208m.m35233b(AbstractC8209n.m35241a(th5));
                }
                if (C8208m.m35237f(objM35233b5)) {
                    objM35233b5 = null;
                }
                C8884d c8884dM38013c5 = (C8884d) objM35233b5;
                if (c8884dM38013c5 == null) {
                    c8884dM38013c5 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b11 = new C8770b(c8884dM38013c5, interfaceC8764WM29952m3);
            }
            C8770b[] c8770bArr3 = {c8770b2, c8770b11};
            q qVar = new q();
            if (Intrinsics.m34617b(Unit.class, cls8)) {
                c6182n2 = new C6180l("cancelStreaming", c8770bArr3, qVar);
            } else if (Intrinsics.m34617b(Unit.class, cls7)) {
                c6182n2 = new C6176h("cancelStreaming", c8770bArr3, qVar);
            } else if (Intrinsics.m34617b(Unit.class, cls6)) {
                c6182n2 = new C6177i("cancelStreaming", c8770bArr3, qVar);
            } else if (Intrinsics.m34617b(Unit.class, cls5)) {
                c6182n2 = new C6178j("cancelStreaming", c8770bArr3, qVar);
            } else {
                c6182n2 = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("cancelStreaming", c8770bArr3, qVar) : new C6187s("cancelStreaming", c8770bArr3, qVar);
            }
            c3151c.m29950k().put("cancelStreaming", c6182n2);
            C6855m c6855m = new C6855m(c3151c.m12255w().m37552g(), "bodyUsed");
            C8770b[] c8770bArr4 = {new C8770b(c6855m.m29977d(), null, 2, false ? 1 : 0)};
            C8762U c8762u2 = C8762U.f32813a;
            C8760S c8760s3 = (C8760S) c8762u2.m37531a().get(Boolean.class);
            if (c8760s3 != null) {
                c8762u2 = c8762u2;
            } else {
                InterfaceC8749G interfaceC8749GM37529a2 = AbstractC8761T.m37529a(Boolean.class);
                if (interfaceC8749GM37529a2 == null) {
                    interfaceC8749GM37529a2 = AbstractC8761T.m37530b(Boolean.class, null);
                }
                C8760S c8760s4 = new C8760S(interfaceC8749GM37529a2);
                c8762u2.m37531a().put(Boolean.class, c8760s4);
                c8760s3 = c8760s4;
            }
            C6186r c6186r = new C6186r("get", c8770bArr4, c8760s3, new w());
            c6186r.m26473l(c6855m.m29977d());
            c6186r.m26472k(true);
            c6855m.m29975b(c6186r);
            c3151c.m29954o().put("bodyUsed", c6855m);
            C6855m c6855m2 = new C6855m(c3151c.m12255w().m37552g(), "_rawHeaders");
            C8770b[] c8770bArr5 = {new C8770b(c6855m2.m29977d(), null, 2, false ? 1 : 0)};
            C8760S c8760s5 = (C8760S) c8762u2.m37531a().get(List.class);
            if (c8760s5 == null) {
                InterfaceC8749G interfaceC8749GM37529a3 = AbstractC8761T.m37529a(List.class);
                if (interfaceC8749GM37529a3 == null) {
                    interfaceC8749GM37529a3 = AbstractC8761T.m37530b(List.class, null);
                }
                C8760S c8760s6 = new C8760S(interfaceC8749GM37529a3);
                c8762u2.m37531a().put(List.class, c8760s6);
                c8760s5 = c8760s6;
            }
            C6186r c6186r2 = new C6186r("get", c8770bArr5, c8760s5, new x());
            c6186r2.m26473l(c6855m2.m29977d());
            c6186r2.m26472k(true);
            c6855m2.m29975b(c6186r2);
            c3151c.m29954o().put("_rawHeaders", c6855m2);
            C6855m c6855m3 = new C6855m(c3151c.m12255w().m37552g(), "status");
            C8770b[] c8770bArr6 = {new C8770b(c6855m3.m29977d(), null, 2, false ? 1 : 0)};
            C8760S c8760s7 = (C8760S) c8762u2.m37531a().get(Integer.class);
            if (c8760s7 == null) {
                InterfaceC8749G interfaceC8749GM37529a4 = AbstractC8761T.m37529a(Integer.class);
                if (interfaceC8749GM37529a4 == null) {
                    interfaceC8749GM37529a4 = AbstractC8761T.m37530b(Integer.class, null);
                }
                C8760S c8760s8 = new C8760S(interfaceC8749GM37529a4);
                c8762u2.m37531a().put(Integer.class, c8760s8);
                c8760s7 = c8760s8;
            }
            C6186r c6186r3 = new C6186r("get", c8770bArr6, c8760s7, new y());
            c6186r3.m26473l(c6855m3.m29977d());
            c6186r3.m26472k(true);
            c6855m3.m29975b(c6186r3);
            c3151c.m29954o().put("status", c6855m3);
            C6855m c6855m4 = new C6855m(c3151c.m12255w().m37552g(), "statusText");
            C8770b[] c8770bArr7 = {new C8770b(c6855m4.m29977d(), null, 2, false ? 1 : 0)};
            C8760S c8760s9 = (C8760S) c8762u2.m37531a().get(String.class);
            if (c8760s9 == null) {
                InterfaceC8749G interfaceC8749GM37529a5 = AbstractC8761T.m37529a(String.class);
                if (interfaceC8749GM37529a5 == null) {
                    interfaceC8749GM37529a5 = AbstractC8761T.m37530b(String.class, null);
                }
                C8760S c8760s10 = new C8760S(interfaceC8749GM37529a5);
                c8762u2.m37531a().put(String.class, c8760s10);
                c8760s9 = c8760s10;
            }
            C6186r c6186r4 = new C6186r("get", c8770bArr7, c8760s9, new z());
            c6186r4.m26473l(c6855m4.m29977d());
            c6186r4.m26472k(true);
            c6855m4.m29975b(c6186r4);
            c3151c.m29954o().put("statusText", c6855m4);
            C6855m c6855m5 = new C6855m(c3151c.m12255w().m37552g(), ImagesContract.URL);
            C8770b[] c8770bArr8 = {new C8770b(c6855m5.m29977d(), null, 2, false ? 1 : 0)};
            C8760S c8760s11 = (C8760S) c8762u2.m37531a().get(String.class);
            if (c8760s11 == null) {
                InterfaceC8749G interfaceC8749GM37529a6 = AbstractC8761T.m37529a(String.class);
                if (interfaceC8749GM37529a6 == null) {
                    interfaceC8749GM37529a6 = AbstractC8761T.m37530b(String.class, null);
                }
                C8760S c8760s12 = new C8760S(interfaceC8749GM37529a6);
                c8762u2.m37531a().put(String.class, c8760s12);
                c8760s11 = c8760s12;
            }
            C6186r c6186r5 = new C6186r("get", c8770bArr8, c8760s11, new A());
            c6186r5.m26473l(c6855m5.m29977d());
            c6186r5.m26472k(true);
            c6855m5.m29975b(c6186r5);
            c3151c.m29954o().put(ImagesContract.URL, c6855m5);
            C6855m c6855m6 = new C6855m(c3151c.m12255w().m37552g(), "redirected");
            C8770b[] c8770bArr9 = {new C8770b(c6855m6.m29977d(), null, 2, false ? 1 : 0)};
            C8760S c8760s13 = (C8760S) c8762u2.m37531a().get(Boolean.class);
            if (c8760s13 == null) {
                InterfaceC8749G interfaceC8749GM37529a7 = AbstractC8761T.m37529a(Boolean.class);
                if (interfaceC8749GM37529a7 == null) {
                    interfaceC8749GM37529a7 = AbstractC8761T.m37530b(Boolean.class, null);
                }
                C8760S c8760s14 = new C8760S(interfaceC8749GM37529a7);
                c8762u2.m37531a().put(Boolean.class, c8760s14);
                c8760s13 = c8760s14;
            }
            C6186r c6186r6 = new C6186r("get", c8770bArr9, c8760s13, new B());
            c6186r6.m26473l(c6855m6.m29977d());
            c6186r6.m26472k(true);
            c6855m6.m29975b(c6186r6);
            c3151c.m29954o().put("redirected", c6855m6);
            InterfaceC8764W interfaceC8764WM29952m4 = c3151c.m29952m();
            C8770b c8770b12 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(NativeResponse.class), Boolean.FALSE));
            if (c8770b12 == null) {
                try {
                    C8208m.a aVar11 = C8208m.f31136b;
                    objM35233b6 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(NativeResponse.class, false, null)), r.f4068a));
                } catch (Throwable th6) {
                    C8208m.a aVar12 = C8208m.f31136b;
                    objM35233b6 = C8208m.m35233b(AbstractC8209n.m35241a(th6));
                }
                if (C8208m.m35237f(objM35233b6)) {
                    objM35233b6 = null;
                }
                C8884d c8884dM38013c6 = (C8884d) objM35233b6;
                if (c8884dM38013c6 == null) {
                    c8884dM38013c6 = AbstractC8887g.m38013c(C8010F.m34609l(NativeResponse.class));
                }
                c8770b12 = new C8770b(c8884dM38013c6, interfaceC8764WM29952m4);
            }
            c3151c.m29950k().put("arrayBuffer", new C6174f("arrayBuffer", new C8770b[]{c8770b12}, new s()));
            InterfaceC8764W interfaceC8764WM29952m5 = c3151c.m29952m();
            C8770b c8770b13 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(NativeResponse.class), Boolean.FALSE));
            if (c8770b13 == null) {
                try {
                    C8208m.a aVar13 = C8208m.f31136b;
                    objM35233b7 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(NativeResponse.class, false, null)), t.f4069a));
                } catch (Throwable th7) {
                    C8208m.a aVar14 = C8208m.f31136b;
                    objM35233b7 = C8208m.m35233b(AbstractC8209n.m35241a(th7));
                }
                if (C8208m.m35237f(objM35233b7)) {
                    objM35233b7 = null;
                }
                C8884d c8884dM38013c7 = (C8884d) objM35233b7;
                if (c8884dM38013c7 == null) {
                    c8884dM38013c7 = AbstractC8887g.m38013c(C8010F.m34609l(NativeResponse.class));
                }
                c8770b13 = new C8770b(c8884dM38013c7, interfaceC8764WM29952m5);
            }
            c3151c.m29950k().put("text", new C6174f("text", new C8770b[]{c8770b13}, new u()));
            c6741d.m29565u().add(c3151c.m12254t());
            InterfaceC8064d interfaceC8064dM34599b2 = C8010F.m34599b(NativeRequest.class);
            AbstractC6740c abstractC6740cM29567w2 = c6741d.m29567w();
            if (abstractC6740cM29567w2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            C2676d c2676dMo29572a2 = abstractC6740cM29567w2.mo29572a();
            String simpleName2 = AbstractC9303a.m39842b(interfaceC8064dM34599b2).getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
            C8770b c8770b14 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(NativeRequest.class), Boolean.FALSE));
            if (c8770b14 != null) {
                c8770b3 = c8770b14;
                cls = NativeRequest.class;
            } else {
                try {
                    C8208m.a aVar15 = C8208m.f31136b;
                    cls = NativeRequest.class;
                    try {
                        objM35233b8 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls, false, null)), C9681i.f4062a));
                    } catch (Throwable th8) {
                        th = th8;
                        C8208m.a aVar16 = C8208m.f31136b;
                        objM35233b8 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th9) {
                    th = th9;
                    cls = NativeRequest.class;
                }
                if (C8208m.m35237f(objM35233b8)) {
                    objM35233b8 = null;
                }
                C8884d c8884dM38013c8 = (C8884d) objM35233b8;
                if (c8884dM38013c8 == null) {
                    c8884dM38013c8 = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                }
                c8770b3 = new C8770b(c8884dM38013c8, null);
            }
            C3151c c3151c3 = new C3151c(c2676dMo29572a2, simpleName2, interfaceC8064dM34599b2, c8770b3, c6741d.m29952m());
            InterfaceC8764W interfaceC8764WM29952m6 = c3151c3.m29952m();
            C8770b c8770b15 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(NativeResponse.class), Boolean.FALSE));
            if (c8770b15 == null) {
                try {
                    C8208m.a aVar17 = C8208m.f31136b;
                    objM35233b9 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(NativeResponse.class, false, null)), K.f4050a));
                } catch (Throwable th10) {
                    C8208m.a aVar18 = C8208m.f31136b;
                    objM35233b9 = C8208m.m35233b(AbstractC8209n.m35241a(th10));
                }
                if (C8208m.m35237f(objM35233b9)) {
                    objM35233b9 = null;
                }
                C8884d c8884dM38013c9 = (C8884d) objM35233b9;
                if (c8884dM38013c9 == null) {
                    c8884dM38013c9 = AbstractC8887g.m38013c(C8010F.m34609l(NativeResponse.class));
                }
                c8770b15 = new C8770b(c8884dM38013c9, interfaceC8764WM29952m6);
            }
            C8770b[] c8770bArr10 = {c8770b15};
            C8762U c8762u3 = C8762U.f32813a;
            C8760S c8760s15 = (C8760S) c8762u3.m37531a().get(Object.class);
            if (c8760s15 == null) {
                InterfaceC8749G interfaceC8749GM37529a8 = AbstractC8761T.m37529a(Object.class);
                if (interfaceC8749GM37529a8 == null) {
                    interfaceC8749GM37529a8 = AbstractC8761T.m37530b(Object.class, null);
                }
                C8760S c8760s16 = new C8760S(interfaceC8749GM37529a8);
                c8762u3.m37531a().put(Object.class, c8760s16);
                c8760s15 = c8760s16;
            }
            c3151c3.m12258z(new C6186r("constructor", c8770bArr10, c8760s15, new L()));
            InterfaceC8764W interfaceC8764WM29952m7 = c3151c3.m29952m();
            C8770b c8770b16 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls), Boolean.FALSE));
            if (c8770b16 != null) {
                c8770b4 = c8770b16;
            } else {
                try {
                    C8208m.a aVar19 = C8208m.f31136b;
                    objM35233b10 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls, false, null)), F.f4045a));
                } catch (Throwable th11) {
                    C8208m.a aVar20 = C8208m.f31136b;
                    objM35233b10 = C8208m.m35233b(AbstractC8209n.m35241a(th11));
                }
                if (C8208m.m35237f(objM35233b10)) {
                    objM35233b10 = null;
                }
                C8884d c8884dM38013c10 = (C8884d) objM35233b10;
                if (c8884dM38013c10 == null) {
                    c8884dM38013c10 = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                }
                c8770b4 = new C8770b(c8884dM38013c10, interfaceC8764WM29952m7);
            }
            C8770b c8770b17 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(URL.class), Boolean.FALSE));
            if (c8770b17 != null) {
                c8770b5 = c8770b17;
            } else {
                try {
                    C8208m.a aVar21 = C8208m.f31136b;
                    cls2 = URL.class;
                    try {
                        objM35233b11 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls2, false, null)), G.f4046a));
                    } catch (Throwable th12) {
                        th = th12;
                        C8208m.a aVar22 = C8208m.f31136b;
                        objM35233b11 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th13) {
                    th = th13;
                    cls2 = URL.class;
                }
                if (C8208m.m35237f(objM35233b11)) {
                    objM35233b11 = null;
                }
                C8884d c8884dM38013c11 = (C8884d) objM35233b11;
                if (c8884dM38013c11 == null) {
                    c8884dM38013c11 = AbstractC8887g.m38013c(C8010F.m34609l(cls2));
                }
                c8770b5 = new C8770b(c8884dM38013c11, interfaceC8764WM29952m7);
            }
            C8770b c8770b18 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(NativeRequestInit.class), Boolean.FALSE));
            if (c8770b18 != null) {
                c8770b6 = c8770b18;
            } else {
                try {
                    C8208m.a aVar23 = C8208m.f31136b;
                    cls3 = NativeRequestInit.class;
                    try {
                        objM35233b12 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls3, false, NativeRequestInit.C6221a.f23710b)), H.f4047a));
                    } catch (Throwable th14) {
                        th = th14;
                        C8208m.a aVar24 = C8208m.f31136b;
                        objM35233b12 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th15) {
                    th = th15;
                    cls3 = NativeRequestInit.class;
                }
                if (C8208m.m35237f(objM35233b12)) {
                    objM35233b12 = null;
                }
                C8884d c8884dM38013c12 = (C8884d) objM35233b12;
                if (c8884dM38013c12 == null) {
                    c8884dM38013c12 = AbstractC8887g.m38013c(C8010F.m34609l(cls3));
                }
                c8770b6 = new C8770b(c8884dM38013c12, interfaceC8764WM29952m7);
            }
            C8770b c8770b19 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(byte[].class), Boolean.TRUE));
            if (c8770b19 == null) {
                try {
                    C8208m.a aVar25 = C8208m.f31136b;
                    cls4 = byte[].class;
                    try {
                        objM35233b13 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls4, true, null)), I.f4048a));
                    } catch (Throwable th16) {
                        th = th16;
                        C8208m.a aVar26 = C8208m.f31136b;
                        objM35233b13 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th17) {
                    th = th17;
                    cls4 = byte[].class;
                }
                if (C8208m.m35237f(objM35233b13)) {
                    objM35233b13 = null;
                }
                C8884d c8884dM38013c13 = (C8884d) objM35233b13;
                if (c8884dM38013c13 == null) {
                    c8884dM38013c13 = AbstractC8887g.m38013c(C8010F.m34602e(cls4));
                }
                c8770b19 = new C8770b(c8884dM38013c13, interfaceC8764WM29952m7);
            }
            c3151c3.m29950k().put("start", new C6174f("start", new C8770b[]{c8770b4, c8770b5, c8770b6, c8770b19}, new J()));
            if (Intrinsics.m34617b(cls, InterfaceC2691s.class)) {
                c6174f2 = new C6174f("cancel", new C8770b[0], new C());
            } else {
                InterfaceC8764W interfaceC8764WM29952m8 = c3151c3.m29952m();
                C8770b c8770b20 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls), Boolean.FALSE));
                if (c8770b20 == null) {
                    try {
                        C8208m.a aVar27 = C8208m.f31136b;
                        obj = null;
                        try {
                            objM35233b14 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls, false, null)), D.f4044a));
                        } catch (Throwable th18) {
                            th = th18;
                            C8208m.a aVar28 = C8208m.f31136b;
                            objM35233b14 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                        }
                    } catch (Throwable th19) {
                        th = th19;
                        obj = null;
                    }
                    C8884d c8884dM38013c14 = (C8884d) (C8208m.m35237f(objM35233b14) ? obj : objM35233b14);
                    if (c8884dM38013c14 == null) {
                        c8884dM38013c14 = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                    }
                    c8770b20 = new C8770b(c8884dM38013c14, interfaceC8764WM29952m8);
                }
                C8770b[] c8770bArr11 = {c8770b20};
                E e10 = new E();
                if (Intrinsics.m34617b(Unit.class, cls8)) {
                    c6182n3 = new C6180l("cancel", c8770bArr11, e10);
                } else if (Intrinsics.m34617b(Unit.class, cls7)) {
                    c6182n3 = new C6176h("cancel", c8770bArr11, e10);
                } else if (Intrinsics.m34617b(Unit.class, cls6)) {
                    c6182n3 = new C6177i("cancel", c8770bArr11, e10);
                } else if (Intrinsics.m34617b(Unit.class, cls5)) {
                    c6182n3 = new C6178j("cancel", c8770bArr11, e10);
                } else {
                    c6182n3 = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("cancel", c8770bArr11, e10) : new C6187s("cancel", c8770bArr11, e10);
                }
                c6174f2 = c6182n3;
            }
            c3151c3.m29950k().put("cancel", c6174f2);
            c6741d.m29565u().add(c3151c3.m12254t());
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th20) {
            AbstractC9476a.m40300d();
            throw th20;
        }
    }
}
