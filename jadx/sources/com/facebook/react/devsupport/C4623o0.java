package com.facebook.react.devsupport;

import java.io.EOFException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okio.C8549h;
import okio.C8552k;
import okio.InterfaceC8551j;

/* JADX INFO: renamed from: com.facebook.react.devsupport.o0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4623o0 {

    /* JADX INFO: renamed from: d */
    public static final b f18618d = new b(null);

    /* JADX INFO: renamed from: a */
    private final InterfaceC8551j f18619a;

    /* JADX INFO: renamed from: b */
    private final String f18620b;

    /* JADX INFO: renamed from: c */
    private long f18621c;

    /* JADX INFO: renamed from: com.facebook.react.devsupport.o0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo20346a(Map map, long j10, long j11);

        /* JADX INFO: renamed from: b */
        void mo20347b(Map map, C8549h c8549h, boolean z10);
    }

    /* JADX INFO: renamed from: com.facebook.react.devsupport.o0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public C4623o0(InterfaceC8551j source, String boundary) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(boundary, "boundary");
        this.f18619a = source;
        this.f18620b = boundary;
    }

    /* JADX INFO: renamed from: a */
    private final void m20388a(C8549h c8549h, boolean z10, a aVar) throws EOFException {
        C8552k c8552kM37017b = C8552k.f32288d.m37017b("\r\n\r\n");
        long jMo36863Z = c8549h.mo36863Z(c8552kM37017b);
        if (jMo36863Z == -1) {
            aVar.mo20347b(AbstractC7944L.m34333i(), c8549h, z10);
            return;
        }
        C8549h c8549h2 = new C8549h();
        C8549h c8549h3 = new C8549h();
        c8549h.read(c8549h2, jMo36863Z);
        c8549h.skip(c8552kM37017b.m37002a());
        c8549h.mo36880s1(c8549h3);
        aVar.mo20347b(m20390c(c8549h2), c8549h3, z10);
    }

    /* JADX INFO: renamed from: b */
    private final void m20389b(Map map, long j10, boolean z10, a aVar) {
        if (aVar == null || map == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f18621c > 16 || z10) {
            this.f18621c = jCurrentTimeMillis;
            aVar.mo20346a(map, j10, Long.parseLong((String) map.getOrDefault("Content-Length", "0")));
        }
    }

    /* JADX INFO: renamed from: c */
    private final Map m20390c(C8549h c8549h) {
        List listM;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listM34837g = new Regex("\r\n").m34837g(c8549h.mo36875l1(), 0);
        if (listM34837g.isEmpty()) {
            listM = CollectionsKt.m34527m();
            break;
        }
        ListIterator listIterator = listM34837g.listIterator(listM34837g.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                listM = CollectionsKt.m34527m();
                break;
            }
            if (((String) listIterator.previous()).length() != 0) {
                listM = CollectionsKt.m34255M0(listM34837g, listIterator.nextIndex() + 1);
                break;
            }
        }
        for (String str : (String[]) listM.toArray(new String[0])) {
            int iD0 = StringsKt.m34890d0(str, ":", 0, false, 6, null);
            if (iD0 != -1) {
                String strSubstring = str.substring(0, iD0);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                int length = strSubstring.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = Intrinsics.m34621f(strSubstring.charAt(!z10 ? i10 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        }
                        length--;
                    } else if (z11) {
                        i10++;
                    } else {
                        z10 = true;
                    }
                }
                String string = strSubstring.subSequence(i10, length + 1).toString();
                String strSubstring2 = str.substring(iD0 + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                int length2 = strSubstring2.length() - 1;
                int i11 = 0;
                boolean z12 = false;
                while (i11 <= length2) {
                    boolean z13 = Intrinsics.m34621f(strSubstring2.charAt(!z12 ? i11 : length2), 32) <= 0;
                    if (z12) {
                        if (!z13) {
                            break;
                        }
                        length2--;
                    } else if (z13) {
                        i11++;
                    } else {
                        z12 = true;
                    }
                }
                linkedHashMap.put(string, strSubstring2.subSequence(i11, length2 + 1).toString());
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cb A[SYNTHETIC] */
    /* JADX INFO: renamed from: d */
    public final boolean m20391d(a aVar) throws EOFException {
        boolean z10;
        Map map;
        a listener = aVar;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C8552k.a aVar2 = C8552k.f32288d;
        C8552k c8552kM37017b = aVar2.m37017b("\r\n--" + this.f18620b + "\r\n");
        C8552k c8552kM37017b2 = aVar2.m37017b("\r\n--" + this.f18620b + "--\r\n");
        C8552k c8552kM37017b3 = aVar2.m37017b("\r\n\r\n");
        C8549h c8549h = new C8549h();
        Map mapM20390c = null;
        long j10 = 0;
        long jM37002a = 0;
        long jM37002a2 = 0;
        while (true) {
            long jMax = (long) Math.max(j10 - ((long) c8552kM37017b2.m37002a()), jM37002a);
            long jM36992x0 = c8549h.m36992x0(c8552kM37017b, jMax);
            if (jM36992x0 == -1) {
                jM36992x0 = c8549h.m36992x0(c8552kM37017b2, jMax);
                z10 = true;
            } else {
                z10 = false;
            }
            if (jM36992x0 == -1) {
                long jM36977c = c8549h.m36977c();
                if (mapM20390c == null) {
                    long jM36992x1 = c8549h.m36992x0(c8552kM37017b3, jMax);
                    if (jM36992x1 >= 0) {
                        this.f18619a.read(c8549h, jM36992x1);
                        C8549h c8549h2 = new C8549h();
                        c8549h.m36990v(c8549h2, jMax, jM36992x1 - jMax);
                        jM37002a2 = ((long) c8552kM37017b3.m37002a()) + c8549h2.m36977c();
                        mapM20390c = m20390c(c8549h2);
                        jM37002a = jM37002a;
                    } else {
                        map = mapM20390c;
                    }
                    if (this.f18619a.read(c8549h, 4096) <= 0) {
                        return false;
                    }
                    listener = aVar;
                    jM37002a = jM37002a;
                    j10 = jM36977c;
                } else {
                    map = mapM20390c;
                    m20389b(map, c8549h.m36977c() - jM37002a2, false, listener);
                }
                mapM20390c = map;
                if (this.f18619a.read(c8549h, 4096) <= 0) {
                    return false;
                }
                listener = aVar;
                jM37002a = jM37002a;
                j10 = jM36977c;
            } else {
                long j11 = jM37002a;
                Map map2 = mapM20390c;
                long j12 = jM36992x0 - j11;
                if (j11 > 0) {
                    C8549h c8549h3 = new C8549h();
                    c8549h.skip(j11);
                    c8549h.read(c8549h3, j12);
                    listener = aVar;
                    m20389b(map2, c8549h3.m36977c() - jM37002a2, true, listener);
                    m20388a(c8549h3, z10, listener);
                    mapM20390c = null;
                    jM37002a2 = 0;
                } else {
                    listener = aVar;
                    c8549h.skip(jM36992x0);
                    mapM20390c = map2;
                }
                if (z10) {
                    return true;
                }
                jM37002a = c8552kM37017b.m37002a();
                j10 = jM37002a;
            }
        }
    }
}
