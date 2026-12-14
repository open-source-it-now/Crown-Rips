package io.sentry.android.replay.capture;

import android.graphics.Bitmap;
import android.view.MotionEvent;
import io.sentry.AbstractC7487l;
import io.sentry.C6917A1;
import io.sentry.C6950H;
import io.sentry.C7410e;
import io.sentry.C7725w3;
import io.sentry.C7730x3;
import io.sentry.InterfaceC6947G1;
import io.sentry.InterfaceC7035Y;
import io.sentry.InterfaceC7046a0;
import io.sentry.android.replay.C7268c;
import io.sentry.android.replay.C7290i;
import io.sentry.android.replay.C7300s;
import io.sentry.protocol.C7574x;
import io.sentry.rrweb.AbstractC7616b;
import io.sentry.rrweb.C7615a;
import io.sentry.rrweb.C7621g;
import io.sentry.rrweb.C7622h;
import io.sentry.rrweb.C7624j;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.C8009E;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p485n8.AbstractC8343a;

/* JADX INFO: renamed from: io.sentry.android.replay.capture.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC7276h {

    /* JADX INFO: renamed from: a */
    public static final a f28668a = a.f28669a;

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ a f28669a = new a();

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class C9617a extends AbstractC8033o implements Function1 {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Date f28670a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ List f28671b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C9617a(Date date, List list) {
                super(1);
                this.f28670a = date;
                this.f28671b = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m31622a(AbstractC7616b event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.m33139e() >= this.f28670a.getTime()) {
                    this.f28671b.add(event);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m31622a((AbstractC7616b) obj);
                return Unit.f30640a;
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.h$a$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b implements Comparator {
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC8343a.m35919a(Long.valueOf(((AbstractC7616b) obj).m33139e()), Long.valueOf(((AbstractC7616b) obj2).m33139e()));
            }
        }

        private a() {
        }

        /* JADX WARN: Code duplicated, block: B:14:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:35:0x0124  */
        /* JADX INFO: renamed from: b */
        private final c m31615b(C7725w3 c7725w3, File file, C7574x c7574x, Date date, int i10, int i11, int i12, int i13, int i14, long j10, C7730x3.b bVar, String str, List list, Deque deque) {
            boolean z10;
            AbstractC7616b abstractC7616bMo30599a;
            Object obj;
            Date dateM32408e = AbstractC7487l.m32408e(date.getTime() + j10);
            Intrinsics.checkNotNullExpressionValue(dateM32408e, "getDateTime(...)");
            C7730x3 c7730x3 = new C7730x3();
            c7730x3.m32369W(c7574x);
            c7730x3.m33646j0(c7574x);
            c7730x3.m33649m0(i10);
            c7730x3.m33650n0(dateM32408e);
            c7730x3.m33647k0(date);
            c7730x3.m33648l0(bVar);
            c7730x3.m33655s0(file);
            ArrayList arrayList = new ArrayList();
            C7621g c7621g = new C7621g();
            c7621g.m33140f(date.getTime());
            c7621g.m33191l(i11);
            c7621g.m33193n(i12);
            arrayList.add(c7621g);
            C7624j c7624j = new C7624j();
            c7624j.m33140f(date.getTime());
            c7624j.m33234C(i10);
            c7624j.m33240w(j10);
            c7624j.m33241x(i13);
            c7624j.m33235D(file.length());
            c7624j.m33242y(i14);
            c7624j.m33243z(i11);
            c7624j.m33238G(i12);
            c7624j.m33232A(0);
            c7624j.m33236E(0);
            arrayList.add(c7624j);
            LinkedList linkedList = new LinkedList();
            Iterator it = list.iterator();
            C7410e c7410e = null;
            while (it.hasNext()) {
                C7410e c7410e2 = (C7410e) it.next();
                if (c7410e != null) {
                    a aVar = f28669a;
                    z10 = aVar.m31617e(c7410e) && aVar.m31618f(c7410e2) && c7410e2.m32112r().getTime() + 5000 >= date.getTime();
                }
                if ((c7410e2.m32112r().getTime() >= date.getTime() || z10) && c7410e2.m32112r().getTime() < dateM32408e.getTime() && (abstractC7616bMo30599a = c7725w3.getReplayController().getReplayBreadcrumbConverter().mo30599a(c7410e2)) != null) {
                    arrayList.add(abstractC7616bMo30599a);
                    C7615a c7615a = abstractC7616bMo30599a instanceof C7615a ? (C7615a) abstractC7616bMo30599a : null;
                    if (Intrinsics.m34617b(c7615a != null ? c7615a.m33121n() : null, "navigation")) {
                        C7615a c7615a2 = (C7615a) abstractC7616bMo30599a;
                        Map mapM33122o = c7615a2.m33122o();
                        if (mapM33122o != null) {
                            Intrinsics.m34619d(mapM33122o);
                            obj = mapM33122o.get("to");
                            if (obj == null) {
                                obj = null;
                            }
                        } else {
                            obj = null;
                        }
                        if (obj instanceof String) {
                            Map mapM33122o2 = c7615a2.m33122o();
                            Intrinsics.m34619d(mapM33122o2);
                            Object obj2 = mapM33122o2.get("to");
                            Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.String");
                            linkedList.add((String) obj2);
                        }
                    }
                }
                c7410e = c7410e2;
            }
            if (str != null && !Intrinsics.m34617b(CollectionsKt.firstOrNull(linkedList), str)) {
                linkedList.addFirst(str);
            }
            m31621g(deque, dateM32408e.getTime(), new C9617a(date, arrayList));
            if (i10 == 0) {
                arrayList.add(new C7622h(c7725w3));
            }
            C6917A1 c6917a1 = new C6917A1();
            c6917a1.m30238c(Integer.valueOf(i10));
            c6917a1.m30237b(CollectionsKt.m34253K0(arrayList, new b()));
            c7730x3.m33654r0(linkedList);
            return new c.a(c7730x3, c6917a1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static final void m31616d(C8009E c8009e, InterfaceC7035Y scope) {
            Intrinsics.checkNotNullParameter(scope, "scope");
            c8009e.f30725a = new ArrayList(scope.mo30423v());
        }

        /* JADX INFO: renamed from: e */
        private final boolean m31617e(C7410e c7410e) {
            if (c7410e == null || !Intrinsics.m34617b(c7410e.m32106l(), "network.event")) {
                return false;
            }
            Map mapM32108n = c7410e.m32108n();
            Intrinsics.checkNotNullExpressionValue(mapM32108n, "getData(...)");
            Object obj = mapM32108n.get("action");
            if (obj == null) {
                obj = null;
            }
            return Intrinsics.m34617b(obj, "NETWORK_AVAILABLE");
        }

        /* JADX INFO: renamed from: f */
        private final boolean m31618f(C7410e c7410e) {
            return Intrinsics.m34617b(c7410e.m32106l(), "network.event") && c7410e.m32108n().containsKey("network_type");
        }

        /* JADX INFO: renamed from: h */
        public static /* synthetic */ void m31619h(a aVar, Deque deque, long j10, Function1 function1, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                function1 = null;
            }
            aVar.m31621g(deque, j10, function1);
        }

        /* JADX INFO: renamed from: c */
        public final c m31620c(InterfaceC7046a0 interfaceC7046a0, C7725w3 options, long j10, Date currentSegmentTimestamp, C7574x replayId, int i10, int i11, int i12, C7730x3.b replayType, C7290i c7290i, int i13, int i14, String str, List list, Deque events) {
            C7268c c7268cM31662v;
            List list2;
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(currentSegmentTimestamp, "currentSegmentTimestamp");
            Intrinsics.checkNotNullParameter(replayId, "replayId");
            Intrinsics.checkNotNullParameter(replayType, "replayType");
            Intrinsics.checkNotNullParameter(events, "events");
            if (c7290i == null || (c7268cM31662v = C7290i.m31662v(c7290i, Math.min(j10, 300000L), currentSegmentTimestamp.getTime(), i10, i11, i12, i13, i14, null, 128, null)) == null) {
                return c.b.f28674a;
            }
            File fileM31550a = c7268cM31662v.m31550a();
            int iM31551b = c7268cM31662v.m31551b();
            long jM31552c = c7268cM31662v.m31552c();
            if (list == null) {
                final C8009E c8009e = new C8009E();
                c8009e.f30725a = CollectionsKt.m34527m();
                if (interfaceC7046a0 != null) {
                    interfaceC7046a0.m30830o(new InterfaceC6947G1() { // from class: io.sentry.android.replay.capture.g
                        @Override // io.sentry.InterfaceC6947G1
                        /* JADX INFO: renamed from: a */
                        public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                            InterfaceC7276h.a.m31616d(c8009e, interfaceC7035Y);
                        }
                    });
                }
                list2 = (List) c8009e.f30725a;
            } else {
                list2 = list;
            }
            return m31615b(options, fileM31550a, replayId, currentSegmentTimestamp, i10, i11, i12, iM31551b, i13, jM31552c, replayType, str, list2, events);
        }

        /* JADX INFO: renamed from: g */
        public final void m31621g(Deque events, long j10, Function1 function1) {
            Intrinsics.checkNotNullParameter(events, "events");
            Iterator it = events.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                AbstractC7616b abstractC7616b = (AbstractC7616b) it.next();
                if (abstractC7616b.m33139e() < j10) {
                    if (function1 != null) {
                        Intrinsics.m34619d(abstractC7616b);
                        function1.invoke(abstractC7616b);
                    }
                    it.remove();
                }
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m31623a(InterfaceC7276h interfaceC7276h, int i10, C7574x c7574x, C7730x3.b bVar, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
            }
            if ((i11 & 1) != 0) {
                i10 = 0;
            }
            if ((i11 & 2) != 0) {
                c7574x = new C7574x();
            }
            if ((i11 & 4) != 0) {
                bVar = null;
            }
            interfaceC7276h.mo31561d(i10, c7574x, bVar);
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.capture.h$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class c {

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.h$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a extends c {

            /* JADX INFO: renamed from: a */
            private final C7730x3 f28672a;

            /* JADX INFO: renamed from: b */
            private final C6917A1 f28673b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C7730x3 replay, C6917A1 recording) {
                super(null);
                Intrinsics.checkNotNullParameter(replay, "replay");
                Intrinsics.checkNotNullParameter(recording, "recording");
                this.f28672a = replay;
                this.f28673b = recording;
            }

            /* JADX INFO: renamed from: b */
            public static /* synthetic */ void m31624b(a aVar, InterfaceC7046a0 interfaceC7046a0, C6950H c6950h, int i10, Object obj) {
                if ((i10 & 2) != 0) {
                    c6950h = new C6950H();
                }
                aVar.m31625a(interfaceC7046a0, c6950h);
            }

            /* JADX INFO: renamed from: a */
            public final void m31625a(InterfaceC7046a0 interfaceC7046a0, C6950H hint) {
                Intrinsics.checkNotNullParameter(hint, "hint");
                if (interfaceC7046a0 != null) {
                    C7730x3 c7730x3 = this.f28672a;
                    hint.m30448l(this.f28673b);
                    Unit unit = Unit.f30640a;
                    interfaceC7046a0.mo30565s(c7730x3, hint);
                }
            }

            /* JADX INFO: renamed from: c */
            public final C7730x3 m31626c() {
                return this.f28672a;
            }

            /* JADX INFO: renamed from: d */
            public final void m31627d(int i10) {
                this.f28672a.m33649m0(i10);
                List<AbstractC7616b> listM30236a = this.f28673b.m30236a();
                if (listM30236a != null) {
                    for (AbstractC7616b abstractC7616b : listM30236a) {
                        if (abstractC7616b instanceof C7624j) {
                            ((C7624j) abstractC7616b).m33234C(i10);
                        }
                    }
                }
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return Intrinsics.m34617b(this.f28672a, aVar.f28672a) && Intrinsics.m34617b(this.f28673b, aVar.f28673b);
            }

            public int hashCode() {
                return (this.f28672a.hashCode() * 31) + this.f28673b.hashCode();
            }

            public String toString() {
                return "Created(replay=" + this.f28672a + ", recording=" + this.f28673b + ')';
            }
        }

        /* JADX INFO: renamed from: io.sentry.android.replay.capture.h$c$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b extends c {

            /* JADX INFO: renamed from: a */
            public static final b f28674a = new b();

            private b() {
                super(null);
            }
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    /* JADX INFO: renamed from: a */
    C7574x mo31559a();

    /* JADX INFO: renamed from: b */
    InterfaceC7276h mo31607b();

    /* JADX INFO: renamed from: c */
    void mo31560c(MotionEvent motionEvent);

    /* JADX INFO: renamed from: d */
    void mo31561d(int i10, C7574x c7574x, C7730x3.b bVar);

    /* JADX INFO: renamed from: e */
    void mo31562e(Date date);

    /* JADX INFO: renamed from: f */
    void mo31563f(int i10);

    /* JADX INFO: renamed from: g */
    int mo31564g();

    /* JADX INFO: renamed from: h */
    void mo31608h(boolean z10, Function1 function1);

    /* JADX INFO: renamed from: i */
    void mo31609i(Bitmap bitmap, Function2 function2);

    /* JADX INFO: renamed from: k */
    void mo31565k(C7300s c7300s);

    void pause();

    void resume();

    void stop();
}
