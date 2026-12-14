package p034C9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p118J9.AbstractC1108c;
import p118J9.AbstractC1110e;
import p118J9.AbstractC1131z;
import p154M9.AbstractC1559a;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: C9.r0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0410r0 extends AbstractC1110e implements Iterable, InterfaceC9409a {

    /* JADX INFO: renamed from: b */
    public static final a f1427b = new a(null);

    /* JADX INFO: renamed from: c */
    private static final C0410r0 f1428c = new C0410r0(CollectionsKt.m34527m());

    /* JADX INFO: renamed from: C9.r0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC1131z {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p118J9.AbstractC1131z
        /* JADX INFO: renamed from: c */
        public int mo1558c(ConcurrentHashMap concurrentHashMap, String key, Function1 compute) {
            int iIntValue;
            Intrinsics.checkNotNullParameter(concurrentHashMap, "<this>");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(compute, "compute");
            Integer num = (Integer) concurrentHashMap.get(key);
            if (num != null) {
                return num.intValue();
            }
            synchronized (concurrentHashMap) {
                try {
                    Integer num2 = (Integer) concurrentHashMap.get(key);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        Object objInvoke = compute.invoke(key);
                        concurrentHashMap.putIfAbsent(key, Integer.valueOf(((Number) objInvoke).intValue()));
                        iIntValue = ((Number) objInvoke).intValue();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return iIntValue;
        }

        /* JADX INFO: renamed from: j */
        public final C0410r0 m1559j(List attributes) {
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            return attributes.isEmpty() ? m1560k() : new C0410r0(attributes, null);
        }

        /* JADX INFO: renamed from: k */
        public final C0410r0 m1560k() {
            return C0410r0.f1428c;
        }

        private a() {
        }
    }

    public /* synthetic */ C0410r0(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }

    @Override // p118J9.AbstractC1106a
    /* JADX INFO: renamed from: d */
    protected AbstractC1131z mo1551d() {
        return f1427b;
    }

    /* JADX INFO: renamed from: k */
    public final C0410r0 m1552k(C0410r0 other) {
        AbstractC0406p0 abstractC0406p0Mo1543a;
        Intrinsics.checkNotNullParameter(other, "other");
        if (isEmpty() && other.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = f1427b.m4258h().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            AbstractC0406p0 abstractC0406p0 = (AbstractC0406p0) mo4212a().get(iIntValue);
            AbstractC0406p0 abstractC0406p1 = (AbstractC0406p0) other.mo4212a().get(iIntValue);
            if (abstractC0406p0 == null) {
                abstractC0406p0Mo1543a = abstractC0406p1 != null ? abstractC0406p1.mo1543a(abstractC0406p0) : null;
            } else {
                abstractC0406p0Mo1543a = abstractC0406p0.mo1543a(abstractC0406p1);
            }
            AbstractC1559a.m5851a(arrayList, abstractC0406p0Mo1543a);
        }
        return f1427b.m1559j(arrayList);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m1553l(AbstractC0406p0 attribute) {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        return mo4212a().get(f1427b.m4257f(attribute.mo1544b())) != null;
    }

    /* JADX INFO: renamed from: m */
    public final C0410r0 m1554m(C0410r0 other) {
        AbstractC0406p0 abstractC0406p0Mo1545c;
        Intrinsics.checkNotNullParameter(other, "other");
        if (isEmpty() && other.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = f1427b.m4258h().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            AbstractC0406p0 abstractC0406p0 = (AbstractC0406p0) mo4212a().get(iIntValue);
            AbstractC0406p0 abstractC0406p1 = (AbstractC0406p0) other.mo4212a().get(iIntValue);
            if (abstractC0406p0 == null) {
                abstractC0406p0Mo1545c = abstractC0406p1 != null ? abstractC0406p1.mo1545c(abstractC0406p0) : null;
            } else {
                abstractC0406p0Mo1545c = abstractC0406p0.mo1545c(abstractC0406p1);
            }
            AbstractC1559a.m5851a(arrayList, abstractC0406p0Mo1545c);
        }
        return f1427b.m1559j(arrayList);
    }

    /* JADX INFO: renamed from: n */
    public final C0410r0 m1555n(AbstractC0406p0 attribute) {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        if (m1553l(attribute)) {
            return this;
        }
        if (isEmpty()) {
            return new C0410r0(attribute);
        }
        return f1427b.m1559j(CollectionsKt.m34246D0(CollectionsKt.m34262T0(this), attribute));
    }

    /* JADX INFO: renamed from: q */
    public final C0410r0 m1556q(AbstractC0406p0 attribute) {
        Intrinsics.checkNotNullParameter(attribute, "attribute");
        if (!isEmpty()) {
            AbstractC1108c abstractC1108cMo4212a = mo4212a();
            ArrayList arrayList = new ArrayList();
            for (Object obj : abstractC1108cMo4212a) {
                if (!Intrinsics.m34617b((AbstractC0406p0) obj, attribute)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() != mo4212a().mo4218a()) {
                return f1427b.m1559j(arrayList);
            }
        }
        return this;
    }

    private C0410r0(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC0406p0 abstractC0406p0 = (AbstractC0406p0) it.next();
            m4214f(abstractC0406p0.mo1544b(), abstractC0406p0);
        }
    }

    private C0410r0(AbstractC0406p0 abstractC0406p0) {
        this(CollectionsKt.m34519e(abstractC0406p0));
    }
}
