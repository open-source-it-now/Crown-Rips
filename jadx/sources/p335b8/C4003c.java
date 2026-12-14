package p335b8;

import java.util.Date;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: b8.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4003c {

    /* JADX INFO: renamed from: a */
    private final Date f16571a;

    public C4003c(Date commitTime) {
        Intrinsics.checkNotNullParameter(commitTime, "commitTime");
        this.f16571a = commitTime;
    }

    /* JADX INFO: renamed from: a */
    public final String m18238a() {
        String str = C4002b.f16552r.m18237a().format(this.f16571a);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    /* JADX INFO: renamed from: b */
    public final Map m18239b() {
        return AbstractC7944L.m34330f(AbstractC8213r.m35247a("commitTime", m18238a()));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4003c) && Intrinsics.m34617b(this.f16571a, ((C4003c) obj).f16571a);
    }

    public int hashCode() {
        return this.f16571a.hashCode();
    }

    public String toString() {
        return "UpdatesStateContextRollback(commitTime=" + this.f16571a + ")";
    }
}
