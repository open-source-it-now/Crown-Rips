package p249U8;

import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8202g;

/* JADX INFO: renamed from: U8.G */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2526G {

    /* JADX INFO: renamed from: a */
    private final EnumC2534O f8982a;

    /* JADX INFO: renamed from: b */
    private final EnumC2534O f8983b;

    /* JADX INFO: renamed from: c */
    private final Map f8984c;

    /* JADX INFO: renamed from: d */
    private final Lazy f8985d;

    /* JADX INFO: renamed from: e */
    private final boolean f8986e;

    public C2526G(EnumC2534O globalLevel, EnumC2534O enumC2534O, Map userDefinedLevelForSpecificAnnotation) {
        Intrinsics.checkNotNullParameter(globalLevel, "globalLevel");
        Intrinsics.checkNotNullParameter(userDefinedLevelForSpecificAnnotation, "userDefinedLevelForSpecificAnnotation");
        this.f8982a = globalLevel;
        this.f8983b = enumC2534O;
        this.f8984c = userDefinedLevelForSpecificAnnotation;
        this.f8985d = AbstractC8202g.m35228a(new C2525F(this));
        EnumC2534O enumC2534O2 = EnumC2534O.IGNORE;
        this.f8986e = globalLevel == enumC2534O2 && enumC2534O == enumC2534O2 && userDefinedLevelForSpecificAnnotation.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final String[] m9814b(C2526G c2526g) {
        List listC = CollectionsKt.m34517c();
        listC.add(c2526g.f8982a.m9852b());
        EnumC2534O enumC2534O = c2526g.f8983b;
        if (enumC2534O != null) {
            listC.add("under-migration:" + enumC2534O.m9852b());
        }
        for (Map.Entry entry : c2526g.f8984c.entrySet()) {
            listC.add('@' + entry.getKey() + ':' + ((EnumC2534O) entry.getValue()).m9852b());
        }
        return (String[]) CollectionsKt.m34515a(listC).toArray(new String[0]);
    }

    /* JADX INFO: renamed from: c */
    public final EnumC2534O m9815c() {
        return this.f8982a;
    }

    /* JADX INFO: renamed from: d */
    public final EnumC2534O m9816d() {
        return this.f8983b;
    }

    /* JADX INFO: renamed from: e */
    public final Map m9817e() {
        return this.f8984c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2526G)) {
            return false;
        }
        C2526G c2526g = (C2526G) obj;
        return this.f8982a == c2526g.f8982a && this.f8983b == c2526g.f8983b && Intrinsics.m34617b(this.f8984c, c2526g.f8984c);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m9818f() {
        return this.f8986e;
    }

    public int hashCode() {
        int iHashCode = this.f8982a.hashCode() * 31;
        EnumC2534O enumC2534O = this.f8983b;
        return ((iHashCode + (enumC2534O == null ? 0 : enumC2534O.hashCode())) * 31) + this.f8984c.hashCode();
    }

    public String toString() {
        return "Jsr305Settings(globalLevel=" + this.f8982a + ", migrationLevel=" + this.f8983b + ", userDefinedLevelForSpecificAnnotation=" + this.f8984c + ')';
    }

    public /* synthetic */ C2526G(EnumC2534O enumC2534O, EnumC2534O enumC2534O2, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC2534O, (i10 & 2) != 0 ? null : enumC2534O2, (i10 & 4) != 0 ? AbstractC7944L.m34333i() : map);
    }
}
