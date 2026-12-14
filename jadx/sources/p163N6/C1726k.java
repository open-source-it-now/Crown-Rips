package p163N6;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.util.Base64;
import android.util.Log;
import ca.AbstractC4160a;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import expo.modules.filesystem.legacy.DeletingOptions;
import expo.modules.filesystem.legacy.DownloadOptionsLegacy;
import expo.modules.filesystem.legacy.EncodingType;
import expo.modules.filesystem.legacy.FileSystemUploadOptions;
import expo.modules.filesystem.legacy.FileSystemUploadType;
import expo.modules.filesystem.legacy.InfoOptionsLegacy;
import expo.modules.filesystem.legacy.MakeDirectoryOptions;
import expo.modules.filesystem.legacy.ReadingOptions;
import expo.modules.filesystem.legacy.RelocatingOptions;
import expo.modules.filesystem.legacy.WritingOptions;
import expo.modules.kotlin.services.FilePermissionService;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.math.BigInteger;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8007C;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import kotlin.reflect.InterfaceC8075o;
import kotlin.text.StringsKt;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.AbstractC8555n;
import okio.AbstractC8560s;
import okio.AbstractC8561t;
import okio.C8549h;
import okio.InterfaceC8538F;
import okio.InterfaceC8550i;
import okio.InterfaceC8551j;
import p031C6.C0328e;
import p190P9.AbstractC1958P;
import p190P9.AbstractC2003i;
import p190P9.AbstractC2007k;
import p190P9.C1995f0;
import p190P9.InterfaceC1956O;
import p259V6.InterfaceC2691s;
import p300Z.AbstractC3097a;
import p345c7.C4078a;
import p345c7.C4081d;
import p345c7.C4087j;
import p345c7.EnumC4082e;
import p357d7.C6024e;
import p360da.AbstractC6083a;
import p370e7.AbstractC6175g;
import p370e7.C6174f;
import p370e7.C6176h;
import p370e7.C6177i;
import p370e7.C6178j;
import p370e7.C6180l;
import p370e7.C6182n;
import p370e7.C6187s;
import p373ea.AbstractC6202a;
import p373ea.AbstractC6203b;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p409h8.C6763u;
import p421i7.C6845c;
import p462l8.AbstractC8209n;
import p462l8.C8206k;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p523q7.C8770b;
import p523q7.C8772c;
import p523q7.InterfaceC8764W;
import p535r7.AbstractC8887g;
import p535r7.AbstractC8888h;
import p535r7.C8884d;
import p573u8.AbstractC9148c;
import p627z.AbstractC9472c;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: N6.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0016\u0018\u00002\u00020\u0001:\u0005w\u0005xYyB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\b*\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J'\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\u0010H\u0003¢\u0006\u0004\b$\u0010%J'\u0010+\u001a\u00020\b2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\f2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\fH\u0002¢\u0006\u0004\b.\u0010/J/\u00107\u001a\u0002062\u0006\u00100\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u00102\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b7\u00108J'\u0010:\u001a\u0002092\u0006\u00103\u001a\u0002022\u0006\u00105\u001a\u0002042\u0006\u0010-\u001a\u00020\fH\u0002¢\u0006\u0004\b:\u0010;J\u001a\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010=\u001a\u00020<H\u0082@¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\fH\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020C2\u0006\u0010-\u001a\u00020\fH\u0002¢\u0006\u0004\bD\u0010EJ#\u0010G\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\u00072\n\b\u0002\u0010F\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\bG\u0010HJ!\u0010K\u001a\u00020J2\u0006\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010I\u001a\u00020)H\u0002¢\u0006\u0004\bK\u0010LJ\u0019\u0010M\u001a\u0004\u0018\u00010&2\u0006\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\bM\u0010NJ\u0013\u0010O\u001a\u00020\f*\u00020\u0007H\u0002¢\u0006\u0004\bO\u0010PJ\u0017\u0010Q\u001a\u00020\u00102\u0006\u0010F\u001a\u00020\u0010H\u0002¢\u0006\u0004\bQ\u0010RJ\u0017\u0010V\u001a\u00020U2\u0006\u0010T\u001a\u00020SH\u0002¢\u0006\u0004\bV\u0010WR\u0018\u0010[\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010^\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010]R \u0010c\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020`0_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010g\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010k\u001a\u00020h8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bi\u0010jR\u0014\u0010n\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bl\u0010mR\u0014\u0010p\u001a\u00020\f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bo\u0010mR\u0016\u0010s\u001a\u0004\u0018\u00010X8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bq\u0010rR\u0018\u0010v\u001a\u00020)*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bt\u0010u¨\u0006z"}, m34231d2 = {"LN6/k;", "Lh7/c;", "<init>", "()V", "Lh7/e;", "e", "()Lh7/e;", "Landroid/net/Uri;", "", "O", "(Landroid/net/Uri;)V", "N", "Ljava/io/File;", "dir", "T", "(Ljava/io/File;)V", "", "path", "Ljava/util/EnumSet;", "Lexpo/modules/kotlin/services/FilePermissionService$a;", "j0", "(Ljava/lang/String;)Ljava/util/EnumSet;", "uri", "l0", "(Landroid/net/Uri;)Ljava/util/EnumSet;", "k0", "permission", "errorMsg", "V", "(Landroid/net/Uri;Lexpo/modules/kotlin/services/FilePermissionService$a;Ljava/lang/String;)V", "U", "(Landroid/net/Uri;Lexpo/modules/kotlin/services/FilePermissionService$a;)V", "Ljava/io/InputStream;", "g0", "(Landroid/net/Uri;)Ljava/io/InputStream;", "resourceName", "h0", "(Ljava/lang/String;)Ljava/io/InputStream;", "LZ/a;", "documentFile", "outputDir", "", "copy", "n0", "(LZ/a;Ljava/io/File;Z)V", "file", "P", "(Ljava/io/File;)Landroid/net/Uri;", ImagesContract.URL, "fileUriString", "Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;", "options", "LN6/r;", "decorator", "Lokhttp3/Request;", "R", "(Ljava/lang/String;Ljava/lang/String;Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;LN6/r;)Lokhttp3/Request;", "Lokhttp3/RequestBody;", "Q", "(Lexpo/modules/filesystem/legacy/FileSystemUploadOptions;LN6/r;Ljava/io/File;)Lokhttp3/RequestBody;", "LN6/k$a;", "params", "", "S", "(LN6/k$a;Lo8/c;)Ljava/lang/Object;", "f0", "(Ljava/io/File;)Ljava/lang/String;", "", "Y", "(Ljava/io/File;)J", "uriStr", "a0", "(Landroid/net/Uri;Ljava/lang/String;)Ljava/io/InputStream;", "append", "Ljava/io/OutputStream;", "d0", "(Landroid/net/Uri;Z)Ljava/io/OutputStream;", "b0", "(Landroid/net/Uri;)LZ/a;", "m0", "(Landroid/net/Uri;)Ljava/io/File;", "i0", "(Ljava/lang/String;)Ljava/lang/String;", "Lokhttp3/Headers;", "headers", "Landroid/os/Bundle;", "o0", "(Lokhttp3/Headers;)Landroid/os/Bundle;", "Lokhttp3/OkHttpClient;", "d", "Lokhttp3/OkHttpClient;", "client", "LV6/s;", "LV6/s;", "dirPermissionsRequest", "", "LN6/k$e;", "f", "Ljava/util/Map;", "taskHandlers", "LP9/O;", "i", "LP9/O;", "moduleCoroutineScope", "Landroid/content/Context;", "X", "()Landroid/content/Context;", "context", "Z", "()Ljava/io/File;", "filesDirectory", "W", "cacheDirectory", "c0", "()Lokhttp3/OkHttpClient;", "okHttpClient", "e0", "(Landroid/net/Uri;)Z", "isSAFUri", "a", "b", "c", "expo-file-system_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public class C1726k extends AbstractC6740c {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private OkHttpClient client;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private InterfaceC2691s dirPermissionsRequest;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Map taskHandlers = new HashMap();

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final InterfaceC1956O moduleCoroutineScope = AbstractC1958P.m7654a(C1995f0.m7738a());

    /* JADX INFO: renamed from: N6.k$A */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class A implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final A f5621a = new A();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(MakeDirectoryOptions.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$A0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class A0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final A0 f5622a = new A0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$B */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class B implements Function1 {
        public B() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws IOException, C1719d {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            MakeDirectoryOptions makeDirectoryOptions = (MakeDirectoryOptions) objArr[1];
            Uri uri = Uri.parse(AbstractC1727l.m6790b((String) obj));
            C1726k c1726k = C1726k.this;
            Intrinsics.m34619d(uri);
            c1726k.m6672U(uri, FilePermissionService.EnumC6290a.WRITE);
            if (!Intrinsics.m34617b(uri.getScheme(), "file")) {
                throw new IOException("Unsupported scheme for location '" + uri + "'.");
            }
            File fileM6691m0 = C1726k.this.m6691m0(uri);
            boolean zIsDirectory = fileM6691m0.isDirectory();
            boolean intermediates = makeDirectoryOptions.getIntermediates();
            if ((intermediates ? fileM6691m0.mkdirs() : fileM6691m0.mkdir()) || (intermediates && zIsDirectory)) {
                return Unit.f30640a;
            }
            throw new C1719d(uri);
        }
    }

    /* JADX INFO: renamed from: N6.k$B0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class B0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final B0 f5624a = new B0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$C */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C implements Function2 {
        public C() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m6711a(Object[] objArr, InterfaceC2691s promise) throws C1723h, IOException, C1732q {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            Uri uri = Uri.parse(AbstractC1727l.m6790b((String) promise));
            C1726k c1726k = C1726k.this;
            Intrinsics.m34619d(uri);
            c1726k.m6672U(uri, FilePermissionService.EnumC6290a.READ);
            if (!Intrinsics.m34617b(uri.getScheme(), "file")) {
                if (C1726k.this.m6682e0(uri)) {
                    throw new C1732q();
                }
                throw new IOException("Unsupported scheme for location '" + uri + "'.");
            }
            File[] fileArrListFiles = C1726k.this.m6691m0(uri).listFiles();
            if (fileArrListFiles == null) {
                throw new C1723h(uri);
            }
            ArrayList arrayList = new ArrayList(fileArrListFiles.length);
            int length = fileArrListFiles.length;
            for (int i10 = 0; i10 < length; i10++) {
                File file = fileArrListFiles[i10];
                arrayList.add(file != null ? file.getName() : null);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws C1723h, IOException, C1732q {
            m6711a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: N6.k$C0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C0 f5626a = new C0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$D */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class D implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final D f5627a = new D();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$D0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class D0 implements Function0 {
        public D0() {
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Uri.fromFile(C1726k.this.m6677Z()) + "/";
        }
    }

    /* JADX INFO: renamed from: N6.k$E */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class E implements Function1 {
        public E() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C1723h, IOException, C1732q {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Uri uri = Uri.parse(AbstractC1727l.m6790b((String) objArr[0]));
            C1726k c1726k = C1726k.this;
            Intrinsics.m34619d(uri);
            c1726k.m6672U(uri, FilePermissionService.EnumC6290a.READ);
            if (!Intrinsics.m34617b(uri.getScheme(), "file")) {
                if (C1726k.this.m6682e0(uri)) {
                    throw new C1732q();
                }
                throw new IOException("Unsupported scheme for location '" + uri + "'.");
            }
            File[] fileArrListFiles = C1726k.this.m6691m0(uri).listFiles();
            if (fileArrListFiles == null) {
                throw new C1723h(uri);
            }
            ArrayList arrayList = new ArrayList(fileArrListFiles.length);
            int length = fileArrListFiles.length;
            for (int i10 = 0; i10 < length; i10++) {
                File file = fileArrListFiles[i10];
                arrayList.add(file != null ? file.getName() : null);
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: N6.k$E0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class E0 implements Function0 {
        public E0() {
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Uri.fromFile(C1726k.this.m6674W()) + "/";
        }
    }

    /* JADX INFO: renamed from: N6.k$F */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class F implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
            return Double.valueOf(AbstractC8056f.m34710e(BigInteger.valueOf(statFs.getBlockCountLong()).multiply(BigInteger.valueOf(statFs.getBlockSizeLong())).doubleValue(), Math.pow(2.0d, 53.0d) - ((double) 1)));
        }
    }

    /* JADX INFO: renamed from: N6.k$F0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class F0 implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return "asset:///";
        }
    }

    /* JADX INFO: renamed from: N6.k$G */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class G implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
            return Double.valueOf(AbstractC8056f.m34710e(BigInteger.valueOf(statFs.getAvailableBlocksLong()).multiply(BigInteger.valueOf(statFs.getBlockSizeLong())).doubleValue(), Math.pow(2.0d, 53.0d) - ((double) 1)));
        }
    }

    /* JADX INFO: renamed from: N6.k$G0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class G0 implements Function2 {
        public G0() {
        }

        /* JADX INFO: renamed from: a */
        public final void m6717a(Activity sender, C4087j payload) {
            Intrinsics.checkNotNullParameter(sender, "sender");
            Intrinsics.checkNotNullParameter(payload, "payload");
            int iM18481a = payload.m18481a();
            int iM18482b = payload.m18482b();
            Intent intentM18483c = payload.m18483c();
            if (iM18481a != 5394 || C1726k.this.dirPermissionsRequest == null) {
                return;
            }
            Bundle bundle = new Bundle();
            if (iM18482b != -1 || intentM18483c == null) {
                bundle.putBoolean("granted", false);
            } else {
                Uri data = intentM18483c.getData();
                int flags = intentM18483c.getFlags() & 3;
                if (data != null) {
                    C1726k.this.mo29572a().m10348D().getContentResolver().takePersistableUriPermission(data, flags);
                }
                bundle.putBoolean("granted", true);
                bundle.putString("directoryUri", String.valueOf(data));
            }
            InterfaceC2691s interfaceC2691s = C1726k.this.dirPermissionsRequest;
            if (interfaceC2691s != null) {
                interfaceC2691s.resolve(bundle);
            }
            C1726k.this.dirPermissionsRequest = null;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m6717a((Activity) obj, (C4087j) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: N6.k$H */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class H implements Function2 {
        public H() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m6718a(Object[] objArr, InterfaceC2691s promise) throws IOException, C1731p {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            String str = (String) promise;
            Uri uri = Uri.parse(AbstractC1727l.m6790b(str));
            C1726k c1726k = C1726k.this;
            Intrinsics.m34619d(uri);
            c1726k.m6672U(uri, FilePermissionService.EnumC6290a.WRITE);
            C1726k.this.m6672U(uri, FilePermissionService.EnumC6290a.READ);
            C1726k.this.m6665N(uri);
            if (!Intrinsics.m34617b(uri.getScheme(), "file")) {
                throw new C1731p(str);
            }
            C1726k.this.m6667P(C1726k.this.m6691m0(uri)).toString();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws IOException, C1731p {
            m6718a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: N6.k$H0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class H0 implements Function0 {
        public H0() {
        }

        /* JADX INFO: renamed from: a */
        public final void m6719a() {
            try {
                C1726k c1726k = C1726k.this;
                c1726k.m6671T(c1726k.m6677Z());
                C1726k c1726k2 = C1726k.this;
                c1726k2.m6671T(c1726k2.m6674W());
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m6719a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: N6.k$I */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class I implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final I f5634a = new I();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$I0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class I0 implements Function0 {
        public I0() {
        }

        /* JADX INFO: renamed from: a */
        public final void m6721a() {
            try {
                AbstractC1958P.m7656c(C1726k.this.moduleCoroutineScope, new C0328e(null, 1, null));
            } catch (IllegalStateException unused) {
                Log.e(AbstractC1727l.f5729a, "The scope does not have a job in it");
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m6721a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: N6.k$J */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class J implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final J f5636a = new J();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(InfoOptionsLegacy.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$J0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class J0 implements Interceptor {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC9767c f5637a;

        public J0(InterfaceC9767c interfaceC9767c) {
            this.f5637a = interfaceC9767c;
        }

        @Override // okhttp3.Interceptor
        public final Response intercept(Interceptor.Chain chain) {
            Intrinsics.checkNotNullParameter(chain, "chain");
            Response responseProceed = chain.proceed(chain.request());
            return responseProceed.newBuilder().body(new C9769d(responseProceed.body(), this.f5637a)).build();
        }
    }

    /* JADX INFO: renamed from: N6.k$K */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class K implements Function1 {
        public K() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws IOException, C1731p {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            String str = (String) objArr[0];
            Uri uri = Uri.parse(AbstractC1727l.m6790b(str));
            C1726k c1726k = C1726k.this;
            Intrinsics.m34619d(uri);
            c1726k.m6672U(uri, FilePermissionService.EnumC6290a.WRITE);
            C1726k.this.m6672U(uri, FilePermissionService.EnumC6290a.READ);
            C1726k.this.m6665N(uri);
            if (!Intrinsics.m34617b(uri.getScheme(), "file")) {
                throw new C1731p(str);
            }
            return C1726k.this.m6667P(C1726k.this.m6691m0(uri)).toString();
        }
    }

    /* JADX INFO: renamed from: N6.k$K0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class K0 extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f5639a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C9763a f5640b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C1726k f5641c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        K0(C9763a c9763a, C1726k c1726k, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f5640b = c9763a;
            this.f5641c = c1726k;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return new K0(this.f5640b, this.f5641c, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((K0) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            AbstractC8638b.m37196e();
            if (this.f5639a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(obj);
            C9763a c9763a = this.f5640b;
            DownloadOptionsLegacy downloadOptionsLegacyM6739a = c9763a.m6739a();
            Call callM6740b = c9763a.m6740b();
            File fileM6741c = c9763a.m6741c();
            boolean zM6742d = c9763a.m6742d();
            InterfaceC2691s interfaceC2691sM6743e = c9763a.m6743e();
            try {
                Response responseExecute = callM6740b.execute();
                ResponseBody responseBodyBody = responseExecute.body();
                Intrinsics.m34619d(responseBodyBody);
                BufferedInputStream bufferedInputStream = new BufferedInputStream(responseBodyBody.byteStream());
                FileOutputStream fileOutputStream = new FileOutputStream(fileM6741c, zM6742d);
                byte[] bArr = new byte[UserVerificationMethods.USER_VERIFY_ALL];
                C8007C c8007c = new C8007C();
                while (true) {
                    int i10 = bufferedInputStream.read(bArr);
                    c8007c.f30723a = i10;
                    if (i10 == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, i10);
                }
                Bundle bundle = new Bundle();
                C1726k c1726k = this.f5641c;
                bundle.putString("uri", Uri.fromFile(fileM6741c).toString());
                bundle.putInt("status", responseExecute.code());
                bundle.putBundle("headers", c1726k.m6695o0(responseExecute.headers()));
                Boolean boolM34579a = AbstractC7993b.m34579a(downloadOptionsLegacyM6739a.getMd5());
                if (!boolM34579a.booleanValue()) {
                    boolM34579a = null;
                }
                if (boolM34579a != null) {
                    bundle.putString("md5", c1726k.m6683f0(fileM6741c));
                }
                responseExecute.close();
                interfaceC2691sM6743e.resolve(bundle);
                return null;
            } catch (Exception e10) {
                if (callM6740b.getCanceled()) {
                    interfaceC2691sM6743e.resolve((Object) null);
                    return null;
                }
                String message = e10.getMessage();
                if (message != null) {
                    AbstractC7993b.m34581c(Log.e(AbstractC1727l.f5729a, message));
                }
                interfaceC2691sM6743e.reject(AbstractC1727l.f5729a, e10.getMessage(), e10);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: N6.k$L */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class L implements Function2 {
        public L() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m6724a(Object[] objArr, InterfaceC2691s promise) throws C1723h, IOException {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            Uri uri = Uri.parse(AbstractC1727l.m6790b((String) promise));
            C1726k c1726k = C1726k.this;
            Intrinsics.m34619d(uri);
            c1726k.m6672U(uri, FilePermissionService.EnumC6290a.READ);
            if (!C1726k.this.m6682e0(uri)) {
                throw new IOException("The URI '" + uri + "' is not a Storage Access Framework URI. Try using FileSystem.readDirectoryAsync instead.");
            }
            AbstractC3097a abstractC3097aM12089i = AbstractC3097a.m12089i(C1726k.this.m6675X(), uri);
            if (abstractC3097aM12089i == null || !abstractC3097aM12089i.mo12095f() || !abstractC3097aM12089i.mo12101n()) {
                throw new C1723h(uri);
            }
            AbstractC3097a[] abstractC3097aArrMo12105r = abstractC3097aM12089i.mo12105r();
            Intrinsics.checkNotNullExpressionValue(abstractC3097aArrMo12105r, "listFiles(...)");
            ArrayList arrayList = new ArrayList(abstractC3097aArrMo12105r.length);
            for (AbstractC3097a abstractC3097a : abstractC3097aArrMo12105r) {
                arrayList.add(abstractC3097a.mo12100m().toString());
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws C1723h, IOException {
            m6724a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: N6.k$M */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class M implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final M f5643a = new M();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$N */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class N implements Function1 {
        public N() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C1723h, IOException {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Uri uri = Uri.parse(AbstractC1727l.m6790b((String) objArr[0]));
            C1726k c1726k = C1726k.this;
            Intrinsics.m34619d(uri);
            c1726k.m6672U(uri, FilePermissionService.EnumC6290a.READ);
            if (!C1726k.this.m6682e0(uri)) {
                throw new IOException("The URI '" + uri + "' is not a Storage Access Framework URI. Try using FileSystem.readDirectoryAsync instead.");
            }
            AbstractC3097a abstractC3097aM12089i = AbstractC3097a.m12089i(C1726k.this.m6675X(), uri);
            if (abstractC3097aM12089i == null || !abstractC3097aM12089i.mo12095f() || !abstractC3097aM12089i.mo12101n()) {
                throw new C1723h(uri);
            }
            AbstractC3097a[] abstractC3097aArrMo12105r = abstractC3097aM12089i.mo12105r();
            Intrinsics.checkNotNullExpressionValue(abstractC3097aArrMo12105r, "listFiles(...)");
            ArrayList arrayList = new ArrayList(abstractC3097aArrMo12105r.length);
            for (AbstractC3097a abstractC3097a : abstractC3097aArrMo12105r) {
                arrayList.add(abstractC3097a.mo12100m().toString());
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: N6.k$O */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class O implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final O f5645a = new O();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$P */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class P implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final P f5646a = new P();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$Q */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Q implements Function1 {
        public Q() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws IOException, C1719d {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            String str = (String) objArr[1];
            Uri uri = Uri.parse(AbstractC1727l.m6790b((String) obj));
            C1726k c1726k = C1726k.this;
            Intrinsics.m34619d(uri);
            c1726k.m6672U(uri, FilePermissionService.EnumC6290a.WRITE);
            if (!C1726k.this.m6682e0(uri)) {
                throw new IOException("The URI '" + uri + "' is not a Storage Access Framework URI. Try using FileSystem.makeDirectoryAsync instead.");
            }
            AbstractC3097a abstractC3097aM6679b0 = C1726k.this.m6679b0(uri);
            if (abstractC3097aM6679b0 != null && !abstractC3097aM6679b0.mo12101n()) {
                throw new C1719d(uri);
            }
            AbstractC3097a abstractC3097aMo12092c = abstractC3097aM6679b0 != null ? abstractC3097aM6679b0.mo12092c(str) : null;
            if (abstractC3097aMo12092c != null) {
                return abstractC3097aMo12092c.mo12100m().toString();
            }
            throw new C1719d(null);
        }
    }

    /* JADX INFO: renamed from: N6.k$R */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class R implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final R f5648a = new R();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$S */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class S implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final S f5649a = new S();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$T */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class T implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final T f5650a = new T();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$U */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class U implements Function1 {
        public U() {
        }

        /* JADX WARN: Code duplicated, block: B:42:0x0131 A[Catch: FileNotFoundException -> 0x017b, TryCatch #0 {FileNotFoundException -> 0x017b, blocks: (B:28:0x00f6, B:30:0x00fc, B:35:0x010b, B:37:0x0111, B:44:0x0139, B:46:0x015f, B:48:0x0175, B:49:0x017a, B:38:0x0120, B:41:0x0127, B:42:0x0131), top: B:52:0x00f6 }] */
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws IOException {
            Uri uri;
            InputStream inputStreamM6685h0;
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            InfoOptionsLegacy infoOptionsLegacy = (InfoOptionsLegacy) objArr[1];
            String strM6790b = AbstractC1727l.m6790b((String) obj);
            Uri uri2 = Uri.parse(strM6790b);
            if (Intrinsics.m34617b(uri2.getScheme(), "file")) {
                C1726k c1726k = C1726k.this;
                Intrinsics.m34620e(strM6790b, "null cannot be cast to non-null type kotlin.String");
                strM6790b = c1726k.m6686i0(strM6790b);
                uri = Uri.parse(strM6790b);
            } else {
                uri = uri2;
            }
            C1726k c1726k2 = C1726k.this;
            Intrinsics.m34619d(uri);
            c1726k2.m6672U(uri, FilePermissionService.EnumC6290a.READ);
            if (Intrinsics.m34617b(uri2.getScheme(), "file")) {
                C1726k c1726k3 = C1726k.this;
                Intrinsics.m34619d(uri);
                File fileM6691m0 = c1726k3.m6691m0(uri);
                if (!fileM6691m0.exists()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("exists", false);
                    bundle.putBoolean("isDirectory", false);
                    return bundle;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("exists", true);
                bundle2.putBoolean("isDirectory", fileM6691m0.isDirectory());
                bundle2.putString("uri", Uri.fromFile(fileM6691m0).toString());
                bundle2.putDouble("size", C1726k.this.m6676Y(fileM6691m0));
                bundle2.putDouble("modificationTime", fileM6691m0.lastModified() * 0.001d);
                Boolean md5 = infoOptionsLegacy.getMd5();
                if (!Intrinsics.m34617b(md5, Boolean.TRUE)) {
                    md5 = null;
                }
                if (md5 != null) {
                    bundle2.putString("md5", C1726k.this.m6683f0(fileM6691m0));
                }
                return bundle2;
            }
            if (!Intrinsics.m34617b(uri2.getScheme(), FirebaseAnalytics.Param.CONTENT) && !Intrinsics.m34617b(uri2.getScheme(), "asset") && uri2.getScheme() != null) {
                throw new IOException("Unsupported scheme for location '" + uri2 + "'.");
            }
            try {
                String scheme = uri2.getScheme();
                if (scheme == null) {
                    inputStreamM6685h0 = C1726k.this.m6685h0(strM6790b);
                } else {
                    int iHashCode = scheme.hashCode();
                    if (iHashCode != 93121264) {
                        if (iHashCode == 951530617 && scheme.equals(FirebaseAnalytics.Param.CONTENT)) {
                            inputStreamM6685h0 = C1726k.this.m6675X().getContentResolver().openInputStream(uri2);
                        } else {
                            inputStreamM6685h0 = C1726k.this.m6685h0(strM6790b);
                        }
                    } else if (scheme.equals("asset")) {
                        C1726k c1726k4 = C1726k.this;
                        Intrinsics.m34619d(uri2);
                        inputStreamM6685h0 = c1726k4.m6684g0(uri2);
                    } else {
                        inputStreamM6685h0 = C1726k.this.m6685h0(strM6790b);
                    }
                }
                if (inputStreamM6685h0 == null) {
                    throw new FileNotFoundException();
                }
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("exists", true);
                bundle3.putBoolean("isDirectory", false);
                bundle3.putString("uri", uri2.toString());
                bundle3.putDouble("size", inputStreamM6685h0.available());
                if (Intrinsics.m34617b(infoOptionsLegacy.getMd5(), Boolean.TRUE)) {
                    char[] cArrM18709a = AbstractC4160a.m18709a(AbstractC6083a.m25809d(inputStreamM6685h0));
                    Intrinsics.checkNotNullExpressionValue(cArrM18709a, "encodeHex(...)");
                    bundle3.putString("md5", new String(cArrM18709a));
                }
                return bundle3;
            } catch (FileNotFoundException unused) {
                Bundle bundle4 = new Bundle();
                bundle4.putBoolean("exists", false);
                bundle4.putBoolean("isDirectory", false);
                return bundle4;
            }
        }
    }

    /* JADX INFO: renamed from: N6.k$V */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class V implements Function1 {
        public V() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws IOException, C1720e {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            String str = (String) objArr[2];
            String str2 = (String) obj2;
            Uri uri = Uri.parse(AbstractC1727l.m6790b((String) obj));
            C1726k c1726k = C1726k.this;
            Intrinsics.m34619d(uri);
            c1726k.m6672U(uri, FilePermissionService.EnumC6290a.WRITE);
            if (!C1726k.this.m6682e0(uri)) {
                throw new IOException("The URI '" + uri + "' is not a Storage Access Framework URI.");
            }
            AbstractC3097a abstractC3097aM6679b0 = C1726k.this.m6679b0(uri);
            if (abstractC3097aM6679b0 == null || !abstractC3097aM6679b0.mo12101n()) {
                throw new C1720e(uri);
            }
            AbstractC3097a abstractC3097aMo12093d = abstractC3097aM6679b0.mo12093d(str, str2);
            if (abstractC3097aMo12093d != null) {
                return abstractC3097aMo12093d.mo12100m().toString();
            }
            throw new C1720e(null);
        }
    }

    /* JADX INFO: renamed from: N6.k$W */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class W implements Function2 {
        public W() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m6735a(Object[] objArr, InterfaceC2691s promise) {
            Call callM6753a;
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            C9771e c9771e = (C9771e) C1726k.this.taskHandlers.get((String) promise);
            if (c9771e == null || (callM6753a = c9771e.m6753a()) == null) {
                return;
            }
            callM6753a.cancel();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m6735a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: N6.k$X */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class X implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final X f5654a = new X();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$Y */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Y implements Function1 {
        public Y() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Call callM6753a;
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            C9771e c9771e = (C9771e) C1726k.this.taskHandlers.get((String) objArr[0]);
            if (c9771e == null || (callM6753a = c9771e.m6753a()) == null) {
                return null;
            }
            callM6753a.cancel();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: N6.k$Z */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Z implements Function2 {
        public Z() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m6738a(Object[] objArr, InterfaceC2691s promise) throws C1721f, IOException {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            String str = (String) promise;
            C9771e c9771e = (C9771e) C1726k.this.taskHandlers.get(str);
            if (c9771e == null) {
                throw new IOException("No download object available");
            }
            if (!(c9771e instanceof C9765b)) {
                throw new C1721f();
            }
            c9771e.m6753a().cancel();
            C1726k.this.taskHandlers.remove(str);
            new Bundle().putString("resumeData", String.valueOf(C1726k.this.m6691m0(((C9765b) c9771e).m6745b()).length()));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws C1721f, IOException {
            m6738a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: N6.k$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C9763a {

        /* JADX INFO: renamed from: a */
        private final DownloadOptionsLegacy f5657a;

        /* JADX INFO: renamed from: b */
        private final Call f5658b;

        /* JADX INFO: renamed from: c */
        private final File f5659c;

        /* JADX INFO: renamed from: d */
        private final boolean f5660d;

        /* JADX INFO: renamed from: e */
        private final InterfaceC2691s f5661e;

        public C9763a(DownloadOptionsLegacy options, Call call, File file, boolean z10, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(promise, "promise");
            this.f5657a = options;
            this.f5658b = call;
            this.f5659c = file;
            this.f5660d = z10;
            this.f5661e = promise;
        }

        /* JADX INFO: renamed from: a */
        public final DownloadOptionsLegacy m6739a() {
            return this.f5657a;
        }

        /* JADX INFO: renamed from: b */
        public final Call m6740b() {
            return this.f5658b;
        }

        /* JADX INFO: renamed from: c */
        public final File m6741c() {
            return this.f5659c;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m6742d() {
            return this.f5660d;
        }

        /* JADX INFO: renamed from: e */
        public final InterfaceC2691s m6743e() {
            return this.f5661e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C9763a)) {
                return false;
            }
            C9763a c9763a = (C9763a) obj;
            return Intrinsics.m34617b(this.f5657a, c9763a.f5657a) && Intrinsics.m34617b(this.f5658b, c9763a.f5658b) && Intrinsics.m34617b(this.f5659c, c9763a.f5659c) && this.f5660d == c9763a.f5660d && Intrinsics.m34617b(this.f5661e, c9763a.f5661e);
        }

        public int hashCode() {
            return (((((((this.f5657a.hashCode() * 31) + this.f5658b.hashCode()) * 31) + this.f5659c.hashCode()) * 31) + Boolean.hashCode(this.f5660d)) * 31) + this.f5661e.hashCode();
        }

        public String toString() {
            return "DownloadResumableTaskParams(options=" + this.f5657a + ", call=" + this.f5658b + ", file=" + this.f5659c + ", isResume=" + this.f5660d + ", promise=" + this.f5661e + ")";
        }
    }

    /* JADX INFO: renamed from: N6.k$a0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9764a0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9764a0 f5662a = new C9764a0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C9765b extends C9771e {

        /* JADX INFO: renamed from: b */
        private final Uri f5663b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C9765b(Uri fileUri, Call call) {
            super(call);
            Intrinsics.checkNotNullParameter(fileUri, "fileUri");
            Intrinsics.checkNotNullParameter(call, "call");
            this.f5663b = fileUri;
        }

        /* JADX INFO: renamed from: b */
        public final Uri m6745b() {
            return this.f5663b;
        }
    }

    /* JADX INFO: renamed from: N6.k$b0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9766b0 implements Function1 {
        public C9766b0() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C1721f, IOException {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            String str = (String) objArr[0];
            C9771e c9771e = (C9771e) C1726k.this.taskHandlers.get(str);
            if (c9771e == null) {
                throw new IOException("No download object available");
            }
            if (!(c9771e instanceof C9765b)) {
                throw new C1721f();
            }
            c9771e.m6753a().cancel();
            C1726k.this.taskHandlers.remove(str);
            File fileM6691m0 = C1726k.this.m6691m0(((C9765b) c9771e).m6745b());
            Bundle bundle = new Bundle();
            bundle.putString("resumeData", String.valueOf(fileM6691m0.length()));
            return bundle;
        }
    }

    /* JADX INFO: renamed from: N6.k$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC9767c {
        /* JADX INFO: renamed from: a */
        void mo6747a(long j10, long j11, boolean z10);
    }

    /* JADX INFO: renamed from: N6.k$c0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9768c0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9768c0 f5665a = new C9768c0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C9769d extends ResponseBody {

        /* JADX INFO: renamed from: a */
        private final ResponseBody f5666a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC9767c f5667b;

        /* JADX INFO: renamed from: c */
        private InterfaceC8551j f5668c;

        /* JADX INFO: renamed from: N6.k$d$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a extends AbstractC8555n {

            /* JADX INFO: renamed from: a */
            private long f5669a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C9769d f5670b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(InterfaceC8538F interfaceC8538F, C9769d c9769d) {
                super(interfaceC8538F);
                this.f5670b = c9769d;
            }

            @Override // okio.AbstractC8555n, okio.InterfaceC8538F
            public long read(C8549h sink, long j10) {
                Intrinsics.checkNotNullParameter(sink, "sink");
                long j11 = super.read(sink, j10);
                this.f5669a += j11 != -1 ? j11 : 0L;
                InterfaceC9767c interfaceC9767c = this.f5670b.f5667b;
                long j12 = this.f5669a;
                ResponseBody responseBody = this.f5670b.f5666a;
                interfaceC9767c.mo6747a(j12, responseBody != null ? responseBody.getContentLength() : -1L, j11 == -1);
                return j11;
            }
        }

        public C9769d(ResponseBody responseBody, InterfaceC9767c progressListener) {
            Intrinsics.checkNotNullParameter(progressListener, "progressListener");
            this.f5666a = responseBody;
            this.f5667b = progressListener;
        }

        /* JADX INFO: renamed from: h */
        private final InterfaceC8538F m6751h(InterfaceC8538F interfaceC8538F) {
            return new a(interfaceC8538F, this);
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: contentLength */
        public long getContentLength() {
            ResponseBody responseBody = this.f5666a;
            if (responseBody != null) {
                return responseBody.getContentLength();
            }
            return -1L;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: contentType */
        public MediaType get$contentType() {
            ResponseBody responseBody = this.f5666a;
            if (responseBody != null) {
                return responseBody.get$contentType();
            }
            return null;
        }

        @Override // okhttp3.ResponseBody
        /* JADX INFO: renamed from: source */
        public InterfaceC8551j getBodySource() {
            InterfaceC8551j interfaceC8551j = this.f5668c;
            if (interfaceC8551j != null) {
                return interfaceC8551j;
            }
            ResponseBody responseBody = this.f5666a;
            Intrinsics.m34619d(responseBody);
            return AbstractC8560s.m37040d(m6751h(responseBody.getBodySource()));
        }
    }

    /* JADX INFO: renamed from: N6.k$d0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9770d0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9770d0 f5671a = new C9770d0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(ReadingOptions.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class C9771e {

        /* JADX INFO: renamed from: a */
        private final Call f5672a;

        public C9771e(Call call) {
            Intrinsics.checkNotNullParameter(call, "call");
            this.f5672a = call;
        }

        /* JADX INFO: renamed from: a */
        public final Call m6753a() {
            return this.f5672a;
        }
    }

    /* JADX INFO: renamed from: N6.k$e0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9772e0 implements Function1 {
        public C9772e0() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws IOException {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            ReadingOptions readingOptions = (ReadingOptions) objArr[1];
            String str = (String) obj;
            Uri uri = Uri.parse(AbstractC1727l.m6790b(str));
            C1726k c1726k = C1726k.this;
            Intrinsics.m34619d(uri);
            c1726k.m6672U(uri, FilePermissionService.EnumC6290a.READ);
            EncodingType encoding = readingOptions.getEncoding();
            InputStream inputStreamM6678a0 = C1726k.this.m6678a0(uri, str);
            try {
                String strM6793c = AbstractC1728m.m6793c(inputStreamM6678a0, encoding, readingOptions);
                AbstractC9148c.m39313a(inputStreamM6678a0, null);
                return strM6793c;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC9148c.m39313a(inputStreamM6678a0, th);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: N6.k$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class C9773f {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5674a;

        static {
            int[] iArr = new int[FileSystemUploadType.values().length];
            try {
                iArr[FileSystemUploadType.BINARY_CONTENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FileSystemUploadType.MULTIPART.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f5674a = iArr;
        }
    }

    /* JADX INFO: renamed from: N6.k$f0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9774f0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9774f0 f5675a = new C9774f0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9775g implements Callback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC2691s f5676a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C1726k f5677b;

        C9775g(InterfaceC2691s interfaceC2691s, C1726k c1726k) {
            this.f5676a = interfaceC2691s;
            this.f5677b = c1726k;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e10) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(e10, "e");
            Log.e(AbstractC1727l.f5729a, String.valueOf(e10.getMessage()));
            this.f5676a.reject(AbstractC1727l.f5729a, e10.getMessage(), e10);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            Bundle bundle = new Bundle();
            C1726k c1726k = this.f5677b;
            ResponseBody responseBodyBody = response.body();
            bundle.putString("body", responseBodyBody != null ? responseBodyBody.string() : null);
            bundle.putInt("status", response.code());
            bundle.putBundle("headers", c1726k.m6695o0(response.headers()));
            response.close();
            this.f5676a.resolve(bundle);
        }
    }

    /* JADX INFO: renamed from: N6.k$g0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9776g0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9776g0 f5678a = new C9776g0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C9777h implements InterfaceC1733r {

        /* JADX INFO: renamed from: a */
        public static final C9777h f5679a = new C9777h();

        C9777h() {
        }

        @Override // p163N6.InterfaceC1733r
        /* JADX INFO: renamed from: a */
        public final RequestBody mo6757a(RequestBody requestBody) {
            Intrinsics.checkNotNullParameter(requestBody, "requestBody");
            return requestBody;
        }
    }

    /* JADX INFO: renamed from: N6.k$h0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9778h0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9778h0 f5680a = new C9778h0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(WritingOptions.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9779i implements Callback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC2691s f5681a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C1726k f5682b;

        C9779i(InterfaceC2691s interfaceC2691s, C1726k c1726k) {
            this.f5681a = interfaceC2691s;
            this.f5682b = c1726k;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e10) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(e10, "e");
            if (call.getCanceled()) {
                this.f5681a.resolve((Object) null);
            } else {
                Log.e(AbstractC1727l.f5729a, String.valueOf(e10.getMessage()));
                this.f5681a.reject(AbstractC1727l.f5729a, e10.getMessage(), e10);
            }
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            Bundle bundle = new Bundle();
            ResponseBody responseBodyBody = response.body();
            C1726k c1726k = this.f5682b;
            bundle.putString("body", responseBodyBody != null ? responseBodyBody.string() : null);
            bundle.putInt("status", response.code());
            bundle.putBundle("headers", c1726k.m6695o0(response.headers()));
            response.close();
            this.f5681a.resolve(bundle);
        }
    }

    /* JADX INFO: renamed from: N6.k$i0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9780i0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9780i0 f5683a = new C9780i0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemUploadOptions.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9781j implements InterfaceC1717b {

        /* JADX INFO: renamed from: a */
        private long f5684a = -1;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f5685b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C1726k f5686c;

        C9781j(String str, C1726k c1726k) {
            this.f5685b = str;
            this.f5686c = c1726k;
        }

        @Override // p163N6.InterfaceC1717b
        /* JADX INFO: renamed from: a */
        public void mo6651a(long j10, long j11) {
            Bundle bundle = new Bundle();
            Bundle bundle2 = new Bundle();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis > this.f5684a + 100 || j10 == j11) {
                this.f5684a = jCurrentTimeMillis;
                bundle2.putDouble("totalBytesSent", j10);
                bundle2.putDouble("totalBytesExpectedToSend", j11);
                bundle.putString("uuid", this.f5685b);
                bundle.putBundle(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, bundle2);
                this.f5686c.m29575i("expo-file-system.uploadProgress", bundle);
            }
        }
    }

    /* JADX INFO: renamed from: N6.k$j0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9782j0 implements Function2 {
        public C9782j0() {
        }

        /* JADX INFO: renamed from: a */
        public final void m6760a(Object[] objArr, InterfaceC2691s promise) throws IOException {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            Object obj3 = objArr[2];
            FileSystemUploadOptions fileSystemUploadOptions = (FileSystemUploadOptions) objArr[3];
            String str = (String) obj3;
            C9781j c9781j = new C9781j(str, C1726k.this);
            C1726k c1726k = C1726k.this;
            Request requestM6669R = c1726k.m6669R((String) obj, (String) obj2, fileSystemUploadOptions, new C9783k(c9781j));
            OkHttpClient okHttpClientM6680c0 = C1726k.this.m6680c0();
            Intrinsics.m34619d(okHttpClientM6680c0);
            Call callNewCall = okHttpClientM6680c0.newCall(requestM6669R);
            C1726k.this.taskHandlers.put(str, new C9771e(callNewCall));
            callNewCall.enqueue(new C9779i(promise, C1726k.this));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws IOException {
            m6760a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: N6.k$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C9783k implements InterfaceC1733r {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC1717b f5688a;

        C9783k(InterfaceC1717b interfaceC1717b) {
            this.f5688a = interfaceC1717b;
        }

        @Override // p163N6.InterfaceC1733r
        /* JADX INFO: renamed from: a */
        public final RequestBody mo6757a(RequestBody requestBody) {
            Intrinsics.checkNotNullParameter(requestBody, "requestBody");
            return new C1716a(requestBody, this.f5688a);
        }
    }

    /* JADX INFO: renamed from: N6.k$k0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9784k0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9784k0 f5689a = new C9784k0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9785l implements Callback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC2691s f5690a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C1726k f5691b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Uri f5692c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ DownloadOptionsLegacy f5693d;

        C9785l(InterfaceC2691s interfaceC2691s, C1726k c1726k, Uri uri, DownloadOptionsLegacy downloadOptionsLegacy) {
            this.f5690a = interfaceC2691s;
            this.f5691b = c1726k;
            this.f5692c = uri;
            this.f5693d = downloadOptionsLegacy;
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e10) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(e10, "e");
            Log.e(AbstractC1727l.f5729a, String.valueOf(e10.getMessage()));
            this.f5690a.reject(AbstractC1727l.f5729a, e10.getMessage(), e10);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(response, "response");
            C1726k c1726k = this.f5691b;
            Uri uri = this.f5692c;
            Intrinsics.m34619d(uri);
            File fileM6691m0 = c1726k.m6691m0(uri);
            fileM6691m0.delete();
            InterfaceC8550i interfaceC8550iM37039c = AbstractC8560s.m37039c(AbstractC8561t.m37052e(fileM6691m0, false, 1, null));
            ResponseBody responseBodyBody = response.body();
            Intrinsics.m34619d(responseBodyBody);
            interfaceC8550iM37039c.mo36961P0(responseBodyBody.getBodySource());
            interfaceC8550iM37039c.close();
            Bundle bundle = new Bundle();
            C1726k c1726k2 = this.f5691b;
            DownloadOptionsLegacy downloadOptionsLegacy = this.f5693d;
            bundle.putString("uri", Uri.fromFile(fileM6691m0).toString());
            bundle.putInt("status", response.code());
            bundle.putBundle("headers", c1726k2.m6695o0(response.headers()));
            if (downloadOptionsLegacy.getMd5()) {
                bundle.putString("md5", c1726k2.m6683f0(fileM6691m0));
            }
            response.close();
            this.f5690a.resolve(bundle);
        }
    }

    /* JADX INFO: renamed from: N6.k$l0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class l0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final l0 f5694a = new l0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C9786m extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f5695a;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C9763a f5697c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C9786m(C9763a c9763a, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f5697c = c9763a;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C1726k.this.new C9786m(this.f5697c, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((C9786m) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f5695a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                C1726k c1726k = C1726k.this;
                C9763a c9763a = this.f5697c;
                this.f5695a = 1;
                if (c1726k.m6670S(c9763a, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: N6.k$m0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class m0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final m0 f5698a = new m0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(DownloadOptionsLegacy.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9787n implements InterfaceC9767c {

        /* JADX INFO: renamed from: a */
        private long f5699a = -1;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f5700b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f5701c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C1726k f5702d;

        C9787n(String str, String str2, C1726k c1726k) {
            this.f5700b = str;
            this.f5701c = str2;
            this.f5702d = c1726k;
        }

        @Override // p163N6.C1726k.InterfaceC9767c
        /* JADX INFO: renamed from: a */
        public void mo6747a(long j10, long j11, boolean z10) {
            Bundle bundle = new Bundle();
            Bundle bundle2 = new Bundle();
            String str = this.f5700b;
            long j12 = j10 + (str != null ? Long.parseLong(str) : 0L);
            String str2 = this.f5700b;
            long j13 = j11 + (str2 != null ? Long.parseLong(str2) : 0L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis > this.f5699a + 100 || j12 == j13) {
                this.f5699a = jCurrentTimeMillis;
                bundle2.putDouble("totalBytesWritten", j12);
                bundle2.putDouble("totalBytesExpectedToWrite", j13);
                bundle.putString("uuid", this.f5701c);
                bundle.putBundle(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, bundle2);
                this.f5702d.m29575i("expo-file-system.downloadProgress", bundle);
            }
        }
    }

    /* JADX INFO: renamed from: N6.k$n0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class n0 implements Function2 {
        public n0() {
        }

        /* JADX INFO: renamed from: a */
        public final void m6764a(Object[] objArr, InterfaceC2691s promise) throws C6024e, IOException {
            Call callNewCall;
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            DownloadOptionsLegacy downloadOptionsLegacy = (DownloadOptionsLegacy) objArr[2];
            String str = (String) obj;
            Uri uri = Uri.parse(AbstractC1727l.m6790b((String) obj2));
            C1726k c1726k = C1726k.this;
            Intrinsics.m34619d(uri);
            c1726k.m6672U(uri, FilePermissionService.EnumC6290a.WRITE);
            C1726k.this.m6665N(uri);
            if (!StringsKt.m34864Q(str, ":", false, 2, null)) {
                Context contextM6675X = C1726k.this.m6675X();
                InputStream inputStreamOpenRawResource = contextM6675X.getResources().openRawResource(contextM6675X.getResources().getIdentifier(str, "raw", contextM6675X.getPackageName()));
                Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
                InterfaceC8551j interfaceC8551jM37040d = AbstractC8560s.m37040d(AbstractC8560s.m37046j(inputStreamOpenRawResource));
                File fileM6691m0 = C1726k.this.m6691m0(uri);
                fileM6691m0.delete();
                InterfaceC8550i interfaceC8550iM37039c = AbstractC8560s.m37039c(AbstractC8561t.m37052e(fileM6691m0, false, 1, null));
                interfaceC8550iM37039c.mo36961P0(interfaceC8551jM37040d);
                interfaceC8550iM37039c.close();
                Bundle bundle = new Bundle();
                bundle.putString("uri", Uri.fromFile(fileM6691m0).toString());
                boolean md5 = downloadOptionsLegacy.getMd5();
                if ((md5 ? Boolean.valueOf(md5) : null) != null) {
                    bundle.putString("md5", C1726k.this.m6683f0(fileM6691m0));
                }
                promise.resolve(bundle);
                return;
            }
            if (!Intrinsics.m34617b("file", uri.getScheme())) {
                throw new IOException("Unsupported scheme for location '" + uri + "'.");
            }
            Request.Builder builderUrl = new Request.Builder().url(str);
            if (downloadOptionsLegacy.getHeaders() != null) {
                for (Map.Entry<String, String> entry : downloadOptionsLegacy.getHeaders().entrySet()) {
                    builderUrl.addHeader(entry.getKey(), entry.getValue());
                }
            }
            OkHttpClient okHttpClientM6680c0 = C1726k.this.m6680c0();
            if (okHttpClientM6680c0 == null || (callNewCall = okHttpClientM6680c0.newCall(builderUrl.build())) == null) {
                promise.mo10391g(new C1729n());
            } else {
                callNewCall.enqueue(new C9785l(promise, C1726k.this, uri, downloadOptionsLegacy));
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws C6024e, IOException {
            m6764a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: N6.k$o, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9788o implements Function1 {
        public C9788o() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws IOException {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            WritingOptions writingOptions = (WritingOptions) objArr[2];
            String str = (String) obj2;
            Uri uri = Uri.parse(AbstractC1727l.m6790b((String) obj));
            C1726k c1726k = C1726k.this;
            Intrinsics.m34619d(uri);
            c1726k.m6672U(uri, FilePermissionService.EnumC6290a.WRITE);
            EncodingType encoding = writingOptions.getEncoding();
            OutputStream outputStreamM6681d0 = C1726k.this.m6681d0(uri, writingOptions.getAppend());
            try {
                if (encoding == EncodingType.BASE64) {
                    outputStreamM6681d0.write(Base64.decode(str, 0));
                } else {
                    OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStreamM6681d0);
                    try {
                        outputStreamWriter.write(str);
                        Unit unit = Unit.f30640a;
                        AbstractC9148c.m39313a(outputStreamWriter, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC9148c.m39313a(outputStreamWriter, th);
                            throw th2;
                        }
                    }
                }
                Unit unit2 = Unit.f30640a;
                AbstractC9148c.m39313a(outputStreamM6681d0, null);
                return Unit.f30640a;
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    AbstractC9148c.m39313a(outputStreamM6681d0, th3);
                    throw th4;
                }
            }
        }
    }

    /* JADX INFO: renamed from: N6.k$o0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class o0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final o0 f5705a = new o0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$p, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9789p implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9789p f5706a = new C9789p();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$p0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class p0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final p0 f5707a = new p0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$q, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9790q implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9790q f5708a = new C9790q();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(DeletingOptions.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$q0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class q0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final q0 f5709a = new q0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$r, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9791r implements Function1 {
        public C9791r() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C1725j, IOException {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            DeletingOptions deletingOptions = (DeletingOptions) objArr[1];
            Uri uri = Uri.parse(AbstractC1727l.m6790b((String) obj));
            Uri uriWithAppendedPath = Uri.withAppendedPath(uri, "..");
            C1726k c1726k = C1726k.this;
            Intrinsics.m34619d(uriWithAppendedPath);
            c1726k.m6673V(uriWithAppendedPath, FilePermissionService.EnumC6290a.WRITE, "Location '" + uri + "' isn't deletable.");
            if (Intrinsics.m34617b(uri.getScheme(), "file")) {
                C1726k c1726k2 = C1726k.this;
                Intrinsics.m34619d(uri);
                File fileM6691m0 = c1726k2.m6691m0(uri);
                if (fileM6691m0.exists()) {
                    AbstractC6202a.m26604j(fileM6691m0);
                } else if (!deletingOptions.getIdempotent()) {
                    throw new C1725j(uri);
                }
            } else {
                C1726k c1726k3 = C1726k.this;
                Intrinsics.m34619d(uri);
                if (!c1726k3.m6682e0(uri)) {
                    throw new IOException("Unsupported scheme for location '" + uri + "'.");
                }
                AbstractC3097a abstractC3097aM6679b0 = C1726k.this.m6679b0(uri);
                if (abstractC3097aM6679b0 != null && abstractC3097aM6679b0.mo12095f()) {
                    abstractC3097aM6679b0.mo12094e();
                } else if (!deletingOptions.getIdempotent()) {
                    throw new C1725j(uri);
                }
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: N6.k$r0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class r0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final r0 f5711a = new r0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(DownloadOptionsLegacy.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$s, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9792s implements Function2 {
        public C9792s() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m6773a(Object[] objArr, InterfaceC2691s promise) throws C1722g, IOException {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            RelocatingOptions relocatingOptions = (RelocatingOptions) promise;
            Uri uri = Uri.parse(AbstractC1727l.m6790b(relocatingOptions.getFrom()));
            C1726k c1726k = C1726k.this;
            Uri uriWithAppendedPath = Uri.withAppendedPath(uri, "..");
            Intrinsics.checkNotNullExpressionValue(uriWithAppendedPath, "withAppendedPath(...)");
            FilePermissionService.EnumC6290a enumC6290a = FilePermissionService.EnumC6290a.WRITE;
            c1726k.m6673V(uriWithAppendedPath, enumC6290a, "Location '" + uri + "' isn't movable.");
            Uri uri2 = Uri.parse(AbstractC1727l.m6790b(relocatingOptions.getTo()));
            C1726k c1726k2 = C1726k.this;
            Intrinsics.m34619d(uri2);
            c1726k2.m6672U(uri2, enumC6290a);
            if (Intrinsics.m34617b(uri.getScheme(), "file")) {
                C1726k c1726k3 = C1726k.this;
                Intrinsics.m34619d(uri);
                if (!c1726k3.m6691m0(uri).renameTo(C1726k.this.m6691m0(uri2))) {
                    throw new C1722g(uri, uri2);
                }
                return;
            }
            C1726k c1726k4 = C1726k.this;
            Intrinsics.m34619d(uri);
            if (!c1726k4.m6682e0(uri)) {
                throw new IOException("Unsupported scheme for location '" + uri + "'.");
            }
            AbstractC3097a abstractC3097aM6679b0 = C1726k.this.m6679b0(uri);
            if (abstractC3097aM6679b0 == null || !abstractC3097aM6679b0.mo12095f()) {
                throw new C1722g(uri, uri2);
            }
            C1726k.this.m6693n0(abstractC3097aM6679b0, C1726k.this.m6691m0(uri2), false);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws C1722g, IOException {
            m6773a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: N6.k$s0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class s0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final s0 f5713a = new s0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$t, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9793t implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9793t f5714a = new C9793t();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(RelocatingOptions.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$t0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class t0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final t0 f5715a = new t0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$u, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9794u implements Function1 {
        public C9794u() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C1722g, IOException {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            RelocatingOptions relocatingOptions = (RelocatingOptions) objArr[0];
            Uri uri = Uri.parse(AbstractC1727l.m6790b(relocatingOptions.getFrom()));
            C1726k c1726k = C1726k.this;
            Uri uriWithAppendedPath = Uri.withAppendedPath(uri, "..");
            Intrinsics.checkNotNullExpressionValue(uriWithAppendedPath, "withAppendedPath(...)");
            FilePermissionService.EnumC6290a enumC6290a = FilePermissionService.EnumC6290a.WRITE;
            c1726k.m6673V(uriWithAppendedPath, enumC6290a, "Location '" + uri + "' isn't movable.");
            Uri uri2 = Uri.parse(AbstractC1727l.m6790b(relocatingOptions.getTo()));
            C1726k c1726k2 = C1726k.this;
            Intrinsics.m34619d(uri2);
            c1726k2.m6672U(uri2, enumC6290a);
            if (Intrinsics.m34617b(uri.getScheme(), "file")) {
                C1726k c1726k3 = C1726k.this;
                Intrinsics.m34619d(uri);
                if (!c1726k3.m6691m0(uri).renameTo(C1726k.this.m6691m0(uri2))) {
                    throw new C1722g(uri, uri2);
                }
            } else {
                C1726k c1726k4 = C1726k.this;
                Intrinsics.m34619d(uri);
                if (!c1726k4.m6682e0(uri)) {
                    throw new IOException("Unsupported scheme for location '" + uri + "'.");
                }
                AbstractC3097a abstractC3097aM6679b0 = C1726k.this.m6679b0(uri);
                if (abstractC3097aM6679b0 == null || !abstractC3097aM6679b0.mo12095f()) {
                    throw new C1722g(uri, uri2);
                }
                C1726k.this.m6693n0(abstractC3097aM6679b0, C1726k.this.m6691m0(uri2), false);
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: N6.k$u0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class u0 implements Function2 {
        public u0() {
        }

        /* JADX INFO: renamed from: a */
        public final void m6778a(Object[] objArr, InterfaceC2691s promise) throws IOException {
            OkHttpClient.Builder builderNewBuilder;
            OkHttpClient.Builder builderAddInterceptor;
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            Object obj3 = objArr[2];
            Object obj4 = objArr[3];
            String str = (String) objArr[4];
            DownloadOptionsLegacy downloadOptionsLegacy = (DownloadOptionsLegacy) obj4;
            String str2 = (String) obj3;
            String str3 = (String) obj;
            Uri uri = Uri.parse(AbstractC1727l.m6790b((String) obj2));
            C1726k c1726k = C1726k.this;
            Intrinsics.m34619d(uri);
            c1726k.m6665N(uri);
            if (!Intrinsics.m34617b(uri.getScheme(), "file")) {
                throw new IOException("Unsupported scheme for location '" + uri + "'.");
            }
            C9787n c9787n = new C9787n(str, str2, C1726k.this);
            OkHttpClient okHttpClientM6680c0 = C1726k.this.m6680c0();
            OkHttpClient okHttpClientBuild = (okHttpClientM6680c0 == null || (builderNewBuilder = okHttpClientM6680c0.newBuilder()) == null || (builderAddInterceptor = builderNewBuilder.addInterceptor(new J0(c9787n))) == null) ? null : builderAddInterceptor.build();
            if (okHttpClientBuild == null) {
                promise.mo10391g(new C1729n());
                return;
            }
            Request.Builder builder = new Request.Builder();
            if (str != null) {
                builder.addHeader("Range", "bytes=" + str + "-");
            }
            if (downloadOptionsLegacy.getHeaders() != null) {
                for (Map.Entry<String, String> entry : downloadOptionsLegacy.getHeaders().entrySet()) {
                    builder.addHeader(entry.getKey(), entry.getValue());
                }
            }
            Call callNewCall = okHttpClientBuild.newCall(builder.url(str3).build());
            C1726k.this.taskHandlers.put(str2, new C9765b(uri, callNewCall));
            AbstractC2007k.m7755d(C1726k.this.moduleCoroutineScope, null, null, C1726k.this.new C9786m(new C9763a(downloadOptionsLegacy, callNewCall, C1726k.this.m6691m0(uri), str != null, promise), null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws IOException {
            m6778a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: N6.k$v, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9795v implements Function2 {
        public C9795v() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m6779a(Object[] objArr, InterfaceC2691s promise) throws C1724i, IOException {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            RelocatingOptions relocatingOptions = (RelocatingOptions) promise;
            Uri uri = Uri.parse(AbstractC1727l.m6790b(relocatingOptions.getFrom()));
            C1726k c1726k = C1726k.this;
            Intrinsics.m34619d(uri);
            c1726k.m6673V(uri, FilePermissionService.EnumC6290a.READ, "Location '" + uri + "' isn't readable.");
            Uri uri2 = Uri.parse(AbstractC1727l.m6790b(relocatingOptions.getTo()));
            C1726k c1726k2 = C1726k.this;
            Intrinsics.m34619d(uri2);
            c1726k2.m6672U(uri2, FilePermissionService.EnumC6290a.WRITE);
            if (Intrinsics.m34617b(uri.getScheme(), "file")) {
                File fileM6691m0 = C1726k.this.m6691m0(uri);
                File fileM6691m1 = C1726k.this.m6691m0(uri2);
                if (fileM6691m0.isDirectory()) {
                    AbstractC6202a.m26596b(fileM6691m0, fileM6691m1);
                    return;
                } else {
                    AbstractC6202a.m26599e(fileM6691m0, fileM6691m1);
                    return;
                }
            }
            if (C1726k.this.m6682e0(uri)) {
                AbstractC3097a abstractC3097aM6679b0 = C1726k.this.m6679b0(uri);
                if (abstractC3097aM6679b0 == null || !abstractC3097aM6679b0.mo12095f()) {
                    throw new C1724i(uri);
                }
                C1726k.this.m6693n0(abstractC3097aM6679b0, C1726k.this.m6691m0(uri2), true);
                return;
            }
            if (Intrinsics.m34617b(uri.getScheme(), FirebaseAnalytics.Param.CONTENT)) {
                AbstractC6203b.m26607c(C1726k.this.m6675X().getContentResolver().openInputStream(uri), new FileOutputStream(C1726k.this.m6691m0(uri2)));
                return;
            }
            if (Intrinsics.m34617b(uri.getScheme(), "asset")) {
                AbstractC6203b.m26607c(C1726k.this.m6684g0(uri), new FileOutputStream(C1726k.this.m6691m0(uri2)));
                return;
            }
            if (uri.getScheme() == null) {
                AbstractC6203b.m26607c(C1726k.this.m6685h0(relocatingOptions.getFrom()), new FileOutputStream(C1726k.this.m6691m0(uri2)));
                return;
            }
            throw new IOException("Unsupported scheme for location '" + uri + "'.");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws C1724i, IOException {
            m6779a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: N6.k$v0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class v0 implements Function2 {
        public v0() {
        }

        /* JADX INFO: renamed from: a */
        public final void m6780a(Object[] objArr, InterfaceC2691s promise) throws C1730o {
            Uri uri;
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            String str = (String) objArr[0];
            if (C1726k.this.dirPermissionsRequest != null) {
                throw new C1730o();
            }
            Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
            if (str != null && (uri = Uri.parse(AbstractC1727l.m6790b(str))) != null) {
                intent.putExtra("android.provider.extra.INITIAL_URI", uri);
            }
            C1726k.this.dirPermissionsRequest = promise;
            C1726k.this.mo29572a().m10348D().startActivityForResult(intent, 5394);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws C1730o {
            m6780a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: N6.k$w, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9796w implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9796w f5720a = new C9796w();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(RelocatingOptions.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$w0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class w0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final w0 f5721a = new w0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$x, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9797x implements Function1 {
        public C9797x() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C1724i, IOException {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            RelocatingOptions relocatingOptions = (RelocatingOptions) objArr[0];
            Uri uri = Uri.parse(AbstractC1727l.m6790b(relocatingOptions.getFrom()));
            C1726k c1726k = C1726k.this;
            Intrinsics.m34619d(uri);
            c1726k.m6673V(uri, FilePermissionService.EnumC6290a.READ, "Location '" + uri + "' isn't readable.");
            Uri uri2 = Uri.parse(AbstractC1727l.m6790b(relocatingOptions.getTo()));
            C1726k c1726k2 = C1726k.this;
            Intrinsics.m34619d(uri2);
            c1726k2.m6672U(uri2, FilePermissionService.EnumC6290a.WRITE);
            if (Intrinsics.m34617b(uri.getScheme(), "file")) {
                File fileM6691m0 = C1726k.this.m6691m0(uri);
                File fileM6691m1 = C1726k.this.m6691m0(uri2);
                if (fileM6691m0.isDirectory()) {
                    AbstractC6202a.m26596b(fileM6691m0, fileM6691m1);
                    return Unit.f30640a;
                }
                AbstractC6202a.m26599e(fileM6691m0, fileM6691m1);
                return Unit.f30640a;
            }
            if (C1726k.this.m6682e0(uri)) {
                AbstractC3097a abstractC3097aM6679b0 = C1726k.this.m6679b0(uri);
                if (abstractC3097aM6679b0 == null || !abstractC3097aM6679b0.mo12095f()) {
                    throw new C1724i(uri);
                }
                C1726k.this.m6693n0(abstractC3097aM6679b0, C1726k.this.m6691m0(uri2), true);
                return Unit.f30640a;
            }
            if (Intrinsics.m34617b(uri.getScheme(), FirebaseAnalytics.Param.CONTENT)) {
                return Integer.valueOf(AbstractC6203b.m26607c(C1726k.this.m6675X().getContentResolver().openInputStream(uri), new FileOutputStream(C1726k.this.m6691m0(uri2))));
            }
            if (Intrinsics.m34617b(uri.getScheme(), "asset")) {
                return Integer.valueOf(AbstractC6203b.m26607c(C1726k.this.m6684g0(uri), new FileOutputStream(C1726k.this.m6691m0(uri2))));
            }
            if (uri.getScheme() == null) {
                return Integer.valueOf(AbstractC6203b.m26607c(C1726k.this.m6685h0(relocatingOptions.getFrom()), new FileOutputStream(C1726k.this.m6691m0(uri2))));
            }
            throw new IOException("Unsupported scheme for location '" + uri + "'.");
        }
    }

    /* JADX INFO: renamed from: N6.k$x0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class x0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final x0 f5723a = new x0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$y, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9798y implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9798y f5724a = new C9798y();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$y0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class y0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final y0 f5725a = new y0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemUploadOptions.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$z, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9799z implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9799z f5726a = new C9799z();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: N6.k$z0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class z0 implements Function2 {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C6741d f5728b;

        public z0(C6741d c6741d) {
            this.f5728b = c6741d;
        }

        /* JADX INFO: renamed from: a */
        public final void m6788a(Object[] objArr, InterfaceC2691s promise) throws IOException {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            FileSystemUploadOptions fileSystemUploadOptions = (FileSystemUploadOptions) objArr[2];
            C1726k c1726k = C1726k.this;
            Request requestM6669R = c1726k.m6669R((String) obj, (String) obj2, fileSystemUploadOptions, C9777h.f5679a);
            OkHttpClient okHttpClientM6680c0 = C1726k.this.m6680c0();
            if (okHttpClientM6680c0 != null) {
                okHttpClientM6680c0.newCall(requestM6669R).enqueue(new C9775g(promise, C1726k.this));
            } else {
                promise.mo10391g(new C1729n());
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws IOException {
            m6788a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public final void m6665N(Uri uri) throws IOException {
        File fileM6691m0 = m6691m0(uri);
        File parentFile = fileM6691m0.getParentFile();
        if (parentFile == null || !parentFile.exists()) {
            throw new IOException("Directory for '" + fileM6691m0.getPath() + "' doesn't exist. Please make sure directory '" + fileM6691m0.getParent() + "' exists before calling downloadAsync.");
        }
    }

    /* JADX INFO: renamed from: O */
    private final void m6666O(Uri uri) throws IOException {
        File fileM6691m0 = m6691m0(uri);
        if (fileM6691m0.exists()) {
            return;
        }
        throw new IOException("Directory for '" + fileM6691m0.getPath() + "' doesn't exist.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public final Uri m6667P(File file) {
        Uri uriM40286h = AbstractC9472c.m40286h(mo29572a().m10348D().getApplication(), mo29572a().m10348D().getApplication().getPackageName() + ".FileSystemFileProvider", file);
        Intrinsics.checkNotNullExpressionValue(uriM40286h, "getUriForFile(...)");
        return uriM40286h;
    }

    /* JADX INFO: renamed from: Q */
    private final RequestBody m6668Q(FileSystemUploadOptions options, InterfaceC1733r decorator, File file) {
        int i10 = C9773f.f5674a[options.getUploadType().ordinal()];
        if (i10 == 1) {
            return decorator.mo6757a(RequestBody.INSTANCE.create(file, (MediaType) null));
        }
        if (i10 != 2) {
            throw new C8206k();
        }
        MultipartBody.Builder type = new MultipartBody.Builder(null, 1, null).setType(MultipartBody.FORM);
        Map<String, String> parameters = options.getParameters();
        if (parameters != null) {
            for (Map.Entry<String, String> entry : parameters.entrySet()) {
                type.addFormDataPart(entry.getKey(), entry.getValue().toString());
            }
        }
        String mimeType = options.getMimeType();
        if (mimeType == null) {
            mimeType = URLConnection.guessContentTypeFromName(file.getName());
            Intrinsics.checkNotNullExpressionValue(mimeType, "guessContentTypeFromName(...)");
        }
        String fieldName = options.getFieldName();
        if (fieldName == null) {
            fieldName = file.getName();
        }
        Intrinsics.m34619d(fieldName);
        type.addFormDataPart(fieldName, file.getName(), decorator.mo6757a(RequestBody.INSTANCE.create(file, MediaType.INSTANCE.parse(mimeType))));
        return type.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public final Request m6669R(String url, String fileUriString, FileSystemUploadOptions options, InterfaceC1733r decorator) throws IOException {
        Uri uri = Uri.parse(AbstractC1727l.m6790b(fileUriString));
        Intrinsics.m34619d(uri);
        m6672U(uri, FilePermissionService.EnumC6290a.READ);
        m6666O(uri);
        Request.Builder builderUrl = new Request.Builder().url(url);
        Map<String, String> headers = options.getHeaders();
        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                builderUrl.addHeader(entry.getKey(), entry.getValue());
            }
        }
        return builderUrl.method(options.getHttpMethod().getValue(), m6668Q(options, decorator, m6691m0(uri))).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public final Object m6670S(C9763a c9763a, InterfaceC8486c interfaceC8486c) {
        return AbstractC2003i.m7749g(C1995f0.m7739b(), new K0(c9763a, this, null), interfaceC8486c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public final void m6671T(File dir) throws IOException {
        if (dir.isDirectory() || dir.mkdirs()) {
            return;
        }
        throw new IOException("Couldn't create directory '" + dir + "'");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public final void m6672U(Uri uri, FilePermissionService.EnumC6290a permission) throws IOException {
        if (permission == FilePermissionService.EnumC6290a.READ) {
            m6673V(uri, permission, "Location '" + uri + "' isn't readable.");
        }
        if (permission == FilePermissionService.EnumC6290a.WRITE) {
            m6673V(uri, permission, "Location '" + uri + "' isn't writable.");
        }
        m6673V(uri, permission, "Location '" + uri + "' doesn't have permission '" + permission.name() + "'.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public final void m6673V(Uri uri, FilePermissionService.EnumC6290a permission, String errorMsg) throws IOException {
        EnumSet enumSetM6689l0 = m6689l0(uri);
        if (enumSetM6689l0 == null || !enumSetM6689l0.contains(permission)) {
            throw new IOException(errorMsg);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public final File m6674W() {
        return mo29572a().m10368p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public final Context m6675X() throws C6024e {
        Context contextM10378z = mo29572a().m10378z();
        if (contextM10378z != null) {
            return contextM10378z;
        }
        throw new C6024e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public final long m6676Y(File file) {
        Object obj;
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return 0L;
        }
        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
        for (File file2 : fileArrListFiles) {
            Intrinsics.m34619d(file2);
            arrayList.add(Long.valueOf(m6676Y(file2)));
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            while (it.hasNext()) {
                next = Long.valueOf(((Number) next).longValue() + ((Number) it.next()).longValue());
            }
            obj = next;
        } else {
            obj = null;
        }
        Long l10 = (Long) obj;
        if (l10 != null) {
            return l10.longValue();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public final File m6677Z() {
        return mo29572a().m10377y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public final InputStream m6678a0(Uri uri, String uriStr) throws IOException {
        if (Intrinsics.m34617b(uri.getScheme(), "file")) {
            return new FileInputStream(m6691m0(uri));
        }
        if (Intrinsics.m34617b(uri.getScheme(), "asset")) {
            return m6684g0(uri);
        }
        if (uri.getScheme() == null && uriStr != null && uriStr.length() != 0) {
            return m6685h0(uriStr);
        }
        if (m6682e0(uri)) {
            InputStream inputStreamOpenInputStream = m6675X().getContentResolver().openInputStream(uri);
            Intrinsics.m34619d(inputStreamOpenInputStream);
            return inputStreamOpenInputStream;
        }
        throw new IOException("Unsupported scheme for location '" + uri + "'.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public final AbstractC3097a m6679b0(Uri uri) {
        AbstractC3097a abstractC3097aM12088h = AbstractC3097a.m12088h(m6675X(), uri);
        return (abstractC3097aM12088h == null || !abstractC3097aM12088h.mo12102o()) ? AbstractC3097a.m12089i(m6675X(), uri) : abstractC3097aM12088h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public final synchronized OkHttpClient m6680c0() {
        try {
            if (this.client == null) {
                OkHttpClient.Builder builder = new OkHttpClient.Builder();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                this.client = builder.connectTimeout(60L, timeUnit).readTimeout(60L, timeUnit).writeTimeout(60L, timeUnit).build();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.client;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public final OutputStream m6681d0(Uri uri, boolean append) throws IOException {
        if (Intrinsics.m34617b(uri.getScheme(), "file")) {
            return new FileOutputStream(m6691m0(uri), append);
        }
        if (m6682e0(uri)) {
            OutputStream outputStreamOpenOutputStream = m6675X().getContentResolver().openOutputStream(uri, append ? "wa" : "w");
            Intrinsics.m34619d(outputStreamOpenOutputStream);
            return outputStreamOpenOutputStream;
        }
        throw new IOException("Unsupported scheme for location '" + uri + "'.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public final boolean m6682e0(Uri uri) {
        if (Intrinsics.m34617b(uri.getScheme(), FirebaseAnalytics.Param.CONTENT)) {
            String host = uri.getHost();
            if (host != null ? StringsKt.m35015K(host, "com.android.externalstorage", false, 2, null) : false) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public final String m6683f0(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            char[] cArrM18709a = AbstractC4160a.m18709a(AbstractC6083a.m25809d(fileInputStream));
            Intrinsics.checkNotNullExpressionValue(cArrM18709a, "encodeHex(...)");
            String str = new String(cArrM18709a);
            AbstractC9148c.m39313a(fileInputStream, null);
            return str;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9148c.m39313a(fileInputStream, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public final InputStream m6684g0(Uri uri) throws IOException {
        String path = uri.getPath();
        if (path == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        String strSubstring = path.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        InputStream inputStreamOpen = m6675X().getAssets().open(strSubstring);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        return inputStreamOpen;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public final InputStream m6685h0(String resourceName) throws FileNotFoundException {
        int identifier = m6675X().getResources().getIdentifier(resourceName, "raw", m6675X().getPackageName());
        if (identifier != 0 || (identifier = m6675X().getResources().getIdentifier(resourceName, "drawable", m6675X().getPackageName())) != 0) {
            InputStream inputStreamOpenRawResource = m6675X().getResources().openRawResource(identifier);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpenRawResource, "openRawResource(...)");
            return inputStreamOpenRawResource;
        }
        throw new FileNotFoundException("No resource found with the name '" + resourceName + "'");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public final String m6686i0(String uriStr) {
        String strSubstring = uriStr.substring(StringsKt.m34888c0(uriStr, ':', 0, false, 6, null) + 3);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: j0 */
    private final EnumSet m6687j0(String path) {
        if (path == null) {
            return null;
        }
        return mo29572a().m10371s().m26931d(m6675X(), path);
    }

    /* JADX INFO: renamed from: k0 */
    private final EnumSet m6688k0(Uri uri) {
        AbstractC3097a abstractC3097aM6679b0 = m6679b0(uri);
        EnumSet enumSetNoneOf = EnumSet.noneOf(FilePermissionService.EnumC6290a.class);
        if (abstractC3097aM6679b0 != null) {
            if (abstractC3097aM6679b0.mo12090a()) {
                enumSetNoneOf.add(FilePermissionService.EnumC6290a.READ);
            }
            if (abstractC3097aM6679b0.mo12091b()) {
                enumSetNoneOf.add(FilePermissionService.EnumC6290a.WRITE);
            }
        }
        Intrinsics.checkNotNullExpressionValue(enumSetNoneOf, "apply(...)");
        return enumSetNoneOf;
    }

    /* JADX INFO: renamed from: l0 */
    private final EnumSet m6689l0(Uri uri) {
        if (m6682e0(uri)) {
            return m6688k0(uri);
        }
        if (Intrinsics.m34617b(uri.getScheme(), FirebaseAnalytics.Param.CONTENT)) {
            return EnumSet.of(FilePermissionService.EnumC6290a.READ);
        }
        if (Intrinsics.m34617b(uri.getScheme(), "asset")) {
            return EnumSet.of(FilePermissionService.EnumC6290a.READ);
        }
        if (Intrinsics.m34617b(uri.getScheme(), "file")) {
            return m6687j0(uri.getPath());
        }
        return uri.getScheme() == null ? EnumSet.of(FilePermissionService.EnumC6290a.READ) : EnumSet.noneOf(FilePermissionService.EnumC6290a.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public final File m6691m0(Uri uri) throws IOException {
        if (uri.getPath() != null) {
            String path = uri.getPath();
            Intrinsics.m34619d(path);
            return new File(path);
        }
        throw new IOException("Invalid Uri: " + uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public final void m6693n0(AbstractC3097a documentFile, File outputDir, boolean copy) throws IOException {
        if (documentFile.mo12095f()) {
            if (!outputDir.isDirectory()) {
                File parentFile = outputDir.getParentFile();
                if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                    throw new IOException("Couldn't create folder in output dir.");
                }
            } else if (!outputDir.exists() && !outputDir.mkdirs()) {
                throw new IOException("Couldn't create folder in output dir.");
            }
            if (documentFile.mo12101n()) {
                for (AbstractC3097a abstractC3097a : documentFile.mo12105r()) {
                    Intrinsics.m34619d(abstractC3097a);
                    m6693n0(abstractC3097a, outputDir, copy);
                }
                if (copy) {
                    return;
                }
                documentFile.mo12094e();
                return;
            }
            String strMo12097j = documentFile.mo12097j();
            if (strMo12097j != null) {
                File file = outputDir.isDirectory() ? new File(outputDir.getPath(), strMo12097j) : new File(outputDir.getPath());
                InputStream inputStreamOpenInputStream = m6675X().getContentResolver().openInputStream(documentFile.mo12100m());
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        AbstractC6203b.m26607c(inputStreamOpenInputStream, fileOutputStream);
                        AbstractC9148c.m39313a(fileOutputStream, null);
                        AbstractC9148c.m39313a(inputStreamOpenInputStream, null);
                        if (copy) {
                            return;
                        }
                        documentFile.mo12094e();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC9148c.m39313a(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AbstractC9148c.m39313a(inputStreamOpenInputStream, th3);
                        throw th4;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public final Bundle m6695o0(Headers headers) {
        Bundle bundle = new Bundle();
        int size = headers.size();
        for (int i10 = 0; i10 < size; i10++) {
            String strName = headers.name(i10);
            if (bundle.containsKey(strName)) {
                bundle.putString(strName, bundle.getString(strName) + ", " + headers.value(i10));
            } else {
                bundle.putString(strName, headers.value(i10));
            }
        }
        return bundle;
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        Object objM35233b;
        C8770b c8770b;
        Object objM35233b2;
        AbstractC6175g c6182n;
        Object objM35233b3;
        C8770b c8770b2;
        Object objM35233b4;
        AbstractC6175g c6182n2;
        Object objM35233b5;
        C8770b c8770b3;
        Object objM35233b6;
        C8770b c8770b4;
        Object objM35233b7;
        AbstractC6175g c6182n3;
        Object objM35233b8;
        C8770b c8770b5;
        Object objM35233b9;
        AbstractC6175g c6182n4;
        Object objM35233b10;
        AbstractC6175g c6182n5;
        AbstractC6175g c6174f;
        Object objM35233b11;
        AbstractC6175g c6182n6;
        AbstractC6175g c6174f2;
        Object objM35233b12;
        C8770b c8770b6;
        Class cls;
        Object objM35233b13;
        AbstractC6175g c6182n7;
        Object objM35233b14;
        AbstractC6175g c6182n8;
        AbstractC6175g c6174f3;
        AbstractC6175g c6182n9;
        AbstractC6175g c6182n10;
        Object objM35233b15;
        AbstractC6175g c6182n11;
        AbstractC6175g c6174f4;
        Object objM35233b16;
        AbstractC6175g c6182n12;
        AbstractC6175g c6174f5;
        Object objM35233b17;
        C8770b c8770b7;
        Object objM35233b18;
        AbstractC6175g c6182n13;
        Object objM35233b19;
        C8770b c8770b8;
        Object objM35233b20;
        C8770b c8770b9;
        Object objM35233b21;
        AbstractC6175g c6182n14;
        Object objM35233b22;
        Object objM35233b23;
        C8770b c8770b10;
        Object objM35233b24;
        C8770b c8770b11;
        Class cls2;
        Object objM35233b25;
        Object objM35233b26;
        C8770b c8770b12;
        Object objM35233b27;
        C8770b c8770b13;
        Object objM35233b28;
        C8770b c8770b14;
        Object objM35233b29;
        Object objM35233b30;
        C8770b c8770b15;
        Object objM35233b31;
        C8770b c8770b16;
        Class cls3;
        Object objM35233b32;
        Object objM35233b33;
        AbstractC6175g c6187s;
        Object objM35233b34;
        C8770b c8770b17;
        Object objM35233b35;
        C8770b c8770b18;
        Object objM35233b36;
        C8770b c8770b19;
        Object objM35233b37;
        C8770b c8770b20;
        Object objM35233b38;
        Object objM35233b39;
        AbstractC6175g c6182n15;
        AbstractC6175g c6174f6;
        Class cls4 = Integer.TYPE;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("ExponentFileSystem");
            C6845c c6845c = new C6845c("documentDirectory");
            c6845c.m29932b(new D0());
            c6741d.m29951l().put("documentDirectory", c6845c);
            C6845c c6845c2 = new C6845c("cacheDirectory");
            c6845c2.m29932b(new E0());
            c6741d.m29951l().put("cacheDirectory", c6845c2);
            C6845c c6845c3 = new C6845c("bundleDirectory");
            c6845c3.m29932b(new F0());
            c6741d.m29951l().put("bundleDirectory", c6845c3);
            c6741d.m29944d("expo-file-system.downloadProgress", "expo-file-system.uploadProgress");
            Map mapM29566v = c6741d.m29566v();
            EnumC4082e enumC4082e = EnumC4082e.MODULE_CREATE;
            mapM29566v.put(enumC4082e, new C4078a(enumC4082e, new H0()));
            InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
            C8770b c8770b21 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b21 != null) {
                c8770b = c8770b21;
            } else {
                try {
                    C8208m.a aVar = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), C9798y.f5724a));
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
            C8770b c8770b22 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(InfoOptionsLegacy.class), Boolean.FALSE));
            if (c8770b22 == null) {
                try {
                    C8208m.a aVar3 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(InfoOptionsLegacy.class, false, InfoOptionsLegacy.C6269a.f23863b)), J.f5636a));
                } catch (Throwable th2) {
                    C8208m.a aVar4 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(AbstractC8209n.m35241a(th2));
                }
                if (C8208m.m35237f(objM35233b2)) {
                    objM35233b2 = null;
                }
                C8884d c8884dM38013c2 = (C8884d) objM35233b2;
                if (c8884dM38013c2 == null) {
                    c8884dM38013c2 = AbstractC8887g.m38013c(C8010F.m34609l(InfoOptionsLegacy.class));
                }
                c8770b22 = new C8770b(c8884dM38013c2, interfaceC8764WM29952m);
            }
            C8770b[] c8770bArr = {c8770b, c8770b22};
            U u10 = new U();
            boolean zM34617b = Intrinsics.m34617b(Bundle.class, cls4);
            Class cls5 = Float.TYPE;
            Class cls6 = Double.TYPE;
            Class cls7 = Boolean.TYPE;
            if (zM34617b) {
                c6182n = new C6180l("getInfoAsync", c8770bArr, u10);
            } else if (Intrinsics.m34617b(Bundle.class, cls7)) {
                c6182n = new C6176h("getInfoAsync", c8770bArr, u10);
            } else if (Intrinsics.m34617b(Bundle.class, cls6)) {
                c6182n = new C6177i("getInfoAsync", c8770bArr, u10);
            } else if (Intrinsics.m34617b(Bundle.class, cls5)) {
                c6182n = new C6178j("getInfoAsync", c8770bArr, u10);
            } else {
                c6182n = Intrinsics.m34617b(Bundle.class, String.class) ? new C6182n("getInfoAsync", c8770bArr, u10) : new C6187s("getInfoAsync", c8770bArr, u10);
            }
            c6741d.m29950k().put("getInfoAsync", c6182n);
            InterfaceC8764W interfaceC8764WM29952m2 = c6741d.m29952m();
            C8770b c8770b23 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b23 != null) {
                c8770b2 = c8770b23;
            } else {
                try {
                    C8208m.a aVar5 = C8208m.f31136b;
                    objM35233b3 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), C9768c0.f5665a));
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
                c8770b2 = new C8770b(c8884dM38013c3, interfaceC8764WM29952m2);
            }
            C8770b c8770b24 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(ReadingOptions.class), Boolean.FALSE));
            if (c8770b24 == null) {
                try {
                    C8208m.a aVar7 = C8208m.f31136b;
                    objM35233b4 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(ReadingOptions.class, false, ReadingOptions.C6271a.f23867b)), C9770d0.f5671a));
                } catch (Throwable th4) {
                    C8208m.a aVar8 = C8208m.f31136b;
                    objM35233b4 = C8208m.m35233b(AbstractC8209n.m35241a(th4));
                }
                if (C8208m.m35237f(objM35233b4)) {
                    objM35233b4 = null;
                }
                C8884d c8884dM38013c4 = (C8884d) objM35233b4;
                if (c8884dM38013c4 == null) {
                    c8884dM38013c4 = AbstractC8887g.m38013c(C8010F.m34609l(ReadingOptions.class));
                }
                c8770b24 = new C8770b(c8884dM38013c4, interfaceC8764WM29952m2);
            }
            C8770b[] c8770bArr2 = {c8770b2, c8770b24};
            C9772e0 c9772e0 = new C9772e0();
            if (Intrinsics.m34617b(String.class, cls4)) {
                c6182n2 = new C6180l("readAsStringAsync", c8770bArr2, c9772e0);
            } else if (Intrinsics.m34617b(String.class, cls7)) {
                c6182n2 = new C6176h("readAsStringAsync", c8770bArr2, c9772e0);
            } else if (Intrinsics.m34617b(String.class, cls6)) {
                c6182n2 = new C6177i("readAsStringAsync", c8770bArr2, c9772e0);
            } else if (Intrinsics.m34617b(String.class, cls5)) {
                c6182n2 = new C6178j("readAsStringAsync", c8770bArr2, c9772e0);
            } else {
                c6182n2 = Intrinsics.m34617b(String.class, String.class) ? new C6182n("readAsStringAsync", c8770bArr2, c9772e0) : new C6187s("readAsStringAsync", c8770bArr2, c9772e0);
            }
            c6741d.m29950k().put("readAsStringAsync", c6182n2);
            InterfaceC8764W interfaceC8764WM29952m3 = c6741d.m29952m();
            C8770b c8770b25 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b25 != null) {
                c8770b3 = c8770b25;
            } else {
                try {
                    C8208m.a aVar9 = C8208m.f31136b;
                    objM35233b5 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), C9774f0.f5675a));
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
                c8770b3 = new C8770b(c8884dM38013c5, interfaceC8764WM29952m3);
            }
            C8770b c8770b26 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b26 != null) {
                c8770b4 = c8770b26;
            } else {
                try {
                    C8208m.a aVar11 = C8208m.f31136b;
                    objM35233b6 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), C9776g0.f5678a));
                } catch (Throwable th6) {
                    C8208m.a aVar12 = C8208m.f31136b;
                    objM35233b6 = C8208m.m35233b(AbstractC8209n.m35241a(th6));
                }
                if (C8208m.m35237f(objM35233b6)) {
                    objM35233b6 = null;
                }
                C8884d c8884dM38013c6 = (C8884d) objM35233b6;
                if (c8884dM38013c6 == null) {
                    c8884dM38013c6 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b4 = new C8770b(c8884dM38013c6, interfaceC8764WM29952m3);
            }
            C8770b c8770b27 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(WritingOptions.class), Boolean.FALSE));
            if (c8770b27 == null) {
                try {
                    C8208m.a aVar13 = C8208m.f31136b;
                    objM35233b7 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(WritingOptions.class, false, WritingOptions.C6273a.f23872b)), C9778h0.f5680a));
                } catch (Throwable th7) {
                    C8208m.a aVar14 = C8208m.f31136b;
                    objM35233b7 = C8208m.m35233b(AbstractC8209n.m35241a(th7));
                }
                if (C8208m.m35237f(objM35233b7)) {
                    objM35233b7 = null;
                }
                C8884d c8884dM38013c7 = (C8884d) objM35233b7;
                if (c8884dM38013c7 == null) {
                    c8884dM38013c7 = AbstractC8887g.m38013c(C8010F.m34609l(WritingOptions.class));
                }
                c8770b27 = new C8770b(c8884dM38013c7, interfaceC8764WM29952m3);
            }
            C8770b[] c8770bArr3 = {c8770b3, c8770b4, c8770b27};
            C9788o c9788o = new C9788o();
            if (Intrinsics.m34617b(Unit.class, cls4)) {
                c6182n3 = new C6180l("writeAsStringAsync", c8770bArr3, c9788o);
            } else if (Intrinsics.m34617b(Unit.class, cls7)) {
                c6182n3 = new C6176h("writeAsStringAsync", c8770bArr3, c9788o);
            } else if (Intrinsics.m34617b(Unit.class, cls6)) {
                c6182n3 = new C6177i("writeAsStringAsync", c8770bArr3, c9788o);
            } else if (Intrinsics.m34617b(Unit.class, cls5)) {
                c6182n3 = new C6178j("writeAsStringAsync", c8770bArr3, c9788o);
            } else {
                c6182n3 = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("writeAsStringAsync", c8770bArr3, c9788o) : new C6187s("writeAsStringAsync", c8770bArr3, c9788o);
            }
            c6741d.m29950k().put("writeAsStringAsync", c6182n3);
            InterfaceC8764W interfaceC8764WM29952m4 = c6741d.m29952m();
            C8770b c8770b28 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b28 != null) {
                c8770b5 = c8770b28;
            } else {
                try {
                    C8208m.a aVar15 = C8208m.f31136b;
                    objM35233b8 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), C9789p.f5706a));
                } catch (Throwable th8) {
                    C8208m.a aVar16 = C8208m.f31136b;
                    objM35233b8 = C8208m.m35233b(AbstractC8209n.m35241a(th8));
                }
                if (C8208m.m35237f(objM35233b8)) {
                    objM35233b8 = null;
                }
                C8884d c8884dM38013c8 = (C8884d) objM35233b8;
                if (c8884dM38013c8 == null) {
                    c8884dM38013c8 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b5 = new C8770b(c8884dM38013c8, interfaceC8764WM29952m4);
            }
            C8770b c8770b29 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(DeletingOptions.class), Boolean.FALSE));
            if (c8770b29 == null) {
                try {
                    C8208m.a aVar17 = C8208m.f31136b;
                    objM35233b9 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(DeletingOptions.class, false, DeletingOptions.C6266a.f23857b)), C9790q.f5708a));
                } catch (Throwable th9) {
                    C8208m.a aVar18 = C8208m.f31136b;
                    objM35233b9 = C8208m.m35233b(AbstractC8209n.m35241a(th9));
                }
                if (C8208m.m35237f(objM35233b9)) {
                    objM35233b9 = null;
                }
                C8884d c8884dM38013c9 = (C8884d) objM35233b9;
                if (c8884dM38013c9 == null) {
                    c8884dM38013c9 = AbstractC8887g.m38013c(C8010F.m34609l(DeletingOptions.class));
                }
                c8770b29 = new C8770b(c8884dM38013c9, interfaceC8764WM29952m4);
            }
            C8770b[] c8770bArr4 = {c8770b5, c8770b29};
            C9791r c9791r = new C9791r();
            if (Intrinsics.m34617b(Unit.class, cls4)) {
                c6182n4 = new C6180l("deleteAsync", c8770bArr4, c9791r);
            } else if (Intrinsics.m34617b(Unit.class, cls7)) {
                c6182n4 = new C6176h("deleteAsync", c8770bArr4, c9791r);
            } else if (Intrinsics.m34617b(Unit.class, cls6)) {
                c6182n4 = new C6177i("deleteAsync", c8770bArr4, c9791r);
            } else if (Intrinsics.m34617b(Unit.class, cls5)) {
                c6182n4 = new C6178j("deleteAsync", c8770bArr4, c9791r);
            } else {
                c6182n4 = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("deleteAsync", c8770bArr4, c9791r) : new C6187s("deleteAsync", c8770bArr4, c9791r);
            }
            c6741d.m29950k().put("deleteAsync", c6182n4);
            if (Intrinsics.m34617b(RelocatingOptions.class, InterfaceC2691s.class)) {
                c6174f = new C6174f("moveAsync", new C8770b[0], new C9792s());
            } else {
                InterfaceC8764W interfaceC8764WM29952m5 = c6741d.m29952m();
                C8770b c8770b30 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(RelocatingOptions.class), Boolean.FALSE));
                if (c8770b30 == null) {
                    try {
                        C8208m.a aVar19 = C8208m.f31136b;
                        objM35233b10 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(RelocatingOptions.class, false, RelocatingOptions.C6272a.f23870b)), C9793t.f5714a));
                    } catch (Throwable th10) {
                        C8208m.a aVar20 = C8208m.f31136b;
                        objM35233b10 = C8208m.m35233b(AbstractC8209n.m35241a(th10));
                    }
                    if (C8208m.m35237f(objM35233b10)) {
                        objM35233b10 = null;
                    }
                    C8884d c8884dM38013c10 = (C8884d) objM35233b10;
                    if (c8884dM38013c10 == null) {
                        c8884dM38013c10 = AbstractC8887g.m38013c(C8010F.m34609l(RelocatingOptions.class));
                    }
                    c8770b30 = new C8770b(c8884dM38013c10, interfaceC8764WM29952m5);
                }
                C8770b[] c8770bArr5 = {c8770b30};
                C9794u c9794u = new C9794u();
                if (Intrinsics.m34617b(Unit.class, cls4)) {
                    c6182n5 = new C6180l("moveAsync", c8770bArr5, c9794u);
                } else if (Intrinsics.m34617b(Unit.class, cls7)) {
                    c6182n5 = new C6176h("moveAsync", c8770bArr5, c9794u);
                } else if (Intrinsics.m34617b(Unit.class, cls6)) {
                    c6182n5 = new C6177i("moveAsync", c8770bArr5, c9794u);
                } else if (Intrinsics.m34617b(Unit.class, cls5)) {
                    c6182n5 = new C6178j("moveAsync", c8770bArr5, c9794u);
                } else {
                    c6182n5 = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("moveAsync", c8770bArr5, c9794u) : new C6187s("moveAsync", c8770bArr5, c9794u);
                }
                c6174f = c6182n5;
            }
            c6741d.m29950k().put("moveAsync", c6174f);
            if (Intrinsics.m34617b(RelocatingOptions.class, InterfaceC2691s.class)) {
                c6174f2 = new C6174f("copyAsync", new C8770b[0], new C9795v());
            } else {
                InterfaceC8764W interfaceC8764WM29952m6 = c6741d.m29952m();
                C8770b c8770b31 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(RelocatingOptions.class), Boolean.FALSE));
                if (c8770b31 == null) {
                    try {
                        C8208m.a aVar21 = C8208m.f31136b;
                        objM35233b11 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(RelocatingOptions.class, false, RelocatingOptions.C6272a.f23870b)), C9796w.f5720a));
                    } catch (Throwable th11) {
                        C8208m.a aVar22 = C8208m.f31136b;
                        objM35233b11 = C8208m.m35233b(AbstractC8209n.m35241a(th11));
                    }
                    if (C8208m.m35237f(objM35233b11)) {
                        objM35233b11 = null;
                    }
                    C8884d c8884dM38013c11 = (C8884d) objM35233b11;
                    if (c8884dM38013c11 == null) {
                        c8884dM38013c11 = AbstractC8887g.m38013c(C8010F.m34609l(RelocatingOptions.class));
                    }
                    c8770b31 = new C8770b(c8884dM38013c11, interfaceC8764WM29952m6);
                }
                C8770b[] c8770bArr6 = {c8770b31};
                C9797x c9797x = new C9797x();
                if (Intrinsics.m34617b(Object.class, cls4)) {
                    c6182n6 = new C6180l("copyAsync", c8770bArr6, c9797x);
                } else if (Intrinsics.m34617b(Object.class, cls7)) {
                    c6182n6 = new C6176h("copyAsync", c8770bArr6, c9797x);
                } else if (Intrinsics.m34617b(Object.class, cls6)) {
                    c6182n6 = new C6177i("copyAsync", c8770bArr6, c9797x);
                } else if (Intrinsics.m34617b(Object.class, cls5)) {
                    c6182n6 = new C6178j("copyAsync", c8770bArr6, c9797x);
                } else {
                    c6182n6 = Intrinsics.m34617b(Object.class, String.class) ? new C6182n("copyAsync", c8770bArr6, c9797x) : new C6187s("copyAsync", c8770bArr6, c9797x);
                }
                c6174f2 = c6182n6;
            }
            c6741d.m29950k().put("copyAsync", c6174f2);
            InterfaceC8764W interfaceC8764WM29952m7 = c6741d.m29952m();
            C8770b c8770b32 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b32 != null) {
                c8770b6 = c8770b32;
            } else {
                try {
                    C8208m.a aVar23 = C8208m.f31136b;
                    objM35233b12 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), C9799z.f5726a));
                } catch (Throwable th12) {
                    C8208m.a aVar24 = C8208m.f31136b;
                    objM35233b12 = C8208m.m35233b(AbstractC8209n.m35241a(th12));
                }
                if (C8208m.m35237f(objM35233b12)) {
                    objM35233b12 = null;
                }
                C8884d c8884dM38013c12 = (C8884d) objM35233b12;
                if (c8884dM38013c12 == null) {
                    c8884dM38013c12 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b6 = new C8770b(c8884dM38013c12, interfaceC8764WM29952m7);
            }
            C8770b c8770b33 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(MakeDirectoryOptions.class), Boolean.FALSE));
            if (c8770b33 == null) {
                try {
                    C8208m.a aVar25 = C8208m.f31136b;
                    cls = MakeDirectoryOptions.class;
                    try {
                        objM35233b13 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls, false, MakeDirectoryOptions.C6270a.f23865b)), A.f5621a));
                    } catch (Throwable th13) {
                        th = th13;
                        C8208m.a aVar26 = C8208m.f31136b;
                        objM35233b13 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th14) {
                    th = th14;
                    cls = MakeDirectoryOptions.class;
                }
                if (C8208m.m35237f(objM35233b13)) {
                    objM35233b13 = null;
                }
                C8884d c8884dM38013c13 = (C8884d) objM35233b13;
                if (c8884dM38013c13 == null) {
                    c8884dM38013c13 = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                }
                c8770b33 = new C8770b(c8884dM38013c13, interfaceC8764WM29952m7);
            }
            C8770b[] c8770bArr7 = {c8770b6, c8770b33};
            B b10 = new B();
            if (Intrinsics.m34617b(Unit.class, cls4)) {
                c6182n7 = new C6180l("makeDirectoryAsync", c8770bArr7, b10);
            } else if (Intrinsics.m34617b(Unit.class, cls7)) {
                c6182n7 = new C6176h("makeDirectoryAsync", c8770bArr7, b10);
            } else if (Intrinsics.m34617b(Unit.class, cls6)) {
                c6182n7 = new C6177i("makeDirectoryAsync", c8770bArr7, b10);
            } else if (Intrinsics.m34617b(Unit.class, cls5)) {
                c6182n7 = new C6178j("makeDirectoryAsync", c8770bArr7, b10);
            } else {
                c6182n7 = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("makeDirectoryAsync", c8770bArr7, b10) : new C6187s("makeDirectoryAsync", c8770bArr7, b10);
            }
            c6741d.m29950k().put("makeDirectoryAsync", c6182n7);
            if (Intrinsics.m34617b(String.class, InterfaceC2691s.class)) {
                c6174f3 = new C6174f("readDirectoryAsync", new C8770b[0], new C());
            } else {
                InterfaceC8764W interfaceC8764WM29952m8 = c6741d.m29952m();
                C8770b c8770b34 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.TRUE));
                if (c8770b34 == null) {
                    try {
                        C8208m.a aVar27 = C8208m.f31136b;
                        objM35233b14 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26774m), D.f5627a));
                    } catch (Throwable th15) {
                        C8208m.a aVar28 = C8208m.f31136b;
                        objM35233b14 = C8208m.m35233b(AbstractC8209n.m35241a(th15));
                    }
                    if (C8208m.m35237f(objM35233b14)) {
                        objM35233b14 = null;
                    }
                    C8884d c8884dM38013c14 = (C8884d) objM35233b14;
                    if (c8884dM38013c14 == null) {
                        c8884dM38013c14 = AbstractC8887g.m38013c(C8010F.m34602e(String.class));
                    }
                    c8770b34 = new C8770b(c8884dM38013c14, interfaceC8764WM29952m8);
                }
                C8770b[] c8770bArr8 = {c8770b34};
                E e10 = new E();
                if (Intrinsics.m34617b(List.class, cls4)) {
                    c6182n8 = new C6180l("readDirectoryAsync", c8770bArr8, e10);
                } else if (Intrinsics.m34617b(List.class, cls7)) {
                    c6182n8 = new C6176h("readDirectoryAsync", c8770bArr8, e10);
                } else if (Intrinsics.m34617b(List.class, cls6)) {
                    c6182n8 = new C6177i("readDirectoryAsync", c8770bArr8, e10);
                } else if (Intrinsics.m34617b(List.class, cls5)) {
                    c6182n8 = new C6178j("readDirectoryAsync", c8770bArr8, e10);
                } else {
                    c6182n8 = Intrinsics.m34617b(List.class, String.class) ? new C6182n("readDirectoryAsync", c8770bArr8, e10) : new C6187s("readDirectoryAsync", c8770bArr8, e10);
                }
                c6174f3 = c6182n8;
            }
            c6741d.m29950k().put("readDirectoryAsync", c6174f3);
            C8770b[] c8770bArr9 = new C8770b[0];
            F f10 = new F();
            if (Intrinsics.m34617b(Double.class, cls4)) {
                c6182n9 = new C6180l("getTotalDiskCapacityAsync", c8770bArr9, f10);
            } else if (Intrinsics.m34617b(Double.class, cls7)) {
                c6182n9 = new C6176h("getTotalDiskCapacityAsync", c8770bArr9, f10);
            } else if (Intrinsics.m34617b(Double.class, cls6)) {
                c6182n9 = new C6177i("getTotalDiskCapacityAsync", c8770bArr9, f10);
            } else if (Intrinsics.m34617b(Double.class, cls5)) {
                c6182n9 = new C6178j("getTotalDiskCapacityAsync", c8770bArr9, f10);
            } else {
                c6182n9 = Intrinsics.m34617b(Double.class, String.class) ? new C6182n("getTotalDiskCapacityAsync", c8770bArr9, f10) : new C6187s("getTotalDiskCapacityAsync", c8770bArr9, f10);
            }
            c6741d.m29950k().put("getTotalDiskCapacityAsync", c6182n9);
            C8770b[] c8770bArr10 = new C8770b[0];
            G g10 = new G();
            if (Intrinsics.m34617b(Double.class, cls4)) {
                c6182n10 = new C6180l("getFreeDiskStorageAsync", c8770bArr10, g10);
            } else if (Intrinsics.m34617b(Double.class, cls7)) {
                c6182n10 = new C6176h("getFreeDiskStorageAsync", c8770bArr10, g10);
            } else if (Intrinsics.m34617b(Double.class, cls6)) {
                c6182n10 = new C6177i("getFreeDiskStorageAsync", c8770bArr10, g10);
            } else if (Intrinsics.m34617b(Double.class, cls5)) {
                c6182n10 = new C6178j("getFreeDiskStorageAsync", c8770bArr10, g10);
            } else {
                c6182n10 = Intrinsics.m34617b(Double.class, String.class) ? new C6182n("getFreeDiskStorageAsync", c8770bArr10, g10) : new C6187s("getFreeDiskStorageAsync", c8770bArr10, g10);
            }
            c6741d.m29950k().put("getFreeDiskStorageAsync", c6182n10);
            if (Intrinsics.m34617b(String.class, InterfaceC2691s.class)) {
                c6174f4 = new C6174f("getContentUriAsync", new C8770b[0], new H());
            } else {
                InterfaceC8764W interfaceC8764WM29952m9 = c6741d.m29952m();
                C8770b c8770b35 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
                if (c8770b35 == null) {
                    try {
                        C8208m.a aVar29 = C8208m.f31136b;
                        objM35233b15 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), I.f5634a));
                    } catch (Throwable th16) {
                        C8208m.a aVar30 = C8208m.f31136b;
                        objM35233b15 = C8208m.m35233b(AbstractC8209n.m35241a(th16));
                    }
                    if (C8208m.m35237f(objM35233b15)) {
                        objM35233b15 = null;
                    }
                    C8884d c8884dM38013c15 = (C8884d) objM35233b15;
                    if (c8884dM38013c15 == null) {
                        c8884dM38013c15 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                    }
                    c8770b35 = new C8770b(c8884dM38013c15, interfaceC8764WM29952m9);
                }
                C8770b[] c8770bArr11 = {c8770b35};
                K k10 = new K();
                if (Intrinsics.m34617b(String.class, cls4)) {
                    c6182n11 = new C6180l("getContentUriAsync", c8770bArr11, k10);
                } else if (Intrinsics.m34617b(String.class, cls7)) {
                    c6182n11 = new C6176h("getContentUriAsync", c8770bArr11, k10);
                } else if (Intrinsics.m34617b(String.class, cls6)) {
                    c6182n11 = new C6177i("getContentUriAsync", c8770bArr11, k10);
                } else if (Intrinsics.m34617b(String.class, cls5)) {
                    c6182n11 = new C6178j("getContentUriAsync", c8770bArr11, k10);
                } else {
                    c6182n11 = Intrinsics.m34617b(String.class, String.class) ? new C6182n("getContentUriAsync", c8770bArr11, k10) : new C6187s("getContentUriAsync", c8770bArr11, k10);
                }
                c6174f4 = c6182n11;
            }
            c6741d.m29950k().put("getContentUriAsync", c6174f4);
            if (Intrinsics.m34617b(String.class, InterfaceC2691s.class)) {
                c6174f5 = new C6174f("readSAFDirectoryAsync", new C8770b[0], new L());
            } else {
                InterfaceC8764W interfaceC8764WM29952m10 = c6741d.m29952m();
                C8770b c8770b36 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
                if (c8770b36 == null) {
                    try {
                        C8208m.a aVar31 = C8208m.f31136b;
                        objM35233b16 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), M.f5643a));
                    } catch (Throwable th17) {
                        C8208m.a aVar32 = C8208m.f31136b;
                        objM35233b16 = C8208m.m35233b(AbstractC8209n.m35241a(th17));
                    }
                    if (C8208m.m35237f(objM35233b16)) {
                        objM35233b16 = null;
                    }
                    C8884d c8884dM38013c16 = (C8884d) objM35233b16;
                    if (c8884dM38013c16 == null) {
                        c8884dM38013c16 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                    }
                    c8770b36 = new C8770b(c8884dM38013c16, interfaceC8764WM29952m10);
                }
                C8770b[] c8770bArr12 = {c8770b36};
                N n10 = new N();
                if (Intrinsics.m34617b(List.class, cls4)) {
                    c6182n12 = new C6180l("readSAFDirectoryAsync", c8770bArr12, n10);
                } else if (Intrinsics.m34617b(List.class, cls7)) {
                    c6182n12 = new C6176h("readSAFDirectoryAsync", c8770bArr12, n10);
                } else if (Intrinsics.m34617b(List.class, cls6)) {
                    c6182n12 = new C6177i("readSAFDirectoryAsync", c8770bArr12, n10);
                } else if (Intrinsics.m34617b(List.class, cls5)) {
                    c6182n12 = new C6178j("readSAFDirectoryAsync", c8770bArr12, n10);
                } else {
                    c6182n12 = Intrinsics.m34617b(List.class, String.class) ? new C6182n("readSAFDirectoryAsync", c8770bArr12, n10) : new C6187s("readSAFDirectoryAsync", c8770bArr12, n10);
                }
                c6174f5 = c6182n12;
            }
            c6741d.m29950k().put("readSAFDirectoryAsync", c6174f5);
            InterfaceC8764W interfaceC8764WM29952m11 = c6741d.m29952m();
            C8770b c8770b37 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b37 != null) {
                c8770b7 = c8770b37;
            } else {
                try {
                    C8208m.a aVar33 = C8208m.f31136b;
                    objM35233b17 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), O.f5645a));
                } catch (Throwable th18) {
                    C8208m.a aVar34 = C8208m.f31136b;
                    objM35233b17 = C8208m.m35233b(AbstractC8209n.m35241a(th18));
                }
                if (C8208m.m35237f(objM35233b17)) {
                    objM35233b17 = null;
                }
                C8884d c8884dM38013c17 = (C8884d) objM35233b17;
                if (c8884dM38013c17 == null) {
                    c8884dM38013c17 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b7 = new C8770b(c8884dM38013c17, interfaceC8764WM29952m11);
            }
            C8770b c8770b38 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b38 == null) {
                try {
                    C8208m.a aVar35 = C8208m.f31136b;
                    objM35233b18 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), P.f5646a));
                } catch (Throwable th19) {
                    C8208m.a aVar36 = C8208m.f31136b;
                    objM35233b18 = C8208m.m35233b(AbstractC8209n.m35241a(th19));
                }
                if (C8208m.m35237f(objM35233b18)) {
                    objM35233b18 = null;
                }
                C8884d c8884dM38013c18 = (C8884d) objM35233b18;
                if (c8884dM38013c18 == null) {
                    c8884dM38013c18 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b38 = new C8770b(c8884dM38013c18, interfaceC8764WM29952m11);
            }
            C8770b[] c8770bArr13 = {c8770b7, c8770b38};
            Q q10 = new Q();
            if (Intrinsics.m34617b(String.class, cls4)) {
                c6182n13 = new C6180l("makeSAFDirectoryAsync", c8770bArr13, q10);
            } else if (Intrinsics.m34617b(String.class, cls7)) {
                c6182n13 = new C6176h("makeSAFDirectoryAsync", c8770bArr13, q10);
            } else if (Intrinsics.m34617b(String.class, cls6)) {
                c6182n13 = new C6177i("makeSAFDirectoryAsync", c8770bArr13, q10);
            } else if (Intrinsics.m34617b(String.class, cls5)) {
                c6182n13 = new C6178j("makeSAFDirectoryAsync", c8770bArr13, q10);
            } else {
                c6182n13 = Intrinsics.m34617b(String.class, String.class) ? new C6182n("makeSAFDirectoryAsync", c8770bArr13, q10) : new C6187s("makeSAFDirectoryAsync", c8770bArr13, q10);
            }
            c6741d.m29950k().put("makeSAFDirectoryAsync", c6182n13);
            InterfaceC8764W interfaceC8764WM29952m12 = c6741d.m29952m();
            C8770b c8770b39 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b39 != null) {
                c8770b8 = c8770b39;
            } else {
                try {
                    C8208m.a aVar37 = C8208m.f31136b;
                    objM35233b19 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), R.f5648a));
                } catch (Throwable th20) {
                    C8208m.a aVar38 = C8208m.f31136b;
                    objM35233b19 = C8208m.m35233b(AbstractC8209n.m35241a(th20));
                }
                if (C8208m.m35237f(objM35233b19)) {
                    objM35233b19 = null;
                }
                C8884d c8884dM38013c19 = (C8884d) objM35233b19;
                if (c8884dM38013c19 == null) {
                    c8884dM38013c19 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b8 = new C8770b(c8884dM38013c19, interfaceC8764WM29952m12);
            }
            C8770b c8770b40 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b40 != null) {
                c8770b9 = c8770b40;
            } else {
                try {
                    C8208m.a aVar39 = C8208m.f31136b;
                    objM35233b20 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), S.f5649a));
                } catch (Throwable th21) {
                    C8208m.a aVar40 = C8208m.f31136b;
                    objM35233b20 = C8208m.m35233b(AbstractC8209n.m35241a(th21));
                }
                if (C8208m.m35237f(objM35233b20)) {
                    objM35233b20 = null;
                }
                C8884d c8884dM38013c20 = (C8884d) objM35233b20;
                if (c8884dM38013c20 == null) {
                    c8884dM38013c20 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b9 = new C8770b(c8884dM38013c20, interfaceC8764WM29952m12);
            }
            C8770b c8770b41 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b41 == null) {
                try {
                    C8208m.a aVar41 = C8208m.f31136b;
                    objM35233b21 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), T.f5650a));
                } catch (Throwable th22) {
                    C8208m.a aVar42 = C8208m.f31136b;
                    objM35233b21 = C8208m.m35233b(AbstractC8209n.m35241a(th22));
                }
                if (C8208m.m35237f(objM35233b21)) {
                    objM35233b21 = null;
                }
                C8884d c8884dM38013c21 = (C8884d) objM35233b21;
                if (c8884dM38013c21 == null) {
                    c8884dM38013c21 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b41 = new C8770b(c8884dM38013c21, interfaceC8764WM29952m12);
            }
            C8770b[] c8770bArr14 = {c8770b8, c8770b9, c8770b41};
            V v10 = new V();
            if (Intrinsics.m34617b(String.class, cls4)) {
                c6182n14 = new C6180l("createSAFFileAsync", c8770bArr14, v10);
            } else if (Intrinsics.m34617b(String.class, cls7)) {
                c6182n14 = new C6176h("createSAFFileAsync", c8770bArr14, v10);
            } else if (Intrinsics.m34617b(String.class, cls6)) {
                c6182n14 = new C6177i("createSAFFileAsync", c8770bArr14, v10);
            } else if (Intrinsics.m34617b(String.class, cls5)) {
                c6182n14 = new C6178j("createSAFFileAsync", c8770bArr14, v10);
            } else {
                c6182n14 = Intrinsics.m34617b(String.class, String.class) ? new C6182n("createSAFFileAsync", c8770bArr14, v10) : new C6187s("createSAFFileAsync", c8770bArr14, v10);
            }
            c6741d.m29950k().put("createSAFFileAsync", c6182n14);
            InterfaceC8764W interfaceC8764WM29952m13 = c6741d.m29952m();
            C8770b c8770b42 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.TRUE));
            if (c8770b42 == null) {
                try {
                    C8208m.a aVar43 = C8208m.f31136b;
                    objM35233b22 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26774m), s0.f5713a));
                } catch (Throwable th23) {
                    C8208m.a aVar44 = C8208m.f31136b;
                    objM35233b22 = C8208m.m35233b(AbstractC8209n.m35241a(th23));
                }
                if (C8208m.m35237f(objM35233b22)) {
                    objM35233b22 = null;
                }
                C8884d c8884dM38013c22 = (C8884d) objM35233b22;
                if (c8884dM38013c22 == null) {
                    c8884dM38013c22 = AbstractC8887g.m38013c(C8010F.m34602e(String.class));
                }
                c8770b42 = new C8770b(c8884dM38013c22, interfaceC8764WM29952m13);
            }
            c6741d.m29950k().put("requestDirectoryPermissionsAsync", new C6174f("requestDirectoryPermissionsAsync", new C8770b[]{c8770b42}, new v0()));
            InterfaceC8764W interfaceC8764WM29952m14 = c6741d.m29952m();
            C8770b c8770b43 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b43 != null) {
                c8770b10 = c8770b43;
            } else {
                try {
                    C8208m.a aVar45 = C8208m.f31136b;
                    objM35233b23 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), w0.f5721a));
                } catch (Throwable th24) {
                    C8208m.a aVar46 = C8208m.f31136b;
                    objM35233b23 = C8208m.m35233b(AbstractC8209n.m35241a(th24));
                }
                if (C8208m.m35237f(objM35233b23)) {
                    objM35233b23 = null;
                }
                C8884d c8884dM38013c23 = (C8884d) objM35233b23;
                if (c8884dM38013c23 == null) {
                    c8884dM38013c23 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b10 = new C8770b(c8884dM38013c23, interfaceC8764WM29952m14);
            }
            C8770b c8770b44 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b44 != null) {
                c8770b11 = c8770b44;
            } else {
                try {
                    C8208m.a aVar47 = C8208m.f31136b;
                    objM35233b24 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), x0.f5723a));
                } catch (Throwable th25) {
                    C8208m.a aVar48 = C8208m.f31136b;
                    objM35233b24 = C8208m.m35233b(AbstractC8209n.m35241a(th25));
                }
                if (C8208m.m35237f(objM35233b24)) {
                    objM35233b24 = null;
                }
                C8884d c8884dM38013c24 = (C8884d) objM35233b24;
                if (c8884dM38013c24 == null) {
                    c8884dM38013c24 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b11 = new C8770b(c8884dM38013c24, interfaceC8764WM29952m14);
            }
            C8770b c8770b45 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(FileSystemUploadOptions.class), Boolean.FALSE));
            if (c8770b45 != null) {
                cls2 = FileSystemUploadOptions.class;
            } else {
                try {
                    C8208m.a aVar49 = C8208m.f31136b;
                    cls2 = FileSystemUploadOptions.class;
                    try {
                        objM35233b25 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls2, false, FileSystemUploadOptions.C6268a.f23861b)), y0.f5725a));
                    } catch (Throwable th26) {
                        th = th26;
                        C8208m.a aVar50 = C8208m.f31136b;
                        objM35233b25 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th27) {
                    th = th27;
                    cls2 = FileSystemUploadOptions.class;
                }
                if (C8208m.m35237f(objM35233b25)) {
                    objM35233b25 = null;
                }
                C8884d c8884dM38013c25 = (C8884d) objM35233b25;
                if (c8884dM38013c25 == null) {
                    c8884dM38013c25 = AbstractC8887g.m38013c(C8010F.m34609l(cls2));
                }
                c8770b45 = new C8770b(c8884dM38013c25, interfaceC8764WM29952m14);
            }
            c6741d.m29950k().put("uploadAsync", new C6174f("uploadAsync", new C8770b[]{c8770b10, c8770b11, c8770b45}, new z0(c6741d)));
            InterfaceC8764W interfaceC8764WM29952m15 = c6741d.m29952m();
            C8770b c8770b46 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b46 != null) {
                c8770b12 = c8770b46;
            } else {
                try {
                    C8208m.a aVar51 = C8208m.f31136b;
                    objM35233b26 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), A0.f5622a));
                } catch (Throwable th28) {
                    C8208m.a aVar52 = C8208m.f31136b;
                    objM35233b26 = C8208m.m35233b(AbstractC8209n.m35241a(th28));
                }
                if (C8208m.m35237f(objM35233b26)) {
                    objM35233b26 = null;
                }
                C8884d c8884dM38013c26 = (C8884d) objM35233b26;
                if (c8884dM38013c26 == null) {
                    c8884dM38013c26 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b12 = new C8770b(c8884dM38013c26, interfaceC8764WM29952m15);
            }
            C8770b c8770b47 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b47 != null) {
                c8770b13 = c8770b47;
            } else {
                try {
                    C8208m.a aVar53 = C8208m.f31136b;
                    objM35233b27 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), B0.f5624a));
                } catch (Throwable th29) {
                    C8208m.a aVar54 = C8208m.f31136b;
                    objM35233b27 = C8208m.m35233b(AbstractC8209n.m35241a(th29));
                }
                if (C8208m.m35237f(objM35233b27)) {
                    objM35233b27 = null;
                }
                C8884d c8884dM38013c27 = (C8884d) objM35233b27;
                if (c8884dM38013c27 == null) {
                    c8884dM38013c27 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b13 = new C8770b(c8884dM38013c27, interfaceC8764WM29952m15);
            }
            C8770b c8770b48 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b48 != null) {
                c8770b14 = c8770b48;
            } else {
                try {
                    C8208m.a aVar55 = C8208m.f31136b;
                    objM35233b28 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), C0.f5626a));
                } catch (Throwable th30) {
                    C8208m.a aVar56 = C8208m.f31136b;
                    objM35233b28 = C8208m.m35233b(AbstractC8209n.m35241a(th30));
                }
                if (C8208m.m35237f(objM35233b28)) {
                    objM35233b28 = null;
                }
                C8884d c8884dM38013c28 = (C8884d) objM35233b28;
                if (c8884dM38013c28 == null) {
                    c8884dM38013c28 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b14 = new C8770b(c8884dM38013c28, interfaceC8764WM29952m15);
            }
            C8770b c8770b49 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls2), Boolean.FALSE));
            if (c8770b49 == null) {
                try {
                    C8208m.a aVar57 = C8208m.f31136b;
                    objM35233b29 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls2, false, FileSystemUploadOptions.C6268a.f23861b)), C9780i0.f5683a));
                } catch (Throwable th31) {
                    C8208m.a aVar58 = C8208m.f31136b;
                    objM35233b29 = C8208m.m35233b(AbstractC8209n.m35241a(th31));
                }
                if (C8208m.m35237f(objM35233b29)) {
                    objM35233b29 = null;
                }
                C8884d c8884dM38013c29 = (C8884d) objM35233b29;
                if (c8884dM38013c29 == null) {
                    c8884dM38013c29 = AbstractC8887g.m38013c(C8010F.m34609l(cls2));
                }
                c8770b49 = new C8770b(c8884dM38013c29, interfaceC8764WM29952m15);
            }
            c6741d.m29950k().put("uploadTaskStartAsync", new C6174f("uploadTaskStartAsync", new C8770b[]{c8770b12, c8770b13, c8770b14, c8770b49}, new C9782j0()));
            InterfaceC8764W interfaceC8764WM29952m16 = c6741d.m29952m();
            C8770b c8770b50 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b50 != null) {
                c8770b15 = c8770b50;
            } else {
                try {
                    C8208m.a aVar59 = C8208m.f31136b;
                    objM35233b30 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), C9784k0.f5689a));
                } catch (Throwable th32) {
                    C8208m.a aVar60 = C8208m.f31136b;
                    objM35233b30 = C8208m.m35233b(AbstractC8209n.m35241a(th32));
                }
                if (C8208m.m35237f(objM35233b30)) {
                    objM35233b30 = null;
                }
                C8884d c8884dM38013c30 = (C8884d) objM35233b30;
                if (c8884dM38013c30 == null) {
                    c8884dM38013c30 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b15 = new C8770b(c8884dM38013c30, interfaceC8764WM29952m16);
            }
            C8770b c8770b51 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.TRUE));
            if (c8770b51 != null) {
                c8770b16 = c8770b51;
            } else {
                try {
                    C8208m.a aVar61 = C8208m.f31136b;
                    objM35233b31 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26774m), l0.f5694a));
                } catch (Throwable th33) {
                    C8208m.a aVar62 = C8208m.f31136b;
                    objM35233b31 = C8208m.m35233b(AbstractC8209n.m35241a(th33));
                }
                if (C8208m.m35237f(objM35233b31)) {
                    objM35233b31 = null;
                }
                C8884d c8884dM38013c31 = (C8884d) objM35233b31;
                if (c8884dM38013c31 == null) {
                    c8884dM38013c31 = AbstractC8887g.m38013c(C8010F.m34602e(String.class));
                }
                c8770b16 = new C8770b(c8884dM38013c31, interfaceC8764WM29952m16);
            }
            C8770b c8770b52 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(DownloadOptionsLegacy.class), Boolean.FALSE));
            if (c8770b52 != null) {
                cls3 = DownloadOptionsLegacy.class;
            } else {
                try {
                    C8208m.a aVar63 = C8208m.f31136b;
                    cls3 = DownloadOptionsLegacy.class;
                    try {
                        objM35233b32 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls3, false, DownloadOptionsLegacy.C6267a.f23859b)), m0.f5698a));
                    } catch (Throwable th34) {
                        th = th34;
                        C8208m.a aVar64 = C8208m.f31136b;
                        objM35233b32 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th35) {
                    th = th35;
                    cls3 = DownloadOptionsLegacy.class;
                }
                if (C8208m.m35237f(objM35233b32)) {
                    objM35233b32 = null;
                }
                C8884d c8884dM38013c32 = (C8884d) objM35233b32;
                if (c8884dM38013c32 == null) {
                    c8884dM38013c32 = AbstractC8887g.m38013c(C8010F.m34609l(cls3));
                }
                c8770b52 = new C8770b(c8884dM38013c32, interfaceC8764WM29952m16);
            }
            c6741d.m29950k().put("downloadAsync", new C6174f("downloadAsync", new C8770b[]{c8770b15, c8770b16, c8770b52}, new n0()));
            if (Intrinsics.m34617b(String.class, InterfaceC2691s.class)) {
                c6187s = new C6174f("networkTaskCancelAsync", new C8770b[0], new W());
            } else {
                InterfaceC8764W interfaceC8764WM29952m17 = c6741d.m29952m();
                C8770b c8770b53 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
                if (c8770b53 == null) {
                    try {
                        C8208m.a aVar65 = C8208m.f31136b;
                        objM35233b33 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), X.f5654a));
                    } catch (Throwable th36) {
                        C8208m.a aVar66 = C8208m.f31136b;
                        objM35233b33 = C8208m.m35233b(AbstractC8209n.m35241a(th36));
                    }
                    if (C8208m.m35237f(objM35233b33)) {
                        objM35233b33 = null;
                    }
                    C8884d c8884dM38013c33 = (C8884d) objM35233b33;
                    if (c8884dM38013c33 == null) {
                        c8884dM38013c33 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                    }
                    c8770b53 = new C8770b(c8884dM38013c33, interfaceC8764WM29952m17);
                }
                c6187s = new C6187s("networkTaskCancelAsync", new C8770b[]{c8770b53}, new Y());
            }
            c6741d.m29950k().put("networkTaskCancelAsync", c6187s);
            InterfaceC8764W interfaceC8764WM29952m18 = c6741d.m29952m();
            C8770b c8770b54 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b54 != null) {
                c8770b17 = c8770b54;
            } else {
                try {
                    C8208m.a aVar67 = C8208m.f31136b;
                    objM35233b34 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), o0.f5705a));
                } catch (Throwable th37) {
                    C8208m.a aVar68 = C8208m.f31136b;
                    objM35233b34 = C8208m.m35233b(AbstractC8209n.m35241a(th37));
                }
                if (C8208m.m35237f(objM35233b34)) {
                    objM35233b34 = null;
                }
                C8884d c8884dM38013c34 = (C8884d) objM35233b34;
                if (c8884dM38013c34 == null) {
                    c8884dM38013c34 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b17 = new C8770b(c8884dM38013c34, interfaceC8764WM29952m18);
            }
            C8770b c8770b55 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b55 != null) {
                c8770b18 = c8770b55;
            } else {
                try {
                    C8208m.a aVar69 = C8208m.f31136b;
                    objM35233b35 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), p0.f5707a));
                } catch (Throwable th38) {
                    C8208m.a aVar70 = C8208m.f31136b;
                    objM35233b35 = C8208m.m35233b(AbstractC8209n.m35241a(th38));
                }
                if (C8208m.m35237f(objM35233b35)) {
                    objM35233b35 = null;
                }
                C8884d c8884dM38013c35 = (C8884d) objM35233b35;
                if (c8884dM38013c35 == null) {
                    c8884dM38013c35 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b18 = new C8770b(c8884dM38013c35, interfaceC8764WM29952m18);
            }
            C8770b c8770b56 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b56 != null) {
                c8770b19 = c8770b56;
            } else {
                try {
                    C8208m.a aVar71 = C8208m.f31136b;
                    objM35233b36 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), q0.f5709a));
                } catch (Throwable th39) {
                    C8208m.a aVar72 = C8208m.f31136b;
                    objM35233b36 = C8208m.m35233b(AbstractC8209n.m35241a(th39));
                }
                if (C8208m.m35237f(objM35233b36)) {
                    objM35233b36 = null;
                }
                C8884d c8884dM38013c36 = (C8884d) objM35233b36;
                if (c8884dM38013c36 == null) {
                    c8884dM38013c36 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b19 = new C8770b(c8884dM38013c36, interfaceC8764WM29952m18);
            }
            C8770b c8770b57 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls3), Boolean.FALSE));
            if (c8770b57 != null) {
                c8770b20 = c8770b57;
            } else {
                try {
                    C8208m.a aVar73 = C8208m.f31136b;
                    objM35233b37 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls3, false, DownloadOptionsLegacy.C6267a.f23859b)), r0.f5711a));
                } catch (Throwable th40) {
                    C8208m.a aVar74 = C8208m.f31136b;
                    objM35233b37 = C8208m.m35233b(AbstractC8209n.m35241a(th40));
                }
                if (C8208m.m35237f(objM35233b37)) {
                    objM35233b37 = null;
                }
                C8884d c8884dM38013c37 = (C8884d) objM35233b37;
                if (c8884dM38013c37 == null) {
                    c8884dM38013c37 = AbstractC8887g.m38013c(C8010F.m34609l(cls3));
                }
                c8770b20 = new C8770b(c8884dM38013c37, interfaceC8764WM29952m18);
            }
            C8770b c8770b58 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.TRUE));
            if (c8770b58 == null) {
                try {
                    C8208m.a aVar75 = C8208m.f31136b;
                    objM35233b38 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26774m), t0.f5715a));
                } catch (Throwable th41) {
                    C8208m.a aVar76 = C8208m.f31136b;
                    objM35233b38 = C8208m.m35233b(AbstractC8209n.m35241a(th41));
                }
                if (C8208m.m35237f(objM35233b38)) {
                    objM35233b38 = null;
                }
                C8884d c8884dM38013c38 = (C8884d) objM35233b38;
                if (c8884dM38013c38 == null) {
                    c8884dM38013c38 = AbstractC8887g.m38013c(C8010F.m34602e(String.class));
                }
                c8770b58 = new C8770b(c8884dM38013c38, interfaceC8764WM29952m18);
            }
            c6741d.m29950k().put("downloadResumableStartAsync", new C6174f("downloadResumableStartAsync", new C8770b[]{c8770b17, c8770b18, c8770b19, c8770b20, c8770b58}, new u0()));
            if (Intrinsics.m34617b(String.class, InterfaceC2691s.class)) {
                c6174f6 = new C6174f("downloadResumablePauseAsync", new C8770b[0], new Z());
            } else {
                InterfaceC8764W interfaceC8764WM29952m19 = c6741d.m29952m();
                C8770b c8770b59 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
                if (c8770b59 == null) {
                    try {
                        C8208m.a aVar77 = C8208m.f31136b;
                        objM35233b39 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), C9764a0.f5662a));
                    } catch (Throwable th42) {
                        C8208m.a aVar78 = C8208m.f31136b;
                        objM35233b39 = C8208m.m35233b(AbstractC8209n.m35241a(th42));
                    }
                    C8884d c8884dM38013c39 = (C8884d) (C8208m.m35237f(objM35233b39) ? null : objM35233b39);
                    if (c8884dM38013c39 == null) {
                        c8884dM38013c39 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                    }
                    c8770b59 = new C8770b(c8884dM38013c39, interfaceC8764WM29952m19);
                }
                C8770b[] c8770bArr15 = {c8770b59};
                C9766b0 c9766b0 = new C9766b0();
                if (Intrinsics.m34617b(Bundle.class, cls4)) {
                    c6182n15 = new C6180l("downloadResumablePauseAsync", c8770bArr15, c9766b0);
                } else if (Intrinsics.m34617b(Bundle.class, cls7)) {
                    c6182n15 = new C6176h("downloadResumablePauseAsync", c8770bArr15, c9766b0);
                } else if (Intrinsics.m34617b(Bundle.class, cls6)) {
                    c6182n15 = new C6177i("downloadResumablePauseAsync", c8770bArr15, c9766b0);
                } else if (Intrinsics.m34617b(Bundle.class, cls5)) {
                    c6182n15 = new C6178j("downloadResumablePauseAsync", c8770bArr15, c9766b0);
                } else {
                    c6182n15 = Intrinsics.m34617b(Bundle.class, String.class) ? new C6182n("downloadResumablePauseAsync", c8770bArr15, c9766b0) : new C6187s("downloadResumablePauseAsync", c8770bArr15, c9766b0);
                }
                c6174f6 = c6182n15;
            }
            c6741d.m29950k().put("downloadResumablePauseAsync", c6174f6);
            Map mapM29566v2 = c6741d.m29566v();
            EnumC4082e enumC4082e2 = EnumC4082e.ON_ACTIVITY_RESULT;
            mapM29566v2.put(enumC4082e2, new C4081d(enumC4082e2, new G0()));
            Map mapM29566v3 = c6741d.m29566v();
            EnumC4082e enumC4082e3 = EnumC4082e.MODULE_DESTROY;
            mapM29566v3.put(enumC4082e3, new C4078a(enumC4082e3, new I0()));
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th43) {
            AbstractC9476a.m40300d();
            throw th43;
        }
    }
}
