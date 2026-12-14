package expo.modules.filesystem;

import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.google.android.gms.common.internal.ImagesContract;
import expo.modules.filesystem.FileSystemUploadTask;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.AbstractC8136b;
import kotlin.time.C8135a;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p139L6.AbstractC1351s;
import p139L6.C1326H;
import p139L6.C1328J;
import p175O6.InterfaceC1820g;
import p178O9.EnumC1888b;
import p190P9.C2017p;
import p190P9.InterfaceC2013n;
import p256V3.C2648f;
import p462l8.AbstractC8209n;
import p462l8.AbstractC8213r;
import p462l8.C8206k;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 -2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ(\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0018¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001e\u0010\u0003R\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010(¨\u0006/"}, m34231d2 = {"Lexpo/modules/filesystem/FileSystemUploadTask;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "<init>", "()V", "", ImagesContract.URL, "Lexpo/modules/filesystem/FileSystemFile;", "file", "Lexpo/modules/filesystem/UploadTaskOptions;", "options", "Lokhttp3/Request;", "J1", "(Ljava/lang/String;Lexpo/modules/filesystem/FileSystemFile;Lexpo/modules/filesystem/UploadTaskOptions;)Lokhttp3/Request;", "request", "Lexpo/modules/filesystem/UploadTaskResult;", "P1", "(Lokhttp3/Request;Lo8/c;)Ljava/lang/Object;", "LO6/g;", "Lokhttp3/RequestBody;", "M1", "(LO6/g;)Lokhttp3/RequestBody;", "", "bytesWritten", "totalBytes", "", "O1", "(JJ)V", "S1", "(Ljava/lang/String;Lexpo/modules/filesystem/FileSystemFile;Lexpo/modules/filesystem/UploadTaskOptions;Lo8/c;)Ljava/lang/Object;", "L1", "Y0", "Lokhttp3/Call;", "c", "Lokhttp3/Call;", "call", "", "d", "Z", "cancelled", "e", "J", "lastProgressTime", "Lkotlin/time/a;", "f", "progressThrottleInterval", "i", "a", "expo-file-system_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class FileSystemUploadTask extends SharedObject {

    /* JADX INFO: renamed from: n */
    private static final OkHttpClient f23795n;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Call call;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private volatile boolean cancelled;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private long lastProgressTime;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final long progressThrottleInterval;

    /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemUploadTask$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class C6243b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f23800a;

        static {
            int[] iArr = new int[UploadType.values().length];
            try {
                iArr[UploadType.MULTIPART.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UploadType.BINARY_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f23800a = iArr;
        }
    }

    /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemUploadTask$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6244c implements Callback {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AtomicBoolean f23802b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC2013n f23803c;

        C6244c(AtomicBoolean atomicBoolean, InterfaceC2013n interfaceC2013n) {
            this.f23802b = atomicBoolean;
            this.f23803c = interfaceC2013n;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e10) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(e10, "e");
            if (FileSystemUploadTask.this.cancelled) {
                FileSystemUploadTask.m26795R1(this.f23802b, this.f23803c, new C1328J());
                return;
            }
            AtomicBoolean atomicBoolean = this.f23802b;
            InterfaceC2013n interfaceC2013n = this.f23803c;
            String message = e10.getMessage();
            if (message == null) {
                message = "Upload failed";
            }
            FileSystemUploadTask.m26795R1(atomicBoolean, interfaceC2013n, new C1326H(message));
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            String strString;
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody == null || (strString = responseBodyBody.string()) == null) {
                    strString = "";
                }
                Map<String, List<String>> multimap = response.headers().toMultimap();
                LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC7944L.m34329e(multimap.size()));
                for (Object obj : multimap.entrySet()) {
                    Object key = ((Map.Entry) obj).getKey();
                    String str = (String) CollectionsKt.firstOrNull((List) ((Map.Entry) obj).getValue());
                    if (str == null) {
                        str = "";
                    }
                    linkedHashMap.put(key, str);
                }
                UploadTaskResult uploadTaskResult = new UploadTaskResult();
                uploadTaskResult.setBody(strString);
                uploadTaskResult.setStatus(response.code());
                uploadTaskResult.setHeaders(linkedHashMap);
                FileSystemUploadTask.m26794Q1(this.f23802b, this.f23803c, uploadTaskResult);
            } catch (Exception e10) {
                AtomicBoolean atomicBoolean = this.f23802b;
                InterfaceC2013n interfaceC2013n = this.f23803c;
                String message = e10.getMessage();
                if (message == null) {
                    message = "Failed to read response";
                }
                FileSystemUploadTask.m26795R1(atomicBoolean, interfaceC2013n, new C1326H(message));
            }
        }
    }

    /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemUploadTask$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C6245d implements Function1 {
        C6245d() {
        }

        /* JADX INFO: renamed from: a */
        public final void m26804a(Throwable th) {
            FileSystemUploadTask.this.m26802L1();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m26804a((Throwable) obj);
            return Unit.f30640a;
        }
    }

    static {
        OkHttpClient.Builder builderM10251c = C2648f.m10251c();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f23795n = builderM10251c.connectTimeout(60L, timeUnit).readTimeout(60L, timeUnit).writeTimeout(60L, timeUnit).build();
    }

    public FileSystemUploadTask() {
        super(null, 1, null);
        C8135a.a aVar = C8135a.f30947b;
        this.progressThrottleInterval = AbstractC8136b.m35069j(100, EnumC1888b.MILLISECONDS);
    }

    /* JADX INFO: renamed from: J1 */
    private final Request m26788J1(String url, FileSystemFile file, UploadTaskOptions options) throws C1326H {
        RequestBody c6264b;
        InterfaceC1820g interfaceC1820gM26785v1 = file.m26785v1();
        if (!interfaceC1820gM26785v1.exists()) {
            throw new C1326H("File does not exist");
        }
        int i10 = C6243b.f23800a[options.getUploadType().ordinal()];
        if (i10 == 1) {
            c6264b = new C6264b(AbstractC1351s.m5151c(interfaceC1820gM26785v1, options), new Function2() { // from class: L6.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FileSystemUploadTask.m26789K1(this.f4547a, ((Long) obj).longValue(), ((Long) obj2).longValue());
                }
            });
        } else {
            if (i10 != 2) {
                throw new C8206k();
            }
            c6264b = m26790M1(interfaceC1820gM26785v1);
        }
        Request.Builder builderUrl = new Request.Builder().url(url);
        Map<String, String> headers = options.getHeaders();
        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                builderUrl.addHeader(entry.getKey(), entry.getValue());
            }
        }
        return builderUrl.method(options.getHttpMethod(), c6264b).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K1 */
    public static final Unit m26789K1(FileSystemUploadTask fileSystemUploadTask, long j10, long j11) {
        fileSystemUploadTask.m26792O1(j10, j11);
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: M1 */
    private final RequestBody m26790M1(InterfaceC1820g file) {
        return new C6264b(AbstractC1351s.m5150b(file, null), new Function2() { // from class: L6.q
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FileSystemUploadTask.m26791N1(this.f4548a, ((Long) obj).longValue(), ((Long) obj2).longValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N1 */
    public static final Unit m26791N1(FileSystemUploadTask fileSystemUploadTask, long j10, long j11) {
        fileSystemUploadTask.m26792O1(j10, j11);
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: O1 */
    private final void m26792O1(long bytesWritten, long totalBytes) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastProgressTime >= C8135a.m35044m(this.progressThrottleInterval) || bytesWritten == totalBytes) {
            this.lastProgressTime = jCurrentTimeMillis;
            m26947h(ReactProgressBarViewManager.PROP_PROGRESS, AbstractC7944L.m34336l(AbstractC8213r.m35247a("bytesSent", Long.valueOf(bytesWritten)), AbstractC8213r.m35247a("totalBytes", Long.valueOf(totalBytes))));
        }
    }

    /* JADX INFO: renamed from: P1 */
    private final Object m26793P1(Request request, InterfaceC8486c interfaceC8486c) {
        C2017p c2017p = new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1);
        c2017p.m7819E();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.call = f23795n.newCall(request);
        Call call = this.call;
        if (call != null) {
            call.enqueue(new C6244c(atomicBoolean, c2017p));
        }
        c2017p.mo7792f(new C6245d());
        Object objM7829y = c2017p.m7829y();
        if (objM7829y == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM7829y;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q1 */
    public static final void m26794Q1(AtomicBoolean atomicBoolean, InterfaceC2013n interfaceC2013n, UploadTaskResult uploadTaskResult) {
        if (atomicBoolean.compareAndSet(false, true)) {
            interfaceC2013n.resumeWith(C8208m.m35233b(uploadTaskResult));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R1 */
    public static final void m26795R1(AtomicBoolean atomicBoolean, InterfaceC2013n interfaceC2013n, Exception exc) {
        if (atomicBoolean.compareAndSet(false, true)) {
            C8208m.a aVar = C8208m.f31136b;
            interfaceC2013n.resumeWith(C8208m.m35233b(AbstractC8209n.m35241a(exc)));
        }
    }

    /* JADX INFO: renamed from: L1 */
    public final void m26802L1() {
        this.cancelled = true;
        Call call = this.call;
        if (call != null) {
            call.cancel();
        }
    }

    /* JADX INFO: renamed from: S1 */
    public final Object m26803S1(String str, FileSystemFile fileSystemFile, UploadTaskOptions uploadTaskOptions, InterfaceC8486c interfaceC8486c) {
        this.cancelled = false;
        return m26793P1(m26788J1(str, fileSystemFile, uploadTaskOptions), interfaceC8486c);
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    /* JADX INFO: renamed from: Y0 */
    public void mo26741Y0() {
        m26802L1();
    }
}
