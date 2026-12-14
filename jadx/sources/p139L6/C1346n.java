package p139L6;

import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.google.firebase.messaging.Constants;
import expo.modules.filesystem.CreateOptions;
import expo.modules.filesystem.DirectoryInfo;
import expo.modules.filesystem.DownloadOptions;
import expo.modules.filesystem.DownloadTaskOptions;
import expo.modules.filesystem.EncodingType;
import expo.modules.filesystem.FileInfo;
import expo.modules.filesystem.FileMode;
import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.filesystem.FileSystemDownloadTask;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemFileHandle;
import expo.modules.filesystem.FileSystemPath;
import expo.modules.filesystem.FileSystemUploadTask;
import expo.modules.filesystem.FileSystemWatcher;
import expo.modules.filesystem.InfoOptions;
import expo.modules.filesystem.PathInfo;
import expo.modules.filesystem.PickFileOptions;
import expo.modules.filesystem.RelocationOptions;
import expo.modules.filesystem.UploadTaskOptions;
import expo.modules.filesystem.WatchOptions;
import expo.modules.filesystem.WriteOptions;
import expo.modules.kotlin.services.FilePermissionService;
import expo.modules.kotlin.types.Either;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8009E;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import kotlin.reflect.InterfaceC8075o;
import kotlin.reflect.KTypeProjection;
import p190P9.AbstractC2005j;
import p190P9.InterfaceC1956O;
import p259V6.C2676d;
import p259V6.InterfaceC2691s;
import p283X6.AbstractC2834f;
import p283X6.InterfaceC2831c;
import p307Z6.C3151c;
import p357d7.C6026g;
import p357d7.C6029j;
import p370e7.AbstractC6175g;
import p370e7.C6170b;
import p370e7.C6174f;
import p370e7.C6176h;
import p370e7.C6177i;
import p370e7.C6178j;
import p370e7.C6180l;
import p370e7.C6182n;
import p370e7.C6184p;
import p370e7.C6186r;
import p370e7.C6187s;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p409h8.C6763u;
import p421i7.C6845c;
import p421i7.C6854l;
import p421i7.C6855m;
import p462l8.AbstractC8209n;
import p462l8.AbstractC8213r;
import p462l8.C8206k;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p511p7.InterfaceC8631j;
import p512p8.AbstractC8638b;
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
import p610x8.InterfaceC9350n;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: L6.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r¨\u0006\u0011"}, m34231d2 = {"LL6/n;", "Lh7/c;", "<init>", "()V", "Lh7/e;", "e", "()Lh7/e;", "LL6/e;", "d", "LL6/e;", "downloadStore", "Ljava/io/File;", "q", "()Ljava/io/File;", "filesDirectory", "p", "cacheDirectory", "expo-file-system_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C1346n extends AbstractC6740c {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final C1337e downloadStore = new C1337e();

    /* JADX INFO: renamed from: L6.n$A */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class A implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final A f4396a = new A();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(URI.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$A0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class A0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final A0 f4397a = new A0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemFile.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$A1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class A1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final A1 f4398a = new A1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemPath.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$B */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class B implements Function1 {
        public B() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C6029j {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            File file = new File((URI) objArr[0]);
            FilePermissionService filePermissionServiceM10371s = C1346n.this.mo29572a().m10371s();
            Context contextM10378z = C1346n.this.mo29572a().m10378z();
            if (contextM10378z == null) {
                throw new C6029j();
            }
            String path = file.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            return (filePermissionServiceM10371s.m26931d(contextM10378z, path).contains(FilePermissionService.EnumC6290a.READ) && file.exists()) ? new PathInfo(file.exists(), Boolean.valueOf(file.isDirectory())) : new PathInfo(false, null);
        }
    }

    /* JADX INFO: renamed from: L6.n$B0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class B0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final B0 f4400a = new B0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(CreateOptions.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$B1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class B1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final B1 f4401a = new B1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(RelocationOptions.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$C */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C implements Function1 {
        public C() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Long.valueOf(C1346n.this.m4969q().getTotalSpace());
        }
    }

    /* JADX INFO: renamed from: L6.n$C0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C1355w, C1321C {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            CreateOptions createOptions = (CreateOptions) objArr[1];
            FileSystemFile fileSystemFile = (FileSystemFile) obj;
            if (createOptions == null) {
                createOptions = new CreateOptions(false, false, false, 7, null);
            }
            fileSystemFile.m26753U1(createOptions);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$C1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C1 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            FileSystemDirectory fileSystemDirectory = (FileSystemDirectory) obj;
            AbstractC2005j.m7751b(null, new C9694d(fileSystemDirectory, (FileSystemPath) objArr[1], (RelocationOptions) objArr[2], null), 1, null);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$D */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class D implements Function1 {
        public D() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Long.valueOf(C1346n.this.m4969q().getFreeSpace());
        }
    }

    /* JADX INFO: renamed from: L6.n$D0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class D0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final D0 f4404a = new D0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemFile.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$D1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class D1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final D1 f4405a = new D1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemDirectory.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$E */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class E implements Function2 {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m4982a(Object[] objArr, InterfaceC2691s promise) throws C1355w, IOException {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            ((FileSystemFile) promise).m26760d2();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws C1355w, IOException {
            m4982a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$E0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class E0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final E0 f4406a = new E0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
            return C8010F.m34611n(Either.class, companion.m34730d(C8010F.m34609l(String.class)), companion.m34730d(C8010F.m34609l(InterfaceC8631j.class)));
        }
    }

    /* JADX INFO: renamed from: L6.n$E1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class E1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final E1 f4407a = new E1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$F */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class F implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final F f4408a = new F();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemFile.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$F0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class F0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.valueOf(((FileSystemFile) it[0]).m26754X1());
        }
    }

    /* JADX INFO: renamed from: L6.n$F1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class F1 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws IOException, C1321C {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            ((FileSystemDirectory) objArr[0]).m26778L1((String) objArr[1]);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$G */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class G implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            return ((FileSystemFile) objArr[0]).m26760d2();
        }
    }

    /* JADX INFO: renamed from: L6.n$G0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class G0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return ((FileSystemFile) it[0]).m26775I1();
        }
    }

    /* JADX INFO: renamed from: L6.n$G1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class G1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final G1 f4409a = new G1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemDirectory.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$H */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class H implements Function2 {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m4991a(Object[] objArr, InterfaceC2691s promise) throws C1355w, IOException {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            ((FileSystemFile) promise).m26751S1();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws C1355w, IOException {
            m4991a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$H0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class H0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return ((FileSystemFile) it[0]).m26775I1();
        }
    }

    /* JADX INFO: renamed from: L6.n$H1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class H1 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            return ((FileSystemDirectory) objArr[0]).m26721b2();
        }
    }

    /* JADX INFO: renamed from: L6.n$I */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class I implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final I f4410a = new I();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemFile.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$I0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class I0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return ((FileSystemFile) it[0]).m26784q1();
        }
    }

    /* JADX INFO: renamed from: L6.n$I1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class I1 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            return ((FileSystemDirectory) objArr[0]).m26720a2();
        }
    }

    /* JADX INFO: renamed from: L6.n$J */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class J implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            return ((FileSystemFile) objArr[0]).m26751S1();
        }
    }

    /* JADX INFO: renamed from: L6.n$J0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class J0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return ((FileSystemFile) it[0]).m26750R1();
        }
    }

    /* JADX INFO: renamed from: L6.n$J1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class J1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final J1 f4411a = new J1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemDirectory.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$K */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class K implements Function2 {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m5000a(Object[] objArr, InterfaceC2691s promise) throws C1355w, IOException {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
            ((FileSystemFile) promise).m26752T1();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws C1355w, IOException {
            m5000a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$K0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class K0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return ((FileSystemFile) it[0]).m26749Q1();
        }
    }

    /* JADX INFO: renamed from: L6.n$K1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class K1 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C1322D {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            ((FileSystemDirectory) objArr[0]).m26783m1();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$L */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class L implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final L f4412a = new L();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemFile.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$L0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class L0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            try {
                return ((FileSystemFile) it[0]).m26755Y1();
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: L6.n$L1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class L1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final L1 f4413a = new L1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemDirectory.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$M */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class M implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            return ((FileSystemFile) objArr[0]).m26752T1();
        }
    }

    /* JADX INFO: renamed from: L6.n$M0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class M0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            try {
                return ((FileSystemFile) it[0]).m26756Z1();
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: L6.n$M1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class M1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final M1 f4414a = new M1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(CreateOptions.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$N */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class N implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final N f4415a = new N();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(Uri.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$N0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class N0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return ((FileSystemFile) it[0]).m26757a2();
        }
    }

    /* JADX INFO: renamed from: L6.n$N1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class N1 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C1356x, C1321C {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            CreateOptions createOptions = (CreateOptions) objArr[1];
            FileSystemDirectory fileSystemDirectory = (FileSystemDirectory) obj;
            if (createOptions == null) {
                createOptions = new CreateOptions(false, false, false, 7, null);
            }
            fileSystemDirectory.m26715V1(createOptions);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$O */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class O implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            return new FileSystemFile((Uri) objArr[0]);
        }
    }

    /* JADX INFO: renamed from: L6.n$O0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class O0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final O0 f4416a = new O0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemFile.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$O1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class O1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final O1 f4417a = new O1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemDirectory.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$P */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class P implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final P f4418a = new P();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemFile.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$P0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class P0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final P0 f4419a = new P0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(FileMode.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$P1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class P1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final P1 f4420a = new P1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$Q */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Q implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final Q f4421a = new Q();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemPath.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$Q0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Q0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            return ((FileSystemFile) objArr[0]).m26759c2((FileMode) objArr[1]);
        }
    }

    /* JADX INFO: renamed from: L6.n$Q1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Q1 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Boolean.valueOf(((FileSystemDirectory) it[0]).m26718Y1());
        }
    }

    /* JADX INFO: renamed from: L6.n$R */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class R implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final R f4422a = new R();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(RelocationOptions.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$R0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class R0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final R0 f4423a = new R0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemFileHandle.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$R1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class R1 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return ((FileSystemDirectory) it[0]).m26714U1();
        }
    }

    /* JADX INFO: renamed from: L6.n$S */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class S extends AbstractC8004m implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        int f4424a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f4425b;

        public S(InterfaceC8486c interfaceC8486c) {
            super(3, interfaceC8486c);
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(InterfaceC1956O interfaceC1956O, Object[] objArr, InterfaceC8486c interfaceC8486c) {
            S s10 = new S(interfaceC8486c);
            s10.f4425b = objArr;
            return s10.invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f4424a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                Object[] objArr = (Object[]) this.f4425b;
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                RelocationOptions relocationOptions = (RelocationOptions) objArr[2];
                FileSystemPath fileSystemPath = (FileSystemPath) obj3;
                FileSystemFile fileSystemFile = (FileSystemFile) obj2;
                if (relocationOptions == null) {
                    relocationOptions = new RelocationOptions(false, 1, null);
                }
                this.f4424a = 1;
                if (fileSystemFile.m26782k1(fileSystemPath, relocationOptions, this) == objE) {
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

    /* JADX INFO: renamed from: L6.n$S0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class S0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final S0 f4426a = new S0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(Long.TYPE);
        }
    }

    /* JADX INFO: renamed from: L6.n$S1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class S1 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Long.valueOf(((FileSystemDirectory) it[0]).m26719Z1());
        }
    }

    /* JADX INFO: renamed from: L6.n$T */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class T implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final T f4427a = new T();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemFile.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$T0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class T0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            return ((FileSystemFileHandle) objArr[0]).m26769v1(((Number) objArr[1]).longValue());
        }
    }

    /* JADX INFO: renamed from: L6.n$T1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class T1 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new FileSystemUploadTask();
        }
    }

    /* JADX INFO: renamed from: L6.n$U */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class U implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final U f4428a = new U();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemPath.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$U0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class U0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final U0 f4429a = new U0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemFileHandle.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$U1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class U1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final U1 f4430a = new U1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemUploadTask.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$V */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class V implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final V f4431a = new V();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(RelocationOptions.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$V0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class V0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final V0 f4432a = new V0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(byte[].class);
        }
    }

    /* JADX INFO: renamed from: L6.n$V1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class V1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final V1 f4433a = new V1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$W */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class W extends AbstractC8004m implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        int f4434a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f4435b;

        public W(InterfaceC8486c interfaceC8486c) {
            super(3, interfaceC8486c);
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(InterfaceC1956O interfaceC1956O, Object[] objArr, InterfaceC8486c interfaceC8486c) {
            W w10 = new W(interfaceC8486c);
            w10.f4435b = objArr;
            return w10.invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f4434a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                Object[] objArr = (Object[]) this.f4435b;
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                RelocationOptions relocationOptions = (RelocationOptions) objArr[2];
                FileSystemPath fileSystemPath = (FileSystemPath) obj3;
                FileSystemFile fileSystemFile = (FileSystemFile) obj2;
                if (relocationOptions == null) {
                    relocationOptions = new RelocationOptions(false, 1, null);
                }
                this.f4434a = 1;
                if (fileSystemFile.m26777K1(fileSystemPath, relocationOptions, this) == objE) {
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

    /* JADX INFO: renamed from: L6.n$W0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class W0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C1325G, C6026g, C1327I {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            ((FileSystemFileHandle) objArr[0]).write((byte[]) objArr[1]);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$W1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class W1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final W1 f4436a = new W1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemFile.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$X */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class X implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final X f4437a = new X();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(WriteOptions.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$X0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class X0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final X0 f4438a = new X0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemFileHandle.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$X1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class X1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final X1 f4439a = new X1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(UploadTaskOptions.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$Y */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Y implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C1355w, IOException, C1321C {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            WriteOptions writeOptions = (WriteOptions) objArr[2];
            Either either = (Either) obj2;
            FileSystemFile fileSystemFile = (FileSystemFile) obj;
            boolean append = writeOptions != null ? writeOptions.getAppend() : false;
            if (either.m26956e(C8010F.m34599b(String.class))) {
                String str = (String) either.m26953b(C8010F.m34599b(String.class));
                if ((writeOptions != null ? writeOptions.getEncoding() : null) == EncodingType.BASE64) {
                    byte[] bArrDecode = Base64.decode(str, 0);
                    Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                    fileSystemFile.m26764h2(bArrDecode, append);
                } else {
                    fileSystemFile.m26762f2(str, append);
                }
            }
            if (either.m26957f(C8010F.m34599b(InterfaceC8631j.class))) {
                fileSystemFile.m26763g2((InterfaceC8631j) either.m26954c(C8010F.m34599b(InterfaceC8631j.class)), append);
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$Y0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Y0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws IOException {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            ((FileSystemFileHandle) objArr[0]).close();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$Y1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Y1 extends AbstractC8004m implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        int f4440a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f4441b;

        public Y1(InterfaceC8486c interfaceC8486c) {
            super(3, interfaceC8486c);
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(InterfaceC1956O interfaceC1956O, Object[] objArr, InterfaceC8486c interfaceC8486c) {
            Y1 y10 = new Y1(interfaceC8486c);
            y10.f4441b = objArr;
            return y10.invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f4440a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                return obj;
            }
            AbstractC8209n.m35242b(obj);
            Object[] objArr = (Object[]) this.f4441b;
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            Object obj4 = objArr[2];
            UploadTaskOptions uploadTaskOptions = (UploadTaskOptions) objArr[3];
            this.f4440a = 1;
            Object objM26803S1 = ((FileSystemUploadTask) obj2).m26803S1((String) obj3, (FileSystemFile) obj4, uploadTaskOptions, this);
            return objM26803S1 == objE ? objE : objM26803S1;
        }
    }

    /* JADX INFO: renamed from: L6.n$Z */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Z implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final Z f4442a = new Z();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemFile.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$Z0 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Z0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return ((FileSystemFileHandle) it[0]).m26767m1();
        }
    }

    /* JADX INFO: renamed from: L6.n$Z1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Z1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final Z1 f4443a = new Z1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemUploadTask.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$a, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C9685a extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f4444a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ FileSystemFile f4445b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ FileSystemPath f4446c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ RelocationOptions f4447d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C9685a(FileSystemFile fileSystemFile, FileSystemPath fileSystemPath, RelocationOptions relocationOptions, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f4445b = fileSystemFile;
            this.f4446c = fileSystemPath;
            this.f4447d = relocationOptions;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return new C9685a(this.f4445b, this.f4446c, this.f4447d, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((C9685a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f4444a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                FileSystemFile fileSystemFile = this.f4445b;
                FileSystemPath fileSystemPath = this.f4446c;
                RelocationOptions relocationOptions = this.f4447d;
                if (relocationOptions == null) {
                    relocationOptions = new RelocationOptions(false, 1, null);
                }
                this.f4444a = 1;
                if (fileSystemFile.m26782k1(fileSystemPath, relocationOptions, this) == objE) {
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

    /* JADX INFO: renamed from: L6.n$a0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9686a0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            return ((FileSystemFile) objArr[0]).m26760d2();
        }
    }

    /* JADX INFO: renamed from: L6.n$a1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9687a1 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return ((FileSystemFileHandle) it[0]).m26768q1();
        }
    }

    /* JADX INFO: renamed from: L6.n$a2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a2 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            ((FileSystemUploadTask) objArr[0]).m26802L1();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$b, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C9688b extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f4448a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ FileSystemFile f4449b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ FileSystemPath f4450c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ RelocationOptions f4451d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C9688b(FileSystemFile fileSystemFile, FileSystemPath fileSystemPath, RelocationOptions relocationOptions, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f4449b = fileSystemFile;
            this.f4450c = fileSystemPath;
            this.f4451d = relocationOptions;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return new C9688b(this.f4449b, this.f4450c, this.f4451d, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((C9688b) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f4448a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                FileSystemFile fileSystemFile = this.f4449b;
                FileSystemPath fileSystemPath = this.f4450c;
                RelocationOptions relocationOptions = this.f4451d;
                if (relocationOptions == null) {
                    relocationOptions = new RelocationOptions(false, 1, null);
                }
                this.f4448a = 1;
                if (fileSystemFile.m26777K1(fileSystemPath, relocationOptions, this) == objE) {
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

    /* JADX INFO: renamed from: L6.n$b0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9689b0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9689b0 f4452a = new C9689b0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemFile.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$b1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9690b1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9690b1 f4453a = new C9690b1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(Long.TYPE);
        }
    }

    /* JADX INFO: renamed from: L6.n$b2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b2 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new FileSystemDownloadTask();
        }
    }

    /* JADX INFO: renamed from: L6.n$c, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C9691c extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f4454a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ FileSystemDirectory f4455b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ FileSystemPath f4456c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ RelocationOptions f4457d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C9691c(FileSystemDirectory fileSystemDirectory, FileSystemPath fileSystemPath, RelocationOptions relocationOptions, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f4455b = fileSystemDirectory;
            this.f4456c = fileSystemPath;
            this.f4457d = relocationOptions;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return new C9691c(this.f4455b, this.f4456c, this.f4457d, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((C9691c) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f4454a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                FileSystemDirectory fileSystemDirectory = this.f4455b;
                FileSystemPath fileSystemPath = this.f4456c;
                RelocationOptions relocationOptions = this.f4457d;
                if (relocationOptions == null) {
                    relocationOptions = new RelocationOptions(false, 1, null);
                }
                this.f4454a = 1;
                if (fileSystemDirectory.m26782k1(fileSystemPath, relocationOptions, this) == objE) {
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

    /* JADX INFO: renamed from: L6.n$c0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9692c0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            return ((FileSystemFile) objArr[0]).m26751S1();
        }
    }

    /* JADX INFO: renamed from: L6.n$c1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9693c1 implements Function1 {
        /* JADX INFO: renamed from: a */
        public final void m5055a(Object[] it) throws IOException {
            Intrinsics.checkNotNullParameter(it, "it");
            Object obj = it[0];
            Object obj2 = it[1];
            if (obj2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
            }
            ((FileSystemFileHandle) obj).m26766H1(Long.valueOf(((Long) obj2).longValue()));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws IOException {
            m5055a((Object[]) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$c2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c2 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final c2 f4458a = new c2();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(DownloadTaskOptions.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$d, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C9694d extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f4459a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ FileSystemDirectory f4460b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ FileSystemPath f4461c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ RelocationOptions f4462d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C9694d(FileSystemDirectory fileSystemDirectory, FileSystemPath fileSystemPath, RelocationOptions relocationOptions, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f4460b = fileSystemDirectory;
            this.f4461c = fileSystemPath;
            this.f4462d = relocationOptions;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return new C9694d(this.f4460b, this.f4461c, this.f4462d, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((C9694d) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f4459a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                FileSystemDirectory fileSystemDirectory = this.f4460b;
                FileSystemPath fileSystemPath = this.f4461c;
                RelocationOptions relocationOptions = this.f4462d;
                if (relocationOptions == null) {
                    relocationOptions = new RelocationOptions(false, 1, null);
                }
                this.f4459a = 1;
                if (fileSystemDirectory.m26777K1(fileSystemPath, relocationOptions, this) == objE) {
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

    /* JADX INFO: renamed from: L6.n$d0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9695d0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9695d0 f4463a = new C9695d0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemFile.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$d1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9696d1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9696d1 f4464a = new C9696d1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(Uri.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$d2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d2 extends AbstractC8004m implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        int f4465a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f4466b;

        public d2(InterfaceC8486c interfaceC8486c) {
            super(3, interfaceC8486c);
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(InterfaceC1956O interfaceC1956O, Object[] objArr, InterfaceC8486c interfaceC8486c) {
            d2 d2Var = new d2(interfaceC8486c);
            d2Var.f4466b = objArr;
            return d2Var.invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f4465a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                return obj;
            }
            AbstractC8209n.m35242b(obj);
            Object[] objArr = (Object[]) this.f4466b;
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            Object obj4 = objArr[2];
            Object obj5 = objArr[3];
            DownloadTaskOptions downloadTaskOptions = (DownloadTaskOptions) objArr[4];
            FileSystemPath fileSystemPath = (FileSystemPath) obj4;
            fileSystemPath.m26780O1(FilePermissionService.EnumC6290a.WRITE);
            this.f4465a = 1;
            Object objM26739Q1 = ((FileSystemDownloadTask) obj2).m26739Q1((URI) obj3, fileSystemPath, (String) obj5, downloadTaskOptions, this);
            return objM26739Q1 == objE ? objE : objM26739Q1;
        }
    }

    /* JADX INFO: renamed from: L6.n$e, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C9697e implements InterfaceC9350n {
        C9697e() {
        }

        /* JADX INFO: renamed from: a */
        public final void m5060a(String uuid, long j10, long j11) {
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            C1346n.this.m29576j("downloadProgress", AbstractC7944L.m34336l(AbstractC8213r.m35247a("uuid", uuid), AbstractC8213r.m35247a(Constants.ScionAnalytics.MessageType.DATA_MESSAGE, AbstractC7944L.m34336l(AbstractC8213r.m35247a("bytesWritten", Long.valueOf(j10)), AbstractC8213r.m35247a("totalBytes", Long.valueOf(j11))))));
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: k */
        public /* bridge */ /* synthetic */ Object mo741k(Object obj, Object obj2, Object obj3) {
            m5060a((String) obj, ((Number) obj2).longValue(), ((Number) obj3).longValue());
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$e0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9698e0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            return ((FileSystemFile) objArr[0]).m26752T1();
        }
    }

    /* JADX INFO: renamed from: L6.n$e1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9699e1 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            return new FileSystemDirectory((Uri) objArr[0]);
        }
    }

    /* JADX INFO: renamed from: L6.n$e2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e2 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final e2 f4468a = new e2();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemDownloadTask.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$f, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C9700f extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f4469a;

        /* JADX INFO: renamed from: b */
        private /* synthetic */ Object f4470b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C8009E f4471c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C1346n f4472d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C9700f(C8009E c8009e, C1346n c1346n, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f4471c = c8009e;
            this.f4472d = c1346n;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2831c interfaceC2831c, InterfaceC8486c interfaceC8486c) {
            return ((C9700f) create(interfaceC2831c, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            C9700f c9700f = new C9700f(this.f4471c, this.f4472d, interfaceC8486c);
            c9700f.f4470b = obj;
            return c9700f;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            C8009E c8009e;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f4469a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC2831c interfaceC2831c = (InterfaceC2831c) this.f4470b;
                C8009E c8009e2 = this.f4471c;
                C1338f c1338f = new C1338f(this.f4472d);
                this.f4470b = c8009e2;
                this.f4469a = 1;
                Object objM11077b = InterfaceC2831c.a.m11077b(interfaceC2831c, c1338f, null, this, 2, null);
                if (objM11077b == objE) {
                    return objE;
                }
                obj = objM11077b;
                c8009e = c8009e2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c8009e = (C8009E) this.f4470b;
                AbstractC8209n.m35242b(obj);
            }
            c8009e.f30725a = obj;
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$f0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9701f0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9701f0 f4473a = new C9701f0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemFile.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$f1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9702f1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9702f1 f4474a = new C9702f1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemDirectory.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$f2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class f2 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final f2 f4475a = new f2();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(URI.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$g, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9703g implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9703g f4476a = new C9703g();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemFile.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$g0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9704g0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9704g0 f4477a = new C9704g0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(InfoOptions.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$g1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9705g1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9705g1 f4478a = new C9705g1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemPath.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$g2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class g2 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final g2 f4479a = new g2();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemPath.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$h, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9706h implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9706h f4480a = new C9706h();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemFileHandle.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$h0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9707h0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9707h0 f4481a = new C9707h0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemFile.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$h1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9708h1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9708h1 f4482a = new C9708h1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(RelocationOptions.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$h2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class h2 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final h2 f4483a = new h2();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(DownloadTaskOptions.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$i, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9709i implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9709i f4484a = new C9709i();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemDirectory.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$i0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9710i0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            return ((FileSystemFile) objArr[0]).m26758b2((InfoOptions) objArr[1]);
        }
    }

    /* JADX INFO: renamed from: L6.n$i1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9711i1 extends AbstractC8004m implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        int f4485a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f4486b;

        public C9711i1(InterfaceC8486c interfaceC8486c) {
            super(3, interfaceC8486c);
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(InterfaceC1956O interfaceC1956O, Object[] objArr, InterfaceC8486c interfaceC8486c) {
            C9711i1 c9711i1 = new C9711i1(interfaceC8486c);
            c9711i1.f4486b = objArr;
            return c9711i1.invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f4485a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                Object[] objArr = (Object[]) this.f4486b;
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                RelocationOptions relocationOptions = (RelocationOptions) objArr[2];
                FileSystemPath fileSystemPath = (FileSystemPath) obj3;
                FileSystemDirectory fileSystemDirectory = (FileSystemDirectory) obj2;
                if (relocationOptions == null) {
                    relocationOptions = new RelocationOptions(false, 1, null);
                }
                this.f4485a = 1;
                if (fileSystemDirectory.m26782k1(fileSystemPath, relocationOptions, this) == objE) {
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

    /* JADX INFO: renamed from: L6.n$i2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class i2 extends AbstractC8004m implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        int f4487a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f4488b;

        public i2(InterfaceC8486c interfaceC8486c) {
            super(3, interfaceC8486c);
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(InterfaceC1956O interfaceC1956O, Object[] objArr, InterfaceC8486c interfaceC8486c) {
            i2 i2Var = new i2(interfaceC8486c);
            i2Var.f4488b = objArr;
            return i2Var.invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f4487a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                return obj;
            }
            AbstractC8209n.m35242b(obj);
            Object[] objArr = (Object[]) this.f4488b;
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            Object obj4 = objArr[2];
            DownloadTaskOptions downloadTaskOptions = (DownloadTaskOptions) objArr[3];
            FileSystemPath fileSystemPath = (FileSystemPath) obj4;
            fileSystemPath.m26780O1(FilePermissionService.EnumC6290a.WRITE);
            this.f4487a = 1;
            Object objM26740R1 = ((FileSystemDownloadTask) obj2).m26740R1((URI) obj3, fileSystemPath, downloadTaskOptions, this);
            return objM26740R1 == objE ? objE : objM26740R1;
        }
    }

    /* JADX INFO: renamed from: L6.n$j, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9712j implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9712j f4489a = new C9712j();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemUploadTask.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$j0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9713j0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9713j0 f4490a = new C9713j0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemFile.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$j1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9714j1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9714j1 f4491a = new C9714j1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemDirectory.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$j2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class j2 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final j2 f4492a = new j2();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemDownloadTask.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$k, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9715k implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9715k f4493a = new C9715k();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemDownloadTask.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$k0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9716k0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9716k0 f4494a = new C9716k0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemPath.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$k1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9717k1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9717k1 f4495a = new C9717k1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemPath.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$k2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class k2 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final k2 f4496a = new k2();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(URI.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$l, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9718l implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9718l f4497a = new C9718l();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemWatcher.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$l0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9719l0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9719l0 f4498a = new C9719l0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(RelocationOptions.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$l1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9720l1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9720l1 f4499a = new C9720l1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(RelocationOptions.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$l2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class l2 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final l2 f4500a = new l2();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemPath.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$m, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9721m implements Function0 {
        public C9721m() {
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Uri.fromFile(C1346n.this.m4969q()) + "/";
        }
    }

    /* JADX INFO: renamed from: L6.n$m0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9722m0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            FileSystemFile fileSystemFile = (FileSystemFile) obj;
            AbstractC2005j.m7751b(null, new C9685a(fileSystemFile, (FileSystemPath) objArr[1], (RelocationOptions) objArr[2], null), 1, null);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$m1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9723m1 extends AbstractC8004m implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        int f4502a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f4503b;

        public C9723m1(InterfaceC8486c interfaceC8486c) {
            super(3, interfaceC8486c);
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(InterfaceC1956O interfaceC1956O, Object[] objArr, InterfaceC8486c interfaceC8486c) {
            C9723m1 c9723m1 = new C9723m1(interfaceC8486c);
            c9723m1.f4503b = objArr;
            return c9723m1.invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f4502a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                Object[] objArr = (Object[]) this.f4503b;
                Object obj2 = objArr[0];
                Object obj3 = objArr[1];
                RelocationOptions relocationOptions = (RelocationOptions) objArr[2];
                FileSystemPath fileSystemPath = (FileSystemPath) obj3;
                FileSystemDirectory fileSystemDirectory = (FileSystemDirectory) obj2;
                if (relocationOptions == null) {
                    relocationOptions = new RelocationOptions(false, 1, null);
                }
                this.f4502a = 1;
                if (fileSystemDirectory.m26777K1(fileSystemPath, relocationOptions, this) == objE) {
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

    /* JADX INFO: renamed from: L6.n$m2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class m2 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final m2 f4504a = new m2();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$n, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9724n implements Function0 {
        public C9724n() {
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Uri.fromFile(C1346n.this.m4968p()) + "/";
        }
    }

    /* JADX INFO: renamed from: L6.n$n0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9725n0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9725n0 f4506a = new C9725n0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemFile.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$n1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9726n1 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            return ((FileSystemDirectory) objArr[0]).m26716W1((String) objArr[1]);
        }
    }

    /* JADX INFO: renamed from: L6.n$n2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class n2 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final n2 f4507a = new n2();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemDownloadTask.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$o, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9727o implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return "asset://";
        }
    }

    /* JADX INFO: renamed from: L6.n$o0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9728o0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9728o0 f4508a = new C9728o0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemPath.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$o1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9729o1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9729o1 f4509a = new C9729o1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemDirectory.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$o2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class o2 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            return ((FileSystemDownloadTask) objArr[0]).m26738O1();
        }
    }

    /* JADX INFO: renamed from: L6.n$p, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9730p implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9730p f4510a = new C9730p();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(URI.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$p0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9731p0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9731p0 f4511a = new C9731p0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(RelocationOptions.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$p1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9732p1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9732p1 f4512a = new C9732p1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$p2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class p2 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final p2 f4513a = new p2();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemDownloadTask.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$q, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9733q implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9733q f4514a = new C9733q();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemPath.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$q0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9734q0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            FileSystemFile fileSystemFile = (FileSystemFile) obj;
            AbstractC2005j.m7751b(null, new C9688b(fileSystemFile, (FileSystemPath) objArr[1], (RelocationOptions) objArr[2], null), 1, null);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$q1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9735q1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9735q1 f4515a = new C9735q1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(String.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$q2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class q2 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            ((FileSystemDownloadTask) objArr[0]).m26737L1();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$r, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9736r implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9736r f4516a = new C9736r();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(DownloadOptions.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$r0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9737r0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9737r0 f4517a = new C9737r0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemFile.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$r1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9738r1 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            return ((FileSystemDirectory) obj).m26717X1((String) objArr[2], (String) objArr[1]);
        }
    }

    /* JADX INFO: renamed from: L6.n$r2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class r2 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final r2 f4518a = new r2();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(Uri.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$s, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9739s implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9739s f4519a = new C9739s();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(String.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$s0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9740s0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws C1322D {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            ((FileSystemFile) objArr[0]).m26783m1();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$s1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9741s1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9741s1 f4520a = new C9741s1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemDirectory.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$s2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class s2 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final s2 f4521a = new s2();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(WatchOptions.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$t, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9742t extends AbstractC8004m implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        int f4522a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f4523b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C1346n f4524c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C9742t(InterfaceC8486c interfaceC8486c, C1346n c1346n) {
            super(3, interfaceC8486c);
            this.f4524c = c1346n;
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(InterfaceC1956O interfaceC1956O, Object[] objArr, InterfaceC8486c interfaceC8486c) {
            C9742t c9742t = new C9742t(interfaceC8486c, this.f4524c);
            c9742t.f4523b = objArr;
            return c9742t.invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f4522a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                return obj;
            }
            AbstractC8209n.m35242b(obj);
            Object[] objArr = (Object[]) this.f4523b;
            Object obj2 = objArr[0];
            Object obj3 = objArr[1];
            Object obj4 = objArr[2];
            String str = (String) objArr[3];
            C1337e c1337e = this.f4524c.downloadStore;
            C9697e c9697e = this.f4524c.new C9697e();
            this.f4522a = 1;
            Object objM4955b = AbstractC1343k.m4955b((URI) obj2, (FileSystemPath) obj3, (DownloadOptions) obj4, str, c1337e, c9697e, this);
            return objM4955b == objE ? objE : objM4955b;
        }
    }

    /* JADX INFO: renamed from: L6.n$t0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9743t0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9743t0 f4525a = new C9743t0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$t1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9744t1 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            ((FileSystemDirectory) objArr[0]).m26723e2();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$t2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class t2 implements Function1 {
        public t2() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            WatchOptions watchOptions = (WatchOptions) objArr[1];
            return new FileSystemWatcher(C1346n.this.mo29572a(), (Uri) obj, watchOptions);
        }
    }

    /* JADX INFO: renamed from: L6.n$u, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9745u implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9745u f4527a = new C9745u();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(Uri.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$u0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9746u0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) throws IOException, C1321C {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            ((FileSystemFile) objArr[0]).m26778L1((String) objArr[1]);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$u1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9747u1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9747u1 f4528a = new C9747u1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemDirectory.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$u2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class u2 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final u2 f4529a = new u2();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemWatcher.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$v, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9748v extends AbstractC8004m implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        int f4530a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f4531b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C8009E f4532c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C9748v(InterfaceC8486c interfaceC8486c, C8009E c8009e) {
            super(3, interfaceC8486c);
            this.f4532c = c8009e;
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(InterfaceC1956O interfaceC1956O, Object[] objArr, InterfaceC8486c interfaceC8486c) {
            C9748v c9748v = new C9748v(interfaceC8486c, this.f4532c);
            c9748v.f4531b = objArr;
            return c9748v.invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) throws C1358z {
            AbstractC2834f abstractC2834f;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f4530a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                Uri uri = (Uri) ((Object[]) this.f4531b)[0];
                Object obj2 = this.f4532c.f30725a;
                if (obj2 == null) {
                    Intrinsics.m34635t("filePickerLauncher");
                    abstractC2834f = null;
                } else {
                    abstractC2834f = (AbstractC2834f) obj2;
                }
                C1339g c1339g = new C1339g(uri, CollectionsKt.m34527m(), false, EnumC1319A.DIRECTORY);
                this.f4530a = 1;
                obj = abstractC2834f.m11079a(c1339g, this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            AbstractC1340h abstractC1340h = (AbstractC1340h) obj;
            if (abstractC1340h instanceof AbstractC1340h.b) {
                Object objJ0 = CollectionsKt.m34288j0(((AbstractC1340h.b) abstractC1340h).m4953a());
                Intrinsics.m34620e(objJ0, "null cannot be cast to non-null type expo.modules.filesystem.FileSystemDirectory");
                return (FileSystemDirectory) objJ0;
            }
            if (abstractC1340h instanceof AbstractC1340h.a) {
                throw new C1358z();
            }
            throw new C8206k();
        }
    }

    /* JADX INFO: renamed from: L6.n$v0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9749v0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9749v0 f4533a = new C9749v0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemFile.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$v1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9750v1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9750v1 f4534a = new C9750v1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemPath.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$v2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class v2 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            ((FileSystemWatcher) objArr[0]).start();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$w, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9751w implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9751w f4535a = new C9751w();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(PickFileOptions.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$w0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9752w0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9752w0 f4536a = new C9752w0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(FileMode.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$w1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9753w1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9753w1 f4537a = new C9753w1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(RelocationOptions.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$w2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class w2 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final w2 f4538a = new w2();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemWatcher.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$x, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9754x extends AbstractC8004m implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        int f4539a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f4540b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C8009E f4541c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C9754x(InterfaceC8486c interfaceC8486c, C8009E c8009e) {
            super(3, interfaceC8486c);
            this.f4541c = c8009e;
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(InterfaceC1956O interfaceC1956O, Object[] objArr, InterfaceC8486c interfaceC8486c) {
            C9754x c9754x = new C9754x(interfaceC8486c, this.f4541c);
            c9754x.f4540b = objArr;
            return c9754x.invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) throws C1358z {
            AbstractC2834f abstractC2834f;
            List<String> listM;
            PickFileOptions pickFileOptions;
            Boolean multipleFiles;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f4539a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                PickFileOptions pickFileOptions2 = (PickFileOptions) ((Object[]) this.f4540b)[0];
                Object obj2 = this.f4541c.f30725a;
                if (obj2 == null) {
                    Intrinsics.m34635t("filePickerLauncher");
                    abstractC2834f = null;
                } else {
                    abstractC2834f = (AbstractC2834f) obj2;
                }
                Uri initialUri = pickFileOptions2 != null ? pickFileOptions2.getInitialUri() : null;
                if (pickFileOptions2 == null || (listM = pickFileOptions2.getMimeTypes()) == null) {
                    listM = CollectionsKt.m34527m();
                }
                C1339g c1339g = new C1339g(initialUri, listM, (pickFileOptions2 == null || (multipleFiles = pickFileOptions2.getMultipleFiles()) == null) ? false : multipleFiles.booleanValue(), EnumC1319A.FILE);
                this.f4540b = pickFileOptions2;
                this.f4539a = 1;
                Object objM11079a = abstractC2834f.m11079a(c1339g, this);
                if (objM11079a == objE) {
                    return objE;
                }
                obj = objM11079a;
                pickFileOptions = pickFileOptions2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                pickFileOptions = (PickFileOptions) this.f4540b;
                AbstractC8209n.m35242b(obj);
            }
            AbstractC1340h abstractC1340h = (AbstractC1340h) obj;
            if (abstractC1340h instanceof AbstractC1340h.b) {
                return pickFileOptions != null ? Intrinsics.m34617b(pickFileOptions.getMultipleFiles(), AbstractC7993b.m34579a(true)) : false ? ((AbstractC1340h.b) abstractC1340h).m4953a() : CollectionsKt.m34288j0(((AbstractC1340h.b) abstractC1340h).m4953a());
            }
            if (abstractC1340h instanceof AbstractC1340h.a) {
                throw new C1358z();
            }
            throw new C8206k();
        }
    }

    /* JADX INFO: renamed from: L6.n$x0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9755x0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            return ((FileSystemFile) objArr[0]).m26759c2((FileMode) objArr[1]);
        }
    }

    /* JADX INFO: renamed from: L6.n$x1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9756x1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9756x1 f4542a = new C9756x1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemDirectory.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$x2 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class x2 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            ((FileSystemWatcher) objArr[0]).stop();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$y, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9757y implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9757y f4543a = new C9757y();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$y0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9758y0 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9758y0 f4544a = new C9758y0();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemFile.class);
        }
    }

    /* JADX INFO: renamed from: L6.n$y1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9759y1 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            Object obj = objArr[0];
            FileSystemDirectory fileSystemDirectory = (FileSystemDirectory) obj;
            AbstractC2005j.m7751b(null, new C9691c(fileSystemDirectory, (FileSystemPath) objArr[1], (RelocationOptions) objArr[2], null), 1, null);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$z, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9760z implements Function1 {
        public C9760z() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            C1346n.this.downloadStore.m4941a((String) objArr[0]);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$z0, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9761z0 implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            ((FileSystemFile) objArr[0]).m26761e2();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: L6.n$z1, reason: case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C9762z1 implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C9762z1 f4546a = new C9762z1();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(FileSystemDirectory.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final File m4968p() {
        return mo29572a().m10368p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public final File m4969q() {
        return mo29572a().m10377y();
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        C8760S c8760s;
        Object objM35233b;
        C8770b c8770b;
        Object objM35233b2;
        C8770b c8770b2;
        Object objM35233b3;
        C8770b c8770b3;
        Object objM35233b4;
        Object objM35233b5;
        Object objM35233b6;
        Object objM35233b7;
        Object objM35233b8;
        Class cls;
        Object objM35233b9;
        C8770b c8770b4;
        Object objM35233b10;
        Object objM35233b11;
        Object objM35233b12;
        Object objM35233b13;
        C8770b c8770b5;
        Class cls2;
        Object objM35233b14;
        Object objM35233b15;
        C8770b c8770b6;
        Class cls3;
        Object objM35233b16;
        C8770b c8770b7;
        Class cls4;
        Object objM35233b17;
        Object objM35233b18;
        Class cls5;
        AbstractC6175g c6182n;
        AbstractC6175g c6174f;
        Object objM35233b19;
        Object objM35233b20;
        AbstractC6175g c6182n2;
        AbstractC6175g c6174f2;
        Object objM35233b21;
        Object objM35233b22;
        AbstractC6175g c6182n3;
        AbstractC6175g c6174f3;
        Object objM35233b23;
        Object objM35233b24;
        C8770b c8770b8;
        Class cls6;
        Object objM35233b25;
        Object objM35233b26;
        C8770b c8770b9;
        Class cls7;
        Object objM35233b27;
        C8770b c8770b10;
        Class cls8;
        Object objM35233b28;
        Object objM35233b29;
        C8770b c8770b11;
        Object objM35233b30;
        C8770b c8770b12;
        Object objM35233b31;
        Object objM35233b32;
        C8770b c8770b13;
        Object objM35233b33;
        C8770b c8770b14;
        Object objM35233b34;
        Object objM35233b35;
        C8770b c8770b15;
        Object objM35233b36;
        C8770b c8770b16;
        Object objM35233b37;
        Object objM35233b38;
        C8770b c8770b17;
        Object objM35233b39;
        Object objM35233b40;
        C8770b c8770b18;
        Class cls9;
        Object objM35233b41;
        Object objM35233b42;
        C8770b c8770b19;
        Object objM35233b43;
        C8770b c8770b20;
        Object objM35233b44;
        Object objM35233b45;
        C8770b c8770b21;
        Object objM35233b46;
        Object objM35233b47;
        C8770b c8770b22;
        Object objM35233b48;
        Object objM35233b49;
        Object objM35233b50;
        Class cls10;
        Object objM35233b51;
        C8770b c8770b23;
        Object objM35233b52;
        Object objM35233b53;
        Object objM35233b54;
        Object objM35233b55;
        C8770b c8770b24;
        Class cls11;
        Object objM35233b56;
        Object objM35233b57;
        C8770b c8770b25;
        Object objM35233b58;
        Object objM35233b59;
        C8770b c8770b26;
        Object objM35233b60;
        C8770b c8770b27;
        Object objM35233b61;
        Object objM35233b62;
        Object objM35233b63;
        C8770b c8770b28;
        Class cls12;
        Object objM35233b64;
        C8770b c8770b29;
        Class cls13;
        Object objM35233b65;
        Object objM35233b66;
        C8770b c8770b30;
        Object objM35233b67;
        C8770b c8770b31;
        Object objM35233b68;
        Object objM35233b69;
        C8770b c8770b32;
        Object objM35233b70;
        C8770b c8770b33;
        Object objM35233b71;
        Object objM35233b72;
        C8770b c8770b34;
        Object objM35233b73;
        C8770b c8770b35;
        Object objM35233b74;
        Object objM35233b75;
        C8770b c8770b36;
        Object objM35233b76;
        Object objM35233b77;
        Class cls14;
        Object objM35233b78;
        C8770b c8770b37;
        Object objM35233b79;
        C8770b c8770b38;
        Object objM35233b80;
        C8770b c8770b39;
        Class cls15;
        Object objM35233b81;
        C8770b c8770b40;
        Class cls16;
        Object objM35233b82;
        Object objM35233b83;
        Class cls17;
        Object objM35233b84;
        C8770b c8770b41;
        Object objM35233b85;
        C8770b c8770b42;
        Class cls18;
        Object objM35233b86;
        C8770b c8770b43;
        Class cls19;
        Object objM35233b87;
        C8770b c8770b44;
        Class cls20;
        Object objM35233b88;
        Object objM35233b89;
        Object objM35233b90;
        C8770b c8770b45;
        Object objM35233b91;
        C8770b c8770b46;
        Object objM35233b92;
        C8770b c8770b47;
        Object objM35233b93;
        C8770b c8770b48;
        Object objM35233b94;
        Object objM35233b95;
        Class cls21;
        Object objM35233b96;
        C8770b c8770b49;
        Class cls22;
        Object objM35233b97;
        C8770b c8770b50;
        Class cls23;
        Object objM35233b98;
        Object objM35233b99;
        Object objM35233b100;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("FileSystem");
            c6741d.m29944d("downloadProgress");
            C6845c c6845c = new C6845c("documentDirectory");
            c6845c.m29932b(new C9721m());
            c6741d.m29951l().put("documentDirectory", c6845c);
            C6845c c6845c2 = new C6845c("cacheDirectory");
            c6845c2.m29932b(new C9724n());
            c6741d.m29951l().put("cacheDirectory", c6845c2);
            C6845c c6845c3 = new C6845c("bundleDirectory");
            c6845c3.m29932b(new C9727o());
            c6741d.m29951l().put("bundleDirectory", c6845c3);
            C6854l c6854l = new C6854l("totalDiskSpace");
            C8770b[] c8770bArr = new C8770b[0];
            C8762U c8762u = C8762U.f32813a;
            C8760S c8760s2 = (C8760S) c8762u.m37531a().get(Long.class);
            if (c8760s2 != null) {
                c8760s = c8760s2;
            } else {
                InterfaceC8749G interfaceC8749GM37529a = AbstractC8761T.m37529a(Long.class);
                if (interfaceC8749GM37529a == null) {
                    interfaceC8749GM37529a = AbstractC8761T.m37530b(Long.class, null);
                }
                C8760S c8760s3 = new C8760S(interfaceC8749GM37529a);
                c8762u.m37531a().put(Long.class, c8760s3);
                c8760s = c8760s3;
            }
            c6854l.m29975b(new C6186r("get", c8770bArr, c8760s, new C()));
            c6741d.m29954o().put("totalDiskSpace", c6854l);
            C6854l c6854l2 = new C6854l("availableDiskSpace");
            C8770b[] c8770bArr2 = new C8770b[0];
            C8760S c8760s4 = (C8760S) c8762u.m37531a().get(Long.class);
            if (c8760s4 == null) {
                InterfaceC8749G interfaceC8749GM37529a2 = AbstractC8761T.m37529a(Long.class);
                if (interfaceC8749GM37529a2 == null) {
                    interfaceC8749GM37529a2 = AbstractC8761T.m37530b(Long.class, null);
                }
                C8760S c8760s5 = new C8760S(interfaceC8749GM37529a2);
                c8762u.m37531a().put(Long.class, c8760s5);
                c8760s4 = c8760s5;
            }
            c6854l2.m29975b(new C6186r("get", c8770bArr2, c8760s4, new D()));
            c6741d.m29954o().put("availableDiskSpace", c6854l2);
            C6170b c6170bM29942b = c6741d.m29942b("downloadFileAsync");
            String strM26476c = c6170bM29942b.m26476c();
            InterfaceC8764W interfaceC8764WM26475b = c6170bM29942b.m26475b();
            C8770b c8770b51 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(URI.class), Boolean.FALSE));
            if (c8770b51 != null) {
                c8770b = c8770b51;
            } else {
                try {
                    C8208m.a aVar = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(URI.class, false, null)), C9730p.f4510a));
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
            C8770b c8770b52 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(FileSystemPath.class), Boolean.FALSE));
            if (c8770b52 != null) {
                c8770b2 = c8770b52;
            } else {
                try {
                    C8208m.a aVar3 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(FileSystemPath.class, false, null)), C9733q.f4514a));
                } catch (Throwable th2) {
                    C8208m.a aVar4 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(AbstractC8209n.m35241a(th2));
                }
                if (C8208m.m35237f(objM35233b2)) {
                    objM35233b2 = null;
                }
                C8884d c8884dM38013c2 = (C8884d) objM35233b2;
                if (c8884dM38013c2 == null) {
                    c8884dM38013c2 = AbstractC8887g.m38013c(C8010F.m34609l(FileSystemPath.class));
                }
                c8770b2 = new C8770b(c8884dM38013c2, interfaceC8764WM26475b);
            }
            C8770b c8770b53 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(DownloadOptions.class), Boolean.TRUE));
            if (c8770b53 != null) {
                c8770b3 = c8770b53;
            } else {
                try {
                    C8208m.a aVar5 = C8208m.f31136b;
                    objM35233b3 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(DownloadOptions.class, true, DownloadOptions.C6232a.f23744b)), C9736r.f4516a));
                } catch (Throwable th3) {
                    C8208m.a aVar6 = C8208m.f31136b;
                    objM35233b3 = C8208m.m35233b(AbstractC8209n.m35241a(th3));
                }
                if (C8208m.m35237f(objM35233b3)) {
                    objM35233b3 = null;
                }
                C8884d c8884dM38013c3 = (C8884d) objM35233b3;
                if (c8884dM38013c3 == null) {
                    c8884dM38013c3 = AbstractC8887g.m38013c(C8010F.m34602e(DownloadOptions.class));
                }
                c8770b3 = new C8770b(c8884dM38013c3, interfaceC8764WM26475b);
            }
            C8770b c8770b54 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.TRUE));
            if (c8770b54 == null) {
                try {
                    C8208m.a aVar7 = C8208m.f31136b;
                    objM35233b4 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26774m), C9739s.f4519a));
                } catch (Throwable th4) {
                    C8208m.a aVar8 = C8208m.f31136b;
                    objM35233b4 = C8208m.m35233b(AbstractC8209n.m35241a(th4));
                }
                if (C8208m.m35237f(objM35233b4)) {
                    objM35233b4 = null;
                }
                C8884d c8884dM38013c4 = (C8884d) objM35233b4;
                if (c8884dM38013c4 == null) {
                    c8884dM38013c4 = AbstractC8887g.m38013c(C8010F.m34602e(String.class));
                }
                c8770b54 = new C8770b(c8884dM38013c4, interfaceC8764WM26475b);
            }
            c6170bM29942b.m26477d(new C6184p(strM26476c, new C8770b[]{c8770b, c8770b2, c8770b3, c8770b54}, new C9742t(null, this)));
            InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
            C8770b c8770b55 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b55 == null) {
                try {
                    C8208m.a aVar9 = C8208m.f31136b;
                    objM35233b5 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), C9757y.f4543a));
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
                c8770b55 = new C8770b(c8884dM38013c5, interfaceC8764WM29952m);
            }
            C8770b[] c8770bArr3 = {c8770b55};
            C8762U c8762u2 = C8762U.f32813a;
            C8760S c8760s6 = (C8760S) c8762u2.m37531a().get(Unit.class);
            if (c8760s6 == null) {
                InterfaceC8749G interfaceC8749GM37529a3 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a3 == null) {
                    interfaceC8749GM37529a3 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s7 = new C8760S(interfaceC8749GM37529a3);
                c8762u2.m37531a().put(Unit.class, c8760s7);
                c8760s6 = c8760s7;
            }
            c6741d.m29955p().put("cancelDownloadAsync", new C6186r("cancelDownloadAsync", c8770bArr3, c8760s6, new C9760z()));
            C8009E c8009e = new C8009E();
            c6741d.m29563s(new C9700f(c8009e, this, null));
            C6170b c6170bM29942b2 = c6741d.m29942b("pickDirectoryAsync");
            String strM26476c2 = c6170bM29942b2.m26476c();
            InterfaceC8764W interfaceC8764WM26475b2 = c6170bM29942b2.m26475b();
            C8770b c8770b56 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(Uri.class), Boolean.TRUE));
            if (c8770b56 == null) {
                try {
                    C8208m.a aVar11 = C8208m.f31136b;
                    objM35233b6 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(Uri.class, true, null)), C9745u.f4527a));
                } catch (Throwable th6) {
                    C8208m.a aVar12 = C8208m.f31136b;
                    objM35233b6 = C8208m.m35233b(AbstractC8209n.m35241a(th6));
                }
                if (C8208m.m35237f(objM35233b6)) {
                    objM35233b6 = null;
                }
                C8884d c8884dM38013c6 = (C8884d) objM35233b6;
                if (c8884dM38013c6 == null) {
                    c8884dM38013c6 = AbstractC8887g.m38013c(C8010F.m34602e(Uri.class));
                }
                c8770b56 = new C8770b(c8884dM38013c6, interfaceC8764WM26475b2);
            }
            c6170bM29942b2.m26477d(new C6184p(strM26476c2, new C8770b[]{c8770b56}, new C9748v(null, c8009e)));
            C6170b c6170bM29942b3 = c6741d.m29942b("pickFileAsync");
            String strM26476c3 = c6170bM29942b3.m26476c();
            InterfaceC8764W interfaceC8764WM26475b3 = c6170bM29942b3.m26475b();
            C8770b c8770b57 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(PickFileOptions.class), Boolean.TRUE));
            if (c8770b57 == null) {
                try {
                    C8208m.a aVar13 = C8208m.f31136b;
                    objM35233b7 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(PickFileOptions.class, true, PickFileOptions.C6256a.f23836b)), C9751w.f4535a));
                } catch (Throwable th7) {
                    C8208m.a aVar14 = C8208m.f31136b;
                    objM35233b7 = C8208m.m35233b(AbstractC8209n.m35241a(th7));
                }
                if (C8208m.m35237f(objM35233b7)) {
                    objM35233b7 = null;
                }
                C8884d c8884dM38013c7 = (C8884d) objM35233b7;
                if (c8884dM38013c7 == null) {
                    c8884dM38013c7 = AbstractC8887g.m38013c(C8010F.m34602e(PickFileOptions.class));
                }
                c8770b57 = new C8770b(c8884dM38013c7, interfaceC8764WM26475b3);
            }
            c6170bM29942b3.m26477d(new C6184p(strM26476c3, new C8770b[]{c8770b57}, new C9754x(null, c8009e)));
            InterfaceC8764W interfaceC8764WM29952m2 = c6741d.m29952m();
            C8770b c8770b58 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(URI.class), Boolean.FALSE));
            if (c8770b58 == null) {
                try {
                    C8208m.a aVar15 = C8208m.f31136b;
                    objM35233b8 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(URI.class, false, null)), A.f4396a));
                } catch (Throwable th8) {
                    C8208m.a aVar16 = C8208m.f31136b;
                    objM35233b8 = C8208m.m35233b(AbstractC8209n.m35241a(th8));
                }
                if (C8208m.m35237f(objM35233b8)) {
                    objM35233b8 = null;
                }
                C8884d c8884dM38013c8 = (C8884d) objM35233b8;
                if (c8884dM38013c8 == null) {
                    c8884dM38013c8 = AbstractC8887g.m38013c(C8010F.m34609l(URI.class));
                }
                c8770b58 = new C8770b(c8884dM38013c8, interfaceC8764WM29952m2);
            }
            C8770b[] c8770bArr4 = {c8770b58};
            C8762U c8762u3 = C8762U.f32813a;
            C8760S c8760s8 = (C8760S) c8762u3.m37531a().get(PathInfo.class);
            if (c8760s8 == null) {
                InterfaceC8749G interfaceC8749GM37529a4 = AbstractC8761T.m37529a(PathInfo.class);
                if (interfaceC8749GM37529a4 == null) {
                    interfaceC8749GM37529a4 = AbstractC8761T.m37530b(PathInfo.class, PathInfo.C6255a.f23834b);
                }
                C8760S c8760s9 = new C8760S(interfaceC8749GM37529a4);
                c8762u3.m37531a().put(PathInfo.class, c8760s9);
                c8760s8 = c8760s9;
            }
            c6741d.m29955p().put("info", new C6186r("info", c8770bArr4, c8760s8, new B()));
            InterfaceC8064d interfaceC8064dM34599b = C8010F.m34599b(FileSystemFile.class);
            AbstractC6740c abstractC6740cM29567w = c6741d.m29567w();
            if (abstractC6740cM29567w == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            C2676d c2676dMo29572a = abstractC6740cM29567w.mo29572a();
            String simpleName = AbstractC9303a.m39842b(interfaceC8064dM34599b).getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            C8770b c8770b59 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(FileSystemFile.class), Boolean.FALSE));
            if (c8770b59 != null) {
                c8770b4 = c8770b59;
                cls = FileSystemFile.class;
            } else {
                try {
                    C8208m.a aVar17 = C8208m.f31136b;
                    cls = FileSystemFile.class;
                    try {
                        objM35233b9 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls, false, null)), C9703g.f4476a));
                    } catch (Throwable th9) {
                        th = th9;
                        C8208m.a aVar18 = C8208m.f31136b;
                        objM35233b9 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th10) {
                    th = th10;
                    cls = FileSystemFile.class;
                }
                if (C8208m.m35237f(objM35233b9)) {
                    objM35233b9 = null;
                }
                C8884d c8884dM38013c9 = (C8884d) objM35233b9;
                if (c8884dM38013c9 == null) {
                    c8884dM38013c9 = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                }
                c8770b4 = new C8770b(c8884dM38013c9, null);
            }
            C3151c c3151c = new C3151c(c2676dMo29572a, simpleName, interfaceC8064dM34599b, c8770b4, c6741d.m29952m());
            InterfaceC8764W interfaceC8764WM29952m3 = c3151c.m29952m();
            C8770b c8770b60 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(Uri.class), Boolean.FALSE));
            if (c8770b60 == null) {
                try {
                    C8208m.a aVar19 = C8208m.f31136b;
                    objM35233b10 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(Uri.class, false, null)), N.f4415a));
                } catch (Throwable th11) {
                    C8208m.a aVar20 = C8208m.f31136b;
                    objM35233b10 = C8208m.m35233b(AbstractC8209n.m35241a(th11));
                }
                if (C8208m.m35237f(objM35233b10)) {
                    objM35233b10 = null;
                }
                C8884d c8884dM38013c10 = (C8884d) objM35233b10;
                if (c8884dM38013c10 == null) {
                    c8884dM38013c10 = AbstractC8887g.m38013c(C8010F.m34609l(Uri.class));
                }
                c8770b60 = new C8770b(c8884dM38013c10, interfaceC8764WM29952m3);
            }
            C8770b[] c8770bArr5 = {c8770b60};
            C8762U c8762u4 = C8762U.f32813a;
            C8760S c8760s10 = (C8760S) c8762u4.m37531a().get(Object.class);
            if (c8760s10 == null) {
                InterfaceC8749G interfaceC8749GM37529a5 = AbstractC8761T.m37529a(Object.class);
                if (interfaceC8749GM37529a5 == null) {
                    interfaceC8749GM37529a5 = AbstractC8761T.m37530b(Object.class, null);
                }
                C8760S c8760s11 = new C8760S(interfaceC8749GM37529a5);
                c8762u4.m37531a().put(Object.class, c8760s11);
                c8760s10 = c8760s11;
            }
            c3151c.m12258z(new C6186r("constructor", c8770bArr5, c8760s10, new O()));
            InterfaceC8764W interfaceC8764WM29952m4 = c3151c.m29952m();
            C8770b c8770b61 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls), Boolean.FALSE));
            if (c8770b61 == null) {
                try {
                    C8208m.a aVar21 = C8208m.f31136b;
                    objM35233b11 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls, false, null)), C9707h0.f4481a));
                } catch (Throwable th12) {
                    C8208m.a aVar22 = C8208m.f31136b;
                    objM35233b11 = C8208m.m35233b(AbstractC8209n.m35241a(th12));
                }
                if (C8208m.m35237f(objM35233b11)) {
                    objM35233b11 = null;
                }
                C8884d c8884dM38013c11 = (C8884d) objM35233b11;
                if (c8884dM38013c11 == null) {
                    c8884dM38013c11 = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                }
                c8770b61 = new C8770b(c8884dM38013c11, interfaceC8764WM29952m4);
            }
            C8770b[] c8770bArr6 = {c8770b61};
            C8762U c8762u5 = C8762U.f32813a;
            C8760S c8760s12 = (C8760S) c8762u5.m37531a().get(Unit.class);
            if (c8760s12 == null) {
                InterfaceC8749G interfaceC8749GM37529a6 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a6 == null) {
                    interfaceC8749GM37529a6 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s13 = new C8760S(interfaceC8749GM37529a6);
                c8762u5.m37531a().put(Unit.class, c8760s13);
                c8760s12 = c8760s13;
            }
            c3151c.m29955p().put("delete", new C6186r("delete", c8770bArr6, c8760s12, new C9740s0()));
            InterfaceC8764W interfaceC8764WM29952m5 = c3151c.m29952m();
            C8770b c8770b62 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls), Boolean.FALSE));
            if (c8770b62 == null) {
                try {
                    C8208m.a aVar23 = C8208m.f31136b;
                    objM35233b12 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls, false, null)), C9758y0.f4544a));
                } catch (Throwable th13) {
                    C8208m.a aVar24 = C8208m.f31136b;
                    objM35233b12 = C8208m.m35233b(AbstractC8209n.m35241a(th13));
                }
                if (C8208m.m35237f(objM35233b12)) {
                    objM35233b12 = null;
                }
                C8884d c8884dM38013c12 = (C8884d) objM35233b12;
                if (c8884dM38013c12 == null) {
                    c8884dM38013c12 = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                }
                c8770b62 = new C8770b(c8884dM38013c12, interfaceC8764WM29952m5);
            }
            C8770b[] c8770bArr7 = {c8770b62};
            C8762U c8762u6 = C8762U.f32813a;
            C8760S c8760s14 = (C8760S) c8762u6.m37531a().get(Unit.class);
            if (c8760s14 == null) {
                InterfaceC8749G interfaceC8749GM37529a7 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a7 == null) {
                    interfaceC8749GM37529a7 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s15 = new C8760S(interfaceC8749GM37529a7);
                c8762u6.m37531a().put(Unit.class, c8760s15);
                c8760s14 = c8760s15;
            }
            c3151c.m29955p().put("validatePath", new C6186r("validatePath", c8770bArr7, c8760s14, new C9761z0()));
            InterfaceC8764W interfaceC8764WM29952m6 = c3151c.m29952m();
            C8770b c8770b63 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls), Boolean.FALSE));
            if (c8770b63 != null) {
                c8770b5 = c8770b63;
            } else {
                try {
                    C8208m.a aVar25 = C8208m.f31136b;
                    objM35233b13 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls, false, null)), A0.f4397a));
                } catch (Throwable th14) {
                    C8208m.a aVar26 = C8208m.f31136b;
                    objM35233b13 = C8208m.m35233b(AbstractC8209n.m35241a(th14));
                }
                if (C8208m.m35237f(objM35233b13)) {
                    objM35233b13 = null;
                }
                C8884d c8884dM38013c13 = (C8884d) objM35233b13;
                if (c8884dM38013c13 == null) {
                    c8884dM38013c13 = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                }
                c8770b5 = new C8770b(c8884dM38013c13, interfaceC8764WM29952m6);
            }
            C8770b c8770b64 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(CreateOptions.class), Boolean.TRUE));
            if (c8770b64 != null) {
                cls2 = CreateOptions.class;
            } else {
                try {
                    C8208m.a aVar27 = C8208m.f31136b;
                    cls2 = CreateOptions.class;
                    try {
                        objM35233b14 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls2, true, CreateOptions.C6230a.f23740b)), B0.f4400a));
                    } catch (Throwable th15) {
                        th = th15;
                        C8208m.a aVar28 = C8208m.f31136b;
                        objM35233b14 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th16) {
                    th = th16;
                    cls2 = CreateOptions.class;
                }
                if (C8208m.m35237f(objM35233b14)) {
                    objM35233b14 = null;
                }
                C8884d c8884dM38013c14 = (C8884d) objM35233b14;
                if (c8884dM38013c14 == null) {
                    c8884dM38013c14 = AbstractC8887g.m38013c(C8010F.m34602e(cls2));
                }
                c8770b64 = new C8770b(c8884dM38013c14, interfaceC8764WM29952m6);
            }
            C8770b[] c8770bArr8 = {c8770b5, c8770b64};
            C8762U c8762u7 = C8762U.f32813a;
            C8760S c8760s16 = (C8760S) c8762u7.m37531a().get(Unit.class);
            if (c8760s16 == null) {
                InterfaceC8749G interfaceC8749GM37529a8 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a8 == null) {
                    interfaceC8749GM37529a8 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s17 = new C8760S(interfaceC8749GM37529a8);
                c8762u7.m37531a().put(Unit.class, c8760s17);
                c8760s16 = c8760s17;
            }
            c3151c.m29955p().put("create", new C6186r("create", c8770bArr8, c8760s16, new C0()));
            InterfaceC8764W interfaceC8764WM29952m7 = c3151c.m29952m();
            C8770b c8770b65 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls), Boolean.FALSE));
            if (c8770b65 != null) {
                c8770b6 = c8770b65;
            } else {
                try {
                    C8208m.a aVar29 = C8208m.f31136b;
                    objM35233b15 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls, false, null)), D0.f4404a));
                } catch (Throwable th17) {
                    C8208m.a aVar30 = C8208m.f31136b;
                    objM35233b15 = C8208m.m35233b(AbstractC8209n.m35241a(th17));
                }
                if (C8208m.m35237f(objM35233b15)) {
                    objM35233b15 = null;
                }
                C8884d c8884dM38013c15 = (C8884d) objM35233b15;
                if (c8884dM38013c15 == null) {
                    c8884dM38013c15 = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                }
                c8770b6 = new C8770b(c8884dM38013c15, interfaceC8764WM29952m7);
            }
            C8770b c8770b66 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(Either.class), Boolean.FALSE));
            if (c8770b66 != null) {
                c8770b7 = c8770b66;
            } else {
                try {
                    C8208m.a aVar31 = C8208m.f31136b;
                    cls3 = Either.class;
                    try {
                        objM35233b16 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29613i(cls3, false, Arrays.asList(C6763u.f26773l, C6763u.m29612h(InterfaceC8631j.class, false, null)), null)), E0.f4406a));
                    } catch (Throwable th18) {
                        th = th18;
                        C8208m.a aVar32 = C8208m.f31136b;
                        objM35233b16 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th19) {
                    th = th19;
                    cls3 = Either.class;
                }
                if (C8208m.m35237f(objM35233b16)) {
                    objM35233b16 = null;
                }
                C8884d c8884dM38013c16 = (C8884d) objM35233b16;
                if (c8884dM38013c16 == null) {
                    KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
                    c8884dM38013c16 = AbstractC8887g.m38013c(C8010F.m34611n(cls3, companion.m34730d(C8010F.m34609l(String.class)), companion.m34730d(C8010F.m34609l(InterfaceC8631j.class))));
                }
                c8770b7 = new C8770b(c8884dM38013c16, interfaceC8764WM29952m7);
            }
            Class cls24 = cls2;
            C8770b c8770b67 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(WriteOptions.class), Boolean.TRUE));
            if (c8770b67 == null) {
                try {
                    C8208m.a aVar33 = C8208m.f31136b;
                    cls4 = WriteOptions.class;
                    try {
                        objM35233b17 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls4, true, WriteOptions.C6262a.f23848b)), X.f4437a));
                    } catch (Throwable th20) {
                        th = th20;
                        C8208m.a aVar34 = C8208m.f31136b;
                        objM35233b17 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th21) {
                    th = th21;
                    cls4 = WriteOptions.class;
                }
                if (C8208m.m35237f(objM35233b17)) {
                    objM35233b17 = null;
                }
                C8884d c8884dM38013c17 = (C8884d) objM35233b17;
                if (c8884dM38013c17 == null) {
                    c8884dM38013c17 = AbstractC8887g.m38013c(C8010F.m34602e(cls4));
                }
                c8770b67 = new C8770b(c8884dM38013c17, interfaceC8764WM29952m7);
            }
            C8770b[] c8770bArr9 = {c8770b6, c8770b7, c8770b67};
            C8762U c8762u8 = C8762U.f32813a;
            C8760S c8760s18 = (C8760S) c8762u8.m37531a().get(Unit.class);
            if (c8760s18 == null) {
                InterfaceC8749G interfaceC8749GM37529a9 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a9 == null) {
                    interfaceC8749GM37529a9 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s19 = new C8760S(interfaceC8749GM37529a9);
                c8762u8.m37531a().put(Unit.class, c8760s19);
                c8760s18 = c8760s19;
            }
            c3151c.m29955p().put("write", new C6186r("write", c8770bArr9, c8760s18, new Y()));
            boolean zM34617b = Intrinsics.m34617b(cls, InterfaceC2691s.class);
            Class cls25 = Float.TYPE;
            Class cls26 = Double.TYPE;
            Class cls27 = Boolean.TYPE;
            Class cls28 = Integer.TYPE;
            if (zM34617b) {
                c6174f = new C6174f("text", new C8770b[0], new E());
                cls5 = String.class;
            } else {
                InterfaceC8764W interfaceC8764WM29952m8 = c3151c.m29952m();
                C8770b c8770b68 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls), Boolean.FALSE));
                if (c8770b68 == null) {
                    try {
                        C8208m.a aVar35 = C8208m.f31136b;
                        objM35233b18 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls, false, null)), F.f4408a));
                    } catch (Throwable th22) {
                        C8208m.a aVar36 = C8208m.f31136b;
                        objM35233b18 = C8208m.m35233b(AbstractC8209n.m35241a(th22));
                    }
                    if (C8208m.m35237f(objM35233b18)) {
                        objM35233b18 = null;
                    }
                    C8884d c8884dM38013c18 = (C8884d) objM35233b18;
                    if (c8884dM38013c18 == null) {
                        c8884dM38013c18 = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                    }
                    c8770b68 = new C8770b(c8884dM38013c18, interfaceC8764WM29952m8);
                }
                C8770b[] c8770bArr10 = {c8770b68};
                G g10 = new G();
                cls5 = String.class;
                if (Intrinsics.m34617b(cls5, cls28)) {
                    c6182n = new C6180l("text", c8770bArr10, g10);
                } else if (Intrinsics.m34617b(cls5, cls27)) {
                    c6182n = new C6176h("text", c8770bArr10, g10);
                } else if (Intrinsics.m34617b(cls5, cls26)) {
                    c6182n = new C6177i("text", c8770bArr10, g10);
                } else if (Intrinsics.m34617b(cls5, cls25)) {
                    c6182n = new C6178j("text", c8770bArr10, g10);
                } else {
                    c6182n = Intrinsics.m34617b(cls5, cls5) ? new C6182n("text", c8770bArr10, g10) : new C6187s("text", c8770bArr10, g10);
                }
                c6174f = c6182n;
            }
            c3151c.m29950k().put("text", c6174f);
            InterfaceC8764W interfaceC8764WM29952m9 = c3151c.m29952m();
            C8770b c8770b69 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls), Boolean.FALSE));
            if (c8770b69 == null) {
                try {
                    C8208m.a aVar37 = C8208m.f31136b;
                    objM35233b19 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls, false, null)), Z.f4442a));
                } catch (Throwable th23) {
                    C8208m.a aVar38 = C8208m.f31136b;
                    objM35233b19 = C8208m.m35233b(AbstractC8209n.m35241a(th23));
                }
                if (C8208m.m35237f(objM35233b19)) {
                    objM35233b19 = null;
                }
                C8884d c8884dM38013c19 = (C8884d) objM35233b19;
                if (c8884dM38013c19 == null) {
                    c8884dM38013c19 = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                }
                c8770b69 = new C8770b(c8884dM38013c19, interfaceC8764WM29952m9);
            }
            C8770b[] c8770bArr11 = {c8770b69};
            C8762U c8762u9 = C8762U.f32813a;
            C8760S c8760s20 = (C8760S) c8762u9.m37531a().get(cls5);
            if (c8760s20 == null) {
                InterfaceC8749G interfaceC8749GM37529a10 = AbstractC8761T.m37529a(cls5);
                if (interfaceC8749GM37529a10 == null) {
                    interfaceC8749GM37529a10 = AbstractC8761T.m37530b(cls5, null);
                }
                C8760S c8760s21 = new C8760S(interfaceC8749GM37529a10);
                c8762u9.m37531a().put(cls5, c8760s21);
                c8760s20 = c8760s21;
            }
            c3151c.m29955p().put("textSync", new C6186r("textSync", c8770bArr11, c8760s20, new C9686a0()));
            if (Intrinsics.m34617b(cls, InterfaceC2691s.class)) {
                c6174f2 = new C6174f("base64", new C8770b[0], new H());
            } else {
                InterfaceC8764W interfaceC8764WM29952m10 = c3151c.m29952m();
                C8770b c8770b70 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls), Boolean.FALSE));
                if (c8770b70 == null) {
                    try {
                        C8208m.a aVar39 = C8208m.f31136b;
                        objM35233b20 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls, false, null)), I.f4410a));
                    } catch (Throwable th24) {
                        C8208m.a aVar40 = C8208m.f31136b;
                        objM35233b20 = C8208m.m35233b(AbstractC8209n.m35241a(th24));
                    }
                    if (C8208m.m35237f(objM35233b20)) {
                        objM35233b20 = null;
                    }
                    C8884d c8884dM38013c20 = (C8884d) objM35233b20;
                    if (c8884dM38013c20 == null) {
                        c8884dM38013c20 = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                    }
                    c8770b70 = new C8770b(c8884dM38013c20, interfaceC8764WM29952m10);
                }
                C8770b[] c8770bArr12 = {c8770b70};
                J j10 = new J();
                if (Intrinsics.m34617b(cls5, cls28)) {
                    c6182n2 = new C6180l("base64", c8770bArr12, j10);
                } else if (Intrinsics.m34617b(cls5, cls27)) {
                    c6182n2 = new C6176h("base64", c8770bArr12, j10);
                } else if (Intrinsics.m34617b(cls5, cls26)) {
                    c6182n2 = new C6177i("base64", c8770bArr12, j10);
                } else if (Intrinsics.m34617b(cls5, cls25)) {
                    c6182n2 = new C6178j("base64", c8770bArr12, j10);
                } else {
                    c6182n2 = Intrinsics.m34617b(cls5, cls5) ? new C6182n("base64", c8770bArr12, j10) : new C6187s("base64", c8770bArr12, j10);
                }
                c6174f2 = c6182n2;
            }
            c3151c.m29950k().put("base64", c6174f2);
            InterfaceC8764W interfaceC8764WM29952m11 = c3151c.m29952m();
            C8770b c8770b71 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls), Boolean.FALSE));
            if (c8770b71 == null) {
                try {
                    C8208m.a aVar41 = C8208m.f31136b;
                    objM35233b21 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls, false, null)), C9689b0.f4452a));
                } catch (Throwable th25) {
                    C8208m.a aVar42 = C8208m.f31136b;
                    objM35233b21 = C8208m.m35233b(AbstractC8209n.m35241a(th25));
                }
                if (C8208m.m35237f(objM35233b21)) {
                    objM35233b21 = null;
                }
                C8884d c8884dM38013c21 = (C8884d) objM35233b21;
                if (c8884dM38013c21 == null) {
                    c8884dM38013c21 = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                }
                c8770b71 = new C8770b(c8884dM38013c21, interfaceC8764WM29952m11);
            }
            C8770b[] c8770bArr13 = {c8770b71};
            C8762U c8762u10 = C8762U.f32813a;
            C8760S c8760s22 = (C8760S) c8762u10.m37531a().get(cls5);
            if (c8760s22 == null) {
                InterfaceC8749G interfaceC8749GM37529a11 = AbstractC8761T.m37529a(cls5);
                if (interfaceC8749GM37529a11 == null) {
                    interfaceC8749GM37529a11 = AbstractC8761T.m37530b(cls5, null);
                }
                C8760S c8760s23 = new C8760S(interfaceC8749GM37529a11);
                c8762u10.m37531a().put(cls5, c8760s23);
                c8760s22 = c8760s23;
            }
            c3151c.m29955p().put("base64Sync", new C6186r("base64Sync", c8770bArr13, c8760s22, new C9692c0()));
            if (Intrinsics.m34617b(cls, InterfaceC2691s.class)) {
                c6174f3 = new C6174f("bytes", new C8770b[0], new K());
            } else {
                InterfaceC8764W interfaceC8764WM29952m12 = c3151c.m29952m();
                C8770b c8770b72 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls), Boolean.FALSE));
                if (c8770b72 == null) {
                    try {
                        C8208m.a aVar43 = C8208m.f31136b;
                        objM35233b22 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls, false, null)), L.f4412a));
                    } catch (Throwable th26) {
                        C8208m.a aVar44 = C8208m.f31136b;
                        objM35233b22 = C8208m.m35233b(AbstractC8209n.m35241a(th26));
                    }
                    if (C8208m.m35237f(objM35233b22)) {
                        objM35233b22 = null;
                    }
                    C8884d c8884dM38013c22 = (C8884d) objM35233b22;
                    if (c8884dM38013c22 == null) {
                        c8884dM38013c22 = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                    }
                    c8770b72 = new C8770b(c8884dM38013c22, interfaceC8764WM29952m12);
                }
                C8770b[] c8770bArr14 = {c8770b72};
                M m10 = new M();
                if (Intrinsics.m34617b(byte[].class, cls28)) {
                    c6182n3 = new C6180l("bytes", c8770bArr14, m10);
                } else if (Intrinsics.m34617b(byte[].class, cls27)) {
                    c6182n3 = new C6176h("bytes", c8770bArr14, m10);
                } else if (Intrinsics.m34617b(byte[].class, cls26)) {
                    c6182n3 = new C6177i("bytes", c8770bArr14, m10);
                } else if (Intrinsics.m34617b(byte[].class, cls25)) {
                    c6182n3 = new C6178j("bytes", c8770bArr14, m10);
                } else {
                    c6182n3 = Intrinsics.m34617b(byte[].class, cls5) ? new C6182n("bytes", c8770bArr14, m10) : new C6187s("bytes", c8770bArr14, m10);
                }
                c6174f3 = c6182n3;
            }
            c3151c.m29950k().put("bytes", c6174f3);
            InterfaceC8764W interfaceC8764WM29952m13 = c3151c.m29952m();
            C8770b c8770b73 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls), Boolean.FALSE));
            if (c8770b73 == null) {
                try {
                    C8208m.a aVar45 = C8208m.f31136b;
                    objM35233b23 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls, false, null)), C9695d0.f4463a));
                } catch (Throwable th27) {
                    C8208m.a aVar46 = C8208m.f31136b;
                    objM35233b23 = C8208m.m35233b(AbstractC8209n.m35241a(th27));
                }
                if (C8208m.m35237f(objM35233b23)) {
                    objM35233b23 = null;
                }
                C8884d c8884dM38013c23 = (C8884d) objM35233b23;
                if (c8884dM38013c23 == null) {
                    c8884dM38013c23 = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                }
                c8770b73 = new C8770b(c8884dM38013c23, interfaceC8764WM29952m13);
            }
            C8770b[] c8770bArr15 = {c8770b73};
            C8762U c8762u11 = C8762U.f32813a;
            C8760S c8760s24 = (C8760S) c8762u11.m37531a().get(byte[].class);
            if (c8760s24 == null) {
                InterfaceC8749G interfaceC8749GM37529a12 = AbstractC8761T.m37529a(byte[].class);
                if (interfaceC8749GM37529a12 == null) {
                    interfaceC8749GM37529a12 = AbstractC8761T.m37530b(byte[].class, null);
                }
                C8760S c8760s25 = new C8760S(interfaceC8749GM37529a12);
                c8762u11.m37531a().put(byte[].class, c8760s25);
                c8760s24 = c8760s25;
            }
            c3151c.m29955p().put("bytesSync", new C6186r("bytesSync", c8770bArr15, c8760s24, new C9698e0()));
            InterfaceC8764W interfaceC8764WM29952m14 = c3151c.m29952m();
            C8770b c8770b74 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls), Boolean.FALSE));
            if (c8770b74 != null) {
                c8770b8 = c8770b74;
            } else {
                try {
                    C8208m.a aVar47 = C8208m.f31136b;
                    objM35233b24 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls, false, null)), C9701f0.f4473a));
                } catch (Throwable th28) {
                    C8208m.a aVar48 = C8208m.f31136b;
                    objM35233b24 = C8208m.m35233b(AbstractC8209n.m35241a(th28));
                }
                if (C8208m.m35237f(objM35233b24)) {
                    objM35233b24 = null;
                }
                C8884d c8884dM38013c24 = (C8884d) objM35233b24;
                if (c8884dM38013c24 == null) {
                    c8884dM38013c24 = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                }
                c8770b8 = new C8770b(c8884dM38013c24, interfaceC8764WM29952m14);
            }
            C8770b c8770b75 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(InfoOptions.class), Boolean.TRUE));
            if (c8770b75 == null) {
                try {
                    C8208m.a aVar49 = C8208m.f31136b;
                    cls6 = InfoOptions.class;
                    try {
                        objM35233b25 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls6, true, InfoOptions.C6254a.f23832b)), C9704g0.f4477a));
                    } catch (Throwable th29) {
                        th = th29;
                        C8208m.a aVar50 = C8208m.f31136b;
                        objM35233b25 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th30) {
                    th = th30;
                    cls6 = InfoOptions.class;
                }
                if (C8208m.m35237f(objM35233b25)) {
                    objM35233b25 = null;
                }
                C8884d c8884dM38013c25 = (C8884d) objM35233b25;
                if (c8884dM38013c25 == null) {
                    c8884dM38013c25 = AbstractC8887g.m38013c(C8010F.m34602e(cls6));
                }
                c8770b75 = new C8770b(c8884dM38013c25, interfaceC8764WM29952m14);
            }
            C8770b[] c8770bArr16 = {c8770b8, c8770b75};
            C8762U c8762u12 = C8762U.f32813a;
            C8760S c8760s26 = (C8760S) c8762u12.m37531a().get(FileInfo.class);
            if (c8760s26 == null) {
                InterfaceC8749G interfaceC8749GM37529a13 = AbstractC8761T.m37529a(FileInfo.class);
                if (interfaceC8749GM37529a13 == null) {
                    interfaceC8749GM37529a13 = AbstractC8761T.m37530b(FileInfo.class, FileInfo.C6234a.f23748b);
                }
                C8760S c8760s27 = new C8760S(interfaceC8749GM37529a13);
                c8762u12.m37531a().put(FileInfo.class, c8760s27);
                c8760s26 = c8760s27;
            }
            c3151c.m29955p().put("info", new C6186r("info", c8770bArr16, c8760s26, new C9710i0()));
            C6855m c6855m = new C6855m(c3151c.m12255w().m37552g(), "exists");
            C8770b[] c8770bArr17 = {new C8770b(c6855m.m29977d(), null, 2, null)};
            C8760S c8760s28 = (C8760S) c8762u12.m37531a().get(Boolean.class);
            if (c8760s28 == null) {
                InterfaceC8749G interfaceC8749GM37529a14 = AbstractC8761T.m37529a(Boolean.class);
                if (interfaceC8749GM37529a14 == null) {
                    interfaceC8749GM37529a14 = AbstractC8761T.m37530b(Boolean.class, null);
                }
                C8760S c8760s29 = new C8760S(interfaceC8749GM37529a14);
                c8762u12.m37531a().put(Boolean.class, c8760s29);
                c8760s28 = c8760s29;
            }
            C6186r c6186r = new C6186r("get", c8770bArr17, c8760s28, new F0());
            c6186r.m26473l(c6855m.m29977d());
            c6186r.m26472k(true);
            c6855m.m29975b(c6186r);
            c3151c.m29954o().put("exists", c6855m);
            C6855m c6855m2 = new C6855m(c3151c.m12255w().m37552g(), "modificationTime");
            C8770b[] c8770bArr18 = {new C8770b(c6855m2.m29977d(), null, 2, null)};
            C8760S c8760s30 = (C8760S) c8762u12.m37531a().get(Long.class);
            if (c8760s30 == null) {
                InterfaceC8749G interfaceC8749GM37529a15 = AbstractC8761T.m37529a(Long.class);
                if (interfaceC8749GM37529a15 == null) {
                    interfaceC8749GM37529a15 = AbstractC8761T.m37530b(Long.class, null);
                }
                C8760S c8760s31 = new C8760S(interfaceC8749GM37529a15);
                c8762u12.m37531a().put(Long.class, c8760s31);
                c8760s30 = c8760s31;
            }
            C6186r c6186r2 = new C6186r("get", c8770bArr18, c8760s30, new G0());
            c6186r2.m26473l(c6855m2.m29977d());
            c6186r2.m26472k(true);
            c6855m2.m29975b(c6186r2);
            c3151c.m29954o().put("modificationTime", c6855m2);
            C6855m c6855m3 = new C6855m(c3151c.m12255w().m37552g(), "lastModified");
            C8770b[] c8770bArr19 = {new C8770b(c6855m3.m29977d(), null, 2, null)};
            C8760S c8760s32 = (C8760S) c8762u12.m37531a().get(Long.class);
            if (c8760s32 == null) {
                InterfaceC8749G interfaceC8749GM37529a16 = AbstractC8761T.m37529a(Long.class);
                if (interfaceC8749GM37529a16 == null) {
                    interfaceC8749GM37529a16 = AbstractC8761T.m37530b(Long.class, null);
                }
                C8760S c8760s33 = new C8760S(interfaceC8749GM37529a16);
                c8762u12.m37531a().put(Long.class, c8760s33);
                c8760s32 = c8760s33;
            }
            C6186r c6186r3 = new C6186r("get", c8770bArr19, c8760s32, new H0());
            c6186r3.m26473l(c6855m3.m29977d());
            c6186r3.m26472k(true);
            c6855m3.m29975b(c6186r3);
            c3151c.m29954o().put("lastModified", c6855m3);
            C6855m c6855m4 = new C6855m(c3151c.m12255w().m37552g(), "creationTime");
            C8770b[] c8770bArr20 = {new C8770b(c6855m4.m29977d(), null, 2, null)};
            C8760S c8760s34 = (C8760S) c8762u12.m37531a().get(Long.class);
            if (c8760s34 == null) {
                InterfaceC8749G interfaceC8749GM37529a17 = AbstractC8761T.m37529a(Long.class);
                if (interfaceC8749GM37529a17 == null) {
                    interfaceC8749GM37529a17 = AbstractC8761T.m37530b(Long.class, null);
                }
                C8760S c8760s35 = new C8760S(interfaceC8749GM37529a17);
                c8762u12.m37531a().put(Long.class, c8760s35);
                c8760s34 = c8760s35;
            }
            C6186r c6186r4 = new C6186r("get", c8770bArr20, c8760s34, new I0());
            c6186r4.m26473l(c6855m4.m29977d());
            c6186r4.m26472k(true);
            c6855m4.m29975b(c6186r4);
            c3151c.m29954o().put("creationTime", c6855m4);
            C6170b c6170bM29942b4 = c3151c.m29942b("copy");
            String strM26476c4 = c6170bM29942b4.m26476c();
            InterfaceC8764W interfaceC8764WM26475b4 = c6170bM29942b4.m26475b();
            C8770b c8770b76 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls), Boolean.FALSE));
            if (c8770b76 != null) {
                c8770b9 = c8770b76;
            } else {
                try {
                    C8208m.a aVar51 = C8208m.f31136b;
                    objM35233b26 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls, false, null)), P.f4418a));
                } catch (Throwable th31) {
                    C8208m.a aVar52 = C8208m.f31136b;
                    objM35233b26 = C8208m.m35233b(AbstractC8209n.m35241a(th31));
                }
                if (C8208m.m35237f(objM35233b26)) {
                    objM35233b26 = null;
                }
                C8884d c8884dM38013c26 = (C8884d) objM35233b26;
                if (c8884dM38013c26 == null) {
                    c8884dM38013c26 = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                }
                c8770b9 = new C8770b(c8884dM38013c26, interfaceC8764WM26475b4);
            }
            C8770b c8770b77 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(FileSystemPath.class), Boolean.FALSE));
            if (c8770b77 != null) {
                c8770b10 = c8770b77;
                cls7 = FileSystemPath.class;
            } else {
                try {
                    C8208m.a aVar53 = C8208m.f31136b;
                    cls7 = FileSystemPath.class;
                    try {
                        objM35233b27 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls7, false, null)), Q.f4421a));
                    } catch (Throwable th32) {
                        th = th32;
                        C8208m.a aVar54 = C8208m.f31136b;
                        objM35233b27 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th33) {
                    th = th33;
                    cls7 = FileSystemPath.class;
                }
                if (C8208m.m35237f(objM35233b27)) {
                    objM35233b27 = null;
                }
                C8884d c8884dM38013c27 = (C8884d) objM35233b27;
                if (c8884dM38013c27 == null) {
                    c8884dM38013c27 = AbstractC8887g.m38013c(C8010F.m34609l(cls7));
                }
                c8770b10 = new C8770b(c8884dM38013c27, interfaceC8764WM26475b4);
            }
            C8770b c8770b78 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(RelocationOptions.class), Boolean.TRUE));
            if (c8770b78 != null) {
                cls8 = RelocationOptions.class;
            } else {
                try {
                    C8208m.a aVar55 = C8208m.f31136b;
                    cls8 = RelocationOptions.class;
                    try {
                        objM35233b28 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls8, true, RelocationOptions.C6257a.f23838b)), R.f4422a));
                    } catch (Throwable th34) {
                        th = th34;
                        C8208m.a aVar56 = C8208m.f31136b;
                        objM35233b28 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th35) {
                    th = th35;
                    cls8 = RelocationOptions.class;
                }
                if (C8208m.m35237f(objM35233b28)) {
                    objM35233b28 = null;
                }
                C8884d c8884dM38013c28 = (C8884d) objM35233b28;
                if (c8884dM38013c28 == null) {
                    c8884dM38013c28 = AbstractC8887g.m38013c(C8010F.m34602e(cls8));
                }
                c8770b78 = new C8770b(c8884dM38013c28, interfaceC8764WM26475b4);
            }
            c6170bM29942b4.m26477d(new C6184p(strM26476c4, new C8770b[]{c8770b9, c8770b10, c8770b78}, new S(null)));
            InterfaceC8764W interfaceC8764WM29952m15 = c3151c.m29952m();
            C8770b c8770b79 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls), Boolean.FALSE));
            if (c8770b79 != null) {
                c8770b11 = c8770b79;
            } else {
                try {
                    C8208m.a aVar57 = C8208m.f31136b;
                    objM35233b29 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls, false, null)), C9713j0.f4490a));
                } catch (Throwable th36) {
                    C8208m.a aVar58 = C8208m.f31136b;
                    objM35233b29 = C8208m.m35233b(AbstractC8209n.m35241a(th36));
                }
                if (C8208m.m35237f(objM35233b29)) {
                    objM35233b29 = null;
                }
                C8884d c8884dM38013c29 = (C8884d) objM35233b29;
                if (c8884dM38013c29 == null) {
                    c8884dM38013c29 = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                }
                c8770b11 = new C8770b(c8884dM38013c29, interfaceC8764WM29952m15);
            }
            C8770b c8770b80 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls7), Boolean.FALSE));
            if (c8770b80 != null) {
                c8770b12 = c8770b80;
            } else {
                try {
                    C8208m.a aVar59 = C8208m.f31136b;
                    objM35233b30 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls7, false, null)), C9716k0.f4494a));
                } catch (Throwable th37) {
                    C8208m.a aVar60 = C8208m.f31136b;
                    objM35233b30 = C8208m.m35233b(AbstractC8209n.m35241a(th37));
                }
                if (C8208m.m35237f(objM35233b30)) {
                    objM35233b30 = null;
                }
                C8884d c8884dM38013c30 = (C8884d) objM35233b30;
                if (c8884dM38013c30 == null) {
                    c8884dM38013c30 = AbstractC8887g.m38013c(C8010F.m34609l(cls7));
                }
                c8770b12 = new C8770b(c8884dM38013c30, interfaceC8764WM29952m15);
            }
            C8770b c8770b81 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls8), Boolean.TRUE));
            if (c8770b81 == null) {
                try {
                    C8208m.a aVar61 = C8208m.f31136b;
                    objM35233b31 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls8, true, RelocationOptions.C6257a.f23838b)), C9719l0.f4498a));
                } catch (Throwable th38) {
                    C8208m.a aVar62 = C8208m.f31136b;
                    objM35233b31 = C8208m.m35233b(AbstractC8209n.m35241a(th38));
                }
                if (C8208m.m35237f(objM35233b31)) {
                    objM35233b31 = null;
                }
                C8884d c8884dM38013c31 = (C8884d) objM35233b31;
                if (c8884dM38013c31 == null) {
                    c8884dM38013c31 = AbstractC8887g.m38013c(C8010F.m34602e(cls8));
                }
                c8770b81 = new C8770b(c8884dM38013c31, interfaceC8764WM29952m15);
            }
            C8770b[] c8770bArr21 = {c8770b11, c8770b12, c8770b81};
            C8762U c8762u13 = C8762U.f32813a;
            C8760S c8760s36 = (C8760S) c8762u13.m37531a().get(Unit.class);
            if (c8760s36 == null) {
                InterfaceC8749G interfaceC8749GM37529a18 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a18 == null) {
                    interfaceC8749GM37529a18 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s37 = new C8760S(interfaceC8749GM37529a18);
                c8762u13.m37531a().put(Unit.class, c8760s37);
                c8760s36 = c8760s37;
            }
            c3151c.m29955p().put("copySync", new C6186r("copySync", c8770bArr21, c8760s36, new C9722m0()));
            C6170b c6170bM29942b5 = c3151c.m29942b("move");
            String strM26476c5 = c6170bM29942b5.m26476c();
            InterfaceC8764W interfaceC8764WM26475b5 = c6170bM29942b5.m26475b();
            C8770b c8770b82 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls), Boolean.FALSE));
            if (c8770b82 != null) {
                c8770b13 = c8770b82;
            } else {
                try {
                    C8208m.a aVar63 = C8208m.f31136b;
                    objM35233b32 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls, false, null)), T.f4427a));
                } catch (Throwable th39) {
                    C8208m.a aVar64 = C8208m.f31136b;
                    objM35233b32 = C8208m.m35233b(AbstractC8209n.m35241a(th39));
                }
                if (C8208m.m35237f(objM35233b32)) {
                    objM35233b32 = null;
                }
                C8884d c8884dM38013c32 = (C8884d) objM35233b32;
                if (c8884dM38013c32 == null) {
                    c8884dM38013c32 = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                }
                c8770b13 = new C8770b(c8884dM38013c32, interfaceC8764WM26475b5);
            }
            C8770b c8770b83 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls7), Boolean.FALSE));
            if (c8770b83 != null) {
                c8770b14 = c8770b83;
            } else {
                try {
                    C8208m.a aVar65 = C8208m.f31136b;
                    objM35233b33 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls7, false, null)), U.f4428a));
                } catch (Throwable th40) {
                    C8208m.a aVar66 = C8208m.f31136b;
                    objM35233b33 = C8208m.m35233b(AbstractC8209n.m35241a(th40));
                }
                if (C8208m.m35237f(objM35233b33)) {
                    objM35233b33 = null;
                }
                C8884d c8884dM38013c33 = (C8884d) objM35233b33;
                if (c8884dM38013c33 == null) {
                    c8884dM38013c33 = AbstractC8887g.m38013c(C8010F.m34609l(cls7));
                }
                c8770b14 = new C8770b(c8884dM38013c33, interfaceC8764WM26475b5);
            }
            C8770b c8770b84 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls8), Boolean.TRUE));
            if (c8770b84 == null) {
                try {
                    C8208m.a aVar67 = C8208m.f31136b;
                    objM35233b34 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls8, true, RelocationOptions.C6257a.f23838b)), V.f4431a));
                } catch (Throwable th41) {
                    C8208m.a aVar68 = C8208m.f31136b;
                    objM35233b34 = C8208m.m35233b(AbstractC8209n.m35241a(th41));
                }
                if (C8208m.m35237f(objM35233b34)) {
                    objM35233b34 = null;
                }
                C8884d c8884dM38013c34 = (C8884d) objM35233b34;
                if (c8884dM38013c34 == null) {
                    c8884dM38013c34 = AbstractC8887g.m38013c(C8010F.m34602e(cls8));
                }
                c8770b84 = new C8770b(c8884dM38013c34, interfaceC8764WM26475b5);
            }
            c6170bM29942b5.m26477d(new C6184p(strM26476c5, new C8770b[]{c8770b13, c8770b14, c8770b84}, new W(null)));
            InterfaceC8764W interfaceC8764WM29952m16 = c3151c.m29952m();
            C8770b c8770b85 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls), Boolean.FALSE));
            if (c8770b85 != null) {
                c8770b15 = c8770b85;
            } else {
                try {
                    C8208m.a aVar69 = C8208m.f31136b;
                    objM35233b35 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls, false, null)), C9725n0.f4506a));
                } catch (Throwable th42) {
                    C8208m.a aVar70 = C8208m.f31136b;
                    objM35233b35 = C8208m.m35233b(AbstractC8209n.m35241a(th42));
                }
                if (C8208m.m35237f(objM35233b35)) {
                    objM35233b35 = null;
                }
                C8884d c8884dM38013c35 = (C8884d) objM35233b35;
                if (c8884dM38013c35 == null) {
                    c8884dM38013c35 = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                }
                c8770b15 = new C8770b(c8884dM38013c35, interfaceC8764WM29952m16);
            }
            C8770b c8770b86 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls7), Boolean.FALSE));
            if (c8770b86 != null) {
                c8770b16 = c8770b86;
            } else {
                try {
                    C8208m.a aVar71 = C8208m.f31136b;
                    objM35233b36 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls7, false, null)), C9728o0.f4508a));
                } catch (Throwable th43) {
                    C8208m.a aVar72 = C8208m.f31136b;
                    objM35233b36 = C8208m.m35233b(AbstractC8209n.m35241a(th43));
                }
                if (C8208m.m35237f(objM35233b36)) {
                    objM35233b36 = null;
                }
                C8884d c8884dM38013c36 = (C8884d) objM35233b36;
                if (c8884dM38013c36 == null) {
                    c8884dM38013c36 = AbstractC8887g.m38013c(C8010F.m34609l(cls7));
                }
                c8770b16 = new C8770b(c8884dM38013c36, interfaceC8764WM29952m16);
            }
            C8770b c8770b87 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls8), Boolean.TRUE));
            if (c8770b87 == null) {
                try {
                    C8208m.a aVar73 = C8208m.f31136b;
                    objM35233b37 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls8, true, RelocationOptions.C6257a.f23838b)), C9731p0.f4511a));
                } catch (Throwable th44) {
                    C8208m.a aVar74 = C8208m.f31136b;
                    objM35233b37 = C8208m.m35233b(AbstractC8209n.m35241a(th44));
                }
                if (C8208m.m35237f(objM35233b37)) {
                    objM35233b37 = null;
                }
                C8884d c8884dM38013c37 = (C8884d) objM35233b37;
                if (c8884dM38013c37 == null) {
                    c8884dM38013c37 = AbstractC8887g.m38013c(C8010F.m34602e(cls8));
                }
                c8770b87 = new C8770b(c8884dM38013c37, interfaceC8764WM29952m16);
            }
            C8770b[] c8770bArr22 = {c8770b15, c8770b16, c8770b87};
            C8762U c8762u14 = C8762U.f32813a;
            C8760S c8760s38 = (C8760S) c8762u14.m37531a().get(Unit.class);
            if (c8760s38 == null) {
                InterfaceC8749G interfaceC8749GM37529a19 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a19 == null) {
                    interfaceC8749GM37529a19 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s39 = new C8760S(interfaceC8749GM37529a19);
                c8762u14.m37531a().put(Unit.class, c8760s39);
                c8760s38 = c8760s39;
            }
            c3151c.m29955p().put("moveSync", new C6186r("moveSync", c8770bArr22, c8760s38, new C9734q0()));
            InterfaceC8764W interfaceC8764WM29952m17 = c3151c.m29952m();
            C8770b c8770b88 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls), Boolean.FALSE));
            if (c8770b88 != null) {
                c8770b17 = c8770b88;
            } else {
                try {
                    C8208m.a aVar75 = C8208m.f31136b;
                    objM35233b38 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls, false, null)), C9737r0.f4517a));
                } catch (Throwable th45) {
                    C8208m.a aVar76 = C8208m.f31136b;
                    objM35233b38 = C8208m.m35233b(AbstractC8209n.m35241a(th45));
                }
                if (C8208m.m35237f(objM35233b38)) {
                    objM35233b38 = null;
                }
                C8884d c8884dM38013c38 = (C8884d) objM35233b38;
                if (c8884dM38013c38 == null) {
                    c8884dM38013c38 = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                }
                c8770b17 = new C8770b(c8884dM38013c38, interfaceC8764WM29952m17);
            }
            C8770b c8770b89 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls5), Boolean.FALSE));
            if (c8770b89 == null) {
                try {
                    C8208m.a aVar77 = C8208m.f31136b;
                    objM35233b39 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), C9743t0.f4525a));
                } catch (Throwable th46) {
                    C8208m.a aVar78 = C8208m.f31136b;
                    objM35233b39 = C8208m.m35233b(AbstractC8209n.m35241a(th46));
                }
                if (C8208m.m35237f(objM35233b39)) {
                    objM35233b39 = null;
                }
                C8884d c8884dM38013c39 = (C8884d) objM35233b39;
                if (c8884dM38013c39 == null) {
                    c8884dM38013c39 = AbstractC8887g.m38013c(C8010F.m34609l(cls5));
                }
                c8770b89 = new C8770b(c8884dM38013c39, interfaceC8764WM29952m17);
            }
            C8770b[] c8770bArr23 = {c8770b17, c8770b89};
            C8762U c8762u15 = C8762U.f32813a;
            C8760S c8760s40 = (C8760S) c8762u15.m37531a().get(Unit.class);
            if (c8760s40 == null) {
                InterfaceC8749G interfaceC8749GM37529a20 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a20 == null) {
                    interfaceC8749GM37529a20 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s41 = new C8760S(interfaceC8749GM37529a20);
                c8762u15.m37531a().put(Unit.class, c8760s41);
                c8760s40 = c8760s41;
            }
            c3151c.m29955p().put("rename", new C6186r("rename", c8770bArr23, c8760s40, new C9746u0()));
            C6855m c6855m5 = new C6855m(c3151c.m12255w().m37552g(), "uri");
            C8770b[] c8770bArr24 = {new C8770b(c6855m5.m29977d(), null, 2, null)};
            C8760S c8760s42 = (C8760S) c8762u15.m37531a().get(cls5);
            if (c8760s42 == null) {
                InterfaceC8749G interfaceC8749GM37529a21 = AbstractC8761T.m37529a(cls5);
                if (interfaceC8749GM37529a21 == null) {
                    interfaceC8749GM37529a21 = AbstractC8761T.m37530b(cls5, null);
                }
                C8760S c8760s43 = new C8760S(interfaceC8749GM37529a21);
                c8762u15.m37531a().put(cls5, c8760s43);
                c8760s42 = c8760s43;
            }
            C6186r c6186r5 = new C6186r("get", c8770bArr24, c8760s42, new J0());
            c6186r5.m26473l(c6855m5.m29977d());
            c6186r5.m26472k(true);
            c6855m5.m29975b(c6186r5);
            c3151c.m29954o().put("uri", c6855m5);
            C6855m c6855m6 = new C6855m(c3151c.m12255w().m37552g(), "contentUri");
            C8770b[] c8770bArr25 = {new C8770b(c6855m6.m29977d(), null, 2, null)};
            C8760S c8760s44 = (C8760S) c8762u15.m37531a().get(Uri.class);
            if (c8760s44 == null) {
                InterfaceC8749G interfaceC8749GM37529a22 = AbstractC8761T.m37529a(Uri.class);
                if (interfaceC8749GM37529a22 == null) {
                    interfaceC8749GM37529a22 = AbstractC8761T.m37530b(Uri.class, null);
                }
                C8760S c8760s45 = new C8760S(interfaceC8749GM37529a22);
                c8762u15.m37531a().put(Uri.class, c8760s45);
                c8760s44 = c8760s45;
            }
            C6186r c6186r6 = new C6186r("get", c8770bArr25, c8760s44, new K0());
            c6186r6.m26473l(c6855m6.m29977d());
            c6186r6.m26472k(true);
            c6855m6.m29975b(c6186r6);
            c3151c.m29954o().put("contentUri", c6855m6);
            C6855m c6855m7 = new C6855m(c3151c.m12255w().m37552g(), "md5");
            C8770b[] c8770bArr26 = {new C8770b(c6855m7.m29977d(), null, 2, null)};
            C8760S c8760s46 = (C8760S) c8762u15.m37531a().get(cls5);
            if (c8760s46 == null) {
                InterfaceC8749G interfaceC8749GM37529a23 = AbstractC8761T.m37529a(cls5);
                if (interfaceC8749GM37529a23 == null) {
                    interfaceC8749GM37529a23 = AbstractC8761T.m37530b(cls5, null);
                }
                C8760S c8760s47 = new C8760S(interfaceC8749GM37529a23);
                c8762u15.m37531a().put(cls5, c8760s47);
                c8760s46 = c8760s47;
            }
            C6186r c6186r7 = new C6186r("get", c8770bArr26, c8760s46, new L0());
            c6186r7.m26473l(c6855m7.m29977d());
            c6186r7.m26472k(true);
            c6855m7.m29975b(c6186r7);
            c3151c.m29954o().put("md5", c6855m7);
            C6855m c6855m8 = new C6855m(c3151c.m12255w().m37552g(), "size");
            C8770b[] c8770bArr27 = {new C8770b(c6855m8.m29977d(), null, 2, null)};
            C8760S c8760s48 = (C8760S) c8762u15.m37531a().get(Long.class);
            if (c8760s48 == null) {
                InterfaceC8749G interfaceC8749GM37529a24 = AbstractC8761T.m37529a(Long.class);
                if (interfaceC8749GM37529a24 == null) {
                    interfaceC8749GM37529a24 = AbstractC8761T.m37530b(Long.class, null);
                }
                C8760S c8760s49 = new C8760S(interfaceC8749GM37529a24);
                c8762u15.m37531a().put(Long.class, c8760s49);
                c8760s48 = c8760s49;
            }
            C6186r c6186r8 = new C6186r("get", c8770bArr27, c8760s48, new M0());
            c6186r8.m26473l(c6855m8.m29977d());
            c6186r8.m26472k(true);
            c6855m8.m29975b(c6186r8);
            c3151c.m29954o().put("size", c6855m8);
            C6855m c6855m9 = new C6855m(c3151c.m12255w().m37552g(), "type");
            C8770b[] c8770bArr28 = {new C8770b(c6855m9.m29977d(), null, 2, null)};
            C8760S c8760s50 = (C8760S) c8762u15.m37531a().get(cls5);
            if (c8760s50 == null) {
                InterfaceC8749G interfaceC8749GM37529a25 = AbstractC8761T.m37529a(cls5);
                if (interfaceC8749GM37529a25 == null) {
                    interfaceC8749GM37529a25 = AbstractC8761T.m37530b(cls5, null);
                }
                C8760S c8760s51 = new C8760S(interfaceC8749GM37529a25);
                c8762u15.m37531a().put(cls5, c8760s51);
                c8760s50 = c8760s51;
            }
            C6186r c6186r9 = new C6186r("get", c8770bArr28, c8760s50, new N0());
            c6186r9.m26473l(c6855m9.m29977d());
            c6186r9.m26472k(true);
            c6855m9.m29975b(c6186r9);
            c3151c.m29954o().put("type", c6855m9);
            InterfaceC8764W interfaceC8764WM29952m18 = c3151c.m29952m();
            C8770b c8770b90 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls), Boolean.FALSE));
            if (c8770b90 != null) {
                c8770b18 = c8770b90;
            } else {
                try {
                    C8208m.a aVar79 = C8208m.f31136b;
                    objM35233b40 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls, false, null)), C9749v0.f4533a));
                } catch (Throwable th47) {
                    C8208m.a aVar80 = C8208m.f31136b;
                    objM35233b40 = C8208m.m35233b(AbstractC8209n.m35241a(th47));
                }
                if (C8208m.m35237f(objM35233b40)) {
                    objM35233b40 = null;
                }
                C8884d c8884dM38013c40 = (C8884d) objM35233b40;
                if (c8884dM38013c40 == null) {
                    c8884dM38013c40 = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                }
                c8770b18 = new C8770b(c8884dM38013c40, interfaceC8764WM29952m18);
            }
            C8770b c8770b91 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(FileMode.class), Boolean.TRUE));
            if (c8770b91 != null) {
                cls9 = FileMode.class;
            } else {
                try {
                    C8208m.a aVar81 = C8208m.f31136b;
                    cls9 = FileMode.class;
                    try {
                        objM35233b41 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls9, true, null)), C9752w0.f4536a));
                    } catch (Throwable th48) {
                        th = th48;
                        C8208m.a aVar82 = C8208m.f31136b;
                        objM35233b41 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th49) {
                    th = th49;
                    cls9 = FileMode.class;
                }
                if (C8208m.m35237f(objM35233b41)) {
                    objM35233b41 = null;
                }
                C8884d c8884dM38013c41 = (C8884d) objM35233b41;
                if (c8884dM38013c41 == null) {
                    c8884dM38013c41 = AbstractC8887g.m38013c(C8010F.m34602e(cls9));
                }
                c8770b91 = new C8770b(c8884dM38013c41, interfaceC8764WM29952m18);
            }
            C8770b[] c8770bArr29 = {c8770b18, c8770b91};
            C8762U c8762u16 = C8762U.f32813a;
            C8760S c8760s52 = (C8760S) c8762u16.m37531a().get(FileSystemFileHandle.class);
            if (c8760s52 == null) {
                InterfaceC8749G interfaceC8749GM37529a26 = AbstractC8761T.m37529a(FileSystemFileHandle.class);
                if (interfaceC8749GM37529a26 == null) {
                    interfaceC8749GM37529a26 = AbstractC8761T.m37530b(FileSystemFileHandle.class, null);
                }
                C8760S c8760s53 = new C8760S(interfaceC8749GM37529a26);
                c8762u16.m37531a().put(FileSystemFileHandle.class, c8760s53);
                c8760s52 = c8760s53;
            }
            c3151c.m29955p().put("open", new C6186r("open", c8770bArr29, c8760s52, new C9755x0()));
            c6741d.m29565u().add(c3151c.m12254t());
            InterfaceC8064d interfaceC8064dM34599b2 = C8010F.m34599b(FileSystemFileHandle.class);
            AbstractC6740c abstractC6740cM29567w2 = c6741d.m29567w();
            if (abstractC6740cM29567w2 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            C2676d c2676dMo29572a2 = abstractC6740cM29567w2.mo29572a();
            String simpleName2 = AbstractC9303a.m39842b(interfaceC8064dM34599b2).getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
            C8770b c8770b92 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(FileSystemFileHandle.class), Boolean.FALSE));
            if (c8770b92 != null) {
                c8770b19 = c8770b92;
            } else {
                try {
                    C8208m.a aVar83 = C8208m.f31136b;
                    objM35233b42 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(FileSystemFileHandle.class, false, null)), C9706h.f4480a));
                } catch (Throwable th50) {
                    C8208m.a aVar84 = C8208m.f31136b;
                    objM35233b42 = C8208m.m35233b(AbstractC8209n.m35241a(th50));
                }
                if (C8208m.m35237f(objM35233b42)) {
                    objM35233b42 = null;
                }
                C8884d c8884dM38013c42 = (C8884d) objM35233b42;
                if (c8884dM38013c42 == null) {
                    c8884dM38013c42 = AbstractC8887g.m38013c(C8010F.m34609l(FileSystemFileHandle.class));
                }
                c8770b19 = new C8770b(c8884dM38013c42, null);
            }
            C3151c c3151c2 = new C3151c(c2676dMo29572a2, simpleName2, interfaceC8064dM34599b2, c8770b19, c6741d.m29952m());
            InterfaceC8764W interfaceC8764WM29952m19 = c3151c2.m29952m();
            Class cls29 = cls5;
            Class cls30 = cls8;
            C8770b c8770b93 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls), Boolean.FALSE));
            if (c8770b93 != null) {
                c8770b20 = c8770b93;
            } else {
                try {
                    C8208m.a aVar85 = C8208m.f31136b;
                    objM35233b43 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls, false, null)), O0.f4416a));
                } catch (Throwable th51) {
                    C8208m.a aVar86 = C8208m.f31136b;
                    objM35233b43 = C8208m.m35233b(AbstractC8209n.m35241a(th51));
                }
                if (C8208m.m35237f(objM35233b43)) {
                    objM35233b43 = null;
                }
                C8884d c8884dM38013c43 = (C8884d) objM35233b43;
                if (c8884dM38013c43 == null) {
                    c8884dM38013c43 = AbstractC8887g.m38013c(C8010F.m34609l(cls));
                }
                c8770b20 = new C8770b(c8884dM38013c43, interfaceC8764WM29952m19);
            }
            Class cls31 = cls7;
            C8770b c8770b94 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls9), Boolean.TRUE));
            if (c8770b94 == null) {
                try {
                    C8208m.a aVar87 = C8208m.f31136b;
                    objM35233b44 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls9, true, null)), P0.f4419a));
                } catch (Throwable th52) {
                    C8208m.a aVar88 = C8208m.f31136b;
                    objM35233b44 = C8208m.m35233b(AbstractC8209n.m35241a(th52));
                }
                if (C8208m.m35237f(objM35233b44)) {
                    objM35233b44 = null;
                }
                C8884d c8884dM38013c44 = (C8884d) objM35233b44;
                if (c8884dM38013c44 == null) {
                    c8884dM38013c44 = AbstractC8887g.m38013c(C8010F.m34602e(cls9));
                }
                c8770b94 = new C8770b(c8884dM38013c44, interfaceC8764WM29952m19);
            }
            C8770b[] c8770bArr30 = {c8770b20, c8770b94};
            C8762U c8762u17 = C8762U.f32813a;
            C8760S c8760s54 = (C8760S) c8762u17.m37531a().get(Object.class);
            if (c8760s54 == null) {
                InterfaceC8749G interfaceC8749GM37529a27 = AbstractC8761T.m37529a(Object.class);
                if (interfaceC8749GM37529a27 == null) {
                    interfaceC8749GM37529a27 = AbstractC8761T.m37530b(Object.class, null);
                }
                C8760S c8760s55 = new C8760S(interfaceC8749GM37529a27);
                c8762u17.m37531a().put(Object.class, c8760s55);
                c8760s54 = c8760s55;
            }
            c3151c2.m12258z(new C6186r("constructor", c8770bArr30, c8760s54, new Q0()));
            InterfaceC8764W interfaceC8764WM29952m20 = c3151c2.m29952m();
            C8770b c8770b95 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(FileSystemFileHandle.class), Boolean.FALSE));
            if (c8770b95 != null) {
                c8770b21 = c8770b95;
            } else {
                try {
                    C8208m.a aVar89 = C8208m.f31136b;
                    objM35233b45 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(FileSystemFileHandle.class, false, null)), R0.f4423a));
                } catch (Throwable th53) {
                    C8208m.a aVar90 = C8208m.f31136b;
                    objM35233b45 = C8208m.m35233b(AbstractC8209n.m35241a(th53));
                }
                if (C8208m.m35237f(objM35233b45)) {
                    objM35233b45 = null;
                }
                C8884d c8884dM38013c45 = (C8884d) objM35233b45;
                if (c8884dM38013c45 == null) {
                    c8884dM38013c45 = AbstractC8887g.m38013c(C8010F.m34609l(FileSystemFileHandle.class));
                }
                c8770b21 = new C8770b(c8884dM38013c45, interfaceC8764WM29952m20);
            }
            Class cls32 = cls;
            C8770b c8770b96 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(Long.class), Boolean.FALSE));
            if (c8770b96 == null) {
                try {
                    C8208m.a aVar91 = C8208m.f31136b;
                    objM35233b46 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26765d), S0.f4426a));
                } catch (Throwable th54) {
                    C8208m.a aVar92 = C8208m.f31136b;
                    objM35233b46 = C8208m.m35233b(AbstractC8209n.m35241a(th54));
                }
                if (C8208m.m35237f(objM35233b46)) {
                    objM35233b46 = null;
                }
                C8884d c8884dM38013c46 = (C8884d) objM35233b46;
                if (c8884dM38013c46 == null) {
                    c8884dM38013c46 = AbstractC8887g.m38013c(C8010F.m34609l(Long.TYPE));
                }
                c8770b96 = new C8770b(c8884dM38013c46, interfaceC8764WM29952m20);
            }
            C8770b[] c8770bArr31 = {c8770b21, c8770b96};
            C8762U c8762u18 = C8762U.f32813a;
            C8760S c8760s56 = (C8760S) c8762u18.m37531a().get(byte[].class);
            if (c8760s56 == null) {
                InterfaceC8749G interfaceC8749GM37529a28 = AbstractC8761T.m37529a(byte[].class);
                if (interfaceC8749GM37529a28 == null) {
                    interfaceC8749GM37529a28 = AbstractC8761T.m37530b(byte[].class, null);
                }
                C8760S c8760s57 = new C8760S(interfaceC8749GM37529a28);
                c8762u18.m37531a().put(byte[].class, c8760s57);
                c8760s56 = c8760s57;
            }
            c3151c2.m29955p().put("readBytes", new C6186r("readBytes", c8770bArr31, c8760s56, new T0()));
            InterfaceC8764W interfaceC8764WM29952m21 = c3151c2.m29952m();
            C8770b c8770b97 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(FileSystemFileHandle.class), Boolean.FALSE));
            if (c8770b97 != null) {
                c8770b22 = c8770b97;
            } else {
                try {
                    C8208m.a aVar93 = C8208m.f31136b;
                    objM35233b47 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(FileSystemFileHandle.class, false, null)), U0.f4429a));
                } catch (Throwable th55) {
                    C8208m.a aVar94 = C8208m.f31136b;
                    objM35233b47 = C8208m.m35233b(AbstractC8209n.m35241a(th55));
                }
                if (C8208m.m35237f(objM35233b47)) {
                    objM35233b47 = null;
                }
                C8884d c8884dM38013c47 = (C8884d) objM35233b47;
                if (c8884dM38013c47 == null) {
                    c8884dM38013c47 = AbstractC8887g.m38013c(C8010F.m34609l(FileSystemFileHandle.class));
                }
                c8770b22 = new C8770b(c8884dM38013c47, interfaceC8764WM29952m21);
            }
            C8770b c8770b98 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(byte[].class), Boolean.FALSE));
            if (c8770b98 == null) {
                try {
                    C8208m.a aVar95 = C8208m.f31136b;
                    objM35233b48 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(byte[].class, false, null)), V0.f4432a));
                } catch (Throwable th56) {
                    C8208m.a aVar96 = C8208m.f31136b;
                    objM35233b48 = C8208m.m35233b(AbstractC8209n.m35241a(th56));
                }
                if (C8208m.m35237f(objM35233b48)) {
                    objM35233b48 = null;
                }
                C8884d c8884dM38013c48 = (C8884d) objM35233b48;
                if (c8884dM38013c48 == null) {
                    c8884dM38013c48 = AbstractC8887g.m38013c(C8010F.m34609l(byte[].class));
                }
                c8770b98 = new C8770b(c8884dM38013c48, interfaceC8764WM29952m21);
            }
            C8770b[] c8770bArr32 = {c8770b22, c8770b98};
            C8762U c8762u19 = C8762U.f32813a;
            C8760S c8760s58 = (C8760S) c8762u19.m37531a().get(Unit.class);
            if (c8760s58 == null) {
                InterfaceC8749G interfaceC8749GM37529a29 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a29 == null) {
                    interfaceC8749GM37529a29 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s59 = new C8760S(interfaceC8749GM37529a29);
                c8762u19.m37531a().put(Unit.class, c8760s59);
                c8760s58 = c8760s59;
            }
            c3151c2.m29955p().put("writeBytes", new C6186r("writeBytes", c8770bArr32, c8760s58, new W0()));
            InterfaceC8764W interfaceC8764WM29952m22 = c3151c2.m29952m();
            C8770b c8770b99 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(FileSystemFileHandle.class), Boolean.FALSE));
            if (c8770b99 == null) {
                try {
                    C8208m.a aVar97 = C8208m.f31136b;
                    objM35233b49 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(FileSystemFileHandle.class, false, null)), X0.f4438a));
                } catch (Throwable th57) {
                    C8208m.a aVar98 = C8208m.f31136b;
                    objM35233b49 = C8208m.m35233b(AbstractC8209n.m35241a(th57));
                }
                if (C8208m.m35237f(objM35233b49)) {
                    objM35233b49 = null;
                }
                C8884d c8884dM38013c49 = (C8884d) objM35233b49;
                if (c8884dM38013c49 == null) {
                    c8884dM38013c49 = AbstractC8887g.m38013c(C8010F.m34609l(FileSystemFileHandle.class));
                }
                c8770b99 = new C8770b(c8884dM38013c49, interfaceC8764WM29952m22);
            }
            C8770b[] c8770bArr33 = {c8770b99};
            C8762U c8762u20 = C8762U.f32813a;
            C8760S c8760s60 = (C8760S) c8762u20.m37531a().get(Unit.class);
            if (c8760s60 == null) {
                InterfaceC8749G interfaceC8749GM37529a30 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a30 == null) {
                    interfaceC8749GM37529a30 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s61 = new C8760S(interfaceC8749GM37529a30);
                c8762u20.m37531a().put(Unit.class, c8760s61);
                c8760s60 = c8760s61;
            }
            c3151c2.m29955p().put("close", new C6186r("close", c8770bArr33, c8760s60, new Y0()));
            C6855m c6855m10 = new C6855m(c3151c2.m12255w().m37552g(), "offset");
            C8770b[] c8770bArr34 = {new C8770b(c6855m10.m29977d(), null, 2, null)};
            C8760S c8760s62 = (C8760S) c8762u20.m37531a().get(Long.class);
            if (c8760s62 == null) {
                InterfaceC8749G interfaceC8749GM37529a31 = AbstractC8761T.m37529a(Long.class);
                if (interfaceC8749GM37529a31 == null) {
                    interfaceC8749GM37529a31 = AbstractC8761T.m37530b(Long.class, null);
                }
                C8760S c8760s63 = new C8760S(interfaceC8749GM37529a31);
                c8762u20.m37531a().put(Long.class, c8760s63);
                c8760s62 = c8760s63;
            }
            C6186r c6186r10 = new C6186r("get", c8770bArr34, c8760s62, new Z0());
            c6186r10.m26473l(c6855m10.m29977d());
            c6186r10.m26472k(true);
            c6855m10.m29975b(c6186r10);
            c3151c2.m29954o().put("offset", c6855m10);
            C8770b c8770b100 = new C8770b(c6855m10.m29977d(), null, 2, null);
            C8770b c8770b101 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(Long.class), Boolean.FALSE));
            if (c8770b101 == null) {
                try {
                    C8208m.a aVar99 = C8208m.f31136b;
                    objM35233b50 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26765d), C9690b1.f4453a));
                } catch (Throwable th58) {
                    C8208m.a aVar100 = C8208m.f31136b;
                    objM35233b50 = C8208m.m35233b(AbstractC8209n.m35241a(th58));
                }
                if (C8208m.m35237f(objM35233b50)) {
                    objM35233b50 = null;
                }
                C8884d c8884dM38013c50 = (C8884d) objM35233b50;
                if (c8884dM38013c50 == null) {
                    c8884dM38013c50 = AbstractC8887g.m38013c(C8010F.m34609l(Long.TYPE));
                }
                c8770b101 = new C8770b(c8884dM38013c50, null);
            }
            C8770b[] c8770bArr35 = {c8770b100, c8770b101};
            C8762U c8762u21 = C8762U.f32813a;
            C8760S c8760s64 = (C8760S) c8762u21.m37531a().get(Unit.class);
            if (c8760s64 == null) {
                InterfaceC8749G interfaceC8749GM37529a32 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a32 == null) {
                    interfaceC8749GM37529a32 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s65 = new C8760S(interfaceC8749GM37529a32);
                c8762u21.m37531a().put(Unit.class, c8760s65);
                c8760s64 = c8760s65;
            }
            C6186r c6186r11 = new C6186r("set", c8770bArr35, c8760s64, new C9693c1());
            c6186r11.m26473l(c6855m10.m29977d());
            c6186r11.m26472k(true);
            c6855m10.m29976c(c6186r11);
            C6855m c6855m11 = new C6855m(c3151c2.m12255w().m37552g(), "size");
            C8770b[] c8770bArr36 = {new C8770b(c6855m11.m29977d(), null, 2, null)};
            C8760S c8760s66 = (C8760S) c8762u21.m37531a().get(Long.class);
            if (c8760s66 == null) {
                InterfaceC8749G interfaceC8749GM37529a33 = AbstractC8761T.m37529a(Long.class);
                if (interfaceC8749GM37529a33 == null) {
                    interfaceC8749GM37529a33 = AbstractC8761T.m37530b(Long.class, null);
                }
                C8760S c8760s67 = new C8760S(interfaceC8749GM37529a33);
                c8762u21.m37531a().put(Long.class, c8760s67);
                c8760s66 = c8760s67;
            }
            C6186r c6186r12 = new C6186r("get", c8770bArr36, c8760s66, new C9687a1());
            c6186r12.m26473l(c6855m11.m29977d());
            c6186r12.m26472k(true);
            c6855m11.m29975b(c6186r12);
            c3151c2.m29954o().put("size", c6855m11);
            c6741d.m29565u().add(c3151c2.m12254t());
            InterfaceC8064d interfaceC8064dM34599b3 = C8010F.m34599b(FileSystemDirectory.class);
            AbstractC6740c abstractC6740cM29567w3 = c6741d.m29567w();
            if (abstractC6740cM29567w3 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            C2676d c2676dMo29572a3 = abstractC6740cM29567w3.mo29572a();
            String simpleName3 = AbstractC9303a.m39842b(interfaceC8064dM34599b3).getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName3, "getSimpleName(...)");
            C8770b c8770b102 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(FileSystemDirectory.class), Boolean.FALSE));
            if (c8770b102 != null) {
                c8770b23 = c8770b102;
                cls10 = FileSystemDirectory.class;
            } else {
                try {
                    C8208m.a aVar101 = C8208m.f31136b;
                    cls10 = FileSystemDirectory.class;
                    try {
                        objM35233b51 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls10, false, null)), C9709i.f4484a));
                    } catch (Throwable th59) {
                        th = th59;
                        C8208m.a aVar102 = C8208m.f31136b;
                        objM35233b51 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th60) {
                    th = th60;
                    cls10 = FileSystemDirectory.class;
                }
                if (C8208m.m35237f(objM35233b51)) {
                    objM35233b51 = null;
                }
                C8884d c8884dM38013c51 = (C8884d) objM35233b51;
                if (c8884dM38013c51 == null) {
                    c8884dM38013c51 = AbstractC8887g.m38013c(C8010F.m34609l(cls10));
                }
                c8770b23 = new C8770b(c8884dM38013c51, null);
            }
            C3151c c3151c3 = new C3151c(c2676dMo29572a3, simpleName3, interfaceC8064dM34599b3, c8770b23, c6741d.m29952m());
            InterfaceC8764W interfaceC8764WM29952m23 = c3151c3.m29952m();
            C8770b c8770b103 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(Uri.class), Boolean.FALSE));
            if (c8770b103 == null) {
                try {
                    C8208m.a aVar103 = C8208m.f31136b;
                    objM35233b52 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(Uri.class, false, null)), C9696d1.f4464a));
                } catch (Throwable th61) {
                    C8208m.a aVar104 = C8208m.f31136b;
                    objM35233b52 = C8208m.m35233b(AbstractC8209n.m35241a(th61));
                }
                if (C8208m.m35237f(objM35233b52)) {
                    objM35233b52 = null;
                }
                C8884d c8884dM38013c52 = (C8884d) objM35233b52;
                if (c8884dM38013c52 == null) {
                    c8884dM38013c52 = AbstractC8887g.m38013c(C8010F.m34609l(Uri.class));
                }
                c8770b103 = new C8770b(c8884dM38013c52, interfaceC8764WM29952m23);
            }
            C8770b[] c8770bArr37 = {c8770b103};
            C8762U c8762u22 = C8762U.f32813a;
            C8760S c8760s68 = (C8760S) c8762u22.m37531a().get(Object.class);
            if (c8760s68 == null) {
                InterfaceC8749G interfaceC8749GM37529a34 = AbstractC8761T.m37529a(Object.class);
                if (interfaceC8749GM37529a34 == null) {
                    interfaceC8749GM37529a34 = AbstractC8761T.m37530b(Object.class, null);
                }
                C8760S c8760s69 = new C8760S(interfaceC8749GM37529a34);
                c8762u22.m37531a().put(Object.class, c8760s69);
                c8760s68 = c8760s69;
            }
            c3151c3.m12258z(new C6186r("constructor", c8770bArr37, c8760s68, new C9699e1()));
            InterfaceC8764W interfaceC8764WM29952m24 = c3151c3.m29952m();
            C8770b c8770b104 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls10), Boolean.FALSE));
            if (c8770b104 == null) {
                try {
                    C8208m.a aVar105 = C8208m.f31136b;
                    objM35233b53 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls10, false, null)), C9756x1.f4542a));
                } catch (Throwable th62) {
                    C8208m.a aVar106 = C8208m.f31136b;
                    objM35233b53 = C8208m.m35233b(AbstractC8209n.m35241a(th62));
                }
                if (C8208m.m35237f(objM35233b53)) {
                    objM35233b53 = null;
                }
                C8884d c8884dM38013c53 = (C8884d) objM35233b53;
                if (c8884dM38013c53 == null) {
                    c8884dM38013c53 = AbstractC8887g.m38013c(C8010F.m34609l(cls10));
                }
                c8770b104 = new C8770b(c8884dM38013c53, interfaceC8764WM29952m24);
            }
            C8770b[] c8770bArr38 = {c8770b104};
            C8762U c8762u23 = C8762U.f32813a;
            C8760S c8760s70 = (C8760S) c8762u23.m37531a().get(DirectoryInfo.class);
            if (c8760s70 == null) {
                InterfaceC8749G interfaceC8749GM37529a35 = AbstractC8761T.m37529a(DirectoryInfo.class);
                if (interfaceC8749GM37529a35 == null) {
                    interfaceC8749GM37529a35 = AbstractC8761T.m37530b(DirectoryInfo.class, DirectoryInfo.C6231a.f23742b);
                }
                C8760S c8760s71 = new C8760S(interfaceC8749GM37529a35);
                c8762u23.m37531a().put(DirectoryInfo.class, c8760s71);
                c8760s70 = c8760s71;
            }
            c3151c3.m29955p().put("info", new C6186r("info", c8770bArr38, c8760s70, new I1()));
            InterfaceC8764W interfaceC8764WM29952m25 = c3151c3.m29952m();
            C8770b c8770b105 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls10), Boolean.FALSE));
            if (c8770b105 == null) {
                try {
                    C8208m.a aVar107 = C8208m.f31136b;
                    objM35233b54 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls10, false, null)), J1.f4411a));
                } catch (Throwable th63) {
                    C8208m.a aVar108 = C8208m.f31136b;
                    objM35233b54 = C8208m.m35233b(AbstractC8209n.m35241a(th63));
                }
                if (C8208m.m35237f(objM35233b54)) {
                    objM35233b54 = null;
                }
                C8884d c8884dM38013c54 = (C8884d) objM35233b54;
                if (c8884dM38013c54 == null) {
                    c8884dM38013c54 = AbstractC8887g.m38013c(C8010F.m34609l(cls10));
                }
                c8770b105 = new C8770b(c8884dM38013c54, interfaceC8764WM29952m25);
            }
            C8770b[] c8770bArr39 = {c8770b105};
            C8762U c8762u24 = C8762U.f32813a;
            C8760S c8760s72 = (C8760S) c8762u24.m37531a().get(Unit.class);
            if (c8760s72 == null) {
                InterfaceC8749G interfaceC8749GM37529a36 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a36 == null) {
                    interfaceC8749GM37529a36 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s73 = new C8760S(interfaceC8749GM37529a36);
                c8762u24.m37531a().put(Unit.class, c8760s73);
                c8760s72 = c8760s73;
            }
            c3151c3.m29955p().put("delete", new C6186r("delete", c8770bArr39, c8760s72, new K1()));
            InterfaceC8764W interfaceC8764WM29952m26 = c3151c3.m29952m();
            C8770b c8770b106 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls10), Boolean.FALSE));
            if (c8770b106 != null) {
                c8770b24 = c8770b106;
            } else {
                try {
                    C8208m.a aVar109 = C8208m.f31136b;
                    objM35233b55 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls10, false, null)), L1.f4413a));
                } catch (Throwable th64) {
                    C8208m.a aVar110 = C8208m.f31136b;
                    objM35233b55 = C8208m.m35233b(AbstractC8209n.m35241a(th64));
                }
                if (C8208m.m35237f(objM35233b55)) {
                    objM35233b55 = null;
                }
                C8884d c8884dM38013c55 = (C8884d) objM35233b55;
                if (c8884dM38013c55 == null) {
                    c8884dM38013c55 = AbstractC8887g.m38013c(C8010F.m34609l(cls10));
                }
                c8770b24 = new C8770b(c8884dM38013c55, interfaceC8764WM29952m26);
            }
            C8770b c8770b107 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls24), Boolean.TRUE));
            if (c8770b107 == null) {
                try {
                    C8208m.a aVar111 = C8208m.f31136b;
                    cls11 = cls24;
                    try {
                        objM35233b56 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls11, true, CreateOptions.C6230a.f23740b)), M1.f4414a));
                    } catch (Throwable th65) {
                        th = th65;
                        C8208m.a aVar112 = C8208m.f31136b;
                        objM35233b56 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th66) {
                    th = th66;
                    cls11 = cls24;
                }
                if (C8208m.m35237f(objM35233b56)) {
                    objM35233b56 = null;
                }
                C8884d c8884dM38013c56 = (C8884d) objM35233b56;
                if (c8884dM38013c56 == null) {
                    c8884dM38013c56 = AbstractC8887g.m38013c(C8010F.m34602e(cls11));
                }
                c8770b107 = new C8770b(c8884dM38013c56, interfaceC8764WM29952m26);
            }
            C8770b[] c8770bArr40 = {c8770b24, c8770b107};
            C8762U c8762u25 = C8762U.f32813a;
            C8760S c8760s74 = (C8760S) c8762u25.m37531a().get(Unit.class);
            if (c8760s74 == null) {
                InterfaceC8749G interfaceC8749GM37529a37 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a37 == null) {
                    interfaceC8749GM37529a37 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s75 = new C8760S(interfaceC8749GM37529a37);
                c8762u25.m37531a().put(Unit.class, c8760s75);
                c8760s74 = c8760s75;
            }
            c3151c3.m29955p().put("create", new C6186r("create", c8770bArr40, c8760s74, new N1()));
            InterfaceC8764W interfaceC8764WM29952m27 = c3151c3.m29952m();
            C8770b c8770b108 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls10), Boolean.FALSE));
            if (c8770b108 != null) {
                c8770b25 = c8770b108;
            } else {
                try {
                    C8208m.a aVar113 = C8208m.f31136b;
                    objM35233b57 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls10, false, null)), O1.f4417a));
                } catch (Throwable th67) {
                    C8208m.a aVar114 = C8208m.f31136b;
                    objM35233b57 = C8208m.m35233b(AbstractC8209n.m35241a(th67));
                }
                if (C8208m.m35237f(objM35233b57)) {
                    objM35233b57 = null;
                }
                C8884d c8884dM38013c57 = (C8884d) objM35233b57;
                if (c8884dM38013c57 == null) {
                    c8884dM38013c57 = AbstractC8887g.m38013c(C8010F.m34609l(cls10));
                }
                c8770b25 = new C8770b(c8884dM38013c57, interfaceC8764WM29952m27);
            }
            C8770b c8770b109 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls29), Boolean.FALSE));
            if (c8770b109 == null) {
                try {
                    C8208m.a aVar115 = C8208m.f31136b;
                    objM35233b58 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), P1.f4420a));
                } catch (Throwable th68) {
                    C8208m.a aVar116 = C8208m.f31136b;
                    objM35233b58 = C8208m.m35233b(AbstractC8209n.m35241a(th68));
                }
                if (C8208m.m35237f(objM35233b58)) {
                    objM35233b58 = null;
                }
                C8884d c8884dM38013c58 = (C8884d) objM35233b58;
                if (c8884dM38013c58 == null) {
                    c8884dM38013c58 = AbstractC8887g.m38013c(C8010F.m34609l(cls29));
                }
                c8770b109 = new C8770b(c8884dM38013c58, interfaceC8764WM29952m27);
            }
            C8770b[] c8770bArr41 = {c8770b25, c8770b109};
            C8762U c8762u26 = C8762U.f32813a;
            C8760S c8760s76 = (C8760S) c8762u26.m37531a().get(cls10);
            if (c8760s76 == null) {
                InterfaceC8749G interfaceC8749GM37529a38 = AbstractC8761T.m37529a(cls10);
                if (interfaceC8749GM37529a38 == null) {
                    interfaceC8749GM37529a38 = AbstractC8761T.m37530b(cls10, null);
                }
                C8760S c8760s77 = new C8760S(interfaceC8749GM37529a38);
                c8762u26.m37531a().put(cls10, c8760s77);
                c8760s76 = c8760s77;
            }
            c3151c3.m29955p().put("createDirectory", new C6186r("createDirectory", c8770bArr41, c8760s76, new C9726n1()));
            InterfaceC8764W interfaceC8764WM29952m28 = c3151c3.m29952m();
            C8770b c8770b110 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls10), Boolean.FALSE));
            if (c8770b110 != null) {
                c8770b26 = c8770b110;
            } else {
                try {
                    C8208m.a aVar117 = C8208m.f31136b;
                    objM35233b59 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls10, false, null)), C9729o1.f4509a));
                } catch (Throwable th69) {
                    C8208m.a aVar118 = C8208m.f31136b;
                    objM35233b59 = C8208m.m35233b(AbstractC8209n.m35241a(th69));
                }
                if (C8208m.m35237f(objM35233b59)) {
                    objM35233b59 = null;
                }
                C8884d c8884dM38013c59 = (C8884d) objM35233b59;
                if (c8884dM38013c59 == null) {
                    c8884dM38013c59 = AbstractC8887g.m38013c(C8010F.m34609l(cls10));
                }
                c8770b26 = new C8770b(c8884dM38013c59, interfaceC8764WM29952m28);
            }
            C8770b c8770b111 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls29), Boolean.FALSE));
            if (c8770b111 != null) {
                c8770b27 = c8770b111;
            } else {
                try {
                    C8208m.a aVar119 = C8208m.f31136b;
                    objM35233b60 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), C9732p1.f4512a));
                } catch (Throwable th70) {
                    C8208m.a aVar120 = C8208m.f31136b;
                    objM35233b60 = C8208m.m35233b(AbstractC8209n.m35241a(th70));
                }
                if (C8208m.m35237f(objM35233b60)) {
                    objM35233b60 = null;
                }
                C8884d c8884dM38013c60 = (C8884d) objM35233b60;
                if (c8884dM38013c60 == null) {
                    c8884dM38013c60 = AbstractC8887g.m38013c(C8010F.m34609l(cls29));
                }
                c8770b27 = new C8770b(c8884dM38013c60, interfaceC8764WM29952m28);
            }
            C8770b c8770b112 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls29), Boolean.TRUE));
            if (c8770b112 == null) {
                try {
                    C8208m.a aVar121 = C8208m.f31136b;
                    objM35233b61 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26774m), C9735q1.f4515a));
                } catch (Throwable th71) {
                    C8208m.a aVar122 = C8208m.f31136b;
                    objM35233b61 = C8208m.m35233b(AbstractC8209n.m35241a(th71));
                }
                if (C8208m.m35237f(objM35233b61)) {
                    objM35233b61 = null;
                }
                C8884d c8884dM38013c61 = (C8884d) objM35233b61;
                if (c8884dM38013c61 == null) {
                    c8884dM38013c61 = AbstractC8887g.m38013c(C8010F.m34602e(cls29));
                }
                c8770b112 = new C8770b(c8884dM38013c61, interfaceC8764WM29952m28);
            }
            C8770b[] c8770bArr42 = {c8770b26, c8770b27, c8770b112};
            C8762U c8762u27 = C8762U.f32813a;
            C8760S c8760s78 = (C8760S) c8762u27.m37531a().get(cls32);
            if (c8760s78 == null) {
                InterfaceC8749G interfaceC8749GM37529a39 = AbstractC8761T.m37529a(cls32);
                if (interfaceC8749GM37529a39 == null) {
                    interfaceC8749GM37529a39 = AbstractC8761T.m37530b(cls32, null);
                }
                C8760S c8760s79 = new C8760S(interfaceC8749GM37529a39);
                c8762u27.m37531a().put(cls32, c8760s79);
                c8760s78 = c8760s79;
            }
            c3151c3.m29955p().put("createFile", new C6186r("createFile", c8770bArr42, c8760s78, new C9738r1()));
            C6855m c6855m12 = new C6855m(c3151c3.m12255w().m37552g(), "exists");
            C8770b[] c8770bArr43 = {new C8770b(c6855m12.m29977d(), null, 2, null)};
            C8760S c8760s80 = (C8760S) c8762u27.m37531a().get(Boolean.class);
            if (c8760s80 == null) {
                InterfaceC8749G interfaceC8749GM37529a40 = AbstractC8761T.m37529a(Boolean.class);
                if (interfaceC8749GM37529a40 == null) {
                    interfaceC8749GM37529a40 = AbstractC8761T.m37530b(Boolean.class, null);
                }
                C8760S c8760s81 = new C8760S(interfaceC8749GM37529a40);
                c8762u27.m37531a().put(Boolean.class, c8760s81);
                c8760s80 = c8760s81;
            }
            C6186r c6186r13 = new C6186r("get", c8770bArr43, c8760s80, new Q1());
            c6186r13.m26473l(c6855m12.m29977d());
            c6186r13.m26472k(true);
            c6855m12.m29975b(c6186r13);
            c3151c3.m29954o().put("exists", c6855m12);
            InterfaceC8764W interfaceC8764WM29952m29 = c3151c3.m29952m();
            C8770b c8770b113 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls10), Boolean.FALSE));
            if (c8770b113 == null) {
                try {
                    C8208m.a aVar123 = C8208m.f31136b;
                    objM35233b62 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls10, false, null)), C9741s1.f4520a));
                } catch (Throwable th72) {
                    C8208m.a aVar124 = C8208m.f31136b;
                    objM35233b62 = C8208m.m35233b(AbstractC8209n.m35241a(th72));
                }
                if (C8208m.m35237f(objM35233b62)) {
                    objM35233b62 = null;
                }
                C8884d c8884dM38013c62 = (C8884d) objM35233b62;
                if (c8884dM38013c62 == null) {
                    c8884dM38013c62 = AbstractC8887g.m38013c(C8010F.m34609l(cls10));
                }
                c8770b113 = new C8770b(c8884dM38013c62, interfaceC8764WM29952m29);
            }
            C8770b[] c8770bArr44 = {c8770b113};
            C8762U c8762u28 = C8762U.f32813a;
            C8760S c8760s82 = (C8760S) c8762u28.m37531a().get(Unit.class);
            if (c8760s82 == null) {
                InterfaceC8749G interfaceC8749GM37529a41 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a41 == null) {
                    interfaceC8749GM37529a41 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s83 = new C8760S(interfaceC8749GM37529a41);
                c8762u28.m37531a().put(Unit.class, c8760s83);
                c8760s82 = c8760s83;
            }
            c3151c3.m29955p().put("validatePath", new C6186r("validatePath", c8770bArr44, c8760s82, new C9744t1()));
            C6170b c6170bM29942b6 = c3151c3.m29942b("copy");
            String strM26476c6 = c6170bM29942b6.m26476c();
            InterfaceC8764W interfaceC8764WM26475b6 = c6170bM29942b6.m26475b();
            C8770b c8770b114 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls10), Boolean.FALSE));
            if (c8770b114 != null) {
                c8770b28 = c8770b114;
            } else {
                try {
                    C8208m.a aVar125 = C8208m.f31136b;
                    objM35233b63 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls10, false, null)), C9702f1.f4474a));
                } catch (Throwable th73) {
                    C8208m.a aVar126 = C8208m.f31136b;
                    objM35233b63 = C8208m.m35233b(AbstractC8209n.m35241a(th73));
                }
                if (C8208m.m35237f(objM35233b63)) {
                    objM35233b63 = null;
                }
                C8884d c8884dM38013c63 = (C8884d) objM35233b63;
                if (c8884dM38013c63 == null) {
                    c8884dM38013c63 = AbstractC8887g.m38013c(C8010F.m34609l(cls10));
                }
                c8770b28 = new C8770b(c8884dM38013c63, interfaceC8764WM26475b6);
            }
            C8770b c8770b115 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls31), Boolean.FALSE));
            if (c8770b115 != null) {
                c8770b29 = c8770b115;
                cls12 = cls31;
            } else {
                try {
                    C8208m.a aVar127 = C8208m.f31136b;
                    cls12 = cls31;
                    try {
                        objM35233b64 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls12, false, null)), C9705g1.f4478a));
                    } catch (Throwable th74) {
                        th = th74;
                        C8208m.a aVar128 = C8208m.f31136b;
                        objM35233b64 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th75) {
                    th = th75;
                    cls12 = cls31;
                }
                if (C8208m.m35237f(objM35233b64)) {
                    objM35233b64 = null;
                }
                C8884d c8884dM38013c64 = (C8884d) objM35233b64;
                if (c8884dM38013c64 == null) {
                    c8884dM38013c64 = AbstractC8887g.m38013c(C8010F.m34609l(cls12));
                }
                c8770b29 = new C8770b(c8884dM38013c64, interfaceC8764WM26475b6);
            }
            C8770b c8770b116 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls30), Boolean.TRUE));
            if (c8770b116 != null) {
                cls13 = cls30;
            } else {
                try {
                    C8208m.a aVar129 = C8208m.f31136b;
                    cls13 = cls30;
                    try {
                        objM35233b65 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls13, true, RelocationOptions.C6257a.f23838b)), C9708h1.f4482a));
                    } catch (Throwable th76) {
                        th = th76;
                        C8208m.a aVar130 = C8208m.f31136b;
                        objM35233b65 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th77) {
                    th = th77;
                    cls13 = cls30;
                }
                if (C8208m.m35237f(objM35233b65)) {
                    objM35233b65 = null;
                }
                C8884d c8884dM38013c65 = (C8884d) objM35233b65;
                if (c8884dM38013c65 == null) {
                    c8884dM38013c65 = AbstractC8887g.m38013c(C8010F.m34602e(cls13));
                }
                c8770b116 = new C8770b(c8884dM38013c65, interfaceC8764WM26475b6);
            }
            c6170bM29942b6.m26477d(new C6184p(strM26476c6, new C8770b[]{c8770b28, c8770b29, c8770b116}, new C9711i1(null)));
            InterfaceC8764W interfaceC8764WM29952m30 = c3151c3.m29952m();
            C8770b c8770b117 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls10), Boolean.FALSE));
            if (c8770b117 != null) {
                c8770b30 = c8770b117;
            } else {
                try {
                    C8208m.a aVar131 = C8208m.f31136b;
                    objM35233b66 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls10, false, null)), C9747u1.f4528a));
                } catch (Throwable th78) {
                    C8208m.a aVar132 = C8208m.f31136b;
                    objM35233b66 = C8208m.m35233b(AbstractC8209n.m35241a(th78));
                }
                if (C8208m.m35237f(objM35233b66)) {
                    objM35233b66 = null;
                }
                C8884d c8884dM38013c66 = (C8884d) objM35233b66;
                if (c8884dM38013c66 == null) {
                    c8884dM38013c66 = AbstractC8887g.m38013c(C8010F.m34609l(cls10));
                }
                c8770b30 = new C8770b(c8884dM38013c66, interfaceC8764WM29952m30);
            }
            C8770b c8770b118 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls12), Boolean.FALSE));
            if (c8770b118 != null) {
                c8770b31 = c8770b118;
            } else {
                try {
                    C8208m.a aVar133 = C8208m.f31136b;
                    objM35233b67 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls12, false, null)), C9750v1.f4534a));
                } catch (Throwable th79) {
                    C8208m.a aVar134 = C8208m.f31136b;
                    objM35233b67 = C8208m.m35233b(AbstractC8209n.m35241a(th79));
                }
                if (C8208m.m35237f(objM35233b67)) {
                    objM35233b67 = null;
                }
                C8884d c8884dM38013c67 = (C8884d) objM35233b67;
                if (c8884dM38013c67 == null) {
                    c8884dM38013c67 = AbstractC8887g.m38013c(C8010F.m34609l(cls12));
                }
                c8770b31 = new C8770b(c8884dM38013c67, interfaceC8764WM29952m30);
            }
            C8770b c8770b119 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls13), Boolean.TRUE));
            if (c8770b119 == null) {
                try {
                    C8208m.a aVar135 = C8208m.f31136b;
                    objM35233b68 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls13, true, RelocationOptions.C6257a.f23838b)), C9753w1.f4537a));
                } catch (Throwable th80) {
                    C8208m.a aVar136 = C8208m.f31136b;
                    objM35233b68 = C8208m.m35233b(AbstractC8209n.m35241a(th80));
                }
                if (C8208m.m35237f(objM35233b68)) {
                    objM35233b68 = null;
                }
                C8884d c8884dM38013c68 = (C8884d) objM35233b68;
                if (c8884dM38013c68 == null) {
                    c8884dM38013c68 = AbstractC8887g.m38013c(C8010F.m34602e(cls13));
                }
                c8770b119 = new C8770b(c8884dM38013c68, interfaceC8764WM29952m30);
            }
            C8770b[] c8770bArr45 = {c8770b30, c8770b31, c8770b119};
            C8762U c8762u29 = C8762U.f32813a;
            C8760S c8760s84 = (C8760S) c8762u29.m37531a().get(Unit.class);
            if (c8760s84 == null) {
                InterfaceC8749G interfaceC8749GM37529a42 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a42 == null) {
                    interfaceC8749GM37529a42 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s85 = new C8760S(interfaceC8749GM37529a42);
                c8762u29.m37531a().put(Unit.class, c8760s85);
                c8760s84 = c8760s85;
            }
            c3151c3.m29955p().put("copySync", new C6186r("copySync", c8770bArr45, c8760s84, new C9759y1()));
            C6170b c6170bM29942b7 = c3151c3.m29942b("move");
            String strM26476c7 = c6170bM29942b7.m26476c();
            InterfaceC8764W interfaceC8764WM26475b7 = c6170bM29942b7.m26475b();
            C8770b c8770b120 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls10), Boolean.FALSE));
            if (c8770b120 != null) {
                c8770b32 = c8770b120;
            } else {
                try {
                    C8208m.a aVar137 = C8208m.f31136b;
                    objM35233b69 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls10, false, null)), C9714j1.f4491a));
                } catch (Throwable th81) {
                    C8208m.a aVar138 = C8208m.f31136b;
                    objM35233b69 = C8208m.m35233b(AbstractC8209n.m35241a(th81));
                }
                if (C8208m.m35237f(objM35233b69)) {
                    objM35233b69 = null;
                }
                C8884d c8884dM38013c69 = (C8884d) objM35233b69;
                if (c8884dM38013c69 == null) {
                    c8884dM38013c69 = AbstractC8887g.m38013c(C8010F.m34609l(cls10));
                }
                c8770b32 = new C8770b(c8884dM38013c69, interfaceC8764WM26475b7);
            }
            C8770b c8770b121 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls12), Boolean.FALSE));
            if (c8770b121 != null) {
                c8770b33 = c8770b121;
            } else {
                try {
                    C8208m.a aVar139 = C8208m.f31136b;
                    objM35233b70 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls12, false, null)), C9717k1.f4495a));
                } catch (Throwable th82) {
                    C8208m.a aVar140 = C8208m.f31136b;
                    objM35233b70 = C8208m.m35233b(AbstractC8209n.m35241a(th82));
                }
                if (C8208m.m35237f(objM35233b70)) {
                    objM35233b70 = null;
                }
                C8884d c8884dM38013c70 = (C8884d) objM35233b70;
                if (c8884dM38013c70 == null) {
                    c8884dM38013c70 = AbstractC8887g.m38013c(C8010F.m34609l(cls12));
                }
                c8770b33 = new C8770b(c8884dM38013c70, interfaceC8764WM26475b7);
            }
            C8770b c8770b122 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls13), Boolean.TRUE));
            if (c8770b122 == null) {
                try {
                    C8208m.a aVar141 = C8208m.f31136b;
                    objM35233b71 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls13, true, RelocationOptions.C6257a.f23838b)), C9720l1.f4499a));
                } catch (Throwable th83) {
                    C8208m.a aVar142 = C8208m.f31136b;
                    objM35233b71 = C8208m.m35233b(AbstractC8209n.m35241a(th83));
                }
                if (C8208m.m35237f(objM35233b71)) {
                    objM35233b71 = null;
                }
                C8884d c8884dM38013c71 = (C8884d) objM35233b71;
                if (c8884dM38013c71 == null) {
                    c8884dM38013c71 = AbstractC8887g.m38013c(C8010F.m34602e(cls13));
                }
                c8770b122 = new C8770b(c8884dM38013c71, interfaceC8764WM26475b7);
            }
            c6170bM29942b7.m26477d(new C6184p(strM26476c7, new C8770b[]{c8770b32, c8770b33, c8770b122}, new C9723m1(null)));
            InterfaceC8764W interfaceC8764WM29952m31 = c3151c3.m29952m();
            C8770b c8770b123 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls10), Boolean.FALSE));
            if (c8770b123 != null) {
                c8770b34 = c8770b123;
            } else {
                try {
                    C8208m.a aVar143 = C8208m.f31136b;
                    objM35233b72 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls10, false, null)), C9762z1.f4546a));
                } catch (Throwable th84) {
                    C8208m.a aVar144 = C8208m.f31136b;
                    objM35233b72 = C8208m.m35233b(AbstractC8209n.m35241a(th84));
                }
                if (C8208m.m35237f(objM35233b72)) {
                    objM35233b72 = null;
                }
                C8884d c8884dM38013c72 = (C8884d) objM35233b72;
                if (c8884dM38013c72 == null) {
                    c8884dM38013c72 = AbstractC8887g.m38013c(C8010F.m34609l(cls10));
                }
                c8770b34 = new C8770b(c8884dM38013c72, interfaceC8764WM29952m31);
            }
            C8770b c8770b124 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls12), Boolean.FALSE));
            if (c8770b124 != null) {
                c8770b35 = c8770b124;
            } else {
                try {
                    C8208m.a aVar145 = C8208m.f31136b;
                    objM35233b73 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls12, false, null)), A1.f4398a));
                } catch (Throwable th85) {
                    C8208m.a aVar146 = C8208m.f31136b;
                    objM35233b73 = C8208m.m35233b(AbstractC8209n.m35241a(th85));
                }
                if (C8208m.m35237f(objM35233b73)) {
                    objM35233b73 = null;
                }
                C8884d c8884dM38013c73 = (C8884d) objM35233b73;
                if (c8884dM38013c73 == null) {
                    c8884dM38013c73 = AbstractC8887g.m38013c(C8010F.m34609l(cls12));
                }
                c8770b35 = new C8770b(c8884dM38013c73, interfaceC8764WM29952m31);
            }
            C8770b c8770b125 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls13), Boolean.TRUE));
            if (c8770b125 == null) {
                try {
                    C8208m.a aVar147 = C8208m.f31136b;
                    objM35233b74 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls13, true, RelocationOptions.C6257a.f23838b)), B1.f4401a));
                } catch (Throwable th86) {
                    C8208m.a aVar148 = C8208m.f31136b;
                    objM35233b74 = C8208m.m35233b(AbstractC8209n.m35241a(th86));
                }
                if (C8208m.m35237f(objM35233b74)) {
                    objM35233b74 = null;
                }
                C8884d c8884dM38013c74 = (C8884d) objM35233b74;
                if (c8884dM38013c74 == null) {
                    c8884dM38013c74 = AbstractC8887g.m38013c(C8010F.m34602e(cls13));
                }
                c8770b125 = new C8770b(c8884dM38013c74, interfaceC8764WM29952m31);
            }
            C8770b[] c8770bArr46 = {c8770b34, c8770b35, c8770b125};
            C8762U c8762u30 = C8762U.f32813a;
            C8760S c8760s86 = (C8760S) c8762u30.m37531a().get(Unit.class);
            if (c8760s86 == null) {
                InterfaceC8749G interfaceC8749GM37529a43 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a43 == null) {
                    interfaceC8749GM37529a43 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s87 = new C8760S(interfaceC8749GM37529a43);
                c8762u30.m37531a().put(Unit.class, c8760s87);
                c8760s86 = c8760s87;
            }
            c3151c3.m29955p().put("moveSync", new C6186r("moveSync", c8770bArr46, c8760s86, new C1()));
            InterfaceC8764W interfaceC8764WM29952m32 = c3151c3.m29952m();
            C8770b c8770b126 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls10), Boolean.FALSE));
            if (c8770b126 != null) {
                c8770b36 = c8770b126;
            } else {
                try {
                    C8208m.a aVar149 = C8208m.f31136b;
                    objM35233b75 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls10, false, null)), D1.f4405a));
                } catch (Throwable th87) {
                    C8208m.a aVar150 = C8208m.f31136b;
                    objM35233b75 = C8208m.m35233b(AbstractC8209n.m35241a(th87));
                }
                if (C8208m.m35237f(objM35233b75)) {
                    objM35233b75 = null;
                }
                C8884d c8884dM38013c75 = (C8884d) objM35233b75;
                if (c8884dM38013c75 == null) {
                    c8884dM38013c75 = AbstractC8887g.m38013c(C8010F.m34609l(cls10));
                }
                c8770b36 = new C8770b(c8884dM38013c75, interfaceC8764WM29952m32);
            }
            C8770b c8770b127 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls29), Boolean.FALSE));
            if (c8770b127 == null) {
                try {
                    C8208m.a aVar151 = C8208m.f31136b;
                    objM35233b76 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), E1.f4407a));
                } catch (Throwable th88) {
                    C8208m.a aVar152 = C8208m.f31136b;
                    objM35233b76 = C8208m.m35233b(AbstractC8209n.m35241a(th88));
                }
                if (C8208m.m35237f(objM35233b76)) {
                    objM35233b76 = null;
                }
                C8884d c8884dM38013c76 = (C8884d) objM35233b76;
                if (c8884dM38013c76 == null) {
                    c8884dM38013c76 = AbstractC8887g.m38013c(C8010F.m34609l(cls29));
                }
                c8770b127 = new C8770b(c8884dM38013c76, interfaceC8764WM29952m32);
            }
            C8770b[] c8770bArr47 = {c8770b36, c8770b127};
            C8762U c8762u31 = C8762U.f32813a;
            C8760S c8760s88 = (C8760S) c8762u31.m37531a().get(Unit.class);
            if (c8760s88 == null) {
                InterfaceC8749G interfaceC8749GM37529a44 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a44 == null) {
                    interfaceC8749GM37529a44 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s89 = new C8760S(interfaceC8749GM37529a44);
                c8762u31.m37531a().put(Unit.class, c8760s89);
                c8760s88 = c8760s89;
            }
            c3151c3.m29955p().put("rename", new C6186r("rename", c8770bArr47, c8760s88, new F1()));
            C6855m c6855m13 = new C6855m(c3151c3.m12255w().m37552g(), "uri");
            C8770b[] c8770bArr48 = {new C8770b(c6855m13.m29977d(), null, 2, null)};
            C8760S c8760s90 = (C8760S) c8762u31.m37531a().get(cls29);
            if (c8760s90 == null) {
                InterfaceC8749G interfaceC8749GM37529a45 = AbstractC8761T.m37529a(cls29);
                if (interfaceC8749GM37529a45 == null) {
                    interfaceC8749GM37529a45 = AbstractC8761T.m37530b(cls29, null);
                }
                C8760S c8760s91 = new C8760S(interfaceC8749GM37529a45);
                c8762u31.m37531a().put(cls29, c8760s91);
                c8760s90 = c8760s91;
            }
            C6186r c6186r14 = new C6186r("get", c8770bArr48, c8760s90, new R1());
            c6186r14.m26473l(c6855m13.m29977d());
            c6186r14.m26472k(true);
            c6855m13.m29975b(c6186r14);
            c3151c3.m29954o().put("uri", c6855m13);
            C6855m c6855m14 = new C6855m(c3151c3.m12255w().m37552g(), "size");
            C8770b[] c8770bArr49 = {new C8770b(c6855m14.m29977d(), null, 2, null)};
            C8760S c8760s92 = (C8760S) c8762u31.m37531a().get(Long.class);
            if (c8760s92 == null) {
                InterfaceC8749G interfaceC8749GM37529a46 = AbstractC8761T.m37529a(Long.class);
                if (interfaceC8749GM37529a46 == null) {
                    interfaceC8749GM37529a46 = AbstractC8761T.m37530b(Long.class, null);
                }
                C8760S c8760s93 = new C8760S(interfaceC8749GM37529a46);
                c8762u31.m37531a().put(Long.class, c8760s93);
                c8760s92 = c8760s93;
            }
            C6186r c6186r15 = new C6186r("get", c8770bArr49, c8760s92, new S1());
            c6186r15.m26473l(c6855m14.m29977d());
            c6186r15.m26472k(true);
            c6855m14.m29975b(c6186r15);
            c3151c3.m29954o().put("size", c6855m14);
            InterfaceC8764W interfaceC8764WM29952m33 = c3151c3.m29952m();
            C8770b c8770b128 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls10), Boolean.FALSE));
            if (c8770b128 == null) {
                try {
                    C8208m.a aVar153 = C8208m.f31136b;
                    objM35233b77 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls10, false, null)), G1.f4409a));
                } catch (Throwable th89) {
                    C8208m.a aVar154 = C8208m.f31136b;
                    objM35233b77 = C8208m.m35233b(AbstractC8209n.m35241a(th89));
                }
                if (C8208m.m35237f(objM35233b77)) {
                    objM35233b77 = null;
                }
                C8884d c8884dM38013c77 = (C8884d) objM35233b77;
                if (c8884dM38013c77 == null) {
                    c8884dM38013c77 = AbstractC8887g.m38013c(C8010F.m34609l(cls10));
                }
                c8770b128 = new C8770b(c8884dM38013c77, interfaceC8764WM29952m33);
            }
            C8770b[] c8770bArr50 = {c8770b128};
            C8762U c8762u32 = C8762U.f32813a;
            C8760S c8760s94 = (C8760S) c8762u32.m37531a().get(List.class);
            if (c8760s94 == null) {
                InterfaceC8749G interfaceC8749GM37529a47 = AbstractC8761T.m37529a(List.class);
                if (interfaceC8749GM37529a47 == null) {
                    interfaceC8749GM37529a47 = AbstractC8761T.m37530b(List.class, null);
                }
                C8760S c8760s95 = new C8760S(interfaceC8749GM37529a47);
                c8762u32.m37531a().put(List.class, c8760s95);
                c8760s94 = c8760s95;
            }
            c3151c3.m29955p().put("listAsRecords", new C6186r("listAsRecords", c8770bArr50, c8760s94, new H1()));
            c6741d.m29565u().add(c3151c3.m12254t());
            InterfaceC8064d interfaceC8064dM34599b4 = C8010F.m34599b(FileSystemUploadTask.class);
            AbstractC6740c abstractC6740cM29567w4 = c6741d.m29567w();
            if (abstractC6740cM29567w4 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            C2676d c2676dMo29572a4 = abstractC6740cM29567w4.mo29572a();
            String simpleName4 = AbstractC9303a.m39842b(interfaceC8064dM34599b4).getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName4, "getSimpleName(...)");
            C8770b c8770b129 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(FileSystemUploadTask.class), Boolean.FALSE));
            if (c8770b129 != null) {
                c8770b37 = c8770b129;
                cls14 = FileSystemUploadTask.class;
            } else {
                try {
                    C8208m.a aVar155 = C8208m.f31136b;
                    cls14 = FileSystemUploadTask.class;
                    try {
                        objM35233b78 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls14, false, null)), C9712j.f4489a));
                    } catch (Throwable th90) {
                        th = th90;
                        C8208m.a aVar156 = C8208m.f31136b;
                        objM35233b78 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th91) {
                    th = th91;
                    cls14 = FileSystemUploadTask.class;
                }
                if (C8208m.m35237f(objM35233b78)) {
                    objM35233b78 = null;
                }
                C8884d c8884dM38013c78 = (C8884d) objM35233b78;
                if (c8884dM38013c78 == null) {
                    c8884dM38013c78 = AbstractC8887g.m38013c(C8010F.m34609l(cls14));
                }
                c8770b37 = new C8770b(c8884dM38013c78, null);
            }
            C3151c c3151c4 = new C3151c(c2676dMo29572a4, simpleName4, interfaceC8064dM34599b4, c8770b37, c6741d.m29952m());
            C8770b[] c8770bArr51 = new C8770b[0];
            C8762U c8762u33 = C8762U.f32813a;
            C8760S c8760s96 = (C8760S) c8762u33.m37531a().get(Object.class);
            if (c8760s96 == null) {
                InterfaceC8749G interfaceC8749GM37529a48 = AbstractC8761T.m37529a(Object.class);
                if (interfaceC8749GM37529a48 == null) {
                    interfaceC8749GM37529a48 = AbstractC8761T.m37530b(Object.class, null);
                }
                C8760S c8760s97 = new C8760S(interfaceC8749GM37529a48);
                c8762u33.m37531a().put(Object.class, c8760s97);
                c8760s96 = c8760s97;
            }
            c3151c4.m12258z(new C6186r("constructor", c8770bArr51, c8760s96, new T1()));
            c3151c4.m29944d(ReactProgressBarViewManager.PROP_PROGRESS);
            C6170b c6170bM29942b8 = c3151c4.m29942b("start");
            String strM26476c8 = c6170bM29942b8.m26476c();
            InterfaceC8764W interfaceC8764WM26475b8 = c6170bM29942b8.m26475b();
            C8770b c8770b130 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls14), Boolean.FALSE));
            if (c8770b130 != null) {
                c8770b38 = c8770b130;
            } else {
                try {
                    C8208m.a aVar157 = C8208m.f31136b;
                    objM35233b79 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls14, false, null)), U1.f4430a));
                } catch (Throwable th92) {
                    C8208m.a aVar158 = C8208m.f31136b;
                    objM35233b79 = C8208m.m35233b(AbstractC8209n.m35241a(th92));
                }
                if (C8208m.m35237f(objM35233b79)) {
                    objM35233b79 = null;
                }
                C8884d c8884dM38013c79 = (C8884d) objM35233b79;
                if (c8884dM38013c79 == null) {
                    c8884dM38013c79 = AbstractC8887g.m38013c(C8010F.m34609l(cls14));
                }
                c8770b38 = new C8770b(c8884dM38013c79, interfaceC8764WM26475b8);
            }
            C8770b c8770b131 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls29), Boolean.FALSE));
            if (c8770b131 != null) {
                c8770b39 = c8770b131;
            } else {
                try {
                    C8208m.a aVar159 = C8208m.f31136b;
                    objM35233b80 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), V1.f4433a));
                } catch (Throwable th93) {
                    C8208m.a aVar160 = C8208m.f31136b;
                    objM35233b80 = C8208m.m35233b(AbstractC8209n.m35241a(th93));
                }
                if (C8208m.m35237f(objM35233b80)) {
                    objM35233b80 = null;
                }
                C8884d c8884dM38013c80 = (C8884d) objM35233b80;
                if (c8884dM38013c80 == null) {
                    c8884dM38013c80 = AbstractC8887g.m38013c(C8010F.m34609l(cls29));
                }
                c8770b39 = new C8770b(c8884dM38013c80, interfaceC8764WM26475b8);
            }
            C8770b c8770b132 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls32), Boolean.FALSE));
            if (c8770b132 != null) {
                c8770b40 = c8770b132;
            } else {
                try {
                    C8208m.a aVar161 = C8208m.f31136b;
                    cls15 = cls32;
                    try {
                        objM35233b81 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls15, false, null)), W1.f4436a));
                    } catch (Throwable th94) {
                        th = th94;
                        C8208m.a aVar162 = C8208m.f31136b;
                        objM35233b81 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th95) {
                    th = th95;
                    cls15 = cls32;
                }
                if (C8208m.m35237f(objM35233b81)) {
                    objM35233b81 = null;
                }
                C8884d c8884dM38013c81 = (C8884d) objM35233b81;
                if (c8884dM38013c81 == null) {
                    c8884dM38013c81 = AbstractC8887g.m38013c(C8010F.m34609l(cls15));
                }
                c8770b40 = new C8770b(c8884dM38013c81, interfaceC8764WM26475b8);
            }
            Class cls33 = cls12;
            C8770b c8770b133 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(UploadTaskOptions.class), Boolean.FALSE));
            if (c8770b133 == null) {
                try {
                    C8208m.a aVar163 = C8208m.f31136b;
                    cls16 = UploadTaskOptions.class;
                    try {
                        objM35233b82 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls16, false, UploadTaskOptions.C6258a.f23840b)), X1.f4439a));
                    } catch (Throwable th96) {
                        th = th96;
                        C8208m.a aVar164 = C8208m.f31136b;
                        objM35233b82 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th97) {
                    th = th97;
                    cls16 = UploadTaskOptions.class;
                }
                if (C8208m.m35237f(objM35233b82)) {
                    objM35233b82 = null;
                }
                C8884d c8884dM38013c82 = (C8884d) objM35233b82;
                if (c8884dM38013c82 == null) {
                    c8884dM38013c82 = AbstractC8887g.m38013c(C8010F.m34609l(cls16));
                }
                c8770b133 = new C8770b(c8884dM38013c82, interfaceC8764WM26475b8);
            }
            c6170bM29942b8.m26477d(new C6184p(strM26476c8, new C8770b[]{c8770b38, c8770b39, c8770b40, c8770b133}, new Y1(null)));
            InterfaceC8764W interfaceC8764WM29952m34 = c3151c4.m29952m();
            C8770b c8770b134 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls14), Boolean.FALSE));
            if (c8770b134 == null) {
                try {
                    C8208m.a aVar165 = C8208m.f31136b;
                    objM35233b83 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls14, false, null)), Z1.f4443a));
                } catch (Throwable th98) {
                    C8208m.a aVar166 = C8208m.f31136b;
                    objM35233b83 = C8208m.m35233b(AbstractC8209n.m35241a(th98));
                }
                if (C8208m.m35237f(objM35233b83)) {
                    objM35233b83 = null;
                }
                C8884d c8884dM38013c83 = (C8884d) objM35233b83;
                if (c8884dM38013c83 == null) {
                    c8884dM38013c83 = AbstractC8887g.m38013c(C8010F.m34609l(cls14));
                }
                c8770b134 = new C8770b(c8884dM38013c83, interfaceC8764WM29952m34);
            }
            C8770b[] c8770bArr52 = {c8770b134};
            C8762U c8762u34 = C8762U.f32813a;
            C8760S c8760s98 = (C8760S) c8762u34.m37531a().get(Unit.class);
            if (c8760s98 == null) {
                InterfaceC8749G interfaceC8749GM37529a49 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a49 == null) {
                    interfaceC8749GM37529a49 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s99 = new C8760S(interfaceC8749GM37529a49);
                c8762u34.m37531a().put(Unit.class, c8760s99);
                c8760s98 = c8760s99;
            }
            c3151c4.m29955p().put("cancel", new C6186r("cancel", c8770bArr52, c8760s98, new a2()));
            c6741d.m29565u().add(c3151c4.m12254t());
            InterfaceC8064d interfaceC8064dM34599b5 = C8010F.m34599b(FileSystemDownloadTask.class);
            AbstractC6740c abstractC6740cM29567w5 = c6741d.m29567w();
            if (abstractC6740cM29567w5 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            C2676d c2676dMo29572a5 = abstractC6740cM29567w5.mo29572a();
            String simpleName5 = AbstractC9303a.m39842b(interfaceC8064dM34599b5).getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName5, "getSimpleName(...)");
            C8770b c8770b135 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(FileSystemDownloadTask.class), Boolean.FALSE));
            if (c8770b135 != null) {
                c8770b41 = c8770b135;
                cls17 = FileSystemDownloadTask.class;
            } else {
                try {
                    C8208m.a aVar167 = C8208m.f31136b;
                    cls17 = FileSystemDownloadTask.class;
                    try {
                        objM35233b84 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls17, false, null)), C9715k.f4493a));
                    } catch (Throwable th99) {
                        th = th99;
                        C8208m.a aVar168 = C8208m.f31136b;
                        objM35233b84 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th100) {
                    th = th100;
                    cls17 = FileSystemDownloadTask.class;
                }
                if (C8208m.m35237f(objM35233b84)) {
                    objM35233b84 = null;
                }
                C8884d c8884dM38013c84 = (C8884d) objM35233b84;
                if (c8884dM38013c84 == null) {
                    c8884dM38013c84 = AbstractC8887g.m38013c(C8010F.m34609l(cls17));
                }
                c8770b41 = new C8770b(c8884dM38013c84, null);
            }
            C3151c c3151c5 = new C3151c(c2676dMo29572a5, simpleName5, interfaceC8064dM34599b5, c8770b41, c6741d.m29952m());
            C8770b[] c8770bArr53 = new C8770b[0];
            C8762U c8762u35 = C8762U.f32813a;
            C8760S c8760s100 = (C8760S) c8762u35.m37531a().get(Object.class);
            if (c8760s100 == null) {
                InterfaceC8749G interfaceC8749GM37529a50 = AbstractC8761T.m37529a(Object.class);
                if (interfaceC8749GM37529a50 == null) {
                    interfaceC8749GM37529a50 = AbstractC8761T.m37530b(Object.class, null);
                }
                C8760S c8760s101 = new C8760S(interfaceC8749GM37529a50);
                c8762u35.m37531a().put(Object.class, c8760s101);
                c8760s100 = c8760s101;
            }
            c3151c5.m12258z(new C6186r("constructor", c8770bArr53, c8760s100, new b2()));
            c3151c5.m29944d(ReactProgressBarViewManager.PROP_PROGRESS);
            C6170b c6170bM29942b9 = c3151c5.m29942b("start");
            String strM26476c9 = c6170bM29942b9.m26476c();
            InterfaceC8764W interfaceC8764WM26475b9 = c6170bM29942b9.m26475b();
            C8770b c8770b136 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls17), Boolean.FALSE));
            if (c8770b136 != null) {
                c8770b42 = c8770b136;
            } else {
                try {
                    C8208m.a aVar169 = C8208m.f31136b;
                    objM35233b85 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls17, false, null)), e2.f4468a));
                } catch (Throwable th101) {
                    C8208m.a aVar170 = C8208m.f31136b;
                    objM35233b85 = C8208m.m35233b(AbstractC8209n.m35241a(th101));
                }
                if (C8208m.m35237f(objM35233b85)) {
                    objM35233b85 = null;
                }
                C8884d c8884dM38013c85 = (C8884d) objM35233b85;
                if (c8884dM38013c85 == null) {
                    c8884dM38013c85 = AbstractC8887g.m38013c(C8010F.m34609l(cls17));
                }
                c8770b42 = new C8770b(c8884dM38013c85, interfaceC8764WM26475b9);
            }
            C8770b c8770b137 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(URI.class), Boolean.FALSE));
            if (c8770b137 != null) {
                c8770b43 = c8770b137;
                cls18 = URI.class;
            } else {
                try {
                    C8208m.a aVar171 = C8208m.f31136b;
                    cls18 = URI.class;
                    try {
                        objM35233b86 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls18, false, null)), f2.f4475a));
                    } catch (Throwable th102) {
                        th = th102;
                        C8208m.a aVar172 = C8208m.f31136b;
                        objM35233b86 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th103) {
                    th = th103;
                    cls18 = URI.class;
                }
                if (C8208m.m35237f(objM35233b86)) {
                    objM35233b86 = null;
                }
                C8884d c8884dM38013c86 = (C8884d) objM35233b86;
                if (c8884dM38013c86 == null) {
                    c8884dM38013c86 = AbstractC8887g.m38013c(C8010F.m34609l(cls18));
                }
                c8770b43 = new C8770b(c8884dM38013c86, interfaceC8764WM26475b9);
            }
            C8770b c8770b138 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls33), Boolean.FALSE));
            if (c8770b138 != null) {
                c8770b44 = c8770b138;
                cls19 = cls33;
            } else {
                try {
                    C8208m.a aVar173 = C8208m.f31136b;
                    cls19 = cls33;
                    try {
                        objM35233b87 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls19, false, null)), g2.f4479a));
                    } catch (Throwable th104) {
                        th = th104;
                        C8208m.a aVar174 = C8208m.f31136b;
                        objM35233b87 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th105) {
                    th = th105;
                    cls19 = cls33;
                }
                if (C8208m.m35237f(objM35233b87)) {
                    objM35233b87 = null;
                }
                C8884d c8884dM38013c87 = (C8884d) objM35233b87;
                if (c8884dM38013c87 == null) {
                    c8884dM38013c87 = AbstractC8887g.m38013c(C8010F.m34609l(cls19));
                }
                c8770b44 = new C8770b(c8884dM38013c87, interfaceC8764WM26475b9);
            }
            C8770b c8770b139 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(DownloadTaskOptions.class), Boolean.TRUE));
            if (c8770b139 != null) {
                cls20 = DownloadTaskOptions.class;
            } else {
                try {
                    C8208m.a aVar175 = C8208m.f31136b;
                    cls20 = DownloadTaskOptions.class;
                    try {
                        objM35233b88 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls20, true, DownloadTaskOptions.C6233a.f23746b)), h2.f4483a));
                    } catch (Throwable th106) {
                        th = th106;
                        C8208m.a aVar176 = C8208m.f31136b;
                        objM35233b88 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th107) {
                    th = th107;
                    cls20 = DownloadTaskOptions.class;
                }
                if (C8208m.m35237f(objM35233b88)) {
                    objM35233b88 = null;
                }
                C8884d c8884dM38013c88 = (C8884d) objM35233b88;
                if (c8884dM38013c88 == null) {
                    c8884dM38013c88 = AbstractC8887g.m38013c(C8010F.m34602e(cls20));
                }
                c8770b139 = new C8770b(c8884dM38013c88, interfaceC8764WM26475b9);
            }
            c6170bM29942b9.m26477d(new C6184p(strM26476c9, new C8770b[]{c8770b42, c8770b43, c8770b44, c8770b139}, new i2(null)));
            InterfaceC8764W interfaceC8764WM29952m35 = c3151c5.m29952m();
            C8770b c8770b140 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls17), Boolean.FALSE));
            if (c8770b140 == null) {
                try {
                    C8208m.a aVar177 = C8208m.f31136b;
                    objM35233b89 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls17, false, null)), n2.f4507a));
                } catch (Throwable th108) {
                    C8208m.a aVar178 = C8208m.f31136b;
                    objM35233b89 = C8208m.m35233b(AbstractC8209n.m35241a(th108));
                }
                if (C8208m.m35237f(objM35233b89)) {
                    objM35233b89 = null;
                }
                C8884d c8884dM38013c89 = (C8884d) objM35233b89;
                if (c8884dM38013c89 == null) {
                    c8884dM38013c89 = AbstractC8887g.m38013c(C8010F.m34609l(cls17));
                }
                c8770b140 = new C8770b(c8884dM38013c89, interfaceC8764WM29952m35);
            }
            C8770b[] c8770bArr54 = {c8770b140};
            C8762U c8762u36 = C8762U.f32813a;
            C8760S c8760s102 = (C8760S) c8762u36.m37531a().get(Map.class);
            if (c8760s102 == null) {
                InterfaceC8749G interfaceC8749GM37529a51 = AbstractC8761T.m37529a(Map.class);
                if (interfaceC8749GM37529a51 == null) {
                    interfaceC8749GM37529a51 = AbstractC8761T.m37530b(Map.class, null);
                }
                C8760S c8760s103 = new C8760S(interfaceC8749GM37529a51);
                c8762u36.m37531a().put(Map.class, c8760s103);
                c8760s102 = c8760s103;
            }
            c3151c5.m29955p().put("pause", new C6186r("pause", c8770bArr54, c8760s102, new o2()));
            C6170b c6170bM29942b10 = c3151c5.m29942b("resume");
            String strM26476c10 = c6170bM29942b10.m26476c();
            InterfaceC8764W interfaceC8764WM26475b10 = c6170bM29942b10.m26475b();
            C8770b c8770b141 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls17), Boolean.FALSE));
            if (c8770b141 != null) {
                c8770b45 = c8770b141;
            } else {
                try {
                    C8208m.a aVar179 = C8208m.f31136b;
                    objM35233b90 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls17, false, null)), j2.f4492a));
                } catch (Throwable th109) {
                    C8208m.a aVar180 = C8208m.f31136b;
                    objM35233b90 = C8208m.m35233b(AbstractC8209n.m35241a(th109));
                }
                if (C8208m.m35237f(objM35233b90)) {
                    objM35233b90 = null;
                }
                C8884d c8884dM38013c90 = (C8884d) objM35233b90;
                if (c8884dM38013c90 == null) {
                    c8884dM38013c90 = AbstractC8887g.m38013c(C8010F.m34609l(cls17));
                }
                c8770b45 = new C8770b(c8884dM38013c90, interfaceC8764WM26475b10);
            }
            C8770b c8770b142 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls18), Boolean.FALSE));
            if (c8770b142 != null) {
                c8770b46 = c8770b142;
            } else {
                try {
                    C8208m.a aVar181 = C8208m.f31136b;
                    objM35233b91 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls18, false, null)), k2.f4496a));
                } catch (Throwable th110) {
                    C8208m.a aVar182 = C8208m.f31136b;
                    objM35233b91 = C8208m.m35233b(AbstractC8209n.m35241a(th110));
                }
                if (C8208m.m35237f(objM35233b91)) {
                    objM35233b91 = null;
                }
                C8884d c8884dM38013c91 = (C8884d) objM35233b91;
                if (c8884dM38013c91 == null) {
                    c8884dM38013c91 = AbstractC8887g.m38013c(C8010F.m34609l(cls18));
                }
                c8770b46 = new C8770b(c8884dM38013c91, interfaceC8764WM26475b10);
            }
            C8770b c8770b143 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls19), Boolean.FALSE));
            if (c8770b143 != null) {
                c8770b47 = c8770b143;
            } else {
                try {
                    C8208m.a aVar183 = C8208m.f31136b;
                    objM35233b92 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls19, false, null)), l2.f4500a));
                } catch (Throwable th111) {
                    C8208m.a aVar184 = C8208m.f31136b;
                    objM35233b92 = C8208m.m35233b(AbstractC8209n.m35241a(th111));
                }
                if (C8208m.m35237f(objM35233b92)) {
                    objM35233b92 = null;
                }
                C8884d c8884dM38013c92 = (C8884d) objM35233b92;
                if (c8884dM38013c92 == null) {
                    c8884dM38013c92 = AbstractC8887g.m38013c(C8010F.m34609l(cls19));
                }
                c8770b47 = new C8770b(c8884dM38013c92, interfaceC8764WM26475b10);
            }
            C8770b c8770b144 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls29), Boolean.FALSE));
            if (c8770b144 != null) {
                c8770b48 = c8770b144;
            } else {
                try {
                    C8208m.a aVar185 = C8208m.f31136b;
                    objM35233b93 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), m2.f4504a));
                } catch (Throwable th112) {
                    C8208m.a aVar186 = C8208m.f31136b;
                    objM35233b93 = C8208m.m35233b(AbstractC8209n.m35241a(th112));
                }
                if (C8208m.m35237f(objM35233b93)) {
                    objM35233b93 = null;
                }
                C8884d c8884dM38013c93 = (C8884d) objM35233b93;
                if (c8884dM38013c93 == null) {
                    c8884dM38013c93 = AbstractC8887g.m38013c(C8010F.m34609l(cls29));
                }
                c8770b48 = new C8770b(c8884dM38013c93, interfaceC8764WM26475b10);
            }
            C8770b c8770b145 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls20), Boolean.TRUE));
            if (c8770b145 == null) {
                try {
                    C8208m.a aVar187 = C8208m.f31136b;
                    objM35233b94 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls20, true, DownloadTaskOptions.C6233a.f23746b)), c2.f4458a));
                } catch (Throwable th113) {
                    C8208m.a aVar188 = C8208m.f31136b;
                    objM35233b94 = C8208m.m35233b(AbstractC8209n.m35241a(th113));
                }
                if (C8208m.m35237f(objM35233b94)) {
                    objM35233b94 = null;
                }
                C8884d c8884dM38013c94 = (C8884d) objM35233b94;
                if (c8884dM38013c94 == null) {
                    c8884dM38013c94 = AbstractC8887g.m38013c(C8010F.m34602e(cls20));
                }
                c8770b145 = new C8770b(c8884dM38013c94, interfaceC8764WM26475b10);
            }
            c6170bM29942b10.m26477d(new C6184p(strM26476c10, new C8770b[]{c8770b45, c8770b46, c8770b47, c8770b48, c8770b145}, new d2(null)));
            InterfaceC8764W interfaceC8764WM29952m36 = c3151c5.m29952m();
            C8770b c8770b146 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls17), Boolean.FALSE));
            if (c8770b146 == null) {
                try {
                    C8208m.a aVar189 = C8208m.f31136b;
                    objM35233b95 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls17, false, null)), p2.f4513a));
                } catch (Throwable th114) {
                    C8208m.a aVar190 = C8208m.f31136b;
                    objM35233b95 = C8208m.m35233b(AbstractC8209n.m35241a(th114));
                }
                if (C8208m.m35237f(objM35233b95)) {
                    objM35233b95 = null;
                }
                C8884d c8884dM38013c95 = (C8884d) objM35233b95;
                if (c8884dM38013c95 == null) {
                    c8884dM38013c95 = AbstractC8887g.m38013c(C8010F.m34609l(cls17));
                }
                c8770b146 = new C8770b(c8884dM38013c95, interfaceC8764WM29952m36);
            }
            C8770b[] c8770bArr55 = {c8770b146};
            C8762U c8762u37 = C8762U.f32813a;
            C8760S c8760s104 = (C8760S) c8762u37.m37531a().get(Unit.class);
            if (c8760s104 == null) {
                InterfaceC8749G interfaceC8749GM37529a52 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a52 == null) {
                    interfaceC8749GM37529a52 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s105 = new C8760S(interfaceC8749GM37529a52);
                c8762u37.m37531a().put(Unit.class, c8760s105);
                c8760s104 = c8760s105;
            }
            c3151c5.m29955p().put("cancel", new C6186r("cancel", c8770bArr55, c8760s104, new q2()));
            c6741d.m29565u().add(c3151c5.m12254t());
            InterfaceC8064d interfaceC8064dM34599b6 = C8010F.m34599b(FileSystemWatcher.class);
            AbstractC6740c abstractC6740cM29567w6 = c6741d.m29567w();
            if (abstractC6740cM29567w6 == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            C2676d c2676dMo29572a6 = abstractC6740cM29567w6.mo29572a();
            String simpleName6 = AbstractC9303a.m39842b(interfaceC8064dM34599b6).getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName6, "getSimpleName(...)");
            C8770b c8770b147 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(FileSystemWatcher.class), Boolean.FALSE));
            if (c8770b147 != null) {
                c8770b49 = c8770b147;
                cls21 = FileSystemWatcher.class;
            } else {
                try {
                    C8208m.a aVar191 = C8208m.f31136b;
                    cls21 = FileSystemWatcher.class;
                    try {
                        objM35233b96 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls21, false, null)), C9718l.f4497a));
                    } catch (Throwable th115) {
                        th = th115;
                        C8208m.a aVar192 = C8208m.f31136b;
                        objM35233b96 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th116) {
                    th = th116;
                    cls21 = FileSystemWatcher.class;
                }
                if (C8208m.m35237f(objM35233b96)) {
                    objM35233b96 = null;
                }
                C8884d c8884dM38013c96 = (C8884d) objM35233b96;
                if (c8884dM38013c96 == null) {
                    c8884dM38013c96 = AbstractC8887g.m38013c(C8010F.m34609l(cls21));
                }
                c8770b49 = new C8770b(c8884dM38013c96, null);
            }
            C3151c c3151c6 = new C3151c(c2676dMo29572a6, simpleName6, interfaceC8064dM34599b6, c8770b49, c6741d.m29952m());
            c3151c6.m29944d("change");
            InterfaceC8764W interfaceC8764WM29952m37 = c3151c6.m29952m();
            C8770b c8770b148 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(Uri.class), Boolean.FALSE));
            if (c8770b148 != null) {
                c8770b50 = c8770b148;
            } else {
                try {
                    C8208m.a aVar193 = C8208m.f31136b;
                    cls22 = Uri.class;
                    try {
                        objM35233b97 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls22, false, null)), r2.f4518a));
                    } catch (Throwable th117) {
                        th = th117;
                        C8208m.a aVar194 = C8208m.f31136b;
                        objM35233b97 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th118) {
                    th = th118;
                    cls22 = Uri.class;
                }
                if (C8208m.m35237f(objM35233b97)) {
                    objM35233b97 = null;
                }
                C8884d c8884dM38013c97 = (C8884d) objM35233b97;
                if (c8884dM38013c97 == null) {
                    c8884dM38013c97 = AbstractC8887g.m38013c(C8010F.m34609l(cls22));
                }
                c8770b50 = new C8770b(c8884dM38013c97, interfaceC8764WM29952m37);
            }
            C8770b c8770b149 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(WatchOptions.class), Boolean.TRUE));
            if (c8770b149 == null) {
                try {
                    C8208m.a aVar195 = C8208m.f31136b;
                    cls23 = WatchOptions.class;
                    try {
                        objM35233b98 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls23, true, WatchOptions.C6261a.f23846b)), s2.f4521a));
                    } catch (Throwable th119) {
                        th = th119;
                        C8208m.a aVar196 = C8208m.f31136b;
                        objM35233b98 = C8208m.m35233b(AbstractC8209n.m35241a(th));
                    }
                } catch (Throwable th120) {
                    th = th120;
                    cls23 = WatchOptions.class;
                }
                if (C8208m.m35237f(objM35233b98)) {
                    objM35233b98 = null;
                }
                C8884d c8884dM38013c98 = (C8884d) objM35233b98;
                if (c8884dM38013c98 == null) {
                    c8884dM38013c98 = AbstractC8887g.m38013c(C8010F.m34602e(cls23));
                }
                c8770b149 = new C8770b(c8884dM38013c98, interfaceC8764WM29952m37);
            }
            C8770b[] c8770bArr56 = {c8770b50, c8770b149};
            C8762U c8762u38 = C8762U.f32813a;
            C8760S c8760s106 = (C8760S) c8762u38.m37531a().get(Object.class);
            if (c8760s106 == null) {
                InterfaceC8749G interfaceC8749GM37529a53 = AbstractC8761T.m37529a(Object.class);
                if (interfaceC8749GM37529a53 == null) {
                    interfaceC8749GM37529a53 = AbstractC8761T.m37530b(Object.class, null);
                }
                C8760S c8760s107 = new C8760S(interfaceC8749GM37529a53);
                c8762u38.m37531a().put(Object.class, c8760s107);
                c8760s106 = c8760s107;
            }
            c3151c6.m12258z(new C6186r("constructor", c8770bArr56, c8760s106, new t2()));
            InterfaceC8764W interfaceC8764WM29952m38 = c3151c6.m29952m();
            C8770b c8770b150 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls21), Boolean.FALSE));
            if (c8770b150 == null) {
                try {
                    C8208m.a aVar197 = C8208m.f31136b;
                    objM35233b99 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls21, false, null)), u2.f4529a));
                } catch (Throwable th121) {
                    C8208m.a aVar198 = C8208m.f31136b;
                    objM35233b99 = C8208m.m35233b(AbstractC8209n.m35241a(th121));
                }
                if (C8208m.m35237f(objM35233b99)) {
                    objM35233b99 = null;
                }
                C8884d c8884dM38013c99 = (C8884d) objM35233b99;
                if (c8884dM38013c99 == null) {
                    c8884dM38013c99 = AbstractC8887g.m38013c(C8010F.m34609l(cls21));
                }
                c8770b150 = new C8770b(c8884dM38013c99, interfaceC8764WM29952m38);
            }
            C8770b[] c8770bArr57 = {c8770b150};
            C8762U c8762u39 = C8762U.f32813a;
            C8760S c8760s108 = (C8760S) c8762u39.m37531a().get(Unit.class);
            if (c8760s108 == null) {
                InterfaceC8749G interfaceC8749GM37529a54 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a54 == null) {
                    interfaceC8749GM37529a54 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s109 = new C8760S(interfaceC8749GM37529a54);
                c8762u39.m37531a().put(Unit.class, c8760s109);
                c8760s108 = c8760s109;
            }
            c3151c6.m29955p().put("start", new C6186r("start", c8770bArr57, c8760s108, new v2()));
            InterfaceC8764W interfaceC8764WM29952m39 = c3151c6.m29952m();
            C8770b c8770b151 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(cls21), Boolean.FALSE));
            if (c8770b151 == null) {
                try {
                    C8208m.a aVar199 = C8208m.f31136b;
                    objM35233b100 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(cls21, false, null)), w2.f4538a));
                } catch (Throwable th122) {
                    C8208m.a aVar200 = C8208m.f31136b;
                    objM35233b100 = C8208m.m35233b(AbstractC8209n.m35241a(th122));
                }
                Object obj = objM35233b100;
                if (C8208m.m35237f(obj)) {
                    obj = null;
                }
                C8884d c8884dM38013c100 = (C8884d) obj;
                if (c8884dM38013c100 == null) {
                    c8884dM38013c100 = AbstractC8887g.m38013c(C8010F.m34609l(cls21));
                }
                c8770b151 = new C8770b(c8884dM38013c100, interfaceC8764WM29952m39);
            }
            C8770b[] c8770bArr58 = {c8770b151};
            C8762U c8762u40 = C8762U.f32813a;
            C8760S c8760s110 = (C8760S) c8762u40.m37531a().get(Unit.class);
            if (c8760s110 == null) {
                InterfaceC8749G interfaceC8749GM37529a55 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a55 == null) {
                    interfaceC8749GM37529a55 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s111 = new C8760S(interfaceC8749GM37529a55);
                c8762u40.m37531a().put(Unit.class, c8760s111);
                c8760s110 = c8760s111;
            }
            c3151c6.m29955p().put("stop", new C6186r("stop", c8770bArr58, c8760s110, new x2()));
            c6741d.m29565u().add(c3151c6.m12254t());
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th123) {
            AbstractC9476a.m40300d();
            throw th123;
        }
    }
}
