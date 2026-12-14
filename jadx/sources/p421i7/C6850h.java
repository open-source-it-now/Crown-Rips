package p421i7;

import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2677e;
import p345c7.C4083f;

/* JADX INFO: renamed from: i7.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6850h {

    /* JADX INFO: renamed from: a */
    private final Function0 f27138a;

    /* JADX INFO: renamed from: b */
    private final Map f27139b;

    /* JADX INFO: renamed from: c */
    private final Map f27140c;

    /* JADX INFO: renamed from: d */
    private final C4083f f27141d;

    /* JADX INFO: renamed from: e */
    private final Map f27142e;

    /* JADX INFO: renamed from: f */
    private final Map f27143f;

    public C6850h(Function0 legacyConstantsProvider, Map syncFunctions, Map asyncFunctions, C4083f c4083f, Map properties, Map constants) {
        Intrinsics.checkNotNullParameter(legacyConstantsProvider, "legacyConstantsProvider");
        Intrinsics.checkNotNullParameter(syncFunctions, "syncFunctions");
        Intrinsics.checkNotNullParameter(asyncFunctions, "asyncFunctions");
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(constants, "constants");
        this.f27138a = legacyConstantsProvider;
        this.f27139b = syncFunctions;
        this.f27140c = asyncFunctions;
        this.f27141d = c4083f;
        this.f27142e = properties;
        this.f27143f = constants;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Map m29960j(C6850h c6850h, C6850h c6850h2) {
        return AbstractC7944L.m34339o((Map) c6850h.f27138a.invoke(), (Map) c6850h2.f27138a.invoke());
    }

    /* JADX INFO: renamed from: b */
    public final Map m29961b() {
        return this.f27140c;
    }

    /* JADX INFO: renamed from: c */
    public final Map m29962c() {
        return this.f27143f;
    }

    /* JADX INFO: renamed from: d */
    public final C4083f m29963d() {
        return this.f27141d;
    }

    /* JADX INFO: renamed from: e */
    public final C2677e m29964e() {
        return new C2677e(this.f27139b.values().iterator(), this.f27140c.values().iterator());
    }

    /* JADX INFO: renamed from: f */
    public final Function0 m29965f() {
        return this.f27138a;
    }

    /* JADX INFO: renamed from: g */
    public final Map m29966g() {
        return this.f27142e;
    }

    /* JADX INFO: renamed from: h */
    public final Map m29967h() {
        return this.f27139b;
    }

    /* JADX INFO: renamed from: i */
    public final C6850h m29968i(final C6850h c6850h) {
        if (c6850h == null) {
            return this;
        }
        Function0 function0 = new Function0() { // from class: i7.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C6850h.m29960j(this.f27136a, c6850h);
            }
        };
        Map mapO = AbstractC7944L.m34339o(this.f27139b, c6850h.f27139b);
        Map mapO2 = AbstractC7944L.m34339o(this.f27140c, c6850h.f27140c);
        C4083f c4083f = this.f27141d;
        return new C6850h(function0, mapO, mapO2, c4083f != null ? c4083f.m18474b(c6850h.f27141d) : null, AbstractC7944L.m34339o(this.f27142e, c6850h.f27142e), AbstractC7944L.m34339o(this.f27143f, c6850h.f27143f));
    }
}
