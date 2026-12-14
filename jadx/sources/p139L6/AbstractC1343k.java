package p139L6;

import android.webkit.URLUtil;
import expo.modules.filesystem.DownloadOptions;
import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.kotlin.services.FilePermissionService;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.C8007C;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p190P9.AbstractC1937E0;
import p190P9.AbstractC2003i;
import p190P9.C1995f0;
import p190P9.C2017p;
import p190P9.InterfaceC1956O;
import p190P9.InterfaceC2013n;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p573u8.AbstractC9147b;
import p573u8.AbstractC9148c;
import p610x8.InterfaceC9350n;

/* JADX INFO: renamed from: L6.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1343k {

    /* JADX INFO: renamed from: a */
    private static final OkHttpClient f4373a = new OkHttpClient();

    /* JADX INFO: renamed from: L6.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f4374a;

        /* JADX INFO: renamed from: b */
        Object f4375b;

        /* JADX INFO: renamed from: c */
        Object f4376c;

        /* JADX INFO: renamed from: d */
        Object f4377d;

        /* JADX INFO: renamed from: e */
        Object f4378e;

        /* JADX INFO: renamed from: f */
        Object f4379f;

        /* JADX INFO: renamed from: i */
        /* synthetic */ Object f4380i;

        /* JADX INFO: renamed from: n */
        int f4381n;

        a(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f4380i = obj;
            this.f4381n |= Integer.MIN_VALUE;
            return AbstractC1343k.m4955b(null, null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: L6.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Call f4382a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f4383b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C1337e f4384c;

        b(Call call, String str, C1337e c1337e) {
            this.f4382a = call;
            this.f4383b = str;
            this.f4384c = c1337e;
        }

        /* JADX INFO: renamed from: a */
        public final void m4959a(Throwable th) {
            this.f4382a.cancel();
            String str = this.f4383b;
            if (str != null) {
                this.f4384c.m4942b(str);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m4959a((Throwable) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.k$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements Callback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC2013n f4385a;

        c(InterfaceC2013n interfaceC2013n) {
            this.f4385a = interfaceC2013n;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e10) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(e10, "e");
            if (this.f4385a.isCancelled()) {
                return;
            }
            InterfaceC2013n interfaceC2013n = this.f4385a;
            C8208m.a aVar = C8208m.f31136b;
            interfaceC2013n.resumeWith(C8208m.m35233b(AbstractC8209n.m35241a(e10)));
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            this.f4385a.resumeWith(C8208m.m35233b(response));
        }
    }

    /* JADX INFO: renamed from: L6.k$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class d extends AbstractC8029k implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final d f4386a = new d();

        d() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: L6.k$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class e extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f4387a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InputStream f4388b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ FileOutputStream f4389c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Function0 f4390d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ InterfaceC9350n f4391e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ String f4392f;

        /* JADX INFO: renamed from: i */
        final /* synthetic */ long f4393i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(InputStream inputStream, FileOutputStream fileOutputStream, Function0 function0, InterfaceC9350n interfaceC9350n, String str, long j10, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f4388b = inputStream;
            this.f4389c = fileOutputStream;
            this.f4390d = function0;
            this.f4391e = interfaceC9350n;
            this.f4392f = str;
            this.f4393i = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return new e(this.f4388b, this.f4389c, this.f4390d, this.f4391e, this.f4392f, this.f4393i, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((e) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) throws IOException {
            AbstractC8638b.m37196e();
            if (this.f4387a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(obj);
            byte[] bArr = new byte[8192];
            C8007C c8007c = new C8007C();
            long j10 = 0;
            long j11 = 0;
            while (true) {
                int i10 = this.f4388b.read(bArr);
                c8007c.f30723a = i10;
                if (i10 == -1) {
                    this.f4391e.mo741k(this.f4392f, AbstractC7993b.m34582d(j10), AbstractC7993b.m34582d(this.f4393i));
                    return Unit.f30640a;
                }
                AbstractC1937E0.m7512i(getContext());
                this.f4389c.write(bArr, 0, c8007c.f30723a);
                j10 += (long) c8007c.f30723a;
                long jLongValue = ((Number) this.f4390d.invoke()).longValue();
                if (jLongValue - j11 >= 100) {
                    this.f4391e.mo741k(this.f4392f, AbstractC7993b.m34582d(j10), AbstractC7993b.m34582d(this.f4393i));
                    j11 = jLongValue;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:79:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [L6.e, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [L6.e] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [L6.e] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object, okhttp3.Response] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v11, types: [L6.e] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.io.InputStream, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v19, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v22, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.io.InputStream] */
    /* JADX INFO: renamed from: b */
    public static final Object m4955b(URI uri, FileSystemPath fileSystemPath, DownloadOptions downloadOptions, String str, C1337e c1337e, InterfaceC9350n interfaceC9350n, InterfaceC8486c interfaceC8486c) {
        a aVar;
        InterfaceC9350n interfaceC9350n2;
        URI uri2;
        Map<String, String> headers;
        ?? r10;
        ?? r11;
        ?? r12;
        Throwable th;
        File file;
        ?? ByteStream;
        ?? r13;
        FileOutputStream fileOutputStream;
        ?? r14;
        Closeable closeable;
        ?? r15;
        ?? r16;
        ?? r17;
        Throwable th2;
        ?? r18;
        ?? r19;
        ?? r20;
        ?? r21;
        ?? r110;
        Closeable closeable2;
        Throwable th3;
        ?? r22;
        ?? r111;
        Throwable th4;
        ?? r23;
        ?? r112;
        Closeable closeable3;
        FileSystemPath fileSystemPath2 = fileSystemPath;
        DownloadOptions downloadOptions2 = downloadOptions;
        ?? r24 = str;
        ?? r25 = c1337e;
        if (interfaceC8486c instanceof a) {
            aVar = (a) interfaceC8486c;
            int i10 = aVar.f4381n;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f4381n = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC8486c);
            }
        } else {
            aVar = new a(interfaceC8486c);
        }
        a aVar2 = aVar;
        Object objM4956c = aVar2.f4380i;
        Object objE = AbstractC8638b.m37196e();
        int i11 = aVar2.f4381n;
        Throwable th5 = null;
        try {
            try {
                try {
                    if (i11 == 0) {
                        AbstractC8209n.m35242b(objM4956c);
                        fileSystemPath2.m26780O1(FilePermissionService.EnumC6290a.WRITE);
                        Request.Builder builder = new Request.Builder();
                        URL url = uri.toURL();
                        Intrinsics.checkNotNullExpressionValue(url, "toURL(...)");
                        Request.Builder builderUrl = builder.url(url);
                        if (downloadOptions2 != null && (headers = downloadOptions2.getHeaders()) != null) {
                            for (Map.Entry<String, String> entry : headers.entrySet()) {
                                builderUrl.addHeader(entry.getKey(), entry.getValue());
                            }
                        }
                        Request requestBuild = builderUrl.build();
                        aVar2.f4374a = uri;
                        aVar2.f4375b = fileSystemPath2;
                        aVar2.f4376c = downloadOptions2;
                        aVar2.f4377d = r24;
                        aVar2.f4378e = r25;
                        aVar2.f4379f = interfaceC9350n;
                        aVar2.f4381n = 1;
                        objM4956c = m4956c(requestBuild, r24, r25, aVar2);
                        if (objM4956c != objE) {
                            interfaceC9350n2 = interfaceC9350n;
                            uri2 = uri;
                            r11 = r24;
                            r10 = r25;
                        }
                        return objE;
                    }
                    if (i11 != 1) {
                        if (i11 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Closeable closeable4 = (Closeable) aVar2.f4379f;
                        r17 = (Closeable) aVar2.f4378e;
                        file = (File) aVar2.f4377d;
                        r16 = (Closeable) aVar2.f4376c;
                        r15 = (C1337e) aVar2.f4375b;
                        String str2 = (String) aVar2.f4374a;
                        try {
                            AbstractC8209n.m35242b(objM4956c);
                            r111 = str2;
                            closeable = closeable4;
                            r17 = r17;
                            r16 = r16;
                            r15 = r15;
                            try {
                                Unit unit = Unit.f30640a;
                                r12 = r16;
                                r10 = r15;
                                r21 = r17;
                                closeable3 = closeable;
                                r112 = r111;
                                Closeable closeable5 = closeable3;
                                ByteStream = r21;
                                r11 = r112;
                                try {
                                    AbstractC9148c.m39313a(closeable5, th5);
                                    AbstractC9148c.m39313a(ByteStream, th5);
                                    URI uri3 = file.toURI();
                                    AbstractC9148c.m39313a(r12, th5);
                                    Intrinsics.checkNotNullExpressionValue(uri3, "use(...)");
                                    if (r11 != 0) {
                                        r10.m4942b(r11);
                                    }
                                    return uri3;
                                } catch (Throwable th6) {
                                    th = th6;
                                    th3 = th;
                                    r11 = r11;
                                    r10 = r10;
                                    r12 = r12;
                                    r22 = ByteStream;
                                    try {
                                        throw th3;
                                    } catch (Throwable th7) {
                                        AbstractC9148c.m39313a(r22, th3);
                                        throw th7;
                                    }
                                }
                            } catch (Throwable th8) {
                                th4 = th8;
                                th2 = th4;
                                r20 = r17;
                                r19 = r16;
                                r18 = r15;
                                closeable2 = closeable;
                                r110 = r111;
                                try {
                                    throw th2;
                                } catch (Throwable th9) {
                                    try {
                                        AbstractC9148c.m39313a(closeable2, th2);
                                        throw th9;
                                    } catch (Throwable th10) {
                                        th3 = th10;
                                        r22 = r20;
                                        r12 = r19;
                                        r10 = r18;
                                        r11 = r110;
                                        throw th3;
                                    }
                                }
                            }
                        } catch (Throwable th11) {
                            th4 = th11;
                            r111 = str2;
                            closeable = closeable4;
                            th2 = th4;
                            r20 = r17;
                            r19 = r16;
                            r18 = r15;
                            closeable2 = closeable;
                            r110 = r111;
                            throw th2;
                        }
                    }
                    InterfaceC9350n interfaceC9350n3 = (InterfaceC9350n) aVar2.f4379f;
                    C1337e c1337e2 = (C1337e) aVar2.f4378e;
                    String str3 = (String) aVar2.f4377d;
                    DownloadOptions downloadOptions3 = (DownloadOptions) aVar2.f4376c;
                    FileSystemPath fileSystemPath3 = (FileSystemPath) aVar2.f4375b;
                    uri2 = (URI) aVar2.f4374a;
                    AbstractC8209n.m35242b(objM4956c);
                    r10 = c1337e2;
                    downloadOptions2 = downloadOptions3;
                    interfaceC9350n2 = interfaceC9350n3;
                    fileSystemPath2 = fileSystemPath3;
                    r11 = str3;
                    if (!r12.isSuccessful()) {
                        throw new C1323E("response has status: " + r12.code());
                    }
                    String strGuessFileName = URLUtil.guessFileName(uri2.toString(), r12.headers().get("content-disposition"), r12.headers().get("content-type"));
                    if (fileSystemPath2 instanceof FileSystemDirectory) {
                        try {
                            file = new File(fileSystemPath2.m26774H1(), strGuessFileName);
                        } catch (Throwable th12) {
                            th = th12;
                            th = th;
                            r24 = r11;
                            r25 = r10;
                            r23 = r12;
                            throw th;
                        }
                    } else {
                        file = fileSystemPath2.m26774H1();
                    }
                    if ((downloadOptions2 == null || !downloadOptions2.getIdempotent()) && file.exists()) {
                        throw new C1334b();
                    }
                    ResponseBody responseBodyBody = r12.body();
                    if (responseBodyBody == null) {
                        throw new C1323E("response body is null");
                    }
                    ByteStream = responseBodyBody.byteStream();
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        if (r11 != 0) {
                            try {
                                long contentLength = responseBodyBody.getContentLength();
                                aVar2.f4374a = r11;
                                aVar2.f4375b = r10;
                                aVar2.f4376c = r12;
                                aVar2.f4377d = file;
                                aVar2.f4378e = ByteStream;
                                aVar2.f4379f = fileOutputStream2;
                                aVar2.f4381n = 2;
                                r14 = r11;
                                try {
                                    Object objM4958e = m4958e(ByteStream, fileOutputStream2, contentLength, r14, interfaceC9350n2, null, aVar2, 32, null);
                                    closeable = fileOutputStream2;
                                    if (objM4958e != objE) {
                                        r15 = r10;
                                        r16 = r12;
                                        r17 = ByteStream;
                                        r111 = r14;
                                        Unit unit2 = Unit.f30640a;
                                        r12 = r16;
                                        r10 = r15;
                                        r21 = r17;
                                        closeable3 = closeable;
                                        r112 = r111;
                                        Closeable closeable6 = closeable3;
                                        ByteStream = r21;
                                        r11 = r112;
                                        AbstractC9148c.m39313a(closeable6, th5);
                                        AbstractC9148c.m39313a(ByteStream, th5);
                                        URI uri4 = file.toURI();
                                        AbstractC9148c.m39313a(r12, th5);
                                        Intrinsics.checkNotNullExpressionValue(uri4, "use(...)");
                                        if (r11 != 0) {
                                            r10.m4942b(r11);
                                        }
                                        return uri4;
                                    }
                                    return objE;
                                } catch (Throwable th13) {
                                    th = th13;
                                    r13 = ByteStream;
                                    fileOutputStream = fileOutputStream2;
                                }
                            } catch (Throwable th14) {
                                th = th14;
                                r13 = ByteStream;
                                fileOutputStream = fileOutputStream2;
                                r14 = r11;
                            }
                        } else {
                            r13 = ByteStream;
                            fileOutputStream = fileOutputStream2;
                            r14 = r11;
                            th5 = null;
                            try {
                                AbstractC7993b.m34582d(AbstractC9147b.m39311b(r13, fileOutputStream, 0, 2, null));
                                r21 = r13;
                                r10 = r10;
                                r12 = r12;
                                closeable3 = fileOutputStream;
                                r112 = r14;
                                Closeable closeable7 = closeable3;
                                ByteStream = r21;
                                r11 = r112;
                                AbstractC9148c.m39313a(closeable7, th5);
                                AbstractC9148c.m39313a(ByteStream, th5);
                                URI uri5 = file.toURI();
                                AbstractC9148c.m39313a(r12, th5);
                                Intrinsics.checkNotNullExpressionValue(uri5, "use(...)");
                                if (r11 != 0) {
                                    r10.m4942b(r11);
                                }
                                return uri5;
                            } catch (Throwable th15) {
                                th = th15;
                            }
                        }
                        th2 = th;
                        r18 = r10;
                        r19 = r12;
                        r20 = r13;
                        closeable2 = fileOutputStream;
                        r110 = r14;
                    } catch (Throwable th16) {
                        th = th16;
                        th3 = th;
                        r11 = r11;
                        r10 = r10;
                        r12 = r12;
                        r22 = ByteStream;
                        throw th3;
                    }
                    throw th2;
                } catch (Throwable th17) {
                    th = th17;
                    r24 = uri2;
                    r25 = r10;
                    r23 = r12;
                }
            } catch (Throwable th18) {
                th = th18;
                th = th;
                r24 = r11;
                r25 = r10;
                r23 = r12;
            }
            r12 = (Response) objM4956c;
            try {
                throw th;
            } catch (Throwable th19) {
                AbstractC9148c.m39313a(r23, th);
                throw th19;
            }
        } catch (Throwable th20) {
            if (r24 != 0) {
                r25.m4942b(r24);
            }
            throw th20;
        }
    }

    /* JADX INFO: renamed from: c */
    private static final Object m4956c(Request request, String str, C1337e c1337e, InterfaceC8486c interfaceC8486c) {
        C2017p c2017p = new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1);
        c2017p.m7819E();
        Call callNewCall = f4373a.newCall(request);
        if (str != null) {
            c1337e.m4943c(callNewCall, str);
        }
        c2017p.mo7792f(new b(callNewCall, str, c1337e));
        callNewCall.enqueue(new c(c2017p));
        Object objM7829y = c2017p.m7829y();
        if (objM7829y == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM7829y;
    }

    /* JADX INFO: renamed from: d */
    public static final Object m4957d(InputStream inputStream, FileOutputStream fileOutputStream, long j10, String str, InterfaceC9350n interfaceC9350n, Function0 function0, InterfaceC8486c interfaceC8486c) {
        Object objM7749g = AbstractC2003i.m7749g(C1995f0.m7739b(), new e(inputStream, fileOutputStream, function0, interfaceC9350n, str, j10, null), interfaceC8486c);
        return objM7749g == AbstractC8638b.m37196e() ? objM7749g : Unit.f30640a;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ Object m4958e(InputStream inputStream, FileOutputStream fileOutputStream, long j10, String str, InterfaceC9350n interfaceC9350n, Function0 function0, InterfaceC8486c interfaceC8486c, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            function0 = d.f4386a;
        }
        return m4957d(inputStream, fileOutputStream, j10, str, interfaceC9350n, function0, interfaceC8486c);
    }
}
