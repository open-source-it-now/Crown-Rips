package p372e9;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p410h9.C6768c;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: e9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6200a {

    /* JADX INFO: renamed from: a */
    private final a f23609a;

    /* JADX INFO: renamed from: b */
    private final C6768c f23610b;

    /* JADX INFO: renamed from: c */
    private final String[] f23611c;

    /* JADX INFO: renamed from: d */
    private final String[] f23612d;

    /* JADX INFO: renamed from: e */
    private final String[] f23613e;

    /* JADX INFO: renamed from: f */
    private final String f23614f;

    /* JADX INFO: renamed from: g */
    private final int f23615g;

    /* JADX INFO: renamed from: h */
    private final String f23616h;

    /* JADX INFO: renamed from: i */
    private final byte[] f23617i;

    /* JADX INFO: renamed from: e9.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        UNKNOWN(0),
        CLASS(1),
        FILE_FACADE(2),
        SYNTHETIC_CLASS(3),
        MULTIFILE_CLASS(4),
        MULTIFILE_CLASS_PART(5);


        /* JADX INFO: renamed from: c */
        private static final Map f23619c;

        /* JADX INFO: renamed from: a */
        private final int f23628a;

        /* JADX INFO: renamed from: q */
        private static final /* synthetic */ EnumEntries f23627q = AbstractC8800a.m37687a(m26564a());

        /* JADX INFO: renamed from: b */
        public static final C9596a f23618b = new C9596a(null);

        /* JADX INFO: renamed from: e9.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9596a {
            public /* synthetic */ C9596a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final a m26567a(int i10) {
                a aVar = (a) a.f23619c.get(Integer.valueOf(i10));
                return aVar == null ? a.UNKNOWN : aVar;
            }

            private C9596a() {
            }
        }

        static {
            a[] aVarArrValues = values();
            LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC8056f.m34708c(AbstractC7944L.m34329e(aVarArrValues.length), 16));
            for (a aVar : aVarArrValues) {
                linkedHashMap.put(Integer.valueOf(aVar.f23628a), aVar);
            }
            f23619c = linkedHashMap;
        }

        a(int i10) {
            this.f23628a = i10;
        }

        /* JADX INFO: renamed from: c */
        public static final a m26566c(int i10) {
            return f23618b.m26567a(i10);
        }
    }

    public C6200a(a kind, C6768c metadataVersion, String[] strArr, String[] strArr2, String[] strArr3, String str, int i10, String str2, byte[] bArr) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        this.f23609a = kind;
        this.f23610b = metadataVersion;
        this.f23611c = strArr;
        this.f23612d = strArr2;
        this.f23613e = strArr3;
        this.f23614f = str;
        this.f23615g = i10;
        this.f23616h = str2;
        this.f23617i = bArr;
    }

    /* JADX INFO: renamed from: h */
    private final boolean m26554h(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    /* JADX INFO: renamed from: a */
    public final String[] m26555a() {
        return this.f23611c;
    }

    /* JADX INFO: renamed from: b */
    public final String[] m26556b() {
        return this.f23612d;
    }

    /* JADX INFO: renamed from: c */
    public final a m26557c() {
        return this.f23609a;
    }

    /* JADX INFO: renamed from: d */
    public final C6768c m26558d() {
        return this.f23610b;
    }

    /* JADX INFO: renamed from: e */
    public final String m26559e() {
        String str = this.f23614f;
        if (this.f23609a == a.MULTIFILE_CLASS_PART) {
            return str;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final List m26560f() {
        String[] strArr = this.f23611c;
        if (this.f23609a != a.MULTIFILE_CLASS) {
            strArr = null;
        }
        List listD = strArr != null ? AbstractC7967j.m34408d(strArr) : null;
        return listD == null ? CollectionsKt.m34527m() : listD;
    }

    /* JADX INFO: renamed from: g */
    public final String[] m26561g() {
        return this.f23613e;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m26562i() {
        return m26554h(this.f23615g, 2);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m26563j() {
        return m26554h(this.f23615g, 16) && !m26554h(this.f23615g, 32);
    }

    public String toString() {
        return this.f23609a + " version=" + this.f23610b;
    }
}
