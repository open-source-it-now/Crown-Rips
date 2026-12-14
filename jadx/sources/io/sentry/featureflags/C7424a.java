package io.sentry.featureflags;

import android.support.v4.media.session.AbstractC3267b;
import io.sentry.C7725w3;
import io.sentry.protocol.C7554g;
import io.sentry.util.C7678a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: io.sentry.featureflags.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7424a implements InterfaceC7425b {

    /* JADX INFO: renamed from: a */
    private volatile CopyOnWriteArrayList f29114a;

    /* JADX INFO: renamed from: b */
    private final C7678a f29115b;

    /* JADX INFO: renamed from: c */
    private int f29116c;

    private C7424a(int i10) {
        this.f29115b = new C7678a();
        this.f29116c = i10;
        this.f29114a = new CopyOnWriteArrayList();
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC7425b m32151a(C7725w3 c7725w3) {
        int maxFeatureFlags = c7725w3.getMaxFeatureFlags();
        return maxFeatureFlags > 0 ? new C7424a(maxFeatureFlags) : C7426c.m32155a();
    }

    /* JADX INFO: renamed from: b */
    private static InterfaceC7425b m32152b(int i10, C7424a c7424a, C7424a c7424a2, C7424a c7424a3) {
        CopyOnWriteArrayList copyOnWriteArrayList = c7424a == null ? null : c7424a.f29114a;
        CopyOnWriteArrayList copyOnWriteArrayList2 = c7424a2 == null ? null : c7424a2.f29114a;
        CopyOnWriteArrayList copyOnWriteArrayList3 = c7424a3 != null ? c7424a3.f29114a : null;
        int size = copyOnWriteArrayList == null ? 0 : copyOnWriteArrayList.size();
        int size2 = copyOnWriteArrayList2 == null ? 0 : copyOnWriteArrayList2.size();
        int size3 = copyOnWriteArrayList3 != null ? copyOnWriteArrayList3.size() : 0;
        if (size == 0 && size2 == 0 && size3 == 0) {
            return C7426c.m32155a();
        }
        int i11 = size - 1;
        int i12 = size2 - 1;
        int i13 = size3 - 1;
        if (copyOnWriteArrayList != null && i11 >= 0) {
            AbstractC3267b.m12643a(copyOnWriteArrayList.get(i11));
        }
        if (copyOnWriteArrayList2 != null && i12 >= 0) {
            AbstractC3267b.m12643a(copyOnWriteArrayList2.get(i12));
        }
        if (copyOnWriteArrayList3 != null && i13 >= 0) {
            AbstractC3267b.m12643a(copyOnWriteArrayList3.get(i13));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(i10);
        linkedHashMap.size();
        ArrayList arrayList = new ArrayList(linkedHashMap.values());
        Collections.reverse(arrayList);
        return new C7424a(i10, new CopyOnWriteArrayList(arrayList));
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC7425b m32153c(C7725w3 c7725w3, InterfaceC7425b interfaceC7425b, InterfaceC7425b interfaceC7425b2, InterfaceC7425b interfaceC7425b3) {
        int maxFeatureFlags = c7725w3.getMaxFeatureFlags();
        if (maxFeatureFlags <= 0) {
            return C7426c.m32155a();
        }
        return m32152b(maxFeatureFlags, interfaceC7425b instanceof C7424a ? (C7424a) interfaceC7425b : null, interfaceC7425b2 instanceof C7424a ? (C7424a) interfaceC7425b2 : null, interfaceC7425b3 instanceof C7424a ? (C7424a) interfaceC7425b3 : null);
    }

    @Override // io.sentry.featureflags.InterfaceC7425b
    /* JADX INFO: renamed from: g */
    public C7554g mo32154g() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f29114a.iterator();
        if (!it.hasNext()) {
            return new C7554g(arrayList);
        }
        AbstractC3267b.m12643a(it.next());
        throw null;
    }

    @Override // io.sentry.featureflags.InterfaceC7425b
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public InterfaceC7425b m40415clone() {
        return new C7424a(this);
    }

    private C7424a(int i10, CopyOnWriteArrayList copyOnWriteArrayList) {
        this.f29115b = new C7678a();
        this.f29116c = i10;
        this.f29114a = copyOnWriteArrayList;
    }

    private C7424a(C7424a c7424a) {
        this.f29115b = new C7678a();
        this.f29116c = c7424a.f29116c;
        this.f29114a = new CopyOnWriteArrayList(c7424a.f29114a);
    }
}
