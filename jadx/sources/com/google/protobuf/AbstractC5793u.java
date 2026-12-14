package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.protobuf.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC5793u {

    /* JADX INFO: renamed from: a */
    private static final AbstractC5793u f22399a;

    /* JADX INFO: renamed from: b */
    private static final AbstractC5793u f22400b;

    /* JADX INFO: renamed from: com.google.protobuf.u$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b extends AbstractC5793u {

        /* JADX INFO: renamed from: c */
        private static final Class f22401c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

        private b() {
            super();
        }

        /* JADX INFO: renamed from: f */
        static List m24988f(Object obj, long j10) {
            return (List) AbstractC5773c0.m24689A(obj, j10);
        }

        /* JADX INFO: renamed from: g */
        private static List m24989g(Object obj, long j10, int i10) {
            List listM24988f = m24988f(obj, j10);
            if (listM24988f.isEmpty()) {
                List c5791s = listM24988f instanceof InterfaceC5792t ? new C5791s(i10) : new ArrayList(i10);
                AbstractC5773c0.m24703O(obj, j10, c5791s);
                return c5791s;
            }
            if (f22401c.isAssignableFrom(listM24988f.getClass())) {
                ArrayList arrayList = new ArrayList(listM24988f.size() + i10);
                arrayList.addAll(listM24988f);
                AbstractC5773c0.m24703O(obj, j10, arrayList);
                return arrayList;
            }
            if (!(listM24988f instanceof C5771b0)) {
                return listM24988f;
            }
            C5791s c5791s2 = new C5791s(listM24988f.size() + i10);
            c5791s2.addAll((C5771b0) listM24988f);
            AbstractC5773c0.m24703O(obj, j10, c5791s2);
            return c5791s2;
        }

        @Override // com.google.protobuf.AbstractC5793u
        /* JADX INFO: renamed from: c */
        void mo24985c(Object obj, long j10) {
            Object objUnmodifiableList;
            List list = (List) AbstractC5773c0.m24689A(obj, j10);
            if (list instanceof InterfaceC5792t) {
                objUnmodifiableList = ((InterfaceC5792t) list).mo24680v();
            } else if (f22401c.isAssignableFrom(list.getClass())) {
                return;
            } else {
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            AbstractC5773c0.m24703O(obj, j10, objUnmodifiableList);
        }

        @Override // com.google.protobuf.AbstractC5793u
        /* JADX INFO: renamed from: d */
        void mo24986d(Object obj, Object obj2, long j10) {
            List listM24988f = m24988f(obj2, j10);
            List listM24989g = m24989g(obj, j10, listM24988f.size());
            int size = listM24989g.size();
            int size2 = listM24988f.size();
            if (size > 0 && size2 > 0) {
                listM24989g.addAll(listM24988f);
            }
            if (size > 0) {
                listM24988f = listM24989g;
            }
            AbstractC5773c0.m24703O(obj, j10, listM24988f);
        }

        @Override // com.google.protobuf.AbstractC5793u
        /* JADX INFO: renamed from: e */
        List mo24987e(Object obj, long j10) {
            return m24989g(obj, j10, 10);
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.u$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c extends AbstractC5793u {
        private c() {
            super();
        }

        /* JADX INFO: renamed from: f */
        static AbstractC5789q.b m24990f(Object obj, long j10) {
            return (AbstractC5789q.b) AbstractC5773c0.m24689A(obj, j10);
        }

        @Override // com.google.protobuf.AbstractC5793u
        /* JADX INFO: renamed from: c */
        void mo24985c(Object obj, long j10) {
            m24990f(obj, j10).mo24688h();
        }

        @Override // com.google.protobuf.AbstractC5793u
        /* JADX INFO: renamed from: d */
        void mo24986d(Object obj, Object obj2, long j10) {
            AbstractC5789q.b bVarM24990f = m24990f(obj, j10);
            AbstractC5789q.b bVarM24990f2 = m24990f(obj2, j10);
            int size = bVarM24990f.size();
            int size2 = bVarM24990f2.size();
            if (size > 0 && size2 > 0) {
                if (!bVarM24990f.mo24686B()) {
                    bVarM24990f = bVarM24990f.mo24573j(size2 + size);
                }
                bVarM24990f.addAll(bVarM24990f2);
            }
            if (size > 0) {
                bVarM24990f2 = bVarM24990f;
            }
            AbstractC5773c0.m24703O(obj, j10, bVarM24990f2);
        }

        @Override // com.google.protobuf.AbstractC5793u
        /* JADX INFO: renamed from: e */
        List mo24987e(Object obj, long j10) {
            AbstractC5789q.b bVarM24990f = m24990f(obj, j10);
            if (bVarM24990f.mo24686B()) {
                return bVarM24990f;
            }
            int size = bVarM24990f.size();
            AbstractC5789q.b bVarMo24573j = bVarM24990f.mo24573j(size == 0 ? 10 : size * 2);
            AbstractC5773c0.m24703O(obj, j10, bVarMo24573j);
            return bVarMo24573j;
        }
    }

    static {
        f22399a = new b();
        f22400b = new c();
    }

    /* JADX INFO: renamed from: a */
    static AbstractC5793u m24983a() {
        return f22399a;
    }

    /* JADX INFO: renamed from: b */
    static AbstractC5793u m24984b() {
        return f22400b;
    }

    /* JADX INFO: renamed from: c */
    abstract void mo24985c(Object obj, long j10);

    /* JADX INFO: renamed from: d */
    abstract void mo24986d(Object obj, Object obj2, long j10);

    /* JADX INFO: renamed from: e */
    abstract List mo24987e(Object obj, long j10);

    private AbstractC5793u() {
    }
}
