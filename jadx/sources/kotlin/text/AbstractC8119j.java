package kotlin.text;

import java.util.regex.Matcher;
import kotlin.ranges.AbstractC8056f;
import kotlin.ranges.IntRange;

/* JADX INFO: renamed from: kotlin.text.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8119j {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final MatchResult m34986e(Matcher matcher, int i10, CharSequence charSequence) {
        if (matcher.find(i10)) {
            return new C8117h(matcher, charSequence);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final MatchResult m34987f(Matcher matcher, CharSequence charSequence) {
        if (matcher.matches()) {
            return new C8117h(matcher, charSequence);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final IntRange m34988g(java.util.regex.MatchResult matchResult) {
        return AbstractC8056f.m34721p(matchResult.start(), matchResult.end());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final IntRange m34989h(java.util.regex.MatchResult matchResult, int i10) {
        return AbstractC8056f.m34721p(matchResult.start(i10), matchResult.end(i10));
    }
}
