package expo.modules.filesystem;

import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.firebase.analytics.FirebaseAnalytics;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.net.URI;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8007C;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.AbstractC8136b;
import kotlin.time.C8135a;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p139L6.AbstractC1344l;
import p139L6.C1323E;
import p139L6.C1336d;
import p139L6.C1354v;
import p175O6.C1817d;
import p175O6.InterfaceC1820g;
import p178O9.EnumC1888b;
import p190P9.AbstractC2003i;
import p190P9.C1995f0;
import p190P9.C2017p;
import p190P9.InterfaceC1956O;
import p190P9.InterfaceC2013n;
import p256V3.C2648f;
import p462l8.AbstractC8209n;
import p462l8.AbstractC8213r;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p573u8.AbstractC9148c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 :2\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J,\u0010\u001d\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0086@¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u001f¢\u0006\u0004\b \u0010!J4\u0010#\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0086@¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0010¢\u0006\u0004\b%\u0010\u0003J\u000f\u0010&\u001a\u00020\u0010H\u0016¢\u0006\u0004\b&\u0010\u0003R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010/\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u0018\u00102\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u0010\u0013\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00106\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00104R\u0014\u00109\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00104¨\u0006<"}, m34231d2 = {"Lexpo/modules/filesystem/FileSystemDownloadTask;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "<init>", "()V", "Lokhttp3/Request;", "request", "LO6/g;", FirebaseAnalytics.Param.DESTINATION, "", "isResume", "", "offset", "", "M1", "(Lokhttp3/Request;LO6/g;ZJLo8/c;)Ljava/lang/Object;", "append", "", "P1", "(LO6/g;ZJ)V", "bytesWritten", "totalBytes", "N1", "(JJ)V", "Ljava/net/URI;", ImagesContract.URL, "Lexpo/modules/filesystem/FileSystemPath;", "to", "Lexpo/modules/filesystem/DownloadTaskOptions;", "options", "R1", "(Ljava/net/URI;Lexpo/modules/filesystem/FileSystemPath;Lexpo/modules/filesystem/DownloadTaskOptions;Lo8/c;)Ljava/lang/Object;", "", "O1", "()Ljava/util/Map;", "resumeData", "Q1", "(Ljava/net/URI;Lexpo/modules/filesystem/FileSystemPath;Ljava/lang/String;Lexpo/modules/filesystem/DownloadTaskOptions;Lo8/c;)Ljava/lang/Object;", "L1", "Y0", "Lokhttp3/Call;", "c", "Lokhttp3/Call;", "call", "d", "Z", "isPausing", "e", "isCancelling", "f", "LO6/g;", "destinationFile", "i", "J", "n", "lastProgressTime", "Lkotlin/time/a;", "o", "progressThrottleInterval", "p", "a", "expo-file-system_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class FileSystemDownloadTask extends SharedObject {

    /* JADX INFO: renamed from: q */
    private static final OkHttpClient f23751q;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Call call;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private volatile boolean isPausing;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private volatile boolean isCancelling;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private InterfaceC1820g destinationFile;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private volatile long bytesWritten;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private long lastProgressTime;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final long progressThrottleInterval;

    /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemDownloadTask$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C6237b extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        Object f23759a;

        /* JADX INFO: renamed from: b */
        Object f23760b;

        /* JADX INFO: renamed from: c */
        Object f23761c;

        /* JADX INFO: renamed from: d */
        boolean f23762d;

        /* JADX INFO: renamed from: e */
        long f23763e;

        /* JADX INFO: renamed from: f */
        int f23764f;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Request f23766n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ InterfaceC1820g f23767o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ boolean f23768p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ long f23769q;

        /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemDownloadTask$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a implements Callback {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ FileSystemDownloadTask f23770a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ AtomicBoolean f23771b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ InterfaceC2013n f23772c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ InterfaceC1820g f23773d;

            /* JADX INFO: renamed from: e */
            final /* synthetic */ boolean f23774e;

            /* JADX INFO: renamed from: f */
            final /* synthetic */ long f23775f;

            a(FileSystemDownloadTask fileSystemDownloadTask, AtomicBoolean atomicBoolean, InterfaceC2013n interfaceC2013n, InterfaceC1820g interfaceC1820g, boolean z10, long j10) {
                this.f23770a = fileSystemDownloadTask;
                this.f23771b = atomicBoolean;
                this.f23772c = interfaceC2013n;
                this.f23773d = interfaceC1820g;
                this.f23774e = z10;
                this.f23775f = j10;
            }

            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException e10) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(e10, "e");
                if (this.f23770a.isPausing) {
                    C6237b.m26744m(this.f23771b, this.f23772c, null);
                    return;
                }
                if (this.f23770a.isCancelling) {
                    C6237b.m26745p(this.f23771b, this.f23772c, new C1336d());
                    return;
                }
                AtomicBoolean atomicBoolean = this.f23771b;
                InterfaceC2013n interfaceC2013n = this.f23772c;
                String message = e10.getMessage();
                if (message == null) {
                    message = "Download failed";
                }
                C6237b.m26745p(atomicBoolean, interfaceC2013n, new C1323E(message));
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                String str = "Download failed";
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                FileSystemDownloadTask fileSystemDownloadTask = this.f23770a;
                InterfaceC1820g interfaceC1820g = this.f23773d;
                boolean z10 = this.f23774e;
                long j10 = this.f23775f;
                AtomicBoolean atomicBoolean = this.f23771b;
                InterfaceC2013n interfaceC2013n = this.f23772c;
                try {
                    try {
                        if (!response.isSuccessful()) {
                            throw new C1323E("HTTP " + response.code());
                        }
                        ResponseBody responseBodyBody = response.body();
                        if (responseBodyBody == null) {
                            throw new C1323E("Empty response body");
                        }
                        boolean z11 = response.code() == 206;
                        if (!z10 || !z11) {
                            j10 = 0;
                        }
                        long jM4961a = AbstractC1344l.m4961a(response.code(), responseBodyBody.getContentLength(), j10);
                        fileSystemDownloadTask.m26730P1(interfaceC1820g, z10 && z11, j10);
                        BufferedInputStream bufferedInputStream = new BufferedInputStream(responseBodyBody.byteStream());
                        try {
                            OutputStream outputStreamMo7041I = interfaceC1820g.mo7041I(z10 && z11);
                            try {
                                byte[] bArr = new byte[8192];
                                C8007C c8007c = new C8007C();
                                fileSystemDownloadTask.bytesWritten = j10;
                                while (true) {
                                    int i10 = bufferedInputStream.read(bArr);
                                    c8007c.f30723a = i10;
                                    if (i10 == -1) {
                                        Unit unit = Unit.f30640a;
                                        AbstractC9148c.m39313a(outputStreamMo7041I, null);
                                        AbstractC9148c.m39313a(bufferedInputStream, null);
                                        fileSystemDownloadTask.lastProgressTime = 0L;
                                        fileSystemDownloadTask.bytesWritten = interfaceC1820g.length();
                                        fileSystemDownloadTask.m26729N1(fileSystemDownloadTask.bytesWritten, fileSystemDownloadTask.bytesWritten);
                                        C6237b.m26744m(atomicBoolean, interfaceC2013n, interfaceC1820g.mo7048P().toString());
                                        break;
                                    }
                                    if (fileSystemDownloadTask.isCancelling) {
                                        AbstractC9148c.m39313a(outputStreamMo7041I, null);
                                        AbstractC9148c.m39313a(bufferedInputStream, null);
                                        break;
                                    } else if (fileSystemDownloadTask.isPausing) {
                                        C6237b.m26744m(atomicBoolean, interfaceC2013n, null);
                                        AbstractC9148c.m39313a(outputStreamMo7041I, null);
                                        AbstractC9148c.m39313a(bufferedInputStream, null);
                                        break;
                                    } else {
                                        outputStreamMo7041I.write(bArr, 0, c8007c.f30723a);
                                        j10 += (long) c8007c.f30723a;
                                        fileSystemDownloadTask.bytesWritten = j10;
                                        fileSystemDownloadTask.m26729N1(j10, jM4961a);
                                    }
                                }
                                Unit unit2 = Unit.f30640a;
                                AbstractC9148c.m39313a(response, null);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    AbstractC9148c.m39313a(outputStreamMo7041I, th);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            try {
                                throw th3;
                            } catch (Throwable th4) {
                                AbstractC9148c.m39313a(bufferedInputStream, th3);
                                throw th4;
                            }
                        }
                    } catch (IOException e10) {
                        if (fileSystemDownloadTask.isPausing) {
                            C6237b.m26744m(atomicBoolean, interfaceC2013n, null);
                        } else if (fileSystemDownloadTask.isCancelling) {
                            C6237b.m26745p(atomicBoolean, interfaceC2013n, new C1336d());
                        } else {
                            String message = e10.getMessage();
                            if (message != null) {
                                str = message;
                            }
                            C6237b.m26745p(atomicBoolean, interfaceC2013n, new C1323E(str));
                        }
                    } catch (Exception e11) {
                        String message2 = e11.getMessage();
                        if (message2 != null) {
                            str = message2;
                        }
                        C6237b.m26745p(atomicBoolean, interfaceC2013n, new C1323E(str));
                    }
                } catch (Throwable th5) {
                    try {
                        throw th5;
                    } catch (Throwable th6) {
                        AbstractC9148c.m39313a(response, th5);
                        throw th6;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemDownloadTask$b$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class b implements Function1 {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ FileSystemDownloadTask f23776a;

            b(FileSystemDownloadTask fileSystemDownloadTask) {
                this.f23776a = fileSystemDownloadTask;
            }

            /* JADX INFO: renamed from: a */
            public final void m26746a(Throwable th) {
                if (this.f23776a.isPausing) {
                    return;
                }
                this.f23776a.m26737L1();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m26746a((Throwable) obj);
                return Unit.f30640a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6237b(Request request, InterfaceC1820g interfaceC1820g, boolean z10, long j10, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f23766n = request;
            this.f23767o = interfaceC1820g;
            this.f23768p = z10;
            this.f23769q = j10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m */
        public static final void m26744m(AtomicBoolean atomicBoolean, InterfaceC2013n interfaceC2013n, String str) {
            if (atomicBoolean.compareAndSet(false, true)) {
                interfaceC2013n.resumeWith(C8208m.m35233b(str));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public static final void m26745p(AtomicBoolean atomicBoolean, InterfaceC2013n interfaceC2013n, Exception exc) {
            if (atomicBoolean.compareAndSet(false, true)) {
                C8208m.a aVar = C8208m.f31136b;
                interfaceC2013n.resumeWith(C8208m.m35233b(AbstractC8209n.m35241a(exc)));
            }
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return FileSystemDownloadTask.this.new C6237b(this.f23766n, this.f23767o, this.f23768p, this.f23769q, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((C6237b) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f23764f;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                return obj;
            }
            AbstractC8209n.m35242b(obj);
            FileSystemDownloadTask fileSystemDownloadTask = FileSystemDownloadTask.this;
            Request request = this.f23766n;
            InterfaceC1820g interfaceC1820g = this.f23767o;
            boolean z10 = this.f23768p;
            long j10 = this.f23769q;
            this.f23759a = fileSystemDownloadTask;
            this.f23760b = request;
            this.f23761c = interfaceC1820g;
            this.f23762d = z10;
            this.f23763e = j10;
            this.f23764f = 1;
            C2017p c2017p = new C2017p(AbstractC8638b.m37194c(this), 1);
            c2017p.m7819E();
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            fileSystemDownloadTask.call = FileSystemDownloadTask.f23751q.newCall(request);
            Call call = fileSystemDownloadTask.call;
            if (call != null) {
                call.enqueue(new a(fileSystemDownloadTask, atomicBoolean, c2017p, interfaceC1820g, z10, j10));
            }
            c2017p.mo7792f(new b(fileSystemDownloadTask));
            Object objM7829y = c2017p.m7829y();
            if (objM7829y == AbstractC8638b.m37196e()) {
                AbstractC7999h.m34593c(this);
            }
            return objM7829y == objE ? objE : objM7829y;
        }
    }

    static {
        OkHttpClient.Builder builderM10251c = C2648f.m10251c();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f23751q = builderM10251c.connectTimeout(60L, timeUnit).readTimeout(60L, timeUnit).writeTimeout(60L, timeUnit).build();
    }

    public FileSystemDownloadTask() {
        super(null, 1, null);
        C8135a.a aVar = C8135a.f30947b;
        this.progressThrottleInterval = AbstractC8136b.m35069j(100, EnumC1888b.MILLISECONDS);
    }

    /* JADX INFO: renamed from: M1 */
    private final Object m26728M1(Request request, InterfaceC1820g interfaceC1820g, boolean z10, long j10, InterfaceC8486c interfaceC8486c) {
        return AbstractC2003i.m7749g(C1995f0.m7739b(), new C6237b(request, interfaceC1820g, z10, j10, null), interfaceC8486c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N1 */
    public final void m26729N1(long bytesWritten, long totalBytes) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastProgressTime >= C8135a.m35044m(this.progressThrottleInterval) || bytesWritten == totalBytes) {
            this.lastProgressTime = jCurrentTimeMillis;
            m26947h(ReactProgressBarViewManager.PROP_PROGRESS, AbstractC7944L.m34336l(AbstractC8213r.m35247a("bytesWritten", Long.valueOf(bytesWritten)), AbstractC8213r.m35247a("totalBytes", Long.valueOf(totalBytes))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: P1 */
    public final void m26730P1(InterfaceC1820g destination, boolean append, long offset) throws C1323E, IOException {
        if (!(destination instanceof C1817d)) {
            if (append && destination.length() != offset) {
                throw new C1323E("Cannot resume download: destination length does not match resume data");
            }
            if (append) {
                return;
            }
            OutputStream outputStreamMo7041I = destination.mo7041I(false);
            try {
                Unit unit = Unit.f30640a;
                AbstractC9148c.m39313a(outputStreamMo7041I, null);
                return;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC9148c.m39313a(outputStreamMo7041I, th);
                    throw th2;
                }
            }
        }
        InterfaceC1820g interfaceC1820gM7054b = ((C1817d) destination).m7054b();
        if (interfaceC1820gM7054b != null && (interfaceC1820gM7054b instanceof C1817d)) {
            ((C1817d) interfaceC1820gM7054b).mkdirs();
        }
        if (!append) {
            FileOutputStream fileOutputStream = new FileOutputStream((File) destination, false);
            try {
                Unit unit2 = Unit.f30640a;
                AbstractC9148c.m39313a(fileOutputStream, null);
                return;
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    AbstractC9148c.m39313a(fileOutputStream, th3);
                    throw th4;
                }
            }
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile((File) destination, "rw");
        try {
            randomAccessFile.setLength(offset);
            Unit unit3 = Unit.f30640a;
            AbstractC9148c.m39313a(randomAccessFile, null);
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                AbstractC9148c.m39313a(randomAccessFile, th5);
                throw th6;
            }
        }
    }

    /* JADX INFO: renamed from: L1 */
    public final void m26737L1() {
        this.isPausing = false;
        this.isCancelling = true;
        Call call = this.call;
        if (call != null) {
            call.cancel();
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    /* JADX INFO: renamed from: O1 */
    public final Map m26738O1() {
        long jLongValue;
        this.isPausing = true;
        Call call = this.call;
        if (call != null) {
            call.cancel();
        }
        InterfaceC1820g interfaceC1820g = this.destinationFile;
        if (interfaceC1820g != null) {
            Long lValueOf = Long.valueOf(interfaceC1820g.length());
            if (lValueOf.longValue() <= 0) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                jLongValue = lValueOf.longValue();
            } else {
                jLongValue = this.bytesWritten;
            }
        } else {
            jLongValue = this.bytesWritten;
        }
        return AbstractC7944L.m34330f(AbstractC8213r.m35247a("resumeData", String.valueOf(jLongValue)));
    }

    /* JADX INFO: renamed from: Q1 */
    public final Object m26739Q1(URI uri, FileSystemPath fileSystemPath, String str, DownloadTaskOptions downloadTaskOptions, InterfaceC8486c interfaceC8486c) {
        Map<String, String> headers;
        this.isPausing = false;
        this.isCancelling = false;
        try {
            long j10 = Long.parseLong(str);
            this.bytesWritten = j10;
            InterfaceC1820g interfaceC1820gM4963c = AbstractC1344l.m4963c(fileSystemPath, uri);
            this.destinationFile = interfaceC1820gM4963c;
            Request.Builder builder = new Request.Builder();
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Request.Builder builderUrl = builder.url(string);
            builderUrl.addHeader("Range", "bytes=" + j10 + "-");
            if (downloadTaskOptions != null && (headers = downloadTaskOptions.getHeaders()) != null) {
                for (Map.Entry<String, String> entry : headers.entrySet()) {
                    builderUrl.addHeader(entry.getKey(), entry.getValue());
                }
            }
            return m26728M1(builderUrl.build(), interfaceC1820gM4963c, true, j10, interfaceC8486c);
        } catch (NumberFormatException unused) {
            throw new C1354v();
        }
    }

    /* JADX INFO: renamed from: R1 */
    public final Object m26740R1(URI uri, FileSystemPath fileSystemPath, DownloadTaskOptions downloadTaskOptions, InterfaceC8486c interfaceC8486c) {
        Map<String, String> headers;
        this.isPausing = false;
        this.isCancelling = false;
        this.bytesWritten = 0L;
        InterfaceC1820g interfaceC1820gM4963c = AbstractC1344l.m4963c(fileSystemPath, uri);
        this.destinationFile = interfaceC1820gM4963c;
        Request.Builder builder = new Request.Builder();
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Request.Builder builderUrl = builder.url(string);
        if (downloadTaskOptions != null && (headers = downloadTaskOptions.getHeaders()) != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                builderUrl.addHeader(entry.getKey(), entry.getValue());
            }
        }
        return m26728M1(builderUrl.build(), interfaceC1820gM4963c, false, 0L, interfaceC8486c);
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    /* JADX INFO: renamed from: Y0 */
    public void mo26741Y0() {
        Call call = this.call;
        if (call != null) {
            call.cancel();
        }
    }
}
