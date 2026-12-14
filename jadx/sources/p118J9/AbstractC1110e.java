package p118J9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: J9.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1110e extends AbstractC1106a {

    /* JADX INFO: renamed from: a */
    private AbstractC1108c f3568a;

    protected AbstractC1110e(AbstractC1108c arrayMap) {
        Intrinsics.checkNotNullParameter(arrayMap, "arrayMap");
        this.f3568a = arrayMap;
    }

    /* JADX INFO: renamed from: g */
    private final String m4223g(AbstractC1108c abstractC1108c, int i10, String str) {
        Object next;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Race condition happened, the size of ArrayMap is " + i10 + " but it isn't an `" + str + '`');
        sb2.append('\n');
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Type: ");
        sb3.append(abstractC1108c.getClass());
        sb2.append(sb3.toString());
        sb2.append('\n');
        StringBuilder sb4 = new StringBuilder();
        Map mapM4254b = mo1551d().m4254b();
        sb4.append("[");
        sb4.append('\n');
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(abstractC1108c, 10));
        int i11 = 0;
        for (Object obj : abstractC1108c) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.m34537w();
            }
            Iterator it = mapM4254b.entrySet().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((Number) ((Map.Entry) next).getValue()).intValue() != i11);
            sb4.append("  " + ((Map.Entry) next) + '[' + i11 + "]: " + obj);
            sb4.append('\n');
            arrayList.add(sb4);
            i11 = i12;
        }
        sb4.append("]");
        sb4.append('\n');
        sb2.append("Content: " + sb4.toString());
        sb2.append('\n');
        return sb2.toString();
    }

    @Override // p118J9.AbstractC1106a
    /* JADX INFO: renamed from: a */
    protected final AbstractC1108c mo4212a() {
        return this.f3568a;
    }

    @Override // p118J9.AbstractC1106a
    /* JADX INFO: renamed from: e */
    protected final void mo4213e(String keyQualifiedName, Object value) {
        Intrinsics.checkNotNullParameter(keyQualifiedName, "keyQualifiedName");
        Intrinsics.checkNotNullParameter(value, "value");
        int iM4256e = mo1551d().m4256e(keyQualifiedName);
        int iMo4218a = this.f3568a.mo4218a();
        if (iMo4218a == 0) {
            AbstractC1108c abstractC1108c = this.f3568a;
            if (!(abstractC1108c instanceof C1114i)) {
                throw new IllegalStateException(m4223g(abstractC1108c, 0, "EmptyArrayMap"));
            }
            this.f3568a = new C1120o(value, iM4256e);
            return;
        }
        if (iMo4218a == 1) {
            AbstractC1108c abstractC1108c2 = this.f3568a;
            try {
                Intrinsics.m34620e(abstractC1108c2, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
                C1120o c1120o = (C1120o) abstractC1108c2;
                if (c1120o.m4236e() == iM4256e) {
                    this.f3568a = new C1120o(value, iM4256e);
                    return;
                } else {
                    C1109d c1109d = new C1109d();
                    c1109d.mo4219d(c1120o.m4236e(), c1120o.m4237f());
                    this.f3568a = c1109d;
                }
            } catch (ClassCastException e10) {
                throw new IllegalStateException(m4223g(abstractC1108c2, 1, "OneElementArrayMap"), e10);
            }
        }
        this.f3568a.mo4219d(iM4256e, value);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC1110e() {
        C1114i c1114i = C1114i.f3581a;
        Intrinsics.m34620e(c1114i, "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
        this(c1114i);
    }
}
