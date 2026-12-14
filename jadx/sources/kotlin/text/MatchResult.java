package kotlin.text;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0011J\u0011\u0010\u0002\u001a\u0004\u0018\u00010\u0000H&¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m34231d2 = {"Lkotlin/text/MatchResult;", "", "next", "()Lkotlin/text/MatchResult;", "Lkotlin/ranges/IntRange;", "d", "()Lkotlin/ranges/IntRange;", "range", "", "getValue", "()Ljava/lang/String;", "value", "Lkotlin/text/g;", "c", "()Lkotlin/text/g;", "groups", "", "b", "()Ljava/util/List;", "groupValues", "Lkotlin/text/MatchResult$b;", "a", "()Lkotlin/text/MatchResult$b;", "destructured", "kotlin-stdlib"}, m34232k = 1, m34233mv = {2, 2, 0}, m34235xi = 48)
public interface MatchResult {

    /* JADX INFO: renamed from: kotlin.text.MatchResult$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C8105a {
        /* JADX INFO: renamed from: a */
        public static C8106b m34829a(MatchResult matchResult) {
            return new C8106b(matchResult);
        }
    }

    /* JADX INFO: renamed from: kotlin.text.MatchResult$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C8106b {

        /* JADX INFO: renamed from: a */
        private final MatchResult f30871a;

        public C8106b(MatchResult match) {
            Intrinsics.checkNotNullParameter(match, "match");
            this.f30871a = match;
        }

        /* JADX INFO: renamed from: a */
        public final MatchResult m34830a() {
            return this.f30871a;
        }
    }

    /* JADX INFO: renamed from: a */
    C8106b mo34825a();

    /* JADX INFO: renamed from: b */
    List mo34826b();

    /* JADX INFO: renamed from: c */
    InterfaceC8116g mo34827c();

    /* JADX INFO: renamed from: d */
    IntRange mo34828d();

    String getValue();

    MatchResult next();
}
