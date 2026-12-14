package p188P7;

import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import p200Q7.C2076a;
import p200Q7.C2078c;
import p200Q7.C2079d;
import p346c8.C4088a;

/* JADX INFO: renamed from: P7.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1919a {
    /* JADX INFO: renamed from: a */
    public boolean mo7416a(C2079d update, C2076a asset, boolean z10) {
        Intrinsics.checkNotNullParameter(update, "update");
        Intrinsics.checkNotNullParameter(asset, "asset");
        C2076a c2076aM7422g = m7422g(asset.m8016j());
        if (c2076aM7422g == null) {
            return false;
        }
        long jM8015i = c2076aM7422g.m8015i();
        mo7421f(new C2078c(update.m8044d(), jM8015i));
        if (!z10) {
            return true;
        }
        mo7428m(jM8015i, update.m8044d());
        return true;
    }

    /* JADX INFO: renamed from: b */
    protected abstract void mo7417b();

    /* JADX INFO: renamed from: c */
    public List mo7418c() {
        mo7426k();
        mo7430o();
        mo7431p();
        mo7429n();
        List listMo7425j = mo7425j();
        mo7417b();
        return listMo7425j;
    }

    /* JADX INFO: renamed from: d */
    protected abstract long mo7419d(C2076a c2076a);

    /* JADX INFO: renamed from: e */
    public void mo7420e(List assets, C2079d update) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(update, "update");
        Iterator it = assets.iterator();
        while (it.hasNext()) {
            C2076a c2076a = (C2076a) it.next();
            long jMo7419d = mo7419d(c2076a);
            mo7421f(new C2078c(update.m8044d(), jMo7419d));
            if (c2076a.m8026t()) {
                mo7428m(jMo7419d, update.m8044d());
            }
        }
    }

    /* JADX INFO: renamed from: f */
    protected abstract void mo7421f(C2078c c2078c);

    /* JADX INFO: renamed from: g */
    public final C2076a m7422g(String str) {
        C2076a c2076a = (C2076a) CollectionsKt.firstOrNull(mo7423h(str));
        if (c2076a == null) {
            return null;
        }
        String strM8019m = c2076a.m8019m();
        if (strM8019m != null) {
            C4088a.a aVarM18492g = C4088a.f16794a.m18492g(strM8019m);
            String strM18493a = aVarM18492g.m18493a();
            String strM18494b = aVarM18492g.m18494b();
            String strM18495c = aVarM18492g.m18495c();
            c2076a.m8028v(strM18493a);
            c2076a.m8003H(strM18494b);
            c2076a.m8002G(strM18495c);
        }
        return c2076a;
    }

    /* JADX INFO: renamed from: h */
    protected abstract List mo7423h(String str);

    /* JADX INFO: renamed from: i */
    public abstract List mo7424i(UUID uuid);

    /* JADX INFO: renamed from: j */
    protected abstract List mo7425j();

    /* JADX INFO: renamed from: k */
    protected abstract void mo7426k();

    /* JADX INFO: renamed from: l */
    public final void m7427l(C2076a existingEntity, C2076a newEntity) {
        boolean z10;
        Intrinsics.checkNotNullParameter(existingEntity, "existingEntity");
        Intrinsics.checkNotNullParameter(newEntity, "newEntity");
        boolean z11 = true;
        if (newEntity.m8025s() == null || (existingEntity.m8025s() != null && Intrinsics.m34617b(newEntity.m8025s(), existingEntity.m8025s()))) {
            z10 = false;
        } else {
            existingEntity.m8006K(newEntity.m8025s());
            z10 = true;
        }
        JSONObject jSONObjectM8010d = newEntity.m8010d();
        if (jSONObjectM8010d == null || (existingEntity.m8010d() != null && Intrinsics.m34617b(jSONObjectM8010d, existingEntity.m8010d()))) {
            z11 = z10;
        } else {
            existingEntity.m8030x(newEntity.m8010d());
        }
        if (z11) {
            mo7432q(existingEntity);
        }
        existingEntity.m7998C(newEntity.m8026t());
        String strM8008b = newEntity.m8008b();
        if (strM8008b != null) {
            existingEntity.m8028v(strM8008b);
        }
        String strM8020n = newEntity.m8020n();
        if (strM8020n != null) {
            existingEntity.m8002G(strM8020n);
        }
        String strM8021o = newEntity.m8021o();
        if (strM8021o != null) {
            existingEntity.m8003H(strM8021o);
        }
        Float fM8022p = newEntity.m8022p();
        if (fM8022p != null) {
            existingEntity.m8004I(Float.valueOf(fM8022p.floatValue()));
        }
        Float[] fArrM8023q = newEntity.m8023q();
        if (fArrM8023q != null) {
            existingEntity.m8005J(fArrM8023q);
        }
    }

    /* JADX INFO: renamed from: m */
    protected abstract void mo7428m(long j10, UUID uuid);

    /* JADX INFO: renamed from: n */
    protected abstract void mo7429n();

    /* JADX INFO: renamed from: o */
    protected abstract void mo7430o();

    /* JADX INFO: renamed from: p */
    protected abstract void mo7431p();

    /* JADX INFO: renamed from: q */
    public abstract void mo7432q(C2076a c2076a);
}
