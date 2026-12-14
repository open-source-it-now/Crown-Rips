package p506p2;

import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p111J2.AbstractC1032d;
import p442k2.InterfaceC7838d;
import p456l2.InterfaceC8159c;
import p491o2.C8399c;

/* JADX INFO: renamed from: p2.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8587k {

    /* JADX INFO: renamed from: d */
    public static final a f32407d = new a(null);

    /* JADX INFO: renamed from: e */
    private static final ConcurrentHashMap f32408e = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    private final AbstractC1032d f32409a;

    /* JADX INFO: renamed from: b */
    private final int f32410b;

    /* JADX INFO: renamed from: c */
    private final int f32411c;

    /* JADX INFO: renamed from: p2.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m37126a(Date until) {
            Intrinsics.checkNotNullParameter(until, "until");
            synchronized (C8587k.f32408e) {
                try {
                    ConcurrentHashMap concurrentHashMap = C8587k.f32408e;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Map.Entry entry : concurrentHashMap.entrySet()) {
                        if (((C8589m) entry.getValue()).m37132b().compareTo(until) < 0) {
                            linkedHashMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        ((C8589m) entry2.getValue()).m37131a().clear();
                        C8587k.f32408e.remove(entry2.getKey());
                    }
                    Unit unit = Unit.f30640a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m37127b(String cacheKey, InterfaceC8586j frameLoader) {
            Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
            Intrinsics.checkNotNullParameter(frameLoader, "frameLoader");
            C8587k.f32408e.put(cacheKey, new C8589m(frameLoader, new Date()));
        }

        private a() {
        }
    }

    public C8587k(AbstractC1032d platformBitmapFactory, int i10, int i11) {
        Intrinsics.checkNotNullParameter(platformBitmapFactory, "platformBitmapFactory");
        this.f32409a = platformBitmapFactory;
        this.f32410b = i10;
        this.f32411c = i11;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC8586j m37125b(String cacheKey, InterfaceC8159c bitmapFrameRenderer, InterfaceC7838d animationInformation) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Intrinsics.checkNotNullParameter(bitmapFrameRenderer, "bitmapFrameRenderer");
        Intrinsics.checkNotNullParameter(animationInformation, "animationInformation");
        ConcurrentHashMap concurrentHashMap = f32408e;
        synchronized (concurrentHashMap) {
            C8589m c8589m = (C8589m) concurrentHashMap.get(cacheKey);
            if (c8589m == null) {
                Unit unit = Unit.f30640a;
                return new C8583g(this.f32409a, bitmapFrameRenderer, new C8399c(this.f32410b), animationInformation, this.f32411c);
            }
            concurrentHashMap.remove(cacheKey);
            return c8589m.m37131a();
        }
    }
}
