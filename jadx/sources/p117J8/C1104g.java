package p117J8;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p449k9.C7919c;

/* JADX INFO: renamed from: J8.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1104g {

    /* JADX INFO: renamed from: c */
    public static final a f3551c = new a(null);

    /* JADX INFO: renamed from: d */
    private static final C1104g f3552d = new C1104g(CollectionsKt.m34530p(AbstractC1103f.a.f3547f, AbstractC1103f.d.f3550f, AbstractC1103f.b.f3548f, AbstractC1103f.c.f3549f));

    /* JADX INFO: renamed from: a */
    private final List f3553a;

    /* JADX INFO: renamed from: b */
    private final Map f3554b;

    /* JADX INFO: renamed from: J8.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C1104g m4206a() {
            return C1104g.f3552d;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: J8.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final AbstractC1103f f3555a;

        /* JADX INFO: renamed from: b */
        private final int f3556b;

        public b(AbstractC1103f kind, int i10) {
            Intrinsics.checkNotNullParameter(kind, "kind");
            this.f3555a = kind;
            this.f3556b = i10;
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC1103f m4207a() {
            return this.f3555a;
        }

        /* JADX INFO: renamed from: b */
        public final int m4208b() {
            return this.f3556b;
        }

        /* JADX INFO: renamed from: c */
        public final AbstractC1103f m4209c() {
            return this.f3555a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.m34617b(this.f3555a, bVar.f3555a) && this.f3556b == bVar.f3556b;
        }

        public int hashCode() {
            return (this.f3555a.hashCode() * 31) + Integer.hashCode(this.f3556b);
        }

        public String toString() {
            return "KindWithArity(kind=" + this.f3555a + ", arity=" + this.f3556b + ')';
        }
    }

    public C1104g(List kinds) {
        Intrinsics.checkNotNullParameter(kinds, "kinds");
        this.f3553a = kinds;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : kinds) {
            C7919c c7919cM4200b = ((AbstractC1103f) obj).m4200b();
            Object arrayList = linkedHashMap.get(c7919cM4200b);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(c7919cM4200b, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f3554b = linkedHashMap;
    }

    /* JADX INFO: renamed from: d */
    private final Integer m4203d(String str) {
        if (str.length() == 0) {
            return null;
        }
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            int iCharAt = str.charAt(i11) - '0';
            if (iCharAt < 0 || iCharAt >= 10) {
                return null;
            }
            i10 = (i10 * 10) + iCharAt;
        }
        return Integer.valueOf(i10);
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC1103f m4204b(C7919c packageFqName, String className) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(className, "className");
        b bVarM4205c = m4205c(packageFqName, className);
        if (bVarM4205c != null) {
            return bVarM4205c.m4209c();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final b m4205c(C7919c packageFqName, String className) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(className, "className");
        List<AbstractC1103f> list = (List) this.f3554b.get(packageFqName);
        if (list == null) {
            return null;
        }
        for (AbstractC1103f abstractC1103f : list) {
            if (StringsKt.m35015K(className, abstractC1103f.m4199a(), false, 2, null)) {
                String strSubstring = className.substring(abstractC1103f.m4199a().length());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                Integer numM4203d = m4203d(strSubstring);
                if (numM4203d != null) {
                    return new b(abstractC1103f, numM4203d.intValue());
                }
            }
        }
        return null;
    }
}
