package kotlin.text;

import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.collections.AbstractC7959b;
import kotlin.collections.AbstractC7961d;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.sequences.AbstractC8092j;

/* JADX INFO: renamed from: kotlin.text.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8117h implements MatchResult {

    /* JADX INFO: renamed from: a */
    private final Matcher f30924a;

    /* JADX INFO: renamed from: b */
    private final CharSequence f30925b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC8116g f30926c;

    /* JADX INFO: renamed from: d */
    private List f30927d;

    /* JADX INFO: renamed from: kotlin.text.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC7961d {
        a() {
        }

        @Override // kotlin.collections.AbstractC7959b, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof String) {
                return m34975f((String) obj);
            }
            return false;
        }

        @Override // kotlin.collections.AbstractC7959b
        /* JADX INFO: renamed from: d */
        public int mo34352d() {
            return C8117h.this.m34974f().groupCount() + 1;
        }

        /* JADX INFO: renamed from: f */
        public /* bridge */ boolean m34975f(String str) {
            return super.contains(str);
        }

        @Override // kotlin.collections.AbstractC7961d, java.util.List
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public String get(int i10) {
            String strGroup = C8117h.this.m34974f().group(i10);
            return strGroup == null ? "" : strGroup;
        }

        /* JADX INFO: renamed from: i */
        public /* bridge */ int m34977i(String str) {
            return super.indexOf(str);
        }

        @Override // kotlin.collections.AbstractC7961d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof String) {
                return m34977i((String) obj);
            }
            return -1;
        }

        /* JADX INFO: renamed from: k */
        public /* bridge */ int m34978k(String str) {
            return super.lastIndexOf(str);
        }

        @Override // kotlin.collections.AbstractC7961d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof String) {
                return m34978k((String) obj);
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: kotlin.text.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC7959b implements InterfaceC8116g {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final MatchGroup m34980i(b bVar, int i10) {
            return bVar.get(i10);
        }

        @Override // kotlin.collections.AbstractC7959b, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj == null ? true : obj instanceof MatchGroup) {
                return m34981g((MatchGroup) obj);
            }
            return false;
        }

        @Override // kotlin.collections.AbstractC7959b
        /* JADX INFO: renamed from: d */
        public int mo34352d() {
            return C8117h.this.m34974f().groupCount() + 1;
        }

        /* JADX INFO: renamed from: g */
        public /* bridge */ boolean m34981g(MatchGroup matchGroup) {
            return super.contains(matchGroup);
        }

        @Override // kotlin.text.InterfaceC8116g
        public MatchGroup get(int i10) {
            IntRange intRangeM34989h = AbstractC8119j.m34989h(C8117h.this.m34974f(), i10);
            if (intRangeM34989h.m34688k().intValue() < 0) {
                return null;
            }
            String strGroup = C8117h.this.m34974f().group(i10);
            Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
            return new MatchGroup(strGroup, intRangeM34989h);
        }

        @Override // kotlin.collections.AbstractC7959b, java.util.Collection
        public boolean isEmpty() {
            return false;
        }

        @Override // java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return AbstractC8092j.m34795I(CollectionsKt.m34269X(CollectionsKt.m34528n(this)), new Function1() { // from class: kotlin.text.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C8117h.b.m34980i(this.f30930a, ((Integer) obj).intValue());
                }
            }).iterator();
        }
    }

    public C8117h(Matcher matcher, CharSequence input) {
        Intrinsics.checkNotNullParameter(matcher, "matcher");
        Intrinsics.checkNotNullParameter(input, "input");
        this.f30924a = matcher;
        this.f30925b = input;
        this.f30926c = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final java.util.regex.MatchResult m34974f() {
        return this.f30924a;
    }

    @Override // kotlin.text.MatchResult
    /* JADX INFO: renamed from: a */
    public /* bridge */ MatchResult.C8106b mo34825a() {
        return MatchResult.C8105a.m34829a(this);
    }

    @Override // kotlin.text.MatchResult
    /* JADX INFO: renamed from: b */
    public List mo34826b() {
        if (this.f30927d == null) {
            this.f30927d = new a();
        }
        List list = this.f30927d;
        Intrinsics.m34619d(list);
        return list;
    }

    @Override // kotlin.text.MatchResult
    /* JADX INFO: renamed from: c */
    public InterfaceC8116g mo34827c() {
        return this.f30926c;
    }

    @Override // kotlin.text.MatchResult
    /* JADX INFO: renamed from: d */
    public IntRange mo34828d() {
        return AbstractC8119j.m34988g(m34974f());
    }

    @Override // kotlin.text.MatchResult
    public String getValue() {
        String strGroup = m34974f().group();
        Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
        return strGroup;
    }

    @Override // kotlin.text.MatchResult
    public MatchResult next() {
        int iEnd = m34974f().end() + (m34974f().end() == m34974f().start() ? 1 : 0);
        if (iEnd > this.f30925b.length()) {
            return null;
        }
        Matcher matcher = this.f30924a.pattern().matcher(this.f30925b);
        Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
        return AbstractC8119j.m34986e(matcher, iEnd, this.f30925b);
    }
}
