package p244U3;

import android.util.Pair;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p231T2.AbstractC2357a;
import p279X2.C2807b;
import p593w4.C9295a;

/* JADX INFO: renamed from: U3.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2500d extends AbstractC2357a {

    /* JADX INFO: renamed from: a */
    private int f8788a;

    /* JADX INFO: renamed from: b */
    private final Map f8789b = new LinkedHashMap();

    /* JADX INFO: renamed from: c */
    private final Map f8790c = new LinkedHashMap();

    @Override // p231T2.InterfaceC2361e
    /* JADX INFO: renamed from: a */
    public void mo9231a(C2807b request, String requestId, boolean z10) {
        Pair pair;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        if (C9295a.m39823g(0L) && (pair = (Pair) this.f8790c.get(requestId)) != null) {
            Object second = pair.second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            Object first = pair.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            C9295a.m39821e(0L, (String) second, ((Number) first).intValue());
            this.f8790c.remove(requestId);
        }
    }

    @Override // p231T2.AbstractC2357a, com.facebook.imagepipeline.producers.InterfaceC4416e0
    /* JADX INFO: renamed from: b */
    public void mo9212b(String requestId, String producerName) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
        if (C9295a.m39823g(0L)) {
            Pair pairCreate = Pair.create(Integer.valueOf(this.f8788a), "FRESCO_PRODUCER_" + StringsKt.m35008D(producerName, ':', '_', false, 4, null));
            Object second = pairCreate.second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            C9295a.m39817a(0L, (String) second, this.f8788a);
            this.f8789b.put(requestId, pairCreate);
            this.f8788a++;
        }
    }

    @Override // p231T2.AbstractC2357a, com.facebook.imagepipeline.producers.InterfaceC4416e0
    /* JADX INFO: renamed from: c */
    public void mo9213c(String requestId, String producerName, Map map) {
        Pair pair;
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
        if (C9295a.m39823g(0L) && (pair = (Pair) this.f8789b.get(requestId)) != null) {
            Object second = pair.second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            Object first = pair.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            C9295a.m39821e(0L, (String) second, ((Number) first).intValue());
            this.f8789b.remove(requestId);
        }
    }

    @Override // p231T2.InterfaceC2361e
    /* JADX INFO: renamed from: e */
    public void mo9232e(C2807b request, Object callerContext, String requestId, boolean z10) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callerContext, "callerContext");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        if (C9295a.m39823g(0L)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("FRESCO_REQUEST_");
            String string = request.m10936v().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            sb2.append(StringsKt.m35008D(string, ':', '_', false, 4, null));
            Pair pairCreate = Pair.create(Integer.valueOf(this.f8788a), sb2.toString());
            Object second = pairCreate.second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            C9295a.m39817a(0L, (String) second, this.f8788a);
            this.f8790c.put(requestId, pairCreate);
            this.f8788a++;
        }
    }

    @Override // p231T2.AbstractC2357a, com.facebook.imagepipeline.producers.InterfaceC4416e0
    /* JADX INFO: renamed from: f */
    public boolean mo9215f(String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        return false;
    }

    @Override // p231T2.InterfaceC2361e
    /* JADX INFO: renamed from: g */
    public void mo9233g(C2807b request, String requestId, Throwable throwable, boolean z10) {
        Pair pair;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (C9295a.m39823g(0L) && (pair = (Pair) this.f8790c.get(requestId)) != null) {
            Object second = pair.second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            Object first = pair.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            C9295a.m39821e(0L, (String) second, ((Number) first).intValue());
            this.f8790c.remove(requestId);
        }
    }

    @Override // p231T2.AbstractC2357a, com.facebook.imagepipeline.producers.InterfaceC4416e0
    /* JADX INFO: renamed from: h */
    public void mo9216h(String requestId, String producerName, String eventName) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (C9295a.m39823g(0L)) {
            C9295a.m39824h(0L, "FRESCO_PRODUCER_EVENT_" + StringsKt.m35008D(requestId, ':', '_', false, 4, null) + "_" + StringsKt.m35008D(producerName, ':', '_', false, 4, null) + "_" + StringsKt.m35008D(eventName, ':', '_', false, 4, null), C9295a.a.THREAD);
        }
    }

    @Override // p231T2.AbstractC2357a, com.facebook.imagepipeline.producers.InterfaceC4416e0
    /* JADX INFO: renamed from: i */
    public void mo9217i(String requestId, String producerName, Map map) {
        Pair pair;
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
        if (C9295a.m39823g(0L) && (pair = (Pair) this.f8789b.get(requestId)) != null) {
            Object second = pair.second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            Object first = pair.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            C9295a.m39821e(0L, (String) second, ((Number) first).intValue());
            this.f8789b.remove(requestId);
        }
    }

    @Override // p231T2.AbstractC2357a, com.facebook.imagepipeline.producers.InterfaceC4416e0
    /* JADX INFO: renamed from: j */
    public void mo9218j(String requestId, String producerName, Throwable t10, Map map) {
        Pair pair;
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(producerName, "producerName");
        Intrinsics.checkNotNullParameter(t10, "t");
        if (C9295a.m39823g(0L) && (pair = (Pair) this.f8789b.get(requestId)) != null) {
            Object second = pair.second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            Object first = pair.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            C9295a.m39821e(0L, (String) second, ((Number) first).intValue());
            this.f8789b.remove(requestId);
        }
    }

    @Override // p231T2.InterfaceC2361e
    /* JADX INFO: renamed from: k */
    public void mo9234k(String requestId) {
        Pair pair;
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        if (C9295a.m39823g(0L) && (pair = (Pair) this.f8790c.get(requestId)) != null) {
            Object second = pair.second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            Object first = pair.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            C9295a.m39821e(0L, (String) second, ((Number) first).intValue());
            this.f8790c.remove(requestId);
        }
    }
}
