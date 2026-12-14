package p188P7;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p200Q7.C2076a;
import p200Q7.C2079d;
import p212R7.EnumC2168b;

/* JADX INFO: renamed from: P7.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1923e {
    /* JADX INFO: renamed from: a */
    public abstract void mo7453a(UUID uuid, String str);

    /* JADX INFO: renamed from: b */
    public abstract void mo7454b(List list);

    /* JADX INFO: renamed from: c */
    public final void m7455c(C2079d update) {
        Intrinsics.checkNotNullParameter(update, "update");
        update.m8057q(update.m8043c() + 1);
        mo7456d(update.m8044d());
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo7456d(UUID uuid);

    /* JADX INFO: renamed from: e */
    public final void m7457e(C2079d update) {
        Intrinsics.checkNotNullParameter(update, "update");
        update.m8063w(update.m8054n() + 1);
        mo7458f(update.m8044d());
    }

    /* JADX INFO: renamed from: f */
    protected abstract void mo7458f(UUID uuid);

    /* JADX INFO: renamed from: g */
    public abstract void mo7459g(C2079d c2079d);

    /* JADX INFO: renamed from: h */
    protected abstract void mo7460h(UUID uuid);

    /* JADX INFO: renamed from: i */
    public abstract List mo7461i();

    /* JADX INFO: renamed from: j */
    public final C2076a m7462j(UUID updateId) {
        Intrinsics.checkNotNullParameter(updateId, "updateId");
        C2076a c2076aMo7463k = mo7463k(updateId);
        if (c2076aMo7463k == null) {
            return null;
        }
        c2076aMo7463k.m7998C(true);
        return c2076aMo7463k;
    }

    /* JADX INFO: renamed from: k */
    protected abstract C2076a mo7463k(UUID uuid);

    /* JADX INFO: renamed from: l */
    protected abstract List mo7464l(String str, List list);

    /* JADX INFO: renamed from: m */
    public final List m7465m(String scopeKey) {
        Intrinsics.checkNotNullParameter(scopeKey, "scopeKey");
        return mo7464l(scopeKey, CollectionsKt.m34530p(EnumC2168b.READY, EnumC2168b.EMBEDDED, EnumC2168b.DEVELOPMENT));
    }

    /* JADX INFO: renamed from: n */
    public abstract List mo7466n();

    /* JADX INFO: renamed from: o */
    public final C2079d m7467o(UUID id) {
        Intrinsics.checkNotNullParameter(id, "id");
        List listMo7468p = mo7468p(id);
        if (listMo7468p.isEmpty()) {
            return null;
        }
        return (C2079d) listMo7468p.get(0);
    }

    /* JADX INFO: renamed from: p */
    protected abstract List mo7468p(UUID uuid);

    /* JADX INFO: renamed from: q */
    public final void m7469q(C2079d update) {
        Intrinsics.checkNotNullParameter(update, "update");
        Date date = new Date();
        update.m8059s(date);
        mo7470r(update.m8044d(), date);
    }

    /* JADX INFO: renamed from: r */
    protected abstract void mo7470r(UUID uuid, Date date);

    /* JADX INFO: renamed from: s */
    public final void m7471s(C2079d update) {
        Intrinsics.checkNotNullParameter(update, "update");
        mo7472t(update, false);
    }

    /* JADX INFO: renamed from: t */
    public void mo7472t(C2079d update, boolean z10) {
        Intrinsics.checkNotNullParameter(update, "update");
        EnumC2168b enumC2168b = EnumC2168b.READY;
        EnumC2168b enumC2168bM8053m = update.m8053m();
        EnumC2168b enumC2168b2 = EnumC2168b.DEVELOPMENT;
        if (enumC2168bM8053m == enumC2168b2) {
            enumC2168b = enumC2168b2;
        } else if (z10) {
            enumC2168b = EnumC2168b.EMBEDDED;
        }
        mo7473u(enumC2168b, update.m8044d());
        mo7460h(update.m8044d());
    }

    /* JADX INFO: renamed from: u */
    protected abstract void mo7473u(EnumC2168b enumC2168b, UUID uuid);

    /* JADX INFO: renamed from: v */
    public final void m7474v(C2079d update, Date commitTime) {
        Intrinsics.checkNotNullParameter(update, "update");
        Intrinsics.checkNotNullParameter(commitTime, "commitTime");
        update.m8056p(commitTime);
        mo7475w(update.m8044d(), commitTime);
    }

    /* JADX INFO: renamed from: w */
    public abstract void mo7475w(UUID uuid, Date date);

    /* JADX INFO: renamed from: x */
    public final void m7476x(C2079d update, String newScopeKey) {
        Intrinsics.checkNotNullParameter(update, "update");
        Intrinsics.checkNotNullParameter(newScopeKey, "newScopeKey");
        update.m8061u(newScopeKey);
        mo7453a(update.m8044d(), newScopeKey);
    }
}
