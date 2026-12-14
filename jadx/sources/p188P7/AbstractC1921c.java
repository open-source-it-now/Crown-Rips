package p188P7;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p200Q7.C2077b;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: P7.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1921c {

    /* JADX INFO: renamed from: P7.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        STATIC_BUILD_DATA("staticBuildData"),
        EXTRA_PARAMS("extraParams"),
        MANIFEST_SERVER_DEFINED_HEADERS("serverDefinedHeaders"),
        MANIFEST_FILTERS("manifestFilters");


        /* JADX INFO: renamed from: i */
        private static final /* synthetic */ EnumEntries f6858i = AbstractC8800a.m37687a(m7448a());

        /* JADX INFO: renamed from: a */
        private final String f6859a;

        a(String str) {
            this.f6859a = str;
        }

        /* JADX INFO: renamed from: b */
        public final String m7449b() {
            return this.f6859a;
        }
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo7439a(String str, String str2);

    /* JADX INFO: renamed from: b */
    public void mo7440b(List keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(keys, 10));
        Iterator it = keys.iterator();
        while (it.hasNext()) {
            arrayList.add(((a) it.next()).m7449b());
        }
        mo7441c(arrayList);
    }

    /* JADX INFO: renamed from: c */
    protected abstract void mo7441c(List list);

    /* JADX INFO: renamed from: d */
    protected abstract void mo7442d(C2077b c2077b);

    /* JADX INFO: renamed from: e */
    protected abstract List mo7443e(String str, String str2);

    /* JADX INFO: renamed from: f */
    public final String m7444f(a key, String scopeKey) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(scopeKey, "scopeKey");
        List listMo7443e = mo7443e(key.m7449b(), scopeKey);
        if (listMo7443e.isEmpty()) {
            return null;
        }
        return ((C2077b) listMo7443e.get(0)).m8037e();
    }

    /* JADX INFO: renamed from: g */
    public void mo7445g(a key, String value, String scopeKey) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(scopeKey, "scopeKey");
        mo7439a(key.m7449b(), scopeKey);
        mo7442d(new C2077b(key.m7449b(), value, new Date(), scopeKey));
    }

    /* JADX INFO: renamed from: h */
    public void mo7446h(Map fields, String scopeKey) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(scopeKey, "scopeKey");
        for (Map.Entry entry : fields.entrySet()) {
            mo7439a(((a) entry.getKey()).m7449b(), scopeKey);
            mo7442d(new C2077b(((a) entry.getKey()).m7449b(), (String) entry.getValue(), new Date(), scopeKey));
        }
    }

    /* JADX INFO: renamed from: i */
    public void mo7447i(a key, String scopeKey, Function1 updater) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(scopeKey, "scopeKey");
        Intrinsics.checkNotNullParameter(updater, "updater");
        String strM7444f = m7444f(key, scopeKey);
        mo7439a(key.m7449b(), scopeKey);
        mo7442d(new C2077b(key.m7449b(), (String) updater.invoke(strM7444f), new Date(), scopeKey));
    }
}
