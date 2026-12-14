package expo.modules.filesystem;

import android.net.Uri;
import android.os.FileObserver;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import expo.modules.kotlin.sharedobjects.SharedObject;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8009E;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.AbstractC8136b;
import kotlin.time.C8135a;
import p139L6.AbstractC1352t;
import p139L6.C1329K;
import p139L6.C1330L;
import p139L6.C1331M;
import p139L6.C1332N;
import p178O9.EnumC1888b;
import p190P9.AbstractC1977Z;
import p190P9.AbstractC2007k;
import p190P9.InterfaceC1931B0;
import p190P9.InterfaceC1956O;
import p259V6.C2676d;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001:\u000659[\\<@B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\u001a\u0010\u0015\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J+\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00132\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u0013H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010 \u001a\u00020\f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u00132\u0006\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010!JG\u0010+\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\u00122\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010*\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010.\u001a\u00020\u00122\b\u0010-\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b.\u0010/J!\u00100\u001a\u00020'*\b\u0012\u0004\u0012\u00020\u00160\u00132\u0006\u0010$\u001a\u00020\u0012H\u0002¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\f¢\u0006\u0004\b2\u0010\u0010J\r\u00103\u001a\u00020\f¢\u0006\u0004\b3\u0010\u0010R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010E\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR@\u0010W\u001a.\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140S0Rj\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140S`T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00190S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006]"}, m34231d2 = {"Lexpo/modules/filesystem/FileSystemWatcher;", "Lexpo/modules/kotlin/sharedobjects/SharedObject;", "LV6/d;", "appContext", "Landroid/net/Uri;", "uri", "Lexpo/modules/filesystem/WatchOptions;", "options", "<init>", "(LV6/d;Landroid/net/Uri;Lexpo/modules/filesystem/WatchOptions;)V", "Lexpo/modules/filesystem/FileSystemWatcher$e;", "event", "", "L1", "(Lexpo/modules/filesystem/FileSystemWatcher$e;)V", "K1", "()V", "", "", "", "Lexpo/modules/filesystem/FileSystemWatcher$c;", "eventsSnapshot", "Lexpo/modules/filesystem/FileSystemWatcher$a;", "M1", "(Ljava/util/Map;)Ljava/util/List;", "Lexpo/modules/filesystem/FileSystemWatcher$d;", "moveFromEvents", "mergedEvents", "Lexpo/modules/filesystem/FileSystemWatcher$b;", "H1", "(Ljava/util/List;Ljava/util/List;)Lexpo/modules/filesystem/FileSystemWatcher$b;", "pairedMoves", "I1", "(Ljava/util/List;Lexpo/modules/filesystem/FileSystemWatcher$b;)V", "Lexpo/modules/filesystem/WatchEventType;", "type", "path", "", "isDirectory", "Lexpo/modules/filesystem/FileSystemWatcher$f;", "flags", "newPath", "newPathIsDirectory", "q1", "(Lexpo/modules/filesystem/WatchEventType;Ljava/lang/String;ZILjava/lang/String;Ljava/lang/Boolean;)V", "changedPath", "m1", "(Ljava/lang/String;)Ljava/lang/String;", "J1", "(Ljava/util/List;Ljava/lang/String;)I", "start", "stop", "LP9/O;", "c", "LP9/O;", "backgroundCoroutineScope", "Ljava/io/File;", "d", "Ljava/io/File;", "watchedFile", "e", "Landroid/net/Uri;", "watchedUri", "Lkotlin/time/a;", "f", "J", "debounceDuration", "i", "Z", "isWatchingDirectory", "", "n", "Ljava/lang/Object;", "lock", "Landroid/os/FileObserver;", "o", "Landroid/os/FileObserver;", "observer", "LP9/B0;", "p", "LP9/B0;", "debounceJob", "Ljava/util/LinkedHashMap;", "", "Lkotlin/collections/LinkedHashMap;", "q", "Ljava/util/LinkedHashMap;", "pendingEvents", "r", "Ljava/util/List;", "pendingMoveFrom", "a", "b", "expo-file-system_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class FileSystemWatcher extends SharedObject {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final InterfaceC1956O backgroundCoroutineScope;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final File watchedFile;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Uri watchedUri;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final long debounceDuration;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final boolean isWatchingDirectory;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Object lock;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private FileObserver observer;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private InterfaceC1931B0 debounceJob;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final LinkedHashMap pendingEvents;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final List pendingMoveFrom;

    /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemWatcher$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C6246a {

        /* JADX INFO: renamed from: a */
        private final String f23815a;

        /* JADX INFO: renamed from: b */
        private final int f23816b;

        /* JADX INFO: renamed from: c */
        private final boolean f23817c;

        public /* synthetic */ C6246a(String str, int i10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10, z10);
        }

        /* JADX INFO: renamed from: a */
        public final String m26817a() {
            return this.f23815a;
        }

        /* JADX INFO: renamed from: b */
        public final int m26818b() {
            return this.f23816b;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m26819c() {
            return this.f23817c;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m26820d(C6247b pairedMoves) {
            Intrinsics.checkNotNullParameter(pairedMoves, "pairedMoves");
            if (this.f23815a != null) {
                return pairedMoves.m26822b().contains(this.f23815a) || pairedMoves.m26821a().contains(this.f23815a);
            }
            return false;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C6246a)) {
                return false;
            }
            C6246a c6246a = (C6246a) obj;
            return Intrinsics.m34617b(this.f23815a, c6246a.f23815a) && C6251f.m26836d(this.f23816b, c6246a.f23816b) && this.f23817c == c6246a.f23817c;
        }

        public int hashCode() {
            String str = this.f23815a;
            return ((((str == null ? 0 : str.hashCode()) * 31) + C6251f.m26837e(this.f23816b)) * 31) + Boolean.hashCode(this.f23817c);
        }

        public String toString() {
            return "MergedEvent(changedPath=" + this.f23815a + ", flags=" + C6251f.m26846n(this.f23816b) + ", isDirectory=" + this.f23817c + ")";
        }

        private C6246a(String str, int i10, boolean z10) {
            this.f23815a = str;
            this.f23816b = i10;
            this.f23817c = z10;
        }
    }

    /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemWatcher$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C6248c {

        /* JADX INFO: renamed from: a */
        private final C6250e f23820a;

        /* JADX INFO: renamed from: b */
        private final boolean f23821b;

        public C6248c(C6250e event, boolean z10) {
            Intrinsics.checkNotNullParameter(event, "event");
            this.f23820a = event;
            this.f23821b = z10;
        }

        /* JADX INFO: renamed from: a */
        public final int m26823a() {
            return this.f23820a.m26828b();
        }

        /* JADX INFO: renamed from: b */
        public final boolean m26824b() {
            return this.f23821b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C6248c)) {
                return false;
            }
            C6248c c6248c = (C6248c) obj;
            return Intrinsics.m34617b(this.f23820a, c6248c.f23820a) && this.f23821b == c6248c.f23821b;
        }

        public int hashCode() {
            return (this.f23820a.hashCode() * 31) + Boolean.hashCode(this.f23821b);
        }

        public String toString() {
            return "PendingEvent(event=" + this.f23820a + ", isDirectory=" + this.f23821b + ")";
        }
    }

    /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemWatcher$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C6249d {

        /* JADX INFO: renamed from: a */
        private final String f23822a;

        /* JADX INFO: renamed from: b */
        private final boolean f23823b;

        public C6249d(String path, boolean z10) {
            Intrinsics.checkNotNullParameter(path, "path");
            this.f23822a = path;
            this.f23823b = z10;
        }

        /* JADX INFO: renamed from: a */
        public final String m26825a() {
            return this.f23822a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m26826b() {
            return this.f23823b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C6249d)) {
                return false;
            }
            C6249d c6249d = (C6249d) obj;
            return Intrinsics.m34617b(this.f23822a, c6249d.f23822a) && this.f23823b == c6249d.f23823b;
        }

        public int hashCode() {
            return (this.f23822a.hashCode() * 31) + Boolean.hashCode(this.f23823b);
        }

        public String toString() {
            return "PendingMove(path=" + this.f23822a + ", isDirectory=" + this.f23823b + ")";
        }
    }

    /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemWatcher$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C6250e {

        /* JADX INFO: renamed from: a */
        private final int f23824a;

        /* JADX INFO: renamed from: b */
        private final String f23825b;

        public /* synthetic */ C6250e(int i10, String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, str);
        }

        /* JADX INFO: renamed from: a */
        public final String m26827a() {
            return this.f23825b;
        }

        /* JADX INFO: renamed from: b */
        public final int m26828b() {
            return this.f23824a;
        }

        /* JADX INFO: renamed from: c */
        public final WatchEventType m26829c() {
            return C6251f.m26842j(this.f23824a) ? WatchEventType.DELETED : WatchEventType.RENAMED;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m26830d() {
            return C6251f.m26839g(this.f23824a);
        }

        /* JADX INFO: renamed from: e */
        public final boolean m26831e() {
            return C6251f.m26843k(this.f23824a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C6250e)) {
                return false;
            }
            C6250e c6250e = (C6250e) obj;
            return C6251f.m26836d(this.f23824a, c6250e.f23824a) && Intrinsics.m34617b(this.f23825b, c6250e.f23825b);
        }

        /* JADX INFO: renamed from: f */
        public final boolean m26832f(File watchedFile, boolean z10) {
            Intrinsics.checkNotNullParameter(watchedFile, "watchedFile");
            if (C6251f.m26838f(this.f23824a)) {
                return true;
            }
            return this.f23825b != null ? new File(watchedFile, this.f23825b).isDirectory() : z10;
        }

        public int hashCode() {
            int iM26837e = C6251f.m26837e(this.f23824a) * 31;
            String str = this.f23825b;
            return iM26837e + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "RawWatchEvent(flags=" + C6251f.m26846n(this.f23824a) + ", changedPath=" + this.f23825b + ")";
        }

        private C6250e(int i10, String str) {
            this.f23824a = i10;
            this.f23825b = str;
        }
    }

    /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemWatcher$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C6252g extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f23828a;

        C6252g(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return FileSystemWatcher.this.new C6252g(interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((C6252g) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f23828a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                long jM35044m = C8135a.m35044m(FileSystemWatcher.this.debounceDuration);
                this.f23828a = 1;
                if (AbstractC1977Z.m7689a(jM35044m, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            FileSystemWatcher.this.m26808K1();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemWatcher$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class FileObserverC6253h extends FileObserver {
        FileObserverC6253h(String str) {
            super(str, 4034);
        }

        @Override // android.os.FileObserver
        public void onEvent(int i10, String str) {
            FileSystemWatcher.this.m26809L1(new C6250e(C6251f.m26834b(i10), str, null));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileSystemWatcher(C2676d appContext, Uri uri, WatchOptions watchOptions) throws C1329K, C1332N, C1331M, C1330L {
        long jM35070k;
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.backgroundCoroutineScope = appContext.m10367o();
        if (watchOptions != null) {
            long debounce = watchOptions.getDebounce();
            C8135a.a aVar = C8135a.f30947b;
            jM35070k = AbstractC8136b.m35070k(debounce, EnumC1888b.MILLISECONDS);
        } else {
            jM35070k = AbstractC1352t.f4553a;
        }
        this.debounceDuration = jM35070k;
        this.lock = new Object();
        this.pendingEvents = new LinkedHashMap();
        this.pendingMoveFrom = new ArrayList();
        if (!Intrinsics.m34617b(uri.getScheme(), "file")) {
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            throw new C1332N(string);
        }
        String path = uri.getPath();
        if (path == null) {
            String string2 = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            throw new C1331M(string2);
        }
        File file = new File(path);
        this.watchedFile = file;
        if (!file.exists()) {
            throw new C1329K(path);
        }
        if (!file.canRead()) {
            throw new C1330L(path);
        }
        this.watchedUri = Uri.fromFile(file);
        this.isWatchingDirectory = file.isDirectory();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.Set, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3, types: [expo.modules.filesystem.FileSystemWatcher$d] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX INFO: renamed from: H1 */
    private final C6247b m26805H1(List moveFromEvents, List mergedEvents) {
        ?? c6249d;
        ArrayList arrayList = new ArrayList();
        Iterator it = mergedEvents.iterator();
        while (true) {
            c6249d = 0;
            c6249d = 0;
            if (!it.hasNext()) {
                break;
            }
            C6246a c6246a = (C6246a) it.next();
            String strM26817a = c6246a.m26817a();
            if (strM26817a != null) {
                if (!C6251f.m26841i(c6246a.m26818b())) {
                    strM26817a = null;
                }
                if (strM26817a != null) {
                    c6249d = new C6249d(strM26817a, c6246a.m26819c());
                }
            }
            if (c6249d != 0) {
                arrayList.add(c6249d);
            }
        }
        C6247b c6247b = new C6247b(c6249d, c6249d, 3, c6249d);
        int iMin = Math.min(moveFromEvents.size(), arrayList.size());
        for (int i10 = 0; i10 < iMin; i10++) {
            C6249d c6249d2 = (C6249d) moveFromEvents.get(i10);
            C6249d c6249d3 = (C6249d) arrayList.get(i10);
            m26815q1(WatchEventType.RENAMED, m26814m1(c6249d2.m26825a()), c6249d2.m26826b(), C6251f.m26845m(m26807J1(mergedEvents, c6249d2.m26825a()), m26807J1(mergedEvents, c6249d3.m26825a())), m26814m1(c6249d3.m26825a()), Boolean.valueOf(c6249d3.m26826b()));
            c6247b.m26822b().add(c6249d2.m26825a());
            c6247b.m26821a().add(c6249d3.m26825a());
        }
        return c6247b;
    }

    /* JADX INFO: renamed from: I1 */
    private final void m26806I1(List mergedEvents, C6247b pairedMoves) {
        Iterator it = mergedEvents.iterator();
        while (it.hasNext()) {
            C6246a c6246a = (C6246a) it.next();
            if (!c6246a.m26820d(pairedMoves)) {
                Iterator it2 = C6251f.m26847o(c6246a.m26818b()).iterator();
                while (it2.hasNext()) {
                    m26816v1(this, (WatchEventType) it2.next(), m26814m1(c6246a.m26817a()), c6246a.m26819c(), c6246a.m26818b(), null, null, 48, null);
                }
            }
        }
    }

    /* JADX INFO: renamed from: J1 */
    private final int m26807J1(List list, String str) {
        Object next;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.m34617b(((C6246a) next).m26817a(), str));
        C6246a c6246a = (C6246a) next;
        return c6246a != null ? c6246a.m26818b() : C6251f.f23826a.m26848a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K1 */
    public final void m26808K1() {
        List listT0;
        C8009E c8009e = new C8009E();
        synchronized (this.lock) {
            try {
                LinkedHashMap linkedHashMap = this.pendingEvents;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(AbstractC7944L.m34329e(linkedHashMap.size()));
                for (Object obj : linkedHashMap.entrySet()) {
                    linkedHashMap2.put(((Map.Entry) obj).getKey(), CollectionsKt.m34262T0((Iterable) ((Map.Entry) obj).getValue()));
                }
                c8009e.f30725a = linkedHashMap2;
                listT0 = CollectionsKt.m34262T0(this.pendingMoveFrom);
                this.pendingEvents.clear();
                this.pendingMoveFrom.clear();
                this.debounceJob = null;
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
        List listM26810M1 = m26810M1((Map) c8009e.f30725a);
        m26806I1(listM26810M1, m26805H1(listT0, listM26810M1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L1 */
    public final void m26809L1(C6250e event) {
        if (event.m26830d()) {
            return;
        }
        if (event.m26831e()) {
            WatchEventType watchEventTypeM26829c = event.m26829c();
            String string = this.watchedUri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            m26816v1(this, watchEventTypeM26829c, string, this.isWatchingDirectory, event.m26828b(), null, null, 48, null);
            stop();
            return;
        }
        boolean zM26832f = event.m26832f(this.watchedFile, this.isWatchingDirectory);
        synchronized (this.lock) {
            try {
                if (C6251f.m26840h(event.m26828b()) && event.m26827a() != null) {
                    this.pendingMoveFrom.add(new C6249d(event.m26827a(), zM26832f));
                }
                LinkedHashMap linkedHashMap = this.pendingEvents;
                String strM26827a = event.m26827a();
                Object arrayList = linkedHashMap.get(strM26827a);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(strM26827a, arrayList);
                }
                ((List) arrayList).add(new C6248c(event, zM26832f));
                InterfaceC1931B0 interfaceC1931B0 = this.debounceJob;
                if (interfaceC1931B0 != null) {
                    InterfaceC1931B0.a.m7488b(interfaceC1931B0, null, 1, null);
                }
                this.debounceJob = AbstractC2007k.m7755d(this.backgroundCoroutineScope, null, null, new C6252g(null), 3, null);
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: M1 */
    private final List m26810M1(Map eventsSnapshot) {
        ArrayList arrayList = new ArrayList(eventsSnapshot.size());
        for (Map.Entry entry : eventsSnapshot.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            int iM26848a = C6251f.f23826a.m26848a();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                iM26848a = C6251f.m26845m(iM26848a, ((C6248c) it.next()).m26823a());
            }
            boolean z10 = false;
            if (list == null || !list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (((C6248c) it2.next()).m26824b()) {
                        z10 = true;
                        break;
                    }
                }
            }
            arrayList.add(new C6246a(str, iM26848a, z10, null));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: m1 */
    private final String m26814m1(String changedPath) {
        if (changedPath == null) {
            String string = this.watchedUri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        String string2 = Uri.fromFile(new File(this.watchedFile, changedPath)).toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    /* JADX INFO: renamed from: q1 */
    private final void m26815q1(WatchEventType type, String path, boolean isDirectory, int flags, String newPath, Boolean newPathIsDirectory) {
        Boolean boolValueOf;
        if (newPath != null) {
            boolValueOf = Boolean.valueOf(newPathIsDirectory != null ? newPathIsDirectory.booleanValue() : isDirectory);
        } else {
            boolValueOf = null;
        }
        m26947h("change", new WatchEventPayload(type, path, isDirectory, flags, newPath, boolValueOf));
    }

    /* JADX INFO: renamed from: v1 */
    static /* synthetic */ void m26816v1(FileSystemWatcher fileSystemWatcher, WatchEventType watchEventType, String str, boolean z10, int i10, String str2, Boolean bool, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            str2 = null;
        }
        if ((i11 & 32) != 0) {
            bool = null;
        }
        fileSystemWatcher.m26815q1(watchEventType, str, z10, i10, str2, bool);
    }

    public final void start() {
        if (this.observer != null) {
            return;
        }
        FileObserverC6253h fileObserverC6253h = new FileObserverC6253h(this.watchedFile.getPath());
        fileObserverC6253h.startWatching();
        this.observer = fileObserverC6253h;
    }

    public final void stop() {
        FileObserver fileObserver = this.observer;
        if (fileObserver != null) {
            fileObserver.stopWatching();
        }
        this.observer = null;
        synchronized (this.lock) {
            try {
                InterfaceC1931B0 interfaceC1931B0 = this.debounceJob;
                if (interfaceC1931B0 != null) {
                    InterfaceC1931B0.a.m7488b(interfaceC1931B0, null, 1, null);
                }
                this.debounceJob = null;
                this.pendingEvents.clear();
                this.pendingMoveFrom.clear();
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemWatcher$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C6247b {

        /* JADX INFO: renamed from: a */
        private final Set f23818a;

        /* JADX INFO: renamed from: b */
        private final Set f23819b;

        public C6247b(Set sources, Set destinations) {
            Intrinsics.checkNotNullParameter(sources, "sources");
            Intrinsics.checkNotNullParameter(destinations, "destinations");
            this.f23818a = sources;
            this.f23819b = destinations;
        }

        /* JADX INFO: renamed from: a */
        public final Set m26821a() {
            return this.f23819b;
        }

        /* JADX INFO: renamed from: b */
        public final Set m26822b() {
            return this.f23818a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C6247b)) {
                return false;
            }
            C6247b c6247b = (C6247b) obj;
            return Intrinsics.m34617b(this.f23818a, c6247b.f23818a) && Intrinsics.m34617b(this.f23819b, c6247b.f23819b);
        }

        public int hashCode() {
            return (this.f23818a.hashCode() * 31) + this.f23819b.hashCode();
        }

        public String toString() {
            return "PairedMoves(sources=" + this.f23818a + ", destinations=" + this.f23819b + ")";
        }

        public /* synthetic */ C6247b(Set set, Set set2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? new LinkedHashSet() : set, (i10 & 2) != 0 ? new LinkedHashSet() : set2);
        }
    }

    /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemWatcher$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C6251f {

        /* JADX INFO: renamed from: a */
        public static final a f23826a = new a(null);

        /* JADX INFO: renamed from: b */
        private static final int f23827b = m26834b(0);

        /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemWatcher$f$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final int m26848a() {
                return C6251f.f23827b;
            }

            private a() {
            }
        }

        /* JADX INFO: renamed from: c */
        public static final boolean m26835c(int i10, int i11) {
            return (i10 & i11) != 0;
        }

        /* JADX INFO: renamed from: d */
        public static final boolean m26836d(int i10, int i11) {
            return i10 == i11;
        }

        /* JADX INFO: renamed from: e */
        public static int m26837e(int i10) {
            return Integer.hashCode(i10);
        }

        /* JADX INFO: renamed from: f */
        public static final boolean m26838f(int i10) {
            return m26835c(i10, 1073741824);
        }

        /* JADX INFO: renamed from: g */
        public static final boolean m26839g(int i10) {
            return i10 == 0;
        }

        /* JADX INFO: renamed from: h */
        public static final boolean m26840h(int i10) {
            return m26835c(i10, 64);
        }

        /* JADX INFO: renamed from: i */
        public static final boolean m26841i(int i10) {
            return m26835c(i10, 128);
        }

        /* JADX INFO: renamed from: j */
        public static final boolean m26842j(int i10) {
            return m26835c(i10, UserVerificationMethods.USER_VERIFY_ALL);
        }

        /* JADX INFO: renamed from: k */
        public static final boolean m26843k(int i10) {
            return m26842j(i10) || m26844l(i10);
        }

        /* JADX INFO: renamed from: l */
        public static final boolean m26844l(int i10) {
            return m26835c(i10, 2048);
        }

        /* JADX INFO: renamed from: m */
        public static final int m26845m(int i10, int i11) {
            return m26834b(i10 | i11);
        }

        /* JADX INFO: renamed from: n */
        public static String m26846n(int i10) {
            return "WatchEventFlags(rawValue=" + i10 + ")";
        }

        /* JADX INFO: renamed from: o */
        public static final List m26847o(int i10) {
            ArrayList arrayList = new ArrayList();
            if (m26835c(i10, UserVerificationMethods.USER_VERIFY_HANDPRINT)) {
                arrayList.add(WatchEventType.CREATED);
            }
            if (m26835c(i10, 2)) {
                arrayList.add(WatchEventType.MODIFIED);
            }
            if (m26835c(i10, UserVerificationMethods.USER_VERIFY_NONE)) {
                arrayList.add(WatchEventType.DELETED);
            }
            if (m26840h(i10) || m26841i(i10)) {
                arrayList.add(WatchEventType.RENAMED);
            }
            return arrayList.isEmpty() ? CollectionsKt.m34519e(WatchEventType.MODIFIED) : arrayList;
        }

        /* JADX INFO: renamed from: b */
        public static int m26834b(int i10) {
            return i10;
        }
    }
}
