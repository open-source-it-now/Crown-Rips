package p621y6;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import expo.modules.kotlin.services.FilePermissionService;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.AbstractC7967j;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8075o;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import p190P9.AbstractC2007k;
import p190P9.InterfaceC1956O;
import p190P9.InterfaceC1971W;
import p259V6.C2676d;
import p357d7.C6024e;
import p370e7.C6170b;
import p370e7.C6184p;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p409h8.C6763u;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p523q7.C8770b;
import p523q7.C8772c;
import p523q7.InterfaceC8764W;
import p535r7.AbstractC8887g;
import p535r7.AbstractC8888h;
import p535r7.C8884d;
import p573u8.AbstractC9147b;
import p573u8.AbstractC9148c;
import p610x8.InterfaceC9350n;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: y6.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ(\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0014\u0010\u0011\u001a\u00020\u0010*\u00020\u0004H\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\u0014*\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m34231d2 = {"Ly6/b;", "Lh7/c;", "<init>", "()V", "Ljava/net/URI;", "uri", "", "u", "(Ljava/net/URI;)Ljava/lang/String;", "LV6/d;", "appContext", "Ljava/io/File;", "localUrl", "Landroid/net/Uri;", "s", "(LV6/d;Ljava/net/URI;Ljava/io/File;Lo8/c;)Ljava/lang/Object;", "Ljava/io/InputStream;", "w", "(Ljava/net/URI;Lo8/c;)Ljava/lang/Object;", "file", "", "r", "(Ljava/io/InputStream;Ljava/io/File;)J", "Lh7/e;", "e", "()Lh7/e;", "Landroid/content/Context;", "t", "()Landroid/content/Context;", "context", "expo-asset_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C9395b extends AbstractC6740c {

    /* JADX INFO: renamed from: y6.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final a f35246a = new a();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(URI.class);
        }
    }

    /* JADX INFO: renamed from: y6.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final b f35247a = new b();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(String.class);
        }
    }

    /* JADX INFO: renamed from: y6.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final c f35248a = new c();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: y6.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends AbstractC8004m implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        int f35249a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f35250b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C9395b f35251c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC8486c interfaceC8486c, C9395b c9395b) {
            super(3, interfaceC8486c);
            this.f35251c = c9395b;
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(InterfaceC1956O interfaceC1956O, Object[] objArr, InterfaceC8486c interfaceC8486c) {
            d dVar = new d(interfaceC8486c, this.f35251c);
            dVar.f35250b = objArr;
            return dVar.invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) throws C9401h, C6024e {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f35249a;
            if (i10 != 0) {
                if (i10 == 1) {
                    AbstractC8209n.m35242b(obj);
                    return obj;
                }
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                return obj;
            }
            AbstractC8209n.m35242b(obj);
            Object[] objArr = (Object[]) this.f35250b;
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            String str = (String) objArr[2];
            String str2 = (String) obj3;
            URI uri = (URI) obj2;
            if (Intrinsics.m34617b(uri.getScheme(), "file")) {
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (!StringsKt.m35015K(string, "file:///android_res/", false, 2, null)) {
                    return uri;
                }
            }
            String strM40038u = str2 == null ? this.f35251c.m40038u(uri) : str2;
            File file = new File(this.f35251c.mo29572a().m10368p() + "/ExponentAsset-" + strM40038u + "." + str);
            if (!file.exists()) {
                C9395b c9395b = this.f35251c;
                C2676d c2676dMo29572a = c9395b.mo29572a();
                this.f35249a = 1;
                Object objM40036s = c9395b.m40036s(c2676dMo29572a, uri, file, this);
                if (objM40036s != objE) {
                    return objM40036s;
                }
            } else {
                if (str2 == null || Intrinsics.m34617b(str2, AbstractC9398e.m40046b(file))) {
                    return Uri.fromFile(file);
                }
                C9395b c9395b2 = this.f35251c;
                C2676d c2676dMo29572a2 = c9395b2.mo29572a();
                this.f35249a = 2;
                Object objM40036s2 = c9395b2.m40036s(c2676dMo29572a2, uri, file, this);
                if (objM40036s2 != objE) {
                    return objM40036s2;
                }
            }
            return objE;
        }
    }

    /* JADX INFO: renamed from: y6.b$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class e extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        /* synthetic */ Object f35252a;

        /* JADX INFO: renamed from: c */
        int f35254c;

        e(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f35252a = obj;
            this.f35254c |= Integer.MIN_VALUE;
            return C9395b.this.m40036s(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: y6.b$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class f extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f35255a;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ URI f35257c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ File f35258d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(URI uri, File file, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f35257c = uri;
            this.f35258d = file;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C9395b.this.new f(this.f35257c, this.f35258d, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((f) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) throws C9401h {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f35255a;
            try {
                if (i10 == 0) {
                    AbstractC8209n.m35242b(obj);
                    C9395b c9395b = C9395b.this;
                    URI uri = this.f35257c;
                    this.f35255a = 1;
                    obj = c9395b.m40040w(uri, this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC8209n.m35242b(obj);
                }
                Closeable closeable = (Closeable) obj;
                try {
                    long jM40035r = C9395b.this.m40035r((InputStream) closeable, this.f35258d);
                    AbstractC9148c.m39313a(closeable, null);
                    if (jM40035r == 0) {
                        Log.w("ExpoAsset", "Asset downloaded to " + this.f35258d + " is empty. It might be conflicting with another asset, or corrupted.");
                    }
                    return Uri.fromFile(this.f35258d);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC9148c.m39313a(closeable, th);
                        throw th2;
                    }
                }
            } catch (Exception e10) {
                String string = this.f35257c.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                throw new C9401h(string, e10);
            }
        }
    }

    /* JADX INFO: renamed from: y6.b$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class g extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f35259a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f35260b;

        /* JADX INFO: renamed from: d */
        int f35262d;

        g(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f35260b = obj;
            this.f35262d |= Integer.MIN_VALUE;
            return C9395b.this.m40040w(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final long m40035r(InputStream inputStream, File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            long jM39311b = AbstractC9147b.m39311b(inputStream, fileOutputStream, 0, 2, null);
            AbstractC9148c.m39313a(fileOutputStream, null);
            return jM39311b;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9148c.m39313a(fileOutputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: s */
    public final Object m40036s(C2676d c2676d, URI uri, File file, InterfaceC8486c interfaceC8486c) throws C9401h, C6024e {
        e eVar;
        if (interfaceC8486c instanceof e) {
            eVar = (e) interfaceC8486c;
            int i10 = eVar.f35254c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f35254c = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(interfaceC8486c);
            }
        } else {
            eVar = new e(interfaceC8486c);
        }
        Object objAwait = eVar.f35252a;
        Object objE = AbstractC8638b.m37196e();
        int i11 = eVar.f35254c;
        if (i11 == 0) {
            AbstractC8209n.m35242b(objAwait);
            File parentFile = file.getParentFile();
            if (parentFile == null || !parentFile.exists()) {
                file.mkdirs();
            }
            FilePermissionService filePermissionServiceM10371s = c2676d.m10371s();
            Context contextM40037t = m40037t();
            String parent = file.getParent();
            if (parent == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            if (!filePermissionServiceM10371s.m26931d(contextM40037t, parent).contains(FilePermissionService.EnumC6290a.WRITE)) {
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                throw new C9401h(string, null, 2, null);
            }
            InterfaceC1971W interfaceC1971WM7753b = AbstractC2007k.m7753b(c2676d.m10367o(), null, null, new f(uri, file, null), 3, null);
            eVar.f35254c = 1;
            objAwait = interfaceC1971WM7753b.await(eVar);
            if (objAwait == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(objAwait);
        }
        Intrinsics.checkNotNullExpressionValue(objAwait, "await(...)");
        return objAwait;
    }

    /* JADX INFO: renamed from: t */
    private final Context m40037t() throws C6024e {
        Context contextM10378z = mo29572a().m10378z();
        if (contextM10378z != null) {
            return contextM10378z;
        }
        throw new C6024e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public final String m40038u(URI uri) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        byte[] bytes = string.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return AbstractC7967j.m34492h0(bArrDigest, "", null, null, 0, null, new Function1() { // from class: y6.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C9395b.m40039v(((Byte) obj).byteValue());
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final CharSequence m40039v(byte b10) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: w */
    public final Object m40040w(URI uri, InterfaceC8486c interfaceC8486c) throws C9396c {
        g gVar;
        String str;
        if (interfaceC8486c instanceof g) {
            gVar = (g) interfaceC8486c;
            int i10 = gVar.f35262d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f35262d = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(interfaceC8486c);
            }
        } else {
            gVar = new g(interfaceC8486c);
        }
        Object objM40052e = gVar.f35260b;
        Object objE = AbstractC8638b.m37196e();
        int i11 = gVar.f35262d;
        if (i11 == 0) {
            AbstractC8209n.m35242b(objM40052e);
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (!StringsKt.m34864Q(string, ":", false, 2, null)) {
                return AbstractC9400g.m40051d(m40037t(), string);
            }
            if (StringsKt.m35015K(string, "file:///android_res/", false, 2, null)) {
                return AbstractC9400g.m40050c(m40037t(), string);
            }
            gVar.f35259a = string;
            gVar.f35262d = 1;
            objM40052e = AbstractC9400g.m40052e(string, gVar);
            if (objM40052e == objE) {
                return objE;
            }
            str = string;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) gVar.f35259a;
            AbstractC8209n.m35242b(objM40052e);
        }
        InputStream inputStream = (InputStream) objM40052e;
        if (inputStream != null) {
            return inputStream;
        }
        throw new C9396c(str);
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
            c6741d.m29562r("ExpoAsset");
            C6170b c6170bM29942b = c6741d.m29942b("downloadAsync");
            String strM26476c = c6170bM29942b.m26476c();
            InterfaceC8764W interfaceC8764WM26475b = c6170bM29942b.m26475b();
            C8770b c8770b = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(URI.class), Boolean.FALSE));
            if (c8770b == null) {
                try {
                    C8208m.a aVar = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(URI.class, false, null)), a.f35246a));
                } catch (Throwable th) {
                    C8208m.a aVar2 = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                }
                if (C8208m.m35237f(objM35233b)) {
                    objM35233b = null;
                }
                C8884d c8884dM38013c = (C8884d) objM35233b;
                if (c8884dM38013c == null) {
                    c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34609l(URI.class));
                }
                c8770b = new C8770b(c8884dM38013c, interfaceC8764WM26475b);
            }
            C8770b c8770b2 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.TRUE));
            if (c8770b2 == null) {
                try {
                    C8208m.a aVar3 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26774m), b.f35247a));
                } catch (Throwable th2) {
                    C8208m.a aVar4 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(AbstractC8209n.m35241a(th2));
                }
                if (C8208m.m35237f(objM35233b2)) {
                    objM35233b2 = null;
                }
                C8884d c8884dM38013c2 = (C8884d) objM35233b2;
                if (c8884dM38013c2 == null) {
                    c8884dM38013c2 = AbstractC8887g.m38013c(C8010F.m34602e(String.class));
                }
                c8770b2 = new C8770b(c8884dM38013c2, interfaceC8764WM26475b);
            }
            C8770b c8770b3 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b3 == null) {
                try {
                    C8208m.a aVar5 = C8208m.f31136b;
                    objM35233b3 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), c.f35248a));
                } catch (Throwable th3) {
                    C8208m.a aVar6 = C8208m.f31136b;
                    objM35233b3 = C8208m.m35233b(AbstractC8209n.m35241a(th3));
                }
                if (C8208m.m35237f(objM35233b3)) {
                    objM35233b3 = null;
                }
                C8884d c8884dM38013c3 = (C8884d) objM35233b3;
                if (c8884dM38013c3 == null) {
                    c8884dM38013c3 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b3 = new C8770b(c8884dM38013c3, interfaceC8764WM26475b);
            }
            c6170bM29942b.m26477d(new C6184p(strM26476c, new C8770b[]{c8770b, c8770b2, c8770b3}, new d(null, this)));
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th4) {
            AbstractC9476a.m40300d();
            throw th4;
        }
    }
}
