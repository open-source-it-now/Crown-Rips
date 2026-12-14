package io.sentry.android.replay.gestures;

import android.view.MotionEvent;
import io.sentry.android.replay.C7300s;
import io.sentry.rrweb.C7619e;
import io.sentry.rrweb.C7620f;
import io.sentry.transport.InterfaceC7651o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.gestures.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7287b {

    /* JADX INFO: renamed from: e */
    public static final a f28711e = new a(null);

    /* JADX INFO: renamed from: f */
    public static final int f28712f = 8;

    /* JADX INFO: renamed from: a */
    private final InterfaceC7651o f28713a;

    /* JADX INFO: renamed from: b */
    private final LinkedHashMap f28714b;

    /* JADX INFO: renamed from: c */
    private long f28715c;

    /* JADX INFO: renamed from: d */
    private long f28716d;

    /* JADX INFO: renamed from: io.sentry.android.replay.gestures.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C7287b(InterfaceC7651o dateProvider) {
        Intrinsics.checkNotNullParameter(dateProvider, "dateProvider");
        this.f28713a = dateProvider;
        this.f28714b = new LinkedHashMap(10);
    }

    /* JADX INFO: renamed from: a */
    public final List m31655a(MotionEvent event, C7300s recorderConfig) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(recorderConfig, "recorderConfig");
        int actionMasked = event.getActionMasked();
        int i10 = 10;
        int i11 = 0;
        List list = null;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    long jMo31068a = this.f28713a.mo31068a();
                    long j10 = this.f28716d;
                    if (j10 != 0 && j10 + ((long) 50) > jMo31068a) {
                        return null;
                    }
                    this.f28716d = jMo31068a;
                    Set<Integer> setKeySet = this.f28714b.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                    for (Integer num : setKeySet) {
                        Intrinsics.m34619d(num);
                        int iFindPointerIndex = event.findPointerIndex(num.intValue());
                        if (iFindPointerIndex != -1) {
                            if (this.f28715c == 0) {
                                this.f28715c = jMo31068a;
                            }
                            Object obj = this.f28714b.get(num);
                            Intrinsics.m34619d(obj);
                            C7620f.b bVar = new C7620f.b();
                            bVar.m33183i(event.getX(iFindPointerIndex) * recorderConfig.m31719e());
                            bVar.m33184j(event.getY(iFindPointerIndex) * recorderConfig.m31720f());
                            bVar.m33180f(i11);
                            bVar.m33181g(jMo31068a - this.f28715c);
                            ((Collection) obj).add(bVar);
                        }
                        list = list;
                        i11 = 0;
                    }
                    List list2 = list;
                    long j11 = jMo31068a - this.f28715c;
                    if (j11 <= 500) {
                        return list2;
                    }
                    ArrayList arrayList = new ArrayList(this.f28714b.size());
                    Iterator it = this.f28714b.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        int iIntValue = ((Number) entry.getKey()).intValue();
                        ArrayList<C7620f.b> arrayList2 = (ArrayList) entry.getValue();
                        if (!arrayList2.isEmpty()) {
                            C7620f c7620f = new C7620f();
                            c7620f.m33140f(jMo31068a);
                            ArrayList arrayList3 = new ArrayList(CollectionsKt.m34538x(arrayList2, i10));
                            for (C7620f.b bVar2 : arrayList2) {
                                bVar2.m33181g(bVar2.m33179e() - j11);
                                arrayList3.add(bVar2);
                                it = it;
                            }
                            c7620f.m33171n(arrayList3);
                            c7620f.m33170m(iIntValue);
                            arrayList.add(c7620f);
                            Object obj2 = this.f28714b.get(Integer.valueOf(iIntValue));
                            Intrinsics.m34619d(obj2);
                            ((ArrayList) obj2).clear();
                            it = it;
                            i10 = 10;
                        }
                    }
                    this.f28715c = 0L;
                    return arrayList;
                }
                if (actionMasked == 3) {
                    this.f28714b.clear();
                    C7619e c7619e = new C7619e();
                    c7619e.m33140f(this.f28713a.mo31068a());
                    c7619e.m33161u(event.getX() * recorderConfig.m31719e());
                    c7619e.m33162v(event.getY() * recorderConfig.m31720f());
                    c7619e.m33157q(0);
                    c7619e.m33159s(0);
                    c7619e.m33158r(C7619e.b.TouchCancel);
                    return CollectionsKt.m34519e(c7619e);
                }
                if (actionMasked != 5) {
                    if (actionMasked != 6) {
                        return null;
                    }
                }
            }
            int pointerId = event.getPointerId(event.getActionIndex());
            int iFindPointerIndex2 = event.findPointerIndex(pointerId);
            if (iFindPointerIndex2 == -1) {
                return null;
            }
            this.f28714b.remove(Integer.valueOf(pointerId));
            C7619e c7619e2 = new C7619e();
            c7619e2.m33140f(this.f28713a.mo31068a());
            c7619e2.m33161u(event.getX(iFindPointerIndex2) * recorderConfig.m31719e());
            c7619e2.m33162v(event.getY(iFindPointerIndex2) * recorderConfig.m31720f());
            c7619e2.m33157q(0);
            c7619e2.m33159s(pointerId);
            c7619e2.m33158r(C7619e.b.TouchEnd);
            return CollectionsKt.m34519e(c7619e2);
        }
        int pointerId2 = event.getPointerId(event.getActionIndex());
        int iFindPointerIndex3 = event.findPointerIndex(pointerId2);
        if (iFindPointerIndex3 == -1) {
            return null;
        }
        this.f28714b.put(Integer.valueOf(pointerId2), new ArrayList(10));
        C7619e c7619e3 = new C7619e();
        c7619e3.m33140f(this.f28713a.mo31068a());
        c7619e3.m33161u(event.getX(iFindPointerIndex3) * recorderConfig.m31719e());
        c7619e3.m33162v(event.getY(iFindPointerIndex3) * recorderConfig.m31720f());
        c7619e3.m33157q(0);
        c7619e3.m33159s(pointerId2);
        c7619e3.m33158r(C7619e.b.TouchStart);
        return CollectionsKt.m34519e(c7619e3);
    }
}
