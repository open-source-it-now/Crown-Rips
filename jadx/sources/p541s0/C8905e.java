package p541s0;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p516q0.EnumC8668j;
import p565u0.InterfaceC9093g;

/* JADX INFO: renamed from: s0.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8905e {

    /* JADX INFO: renamed from: e */
    public static final b f33286e = new b(null);

    /* JADX INFO: renamed from: a */
    public final String f33287a;

    /* JADX INFO: renamed from: b */
    public final Map f33288b;

    /* JADX INFO: renamed from: c */
    public final Set f33289c;

    /* JADX INFO: renamed from: d */
    public final Set f33290d;

    /* JADX INFO: renamed from: s0.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: h */
        public static final C9639a f33291h = new C9639a(null);

        /* JADX INFO: renamed from: a */
        public final String f33292a;

        /* JADX INFO: renamed from: b */
        public final String f33293b;

        /* JADX INFO: renamed from: c */
        public final boolean f33294c;

        /* JADX INFO: renamed from: d */
        public final int f33295d;

        /* JADX INFO: renamed from: e */
        public final String f33296e;

        /* JADX INFO: renamed from: f */
        public final int f33297f;

        /* JADX INFO: renamed from: g */
        public final int f33298g;

        /* JADX INFO: renamed from: s0.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9639a {
            public /* synthetic */ C9639a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            private final boolean m38048a(String str) {
                if (str.length() == 0) {
                    return false;
                }
                int i10 = 0;
                int i11 = 0;
                int i12 = 0;
                while (i10 < str.length()) {
                    char cCharAt = str.charAt(i10);
                    int i13 = i12 + 1;
                    if (i12 == 0 && cCharAt != '(') {
                        return false;
                    }
                    if (cCharAt == '(') {
                        i11++;
                    } else if (cCharAt == ')' && (i11 = i11 - 1) == 0 && i12 != str.length() - 1) {
                        return false;
                    }
                    i10++;
                    i12 = i13;
                }
                return i11 == 0;
            }

            /* JADX INFO: renamed from: b */
            public final boolean m38049b(String current, String str) {
                Intrinsics.checkNotNullParameter(current, "current");
                if (Intrinsics.m34617b(current, str)) {
                    return true;
                }
                if (!m38048a(current)) {
                    return false;
                }
                String strSubstring = current.substring(1, current.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                return Intrinsics.m34617b(StringsKt.m34891d1(strSubstring).toString(), str);
            }

            private C9639a() {
            }
        }

        public a(String name, String type, boolean z10, int i10, String str, int i11) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(type, "type");
            this.f33292a = name;
            this.f33293b = type;
            this.f33294c = z10;
            this.f33295d = i10;
            this.f33296e = str;
            this.f33297f = i11;
            this.f33298g = m38047a(type);
        }

        /* JADX INFO: renamed from: a */
        private final int m38047a(String str) {
            if (str == null) {
                return 5;
            }
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String upperCase = str.toUpperCase(US);
            Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(locale)");
            if (StringsKt.m34864Q(upperCase, "INT", false, 2, null)) {
                return 3;
            }
            if (StringsKt.m34864Q(upperCase, "CHAR", false, 2, null) || StringsKt.m34864Q(upperCase, "CLOB", false, 2, null) || StringsKt.m34864Q(upperCase, "TEXT", false, 2, null)) {
                return 2;
            }
            if (StringsKt.m34864Q(upperCase, "BLOB", false, 2, null)) {
                return 5;
            }
            return (StringsKt.m34864Q(upperCase, "REAL", false, 2, null) || StringsKt.m34864Q(upperCase, "FLOA", false, 2, null) || StringsKt.m34864Q(upperCase, "DOUB", false, 2, null)) ? 4 : 1;
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            String str3;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a) || this.f33295d != ((a) obj).f33295d) {
                return false;
            }
            a aVar = (a) obj;
            if (!Intrinsics.m34617b(this.f33292a, aVar.f33292a) || this.f33294c != aVar.f33294c) {
                return false;
            }
            if (this.f33297f == 1 && aVar.f33297f == 2 && (str3 = this.f33296e) != null && !f33291h.m38049b(str3, aVar.f33296e)) {
                return false;
            }
            if (this.f33297f == 2 && aVar.f33297f == 1 && (str2 = aVar.f33296e) != null && !f33291h.m38049b(str2, this.f33296e)) {
                return false;
            }
            int i10 = this.f33297f;
            return (i10 == 0 || i10 != aVar.f33297f || ((str = this.f33296e) == null ? aVar.f33296e == null : f33291h.m38049b(str, aVar.f33296e))) && this.f33298g == aVar.f33298g;
        }

        public int hashCode() {
            return (((((this.f33292a.hashCode() * 31) + this.f33298g) * 31) + (this.f33294c ? 1231 : 1237)) * 31) + this.f33295d;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Column{name='");
            sb2.append(this.f33292a);
            sb2.append("', type='");
            sb2.append(this.f33293b);
            sb2.append("', affinity='");
            sb2.append(this.f33298g);
            sb2.append("', notNull=");
            sb2.append(this.f33294c);
            sb2.append(", primaryKeyPosition=");
            sb2.append(this.f33295d);
            sb2.append(", defaultValue='");
            String str = this.f33296e;
            if (str == null) {
                str = "undefined";
            }
            sb2.append(str);
            sb2.append("'}");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: s0.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C8905e m38050a(InterfaceC9093g database, String tableName) {
            Intrinsics.checkNotNullParameter(database, "database");
            Intrinsics.checkNotNullParameter(tableName, "tableName");
            return AbstractC8906f.m38060f(database, tableName);
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: s0.e$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {

        /* JADX INFO: renamed from: a */
        public final String f33299a;

        /* JADX INFO: renamed from: b */
        public final String f33300b;

        /* JADX INFO: renamed from: c */
        public final String f33301c;

        /* JADX INFO: renamed from: d */
        public final List f33302d;

        /* JADX INFO: renamed from: e */
        public final List f33303e;

        public c(String referenceTable, String onDelete, String onUpdate, List columnNames, List referenceColumnNames) {
            Intrinsics.checkNotNullParameter(referenceTable, "referenceTable");
            Intrinsics.checkNotNullParameter(onDelete, "onDelete");
            Intrinsics.checkNotNullParameter(onUpdate, "onUpdate");
            Intrinsics.checkNotNullParameter(columnNames, "columnNames");
            Intrinsics.checkNotNullParameter(referenceColumnNames, "referenceColumnNames");
            this.f33299a = referenceTable;
            this.f33300b = onDelete;
            this.f33301c = onUpdate;
            this.f33302d = columnNames;
            this.f33303e = referenceColumnNames;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (Intrinsics.m34617b(this.f33299a, cVar.f33299a) && Intrinsics.m34617b(this.f33300b, cVar.f33300b) && Intrinsics.m34617b(this.f33301c, cVar.f33301c) && Intrinsics.m34617b(this.f33302d, cVar.f33302d)) {
                return Intrinsics.m34617b(this.f33303e, cVar.f33303e);
            }
            return false;
        }

        public int hashCode() {
            return (((((((this.f33299a.hashCode() * 31) + this.f33300b.hashCode()) * 31) + this.f33301c.hashCode()) * 31) + this.f33302d.hashCode()) * 31) + this.f33303e.hashCode();
        }

        public String toString() {
            return "ForeignKey{referenceTable='" + this.f33299a + "', onDelete='" + this.f33300b + " +', onUpdate='" + this.f33301c + "', columnNames=" + this.f33302d + ", referenceColumnNames=" + this.f33303e + '}';
        }
    }

    /* JADX INFO: renamed from: s0.e$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements Comparable {

        /* JADX INFO: renamed from: a */
        private final int f33304a;

        /* JADX INFO: renamed from: b */
        private final int f33305b;

        /* JADX INFO: renamed from: c */
        private final String f33306c;

        /* JADX INFO: renamed from: d */
        private final String f33307d;

        public d(int i10, int i11, String from, String to) {
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(to, "to");
            this.f33304a = i10;
            this.f33305b = i11;
            this.f33306c = from;
            this.f33307d = to;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d other) {
            Intrinsics.checkNotNullParameter(other, "other");
            int i10 = this.f33304a - other.f33304a;
            return i10 == 0 ? this.f33305b - other.f33305b : i10;
        }

        /* JADX INFO: renamed from: b */
        public final String m38052b() {
            return this.f33306c;
        }

        /* JADX INFO: renamed from: c */
        public final int m38053c() {
            return this.f33304a;
        }

        /* JADX INFO: renamed from: d */
        public final String m38054d() {
            return this.f33307d;
        }
    }

    public C8905e(String name, Map columns, Set foreignKeys, Set set) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(columns, "columns");
        Intrinsics.checkNotNullParameter(foreignKeys, "foreignKeys");
        this.f33287a = name;
        this.f33288b = columns;
        this.f33289c = foreignKeys;
        this.f33290d = set;
    }

    /* JADX INFO: renamed from: a */
    public static final C8905e m38046a(InterfaceC9093g interfaceC9093g, String str) {
        return f33286e.m38050a(interfaceC9093g, str);
    }

    public boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8905e)) {
            return false;
        }
        C8905e c8905e = (C8905e) obj;
        if (!Intrinsics.m34617b(this.f33287a, c8905e.f33287a) || !Intrinsics.m34617b(this.f33288b, c8905e.f33288b) || !Intrinsics.m34617b(this.f33289c, c8905e.f33289c)) {
            return false;
        }
        Set set2 = this.f33290d;
        if (set2 == null || (set = c8905e.f33290d) == null) {
            return true;
        }
        return Intrinsics.m34617b(set2, set);
    }

    public int hashCode() {
        return (((this.f33287a.hashCode() * 31) + this.f33288b.hashCode()) * 31) + this.f33289c.hashCode();
    }

    public String toString() {
        return "TableInfo{name='" + this.f33287a + "', columns=" + this.f33288b + ", foreignKeys=" + this.f33289c + ", indices=" + this.f33290d + '}';
    }

    /* JADX INFO: renamed from: s0.e$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e {

        /* JADX INFO: renamed from: e */
        public static final a f33308e = new a(null);

        /* JADX INFO: renamed from: a */
        public final String f33309a;

        /* JADX INFO: renamed from: b */
        public final boolean f33310b;

        /* JADX INFO: renamed from: c */
        public final List f33311c;

        /* JADX INFO: renamed from: d */
        public List f33312d;

        /* JADX INFO: renamed from: s0.e$e$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.Collection, java.util.List] */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
        public e(String name, boolean z10, List columns, List orders) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(columns, "columns");
            Intrinsics.checkNotNullParameter(orders, "orders");
            this.f33309a = name;
            this.f33310b = z10;
            this.f33311c = columns;
            this.f33312d = orders;
            if (orders.isEmpty()) {
                int size = columns.size();
                orders = new ArrayList(size);
                for (int i10 = 0; i10 < size; i10++) {
                    orders.add(EnumC8668j.ASC.name());
                }
            }
            this.f33312d = orders;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            if (this.f33310b == eVar.f33310b && Intrinsics.m34617b(this.f33311c, eVar.f33311c) && Intrinsics.m34617b(this.f33312d, eVar.f33312d)) {
                return StringsKt.m35015K(this.f33309a, "index_", false, 2, null) ? StringsKt.m35015K(eVar.f33309a, "index_", false, 2, null) : Intrinsics.m34617b(this.f33309a, eVar.f33309a);
            }
            return false;
        }

        public int hashCode() {
            return ((((((StringsKt.m35015K(this.f33309a, "index_", false, 2, null) ? -1184239155 : this.f33309a.hashCode()) * 31) + (this.f33310b ? 1 : 0)) * 31) + this.f33311c.hashCode()) * 31) + this.f33312d.hashCode();
        }

        public String toString() {
            return "Index{name='" + this.f33309a + "', unique=" + this.f33310b + ", columns=" + this.f33311c + ", orders=" + this.f33312d + "'}";
        }

        public e(String name, boolean z10, List columns) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(columns, "columns");
            int size = columns.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(EnumC8668j.ASC.name());
            }
            this(name, z10, columns, arrayList);
        }
    }
}
