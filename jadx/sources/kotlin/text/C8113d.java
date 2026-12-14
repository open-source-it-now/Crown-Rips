package kotlin.text;

import com.google.android.gms.common.api.Api;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.text.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8113d {

    /* JADX INFO: renamed from: d */
    public static final b f30892d = new b(null);

    /* JADX INFO: renamed from: e */
    private static final C8113d f30893e;

    /* JADX INFO: renamed from: f */
    private static final C8113d f30894f;

    /* JADX INFO: renamed from: a */
    private final boolean f30895a;

    /* JADX INFO: renamed from: b */
    private final a f30896b;

    /* JADX INFO: renamed from: c */
    private final c f30897c;

    /* JADX INFO: renamed from: kotlin.text.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: j */
        public static final C9624a f30898j = new C9624a(null);

        /* JADX INFO: renamed from: k */
        private static final a f30899k = new a(Api.BaseClientBuilder.API_PRIORITY_OTHER, Api.BaseClientBuilder.API_PRIORITY_OTHER, "  ", "", "", "");

        /* JADX INFO: renamed from: a */
        private final int f30900a;

        /* JADX INFO: renamed from: b */
        private final int f30901b;

        /* JADX INFO: renamed from: c */
        private final String f30902c;

        /* JADX INFO: renamed from: d */
        private final String f30903d;

        /* JADX INFO: renamed from: e */
        private final String f30904e;

        /* JADX INFO: renamed from: f */
        private final String f30905f;

        /* JADX INFO: renamed from: g */
        private final boolean f30906g;

        /* JADX INFO: renamed from: h */
        private final boolean f30907h;

        /* JADX INFO: renamed from: i */
        private final boolean f30908i;

        /* JADX INFO: renamed from: kotlin.text.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9624a {
            public /* synthetic */ C9624a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final a m34965a() {
                return a.f30899k;
            }

            private C9624a() {
            }
        }

        public a(int i10, int i11, String groupSeparator, String byteSeparator, String bytePrefix, String byteSuffix) {
            Intrinsics.checkNotNullParameter(groupSeparator, "groupSeparator");
            Intrinsics.checkNotNullParameter(byteSeparator, "byteSeparator");
            Intrinsics.checkNotNullParameter(bytePrefix, "bytePrefix");
            Intrinsics.checkNotNullParameter(byteSuffix, "byteSuffix");
            this.f30900a = i10;
            this.f30901b = i11;
            this.f30902c = groupSeparator;
            this.f30903d = byteSeparator;
            this.f30904e = bytePrefix;
            this.f30905f = byteSuffix;
            this.f30906g = i10 == Integer.MAX_VALUE && i11 == Integer.MAX_VALUE;
            this.f30907h = bytePrefix.length() == 0 && byteSuffix.length() == 0 && byteSeparator.length() <= 1;
            this.f30908i = AbstractC8114e.m34971b(groupSeparator) || AbstractC8114e.m34971b(byteSeparator) || AbstractC8114e.m34971b(bytePrefix) || AbstractC8114e.m34971b(byteSuffix);
        }

        /* JADX INFO: renamed from: b */
        public final StringBuilder m34955b(StringBuilder sb2, String indent) {
            Intrinsics.checkNotNullParameter(sb2, "sb");
            Intrinsics.checkNotNullParameter(indent, "indent");
            sb2.append(indent);
            sb2.append("bytesPerLine = ");
            sb2.append(this.f30900a);
            sb2.append(",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("bytesPerGroup = ");
            sb2.append(this.f30901b);
            sb2.append(",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("groupSeparator = \"");
            sb2.append(this.f30902c);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("byteSeparator = \"");
            sb2.append(this.f30903d);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("bytePrefix = \"");
            sb2.append(this.f30904e);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("byteSuffix = \"");
            sb2.append(this.f30905f);
            sb2.append("\"");
            return sb2;
        }

        /* JADX INFO: renamed from: c */
        public final String m34956c() {
            return this.f30904e;
        }

        /* JADX INFO: renamed from: d */
        public final String m34957d() {
            return this.f30903d;
        }

        /* JADX INFO: renamed from: e */
        public final String m34958e() {
            return this.f30905f;
        }

        /* JADX INFO: renamed from: f */
        public final int m34959f() {
            return this.f30901b;
        }

        /* JADX INFO: renamed from: g */
        public final int m34960g() {
            return this.f30900a;
        }

        /* JADX INFO: renamed from: h */
        public final String m34961h() {
            return this.f30902c;
        }

        /* JADX INFO: renamed from: i */
        public final boolean m34962i() {
            return this.f30908i;
        }

        /* JADX INFO: renamed from: j */
        public final boolean m34963j() {
            return this.f30906g;
        }

        /* JADX INFO: renamed from: k */
        public final boolean m34964k() {
            return this.f30907h;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("BytesHexFormat(");
            sb2.append('\n');
            m34955b(sb2, "    ").append('\n');
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: kotlin.text.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C8113d m34966a() {
            return C8113d.f30893e;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: kotlin.text.d$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {

        /* JADX INFO: renamed from: h */
        public static final a f30909h = new a(null);

        /* JADX INFO: renamed from: i */
        private static final c f30910i = new c("", "", false, 1);

        /* JADX INFO: renamed from: a */
        private final String f30911a;

        /* JADX INFO: renamed from: b */
        private final String f30912b;

        /* JADX INFO: renamed from: c */
        private final boolean f30913c;

        /* JADX INFO: renamed from: d */
        private final int f30914d;

        /* JADX INFO: renamed from: e */
        private final boolean f30915e;

        /* JADX INFO: renamed from: f */
        private final boolean f30916f;

        /* JADX INFO: renamed from: g */
        private final boolean f30917g;

        /* JADX INFO: renamed from: kotlin.text.d$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final c m34969a() {
                return c.f30910i;
            }

            private a() {
            }
        }

        public c(String prefix, String suffix, boolean z10, int i10) {
            Intrinsics.checkNotNullParameter(prefix, "prefix");
            Intrinsics.checkNotNullParameter(suffix, "suffix");
            this.f30911a = prefix;
            this.f30912b = suffix;
            this.f30913c = z10;
            this.f30914d = i10;
            boolean z11 = prefix.length() == 0 && suffix.length() == 0;
            this.f30915e = z11;
            this.f30916f = z11 && i10 == 1;
            this.f30917g = AbstractC8114e.m34971b(prefix) || AbstractC8114e.m34971b(suffix);
        }

        /* JADX INFO: renamed from: b */
        public final StringBuilder m34968b(StringBuilder sb2, String indent) {
            Intrinsics.checkNotNullParameter(sb2, "sb");
            Intrinsics.checkNotNullParameter(indent, "indent");
            sb2.append(indent);
            sb2.append("prefix = \"");
            sb2.append(this.f30911a);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("suffix = \"");
            sb2.append(this.f30912b);
            sb2.append("\",");
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("removeLeadingZeros = ");
            sb2.append(this.f30913c);
            sb2.append(',');
            sb2.append('\n');
            sb2.append(indent);
            sb2.append("minLength = ");
            sb2.append(this.f30914d);
            return sb2;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("NumberHexFormat(");
            sb2.append('\n');
            m34968b(sb2, "    ").append('\n');
            sb2.append(")");
            return sb2.toString();
        }
    }

    static {
        a.C9624a c9624a = a.f30898j;
        a aVarM34965a = c9624a.m34965a();
        c.a aVar = c.f30909h;
        f30893e = new C8113d(false, aVarM34965a, aVar.m34969a());
        f30894f = new C8113d(true, c9624a.m34965a(), aVar.m34969a());
    }

    public C8113d(boolean z10, a bytes, c number) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(number, "number");
        this.f30895a = z10;
        this.f30896b = bytes;
        this.f30897c = number;
    }

    /* JADX INFO: renamed from: b */
    public final a m34952b() {
        return this.f30896b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m34953c() {
        return this.f30895a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("HexFormat(");
        sb2.append('\n');
        sb2.append("    upperCase = ");
        sb2.append(this.f30895a);
        sb2.append(",");
        sb2.append('\n');
        sb2.append("    bytes = BytesHexFormat(");
        sb2.append('\n');
        this.f30896b.m34955b(sb2, "        ").append('\n');
        sb2.append("    ),");
        sb2.append('\n');
        sb2.append("    number = NumberHexFormat(");
        sb2.append('\n');
        this.f30897c.m34968b(sb2, "        ").append('\n');
        sb2.append("    )");
        sb2.append('\n');
        sb2.append(")");
        return sb2.toString();
    }
}
