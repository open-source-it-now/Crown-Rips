package io.sentry.android.replay;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import io.sentry.AbstractC7487l;
import io.sentry.C6917A1;
import io.sentry.C7725w3;
import io.sentry.C7730x3;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC7411e0;
import io.sentry.android.replay.video.C7338a;
import io.sentry.android.replay.video.C7340c;
import io.sentry.protocol.C7574x;
import io.sentry.rrweb.AbstractC7616b;
import io.sentry.util.AbstractC7686i;
import io.sentry.util.C7678a;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.C8009E;
import kotlin.jvm.internal.C8015K;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import kotlin.ranges.C8054d;
import kotlin.sequences.Sequence;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import p462l8.AbstractC8202g;
import p462l8.AbstractC8213r;
import p485n8.AbstractC8343a;
import p573u8.AbstractC9148c;
import p573u8.AbstractC9154i;
import p573u8.AbstractC9163r;
import p585v8.AbstractC9251a;

/* JADX INFO: renamed from: io.sentry.android.replay.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7290i implements Closeable {

    /* JADX INFO: renamed from: r */
    public static final a f28718r = new a(null);

    /* JADX INFO: renamed from: s */
    public static final int f28719s = 8;

    /* JADX INFO: renamed from: a */
    private final C7725w3 f28720a;

    /* JADX INFO: renamed from: b */
    private final C7574x f28721b;

    /* JADX INFO: renamed from: c */
    private final AtomicBoolean f28722c;

    /* JADX INFO: renamed from: d */
    private final C7678a f28723d;

    /* JADX INFO: renamed from: e */
    private final C7678a f28724e;

    /* JADX INFO: renamed from: f */
    private final C7678a f28725f;

    /* JADX INFO: renamed from: i */
    private C7340c f28726i;

    /* JADX INFO: renamed from: n */
    private final Lazy f28727n;

    /* JADX INFO: renamed from: o */
    private final List f28728o;

    /* JADX INFO: renamed from: p */
    private final LinkedHashMap f28729p;

    /* JADX INFO: renamed from: q */
    private final Lazy f28730q;

    /* JADX INFO: renamed from: io.sentry.android.replay.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: io.sentry.android.replay.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9618a implements Comparator {
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC8343a.m35919a(Long.valueOf(((C7291j) obj).m31682c()), Long.valueOf(((C7291j) obj2).m31682c()));
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.i$a$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b implements Comparator {
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC8343a.m35919a(Long.valueOf(((AbstractC7616b) obj).m33139e()), Long.valueOf(((AbstractC7616b) obj2).m33139e()));
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static final boolean m31673b(C7290i c7290i, File file, String str) throws Exception {
            Intrinsics.m34619d(str);
            if (StringsKt.m35021v(str, ".jpg", false, 2, null)) {
                File file2 = new File(file, str);
                Long lO = StringsKt.m34841o(AbstractC9154i.m39347u(file2));
                if (lO != null) {
                    C7290i.m31661j(c7290i, file2, lO.longValue(), null, 4, null);
                }
            }
            return false;
        }

        /* JADX WARN: Code duplicated, block: B:90:0x0204  */
        /* JADX INFO: renamed from: c */
        public final C7282d m31674c(C7725w3 options, C7574x replayId, Function1 function1) throws IOException {
            Date dateM32408e;
            C7730x3.b bVarValueOf;
            C7282d c7282d;
            final C7290i c7290i;
            List listM;
            String str = "";
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(replayId, "replayId");
            File fileM31675d = m31675d(options, replayId);
            File file = new File(fileM31675d, ".ongoing_segment");
            if (!file.exists()) {
                options.getLogger().mo30530c(EnumC7422f3.DEBUG, "No ongoing segment found for replay: %s", replayId);
                AbstractC7686i.m33389a(fileM31675d);
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), Charsets.UTF_8), 8192);
            try {
                Iterator it = AbstractC9163r.m39354e(bufferedReader).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    List listSplit$default = StringsKt.split$default((String) it.next(), new String[]{"="}, false, 2, 2, null);
                    Pair pairM35247a = AbstractC8213r.m35247a((String) listSplit$default.get(0), (String) listSplit$default.get(1));
                    linkedHashMap.put(pairM35247a.m34239c(), pairM35247a.m34240d());
                }
                AbstractC9148c.m39313a(bufferedReader, null);
                String str2 = (String) linkedHashMap.get("config.height");
                Integer intOrNull = str2 != null ? StringsKt.toIntOrNull(str2) : null;
                String str3 = (String) linkedHashMap.get("config.width");
                Integer intOrNull2 = str3 != null ? StringsKt.toIntOrNull(str3) : null;
                String str4 = (String) linkedHashMap.get("config.frame-rate");
                Integer intOrNull3 = str4 != null ? StringsKt.toIntOrNull(str4) : null;
                String str5 = (String) linkedHashMap.get("config.bit-rate");
                Integer intOrNull4 = str5 != null ? StringsKt.toIntOrNull(str5) : null;
                String str6 = (String) linkedHashMap.get("segment.id");
                Integer intOrNull5 = str6 != null ? StringsKt.toIntOrNull(str6) : null;
                try {
                    String str7 = (String) linkedHashMap.get("segment.timestamp");
                    if (str7 == null) {
                        str7 = "";
                    }
                    dateM32408e = AbstractC7487l.m32409f(str7);
                } catch (Throwable unused) {
                    dateM32408e = null;
                }
                try {
                    String str8 = (String) linkedHashMap.get("replay.type");
                    if (str8 != null) {
                        str = str8;
                    }
                    bVarValueOf = C7730x3.b.valueOf(str);
                } catch (Throwable unused2) {
                    bVarValueOf = null;
                }
                if (intOrNull == null || intOrNull2 == null || intOrNull3 == null || intOrNull4 == null || intOrNull5 == null) {
                    c7282d = null;
                } else {
                    c7282d = null;
                    if (intOrNull5.intValue() != -1 && dateM32408e != null && bVarValueOf != null) {
                        C7300s c7300s = new C7300s(intOrNull2.intValue(), intOrNull.intValue(), 1.0f, 1.0f, intOrNull3.intValue(), intOrNull4.intValue());
                        if (function1 == null || (c7290i = (C7290i) function1.invoke(replayId)) == null) {
                            c7290i = new C7290i(options, replayId);
                        }
                        File fileM31663C0 = c7290i.m31663C0();
                        if (fileM31663C0 != null) {
                            fileM31663C0.listFiles(new FilenameFilter() { // from class: io.sentry.android.replay.h
                                @Override // java.io.FilenameFilter
                                public final boolean accept(File file2, String str9) {
                                    return C7290i.a.m31673b(c7290i, file2, str9);
                                }
                            });
                        }
                        if (c7290i.m31665U().isEmpty()) {
                            options.getLogger().mo30530c(EnumC7422f3.DEBUG, "No frames found for replay: %s, deleting the replay", replayId);
                            AbstractC7686i.m33389a(fileM31675d);
                            return null;
                        }
                        List listM31665U = c7290i.m31665U();
                        if (listM31665U.size() > 1) {
                            CollectionsKt.m34542B(listM31665U, new C9618a());
                        }
                        C7730x3.b bVar = C7730x3.b.SESSION;
                        int iIntValue = bVarValueOf == bVar ? intOrNull5.intValue() : 0;
                        if (bVarValueOf != bVar) {
                            dateM32408e = AbstractC7487l.m32408e(((C7291j) CollectionsKt.m34288j0(c7290i.m31665U())).m31682c());
                            Intrinsics.m34619d(dateM32408e);
                        }
                        Date date = dateM32408e;
                        long jM31682c = (((C7291j) CollectionsKt.m34299u0(c7290i.m31665U())).m31682c() - date.getTime()) + ((long) (1000 / intOrNull3.intValue()));
                        String str9 = (String) linkedHashMap.get("replay.recording");
                        if (str9 != null) {
                            C6917A1 c6917a1 = (C6917A1) options.getSerializer().mo30265c(new StringReader(str9), C6917A1.class);
                            if ((c6917a1 != null ? c6917a1.m30236a() : null) != null) {
                                List listM30236a = c6917a1.m30236a();
                                Intrinsics.m34619d(listM30236a);
                                listM = new LinkedList(listM30236a);
                            } else {
                                listM = null;
                            }
                            if (listM == null) {
                                listM = CollectionsKt.m34527m();
                            }
                        } else {
                            listM = CollectionsKt.m34527m();
                        }
                        return new C7282d(c7300s, c7290i, date, iIntValue, jM31682c, bVarValueOf, (String) linkedHashMap.get("replay.screen-at-start"), CollectionsKt.m34253K0(listM, new b()));
                    }
                }
                options.getLogger().mo30530c(EnumC7422f3.DEBUG, "Incorrect segment values found for replay: %s, deleting the replay", replayId);
                AbstractC7686i.m33389a(fileM31675d);
                return c7282d;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC9148c.m39313a(bufferedReader, th);
                    throw th2;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public final File m31675d(C7725w3 options, C7574x replayId) {
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(replayId, "replayId");
            String cacheDirPath = options.getCacheDirPath();
            if (cacheDirPath == null || cacheDirPath.length() == 0) {
                options.getLogger().mo30530c(EnumC7422f3.WARNING, "SentryOptions.cacheDirPath is not set, session replay is no-op", new Object[0]);
                return null;
            }
            String cacheDirPath2 = options.getCacheDirPath();
            Intrinsics.m34619d(cacheDirPath2);
            File file = new File(cacheDirPath2, "replay_" + replayId);
            file.mkdirs();
            return file;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC8033o implements Function0 {
        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final File invoke() throws IOException {
            if (C7290i.this.m31663C0() == null) {
                return null;
            }
            File file = new File(C7290i.this.m31663C0(), ".ongoing_segment");
            if (!file.exists()) {
                file.createNewFile();
            }
            return file;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.i$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends AbstractC8033o implements Function1 {

        /* JADX INFO: renamed from: a */
        public static final c f28732a = new c();

        c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Map.Entry entry) {
            Intrinsics.checkNotNullParameter(entry, "<name for destructuring parameter 0>");
            return ((String) entry.getKey()) + '=' + ((String) entry.getValue());
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.i$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class d extends AbstractC8033o implements Function0 {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            return C7290i.f28718r.m31675d(C7290i.this.f28720a, C7290i.this.f28721b);
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.i$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class e extends AbstractC8033o implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f28734a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C7290i f28735b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C8009E f28736c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(long j10, C7290i c7290i, C8009E c8009e) {
            super(1);
            this.f28734a = j10;
            this.f28735b = c7290i;
            this.f28736c = c8009e;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(C7291j it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.m31682c() < this.f28734a) {
                this.f28735b.m31656A(it.m31681b());
                return Boolean.TRUE;
            }
            C8009E c8009e = this.f28736c;
            if (c8009e.f30725a == null) {
                c8009e.f30725a = it.m31680a();
            }
            return Boolean.FALSE;
        }
    }

    public C7290i(C7725w3 options, C7574x replayId) {
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(replayId, "replayId");
        this.f28720a = options;
        this.f28721b = replayId;
        this.f28722c = new AtomicBoolean(false);
        this.f28723d = new C7678a();
        this.f28724e = new C7678a();
        this.f28725f = new C7678a();
        this.f28727n = AbstractC8202g.m35228a(new d());
        this.f28728o = new ArrayList();
        this.f28729p = new LinkedHashMap();
        this.f28730q = AbstractC8202g.m35228a(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public final void m31656A(File file) {
        try {
            if (file.delete()) {
                return;
            }
            this.f28720a.getLogger().mo30530c(EnumC7422f3.ERROR, "Failed to delete replay frame: %s", file.getAbsolutePath());
        } catch (Throwable th) {
            this.f28720a.getLogger().mo30528a(EnumC7422f3.ERROR, th, "Failed to delete replay frame: %s", file.getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: B */
    private final boolean m31657B(C7291j c7291j) {
        if (c7291j == null) {
            return false;
        }
        try {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(c7291j.m31681b().getAbsolutePath());
            InterfaceC7411e0 interfaceC7411e0M33360a = this.f28723d.m33360a();
            try {
                C7340c c7340c = this.f28726i;
                if (c7340c != null) {
                    Intrinsics.m34619d(bitmapDecodeFile);
                    c7340c.m31835b(bitmapDecodeFile);
                    Unit unit = Unit.f30640a;
                }
                AbstractC9251a.m39692a(interfaceC7411e0M33360a, null);
                bitmapDecodeFile.recycle();
                return true;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC9251a.m39692a(interfaceC7411e0M33360a, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            this.f28720a.getLogger().mo30529b(EnumC7422f3.WARNING, "Unable to decode bitmap and encode it into a video, skipping frame", th3);
            return false;
        }
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ void m31661j(C7290i c7290i, File file, long j10, String str, int i10, Object obj) throws Exception {
        if ((i10 & 4) != 0) {
            str = null;
        }
        c7290i.m31668i(file, j10, str);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ C7268c m31662v(C7290i c7290i, long j10, long j11, int i10, int i11, int i12, int i13, int i14, File file, int i15, Object obj) {
        int i16;
        File file2;
        if ((i15 & 128) != 0) {
            File fileM31663C0 = c7290i.m31663C0();
            StringBuilder sb2 = new StringBuilder();
            i16 = i10;
            sb2.append(i16);
            sb2.append(".mp4");
            file2 = new File(fileM31663C0, sb2.toString());
        } else {
            i16 = i10;
            file2 = file;
        }
        return c7290i.m31670p(j10, j11, i16, i11, i12, i13, i14, file2);
    }

    /* JADX INFO: renamed from: C0 */
    public final File m31663C0() {
        return (File) this.f28727n.getValue();
    }

    /* JADX INFO: renamed from: F */
    public final Long m31664F() throws Exception {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28725f.m33360a();
        try {
            C7291j c7291j = (C7291j) CollectionsKt.firstOrNull(this.f28728o);
            Long lValueOf = c7291j != null ? Long.valueOf(c7291j.m31682c()) : null;
            AbstractC9251a.m39692a(interfaceC7411e0M33360a, null);
            return lValueOf;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9251a.m39692a(interfaceC7411e0M33360a, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: U */
    public final List m31665U() {
        return this.f28728o;
    }

    /* JADX INFO: renamed from: Y0 */
    public final void m31666Y0(String key, String str) throws Exception {
        File fileM31671x0;
        File fileM31671x1;
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28724e.m33360a();
        try {
            if (this.f28722c.get()) {
                AbstractC9251a.m39692a(interfaceC7411e0M33360a, null);
                return;
            }
            File fileM31671x2 = m31671x0();
            if ((fileM31671x2 == null || !fileM31671x2.exists()) && (fileM31671x0 = m31671x0()) != null) {
                fileM31671x0.createNewFile();
            }
            if (this.f28729p.isEmpty() && (fileM31671x1 = m31671x0()) != null) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(fileM31671x1), Charsets.UTF_8), 8192);
                try {
                    Sequence sequenceM39354e = AbstractC9163r.m39354e(bufferedReader);
                    LinkedHashMap linkedHashMap = this.f28729p;
                    Iterator it = sequenceM39354e.iterator();
                    while (it.hasNext()) {
                        List listSplit$default = StringsKt.split$default((String) it.next(), new String[]{"="}, false, 2, 2, null);
                        Pair pairM35247a = AbstractC8213r.m35247a((String) listSplit$default.get(0), (String) listSplit$default.get(1));
                        linkedHashMap.put(pairM35247a.m34239c(), pairM35247a.m34240d());
                    }
                    AbstractC9148c.m39313a(bufferedReader, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC9148c.m39313a(bufferedReader, th);
                        throw th2;
                    }
                }
            }
            if (str == null) {
                this.f28729p.remove(key);
            } else {
                this.f28729p.put(key, str);
            }
            File fileM31671x3 = m31671x0();
            if (fileM31671x3 != null) {
                Set setEntrySet = this.f28729p.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                AbstractC9154i.m39339m(fileM31671x3, CollectionsKt.m34297s0(setEntrySet, "\n", null, null, 0, null, c.f28732a, 30, null), null, 2, null);
                Unit unit = Unit.f30640a;
            }
            AbstractC9251a.m39692a(interfaceC7411e0M33360a, null);
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AbstractC9251a.m39692a(interfaceC7411e0M33360a, th3);
                throw th4;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Exception {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28723d.m33360a();
        try {
            C7340c c7340c = this.f28726i;
            if (c7340c != null) {
                c7340c.m31840i();
            }
            this.f28726i = null;
            Unit unit = Unit.f30640a;
            AbstractC9251a.m39692a(interfaceC7411e0M33360a, null);
            this.f28722c.set(true);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9251a.m39692a(interfaceC7411e0M33360a, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: f1 */
    public final String m31667f1(long j10) throws Exception {
        C8009E c8009e = new C8009E();
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28725f.m33360a();
        try {
            CollectionsKt.m34549I(this.f28728o, new e(j10, this, c8009e));
            AbstractC9251a.m39692a(interfaceC7411e0M33360a, null);
            return (String) c8009e.f30725a;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9251a.m39692a(interfaceC7411e0M33360a, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m31668i(File screenshot, long j10, String str) throws Exception {
        Intrinsics.checkNotNullParameter(screenshot, "screenshot");
        C7291j c7291j = new C7291j(screenshot, j10, str);
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28725f.m33360a();
        try {
            this.f28728o.add(c7291j);
            Unit unit = Unit.f30640a;
            AbstractC9251a.m39692a(interfaceC7411e0M33360a, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9251a.m39692a(interfaceC7411e0M33360a, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m31669o(Bitmap bitmap, long j10, String str) throws IOException {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        if (m31663C0() == null || bitmap.isRecycled()) {
            return;
        }
        File fileM31663C0 = m31663C0();
        if (fileM31663C0 != null) {
            fileM31663C0.mkdirs();
        }
        File file = new File(m31663C0(), j10 + ".jpg");
        file.createNewFile();
        synchronized (bitmap) {
            if (bitmap.isRecycled()) {
                return;
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, this.f28720a.getSessionReplay().m33691m().screenshotQuality, fileOutputStream);
                fileOutputStream.flush();
                Unit unit = Unit.f30640a;
                AbstractC9148c.m39313a(fileOutputStream, null);
                m31668i(file, j10, str);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC9148c.m39313a(fileOutputStream, th);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final C7268c m31670p(long j10, long j11, int i10, int i11, int i12, int i13, int i14, File videoFile) throws Exception {
        InterfaceC7411e0 interfaceC7411e0;
        int i15;
        Intrinsics.checkNotNullParameter(videoFile, "videoFile");
        if (videoFile.exists() && videoFile.length() > 0) {
            videoFile.delete();
        }
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28725f.m33360a();
        try {
            List<C7291j> arrayList = this.f28728o.isEmpty() ? new ArrayList() : CollectionsKt.m34268W0(this.f28728o);
            AbstractC9251a.m39692a(interfaceC7411e0M33360a, null);
            if (arrayList.isEmpty()) {
                this.f28720a.getLogger().mo30530c(EnumC7422f3.DEBUG, "No captured frames, skipping generating a video segment", new Object[0]);
                return null;
            }
            InterfaceC7411e0 interfaceC7411e0M33360a2 = this.f28723d.m33360a();
            try {
                interfaceC7411e0 = interfaceC7411e0M33360a2;
                try {
                    C7340c c7340c = new C7340c(this.f28720a, new C7338a(videoFile, i12, i11, i13, i14, null, 32, null), null, 4, null);
                    c7340c.m31841j();
                    AbstractC9251a.m39692a(interfaceC7411e0, null);
                    this.f28726i = c7340c;
                    long j12 = ((long) 1000) / ((long) i13);
                    Object objFirstOrNull = CollectionsKt.firstOrNull(arrayList);
                    long j13 = j11 + j10;
                    C8054d c8054dO = AbstractC8056f.m34720o(AbstractC8056f.m34722q(j11, j13), j12);
                    long jM34699a = c8054dO.m34699a();
                    long jM34700d = c8054dO.m34700d();
                    long jM34701e = c8054dO.m34701e();
                    if ((jM34701e <= 0 || jM34699a > jM34700d) && (jM34701e >= 0 || jM34700d > jM34699a)) {
                        i15 = 0;
                    } else {
                        long j14 = jM34699a;
                        int i16 = 0;
                        while (true) {
                            for (C7291j c7291j : arrayList) {
                                long j15 = j14 + j12;
                                long jM31682c = c7291j.m31682c();
                                if (j14 <= jM31682c && jM31682c <= j15) {
                                    objFirstOrNull = c7291j;
                                    break;
                                }
                                if (c7291j.m31682c() > j15) {
                                    break;
                                }
                            }
                            if (m31657B((C7291j) objFirstOrNull)) {
                                i16++;
                            } else if (objFirstOrNull != null) {
                                m31656A(((C7291j) objFirstOrNull).m31681b());
                                InterfaceC7411e0 interfaceC7411e0M33360a3 = this.f28725f.m33360a();
                                try {
                                    C8015K.m34636a(this.f28728o).remove(objFirstOrNull);
                                    AbstractC9251a.m39692a(interfaceC7411e0M33360a3, null);
                                    arrayList.remove(objFirstOrNull);
                                    objFirstOrNull = null;
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        AbstractC9251a.m39692a(interfaceC7411e0M33360a3, th);
                                        throw th2;
                                    }
                                }
                            }
                            if (j14 == jM34700d) {
                                break;
                            }
                            j14 += jM34701e;
                        }
                        i15 = i16;
                    }
                    if (i15 == 0) {
                        this.f28720a.getLogger().mo30530c(EnumC7422f3.DEBUG, "Generated a video with no frames, not capturing a replay segment", new Object[0]);
                        m31656A(videoFile);
                        return null;
                    }
                    InterfaceC7411e0 interfaceC7411e0M33360a4 = this.f28723d.m33360a();
                    try {
                        C7340c c7340c2 = this.f28726i;
                        if (c7340c2 != null) {
                            c7340c2.m31840i();
                        }
                        C7340c c7340c3 = this.f28726i;
                        long jM31836c = c7340c3 != null ? c7340c3.m31836c() : 0L;
                        this.f28726i = null;
                        Unit unit = Unit.f30640a;
                        AbstractC9251a.m39692a(interfaceC7411e0M33360a4, null);
                        m31667f1(j13);
                        return new C7268c(videoFile, i15, jM31836c);
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            AbstractC9251a.m39692a(interfaceC7411e0M33360a4, th3);
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    th = th5;
                    Throwable th6 = th;
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        AbstractC9251a.m39692a(interfaceC7411e0, th6);
                        throw th7;
                    }
                }
            } catch (Throwable th8) {
                th = th8;
                interfaceC7411e0 = interfaceC7411e0M33360a2;
            }
        } catch (Throwable th9) {
            try {
                throw th9;
            } catch (Throwable th10) {
                AbstractC9251a.m39692a(interfaceC7411e0M33360a, th9);
                throw th10;
            }
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final File m31671x0() {
        return (File) this.f28730q.getValue();
    }
}
