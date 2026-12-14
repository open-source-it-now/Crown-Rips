package p147M2;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p026C1.C0274d;
import p026C1.InterfaceC0281k;
import p098I1.C0920g;
import p098I1.InterfaceC0927n;
import p123K2.C1194j;
import p123K2.InterfaceC1204t;
import p134L1.C1300l;
import p134L1.InterfaceC1297i;
import p243U2.C2495y;
import p462l8.AbstractC8202g;
import p462l8.EnumC8205j;

/* JADX INFO: renamed from: M2.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1501k implements InterfaceC0927n {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1507q f4830a;

    /* JADX INFO: renamed from: b */
    private final C2495y f4831b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1506p f4832c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1204t f4833d;

    /* JADX INFO: renamed from: e */
    private final int f4834e;

    /* JADX INFO: renamed from: f */
    private final C0274d f4835f;

    /* JADX INFO: renamed from: g */
    private final C0274d f4836g;

    /* JADX INFO: renamed from: h */
    private final Map f4837h;

    /* JADX INFO: renamed from: i */
    private final Lazy f4838i;

    /* JADX INFO: renamed from: M2.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC1493c {

        /* JADX INFO: renamed from: a */
        private final Lazy f4839a;

        /* JADX INFO: renamed from: b */
        private final Lazy f4840b;

        /* JADX INFO: renamed from: c */
        private final Lazy f4841c;

        /* JADX INFO: renamed from: d */
        private final Lazy f4842d;

        /* JADX INFO: renamed from: e */
        private final Lazy f4843e;

        /* JADX INFO: renamed from: f */
        private final Lazy f4844f;

        a(final C1501k c1501k) {
            EnumC8205j enumC8205j = EnumC8205j.SYNCHRONIZED;
            this.f4839a = AbstractC8202g.m35229b(enumC8205j, new Function0() { // from class: M2.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C1501k.a.m5556p(c1501k);
                }
            });
            this.f4840b = AbstractC8202g.m35229b(enumC8205j, new Function0() { // from class: M2.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C1501k.a.m5555o(this.f4821a, c1501k);
                }
            });
            this.f4841c = AbstractC8202g.m35229b(enumC8205j, new Function0() { // from class: M2.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C1501k.a.m5558r(c1501k);
                }
            });
            this.f4842d = AbstractC8202g.m35229b(enumC8205j, new Function0() { // from class: M2.h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C1501k.a.m5557q(this.f4824a, c1501k);
                }
            });
            this.f4843e = AbstractC8202g.m35229b(enumC8205j, new Function0() { // from class: M2.i
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C1501k.a.m5554k(c1501k, this);
                }
            });
            this.f4844f = AbstractC8202g.m35229b(enumC8205j, new Function0() { // from class: M2.j
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C1501k.a.m5553j(this.f4828a, c1501k);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public static final C0920g m5553j(a this$0, C1501k this$1) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            Map mapM5559l = this$0.m5559l();
            LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC7944L.m34329e(mapM5559l.size()));
            for (Map.Entry entry : mapM5559l.entrySet()) {
                Object key = entry.getKey();
                InterfaceC0281k interfaceC0281k = (InterfaceC0281k) entry.getValue();
                InterfaceC1297i interfaceC1297iM9623i = this$1.f4831b.m9623i(this$1.f4834e);
                Intrinsics.checkNotNullExpressionValue(interfaceC1297iM9623i, "getPooledByteBufferFactory(...)");
                C1300l c1300lM9624j = this$1.f4831b.m9624j();
                Intrinsics.checkNotNullExpressionValue(c1300lM9624j, "getPooledByteStreams(...)");
                Executor executorMo5529e = this$1.f4832c.mo5529e();
                Intrinsics.checkNotNullExpressionValue(executorMo5529e, "forLocalStorageRead(...)");
                Executor executorMo5528d = this$1.f4832c.mo5528d();
                Intrinsics.checkNotNullExpressionValue(executorMo5528d, "forLocalStorageWrite(...)");
                linkedHashMap.put(key, new C1194j(interfaceC0281k, interfaceC1297iM9623i, c1300lM9624j, executorMo5529e, executorMo5528d, this$1.f4833d));
            }
            return C0920g.m3485a(linkedHashMap);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public static final Map m5554k(C1501k this$0, a this$1) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            Map map = this$0.f4837h;
            if (map == null) {
                return AbstractC7944L.m34333i();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC7944L.m34329e(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), this$0.f4830a.mo5564a((C0274d) entry.getValue()));
            }
            return linkedHashMap;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public static final C1194j m5555o(a this$0, C1501k this$1) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            InterfaceC0281k interfaceC0281kM5560m = this$0.m5560m();
            InterfaceC1297i interfaceC1297iM9623i = this$1.f4831b.m9623i(this$1.f4834e);
            Intrinsics.checkNotNullExpressionValue(interfaceC1297iM9623i, "getPooledByteBufferFactory(...)");
            C1300l c1300lM9624j = this$1.f4831b.m9624j();
            Intrinsics.checkNotNullExpressionValue(c1300lM9624j, "getPooledByteStreams(...)");
            Executor executorMo5529e = this$1.f4832c.mo5529e();
            Intrinsics.checkNotNullExpressionValue(executorMo5529e, "forLocalStorageRead(...)");
            Executor executorMo5528d = this$1.f4832c.mo5528d();
            Intrinsics.checkNotNullExpressionValue(executorMo5528d, "forLocalStorageWrite(...)");
            return new C1194j(interfaceC0281kM5560m, interfaceC1297iM9623i, c1300lM9624j, executorMo5529e, executorMo5528d, this$1.f4833d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p */
        public static final InterfaceC0281k m5556p(C1501k this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return this$0.f4830a.mo5564a(this$0.f4835f);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public static final C1194j m5557q(a this$0, C1501k this$1) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            InterfaceC0281k interfaceC0281kM5561n = this$0.m5561n();
            InterfaceC1297i interfaceC1297iM9623i = this$1.f4831b.m9623i(this$1.f4834e);
            Intrinsics.checkNotNullExpressionValue(interfaceC1297iM9623i, "getPooledByteBufferFactory(...)");
            C1300l c1300lM9624j = this$1.f4831b.m9624j();
            Intrinsics.checkNotNullExpressionValue(c1300lM9624j, "getPooledByteStreams(...)");
            Executor executorMo5529e = this$1.f4832c.mo5529e();
            Intrinsics.checkNotNullExpressionValue(executorMo5529e, "forLocalStorageRead(...)");
            Executor executorMo5528d = this$1.f4832c.mo5528d();
            Intrinsics.checkNotNullExpressionValue(executorMo5528d, "forLocalStorageWrite(...)");
            return new C1194j(interfaceC0281kM5561n, interfaceC1297iM9623i, c1300lM9624j, executorMo5529e, executorMo5528d, this$1.f4833d);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: r */
        public static final InterfaceC0281k m5558r(C1501k this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            return this$0.f4830a.mo5564a(this$0.f4836g);
        }

        @Override // p147M2.InterfaceC1493c
        /* JADX INFO: renamed from: a */
        public C0920g mo5532a() {
            Object value = this.f4844f.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            return (C0920g) value;
        }

        @Override // p147M2.InterfaceC1493c
        /* JADX INFO: renamed from: b */
        public C1194j mo5533b() {
            return (C1194j) this.f4842d.getValue();
        }

        @Override // p147M2.InterfaceC1493c
        /* JADX INFO: renamed from: c */
        public C1194j mo5534c() {
            return (C1194j) this.f4840b.getValue();
        }

        /* JADX INFO: renamed from: l */
        public Map m5559l() {
            return (Map) this.f4843e.getValue();
        }

        /* JADX INFO: renamed from: m */
        public InterfaceC0281k m5560m() {
            return (InterfaceC0281k) this.f4839a.getValue();
        }

        /* JADX INFO: renamed from: n */
        public InterfaceC0281k m5561n() {
            return (InterfaceC0281k) this.f4841c.getValue();
        }
    }

    public C1501k(InterfaceC1507q fileCacheFactory, C2495y poolFactory, InterfaceC1506p executorSupplier, InterfaceC1204t imageCacheStatsTracker, int i10, C0274d mainDiskCacheConfig, C0274d smallImageDiskCacheConfig, Map map) {
        Intrinsics.checkNotNullParameter(fileCacheFactory, "fileCacheFactory");
        Intrinsics.checkNotNullParameter(poolFactory, "poolFactory");
        Intrinsics.checkNotNullParameter(executorSupplier, "executorSupplier");
        Intrinsics.checkNotNullParameter(imageCacheStatsTracker, "imageCacheStatsTracker");
        Intrinsics.checkNotNullParameter(mainDiskCacheConfig, "mainDiskCacheConfig");
        Intrinsics.checkNotNullParameter(smallImageDiskCacheConfig, "smallImageDiskCacheConfig");
        this.f4830a = fileCacheFactory;
        this.f4831b = poolFactory;
        this.f4832c = executorSupplier;
        this.f4833d = imageCacheStatsTracker;
        this.f4834e = i10;
        this.f4835f = mainDiskCacheConfig;
        this.f4836g = smallImageDiskCacheConfig;
        this.f4837h = map;
        this.f4838i = AbstractC8202g.m35229b(EnumC8205j.SYNCHRONIZED, new Function0() { // from class: M2.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1501k.m5544j(this.f4819a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final a m5544j(C1501k this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return new a(this$0);
    }

    /* JADX INFO: renamed from: l */
    private final InterfaceC1493c m5545l() {
        return (InterfaceC1493c) this.f4838i.getValue();
    }

    @Override // p098I1.InterfaceC0927n
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public InterfaceC1493c get() {
        return m5545l();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1501k(InterfaceC1507q fileCacheFactory, InterfaceC1512v config) {
        this(fileCacheFactory, config.mo5607a(), config.mo5606H(), config.mo5625s(), config.mo5609c(), config.mo5615i(), config.mo5624r(), config.mo5623q());
        Intrinsics.checkNotNullParameter(fileCacheFactory, "fileCacheFactory");
        Intrinsics.checkNotNullParameter(config, "config");
    }
}
