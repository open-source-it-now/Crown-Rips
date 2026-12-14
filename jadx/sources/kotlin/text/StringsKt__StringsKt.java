package kotlin.text;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import kotlin.ranges.C8053c;
import kotlin.ranges.IntRange;
import kotlin.sequences.AbstractC8092j;
import kotlin.sequences.Sequence;
import p462l8.AbstractC8213r;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000^\n\u0002\u0010\u000e\n\u0002\u0010\u0019\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0011\u001a\u001d\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\n\u0010\u0003\u001a\u00020\u0001\"\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\n\u0010\u0003\u001a\u00020\u0001\"\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0007¢\u0006\u0004\b\b\u0010\t\u001a#\u0010\r\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a#\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a#\u0010\u0011\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u000e\u001a#\u0010\u0012\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0010\u001a\u0011\u0010\u0014\u001a\u00020\u0013*\u00020\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0018\u001a\u00020\u0000*\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u001c\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a#\u0010\u001e\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u001b\u001a\u00020\u0000¢\u0006\u0004\b\u001e\u0010\u001f\u001a#\u0010 \u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u0000¢\u0006\u0004\b \u0010\u001d\u001a#\u0010!\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u001b\u001a\u00020\u0000¢\u0006\u0004\b!\u0010\u001f\u001a#\u0010\"\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u0000¢\u0006\u0004\b\"\u0010\u001d\u001a#\u0010#\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u001b\u001a\u00020\u0000¢\u0006\u0004\b#\u0010\u001f\u001a#\u0010$\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u0000¢\u0006\u0004\b$\u0010\u001d\u001a#\u0010%\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u001b\u001a\u00020\u0000¢\u0006\u0004\b%\u0010\u001f\u001a)\u0010)\u001a\u00020\u0007*\u00020\u00072\u0006\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\u0007¢\u0006\u0004\b)\u0010*\u001a\u0019\u0010,\u001a\u00020\u0000*\u00020\u00002\u0006\u0010+\u001a\u00020\u0007¢\u0006\u0004\b,\u0010-\u001a\u0019\u0010/\u001a\u00020\u0000*\u00020\u00002\u0006\u0010.\u001a\u00020\u0007¢\u0006\u0004\b/\u0010-\u001a!\u00100\u001a\u00020\u0000*\u00020\u00002\u0006\u0010+\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u0007¢\u0006\u0004\b0\u00101\u001a\u0019\u00102\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0007¢\u0006\u0004\b2\u0010-\u001a;\u00107\u001a\u00020\u0013*\u00020\u00072\u0006\u00103\u001a\u00020\n2\u0006\u00104\u001a\u00020\u00072\u0006\u00105\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u00106\u001a\u00020\u0013H\u0000¢\u0006\u0004\b7\u00108\u001a#\u0010:\u001a\u00020\u0013*\u00020\u00072\u0006\u00109\u001a\u00020\u00022\b\b\u0002\u00106\u001a\u00020\u0013¢\u0006\u0004\b:\u0010;\u001a#\u0010<\u001a\u00020\u0013*\u00020\u00072\u0006\u00109\u001a\u00020\u00022\b\b\u0002\u00106\u001a\u00020\u0013¢\u0006\u0004\b<\u0010;\u001a#\u0010=\u001a\u00020\u0013*\u00020\u00072\u0006\u0010+\u001a\u00020\u00072\b\b\u0002\u00106\u001a\u00020\u0013¢\u0006\u0004\b=\u0010>\u001a#\u0010?\u001a\u00020\u0013*\u00020\u00072\u0006\u0010.\u001a\u00020\u00072\b\b\u0002\u00106\u001a\u00020\u0013¢\u0006\u0004\b?\u0010>\u001a-\u0010@\u001a\u00020\n*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010&\u001a\u00020\n2\b\b\u0002\u00106\u001a\u00020\u0013¢\u0006\u0004\b@\u0010A\u001a-\u0010B\u001a\u00020\n*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010&\u001a\u00020\n2\b\b\u0002\u00106\u001a\u00020\u0013¢\u0006\u0004\bB\u0010A\u001a=\u0010D\u001a\u00020\n*\u00020\u00072\u0006\u00104\u001a\u00020\u00072\u0006\u0010&\u001a\u00020\n2\u0006\u0010'\u001a\u00020\n2\u0006\u00106\u001a\u00020\u00132\b\b\u0002\u0010C\u001a\u00020\u0013H\u0002¢\u0006\u0004\bD\u0010E\u001aG\u0010I\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010H*\u00020\u00072\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00000F2\u0006\u0010&\u001a\u00020\n2\u0006\u00106\u001a\u00020\u00132\u0006\u0010C\u001a\u00020\u0013H\u0002¢\u0006\u0004\bI\u0010J\u001a-\u0010K\u001a\u00020\n*\u00020\u00072\u0006\u00109\u001a\u00020\u00022\b\b\u0002\u0010&\u001a\u00020\n2\b\b\u0002\u00106\u001a\u00020\u0013¢\u0006\u0004\bK\u0010L\u001a-\u0010N\u001a\u00020\n*\u00020\u00072\u0006\u0010M\u001a\u00020\u00002\b\b\u0002\u0010&\u001a\u00020\n2\b\b\u0002\u00106\u001a\u00020\u0013¢\u0006\u0004\bN\u0010O\u001a-\u0010P\u001a\u00020\n*\u00020\u00072\u0006\u00109\u001a\u00020\u00022\b\b\u0002\u0010&\u001a\u00020\n2\b\b\u0002\u00106\u001a\u00020\u0013¢\u0006\u0004\bP\u0010L\u001a-\u0010Q\u001a\u00020\n*\u00020\u00072\u0006\u0010M\u001a\u00020\u00002\b\b\u0002\u0010&\u001a\u00020\n2\b\b\u0002\u00106\u001a\u00020\u0013¢\u0006\u0004\bQ\u0010O\u001a&\u0010R\u001a\u00020\u0013*\u00020\u00072\u0006\u00104\u001a\u00020\u00072\b\b\u0002\u00106\u001a\u00020\u0013H\u0086\u0002¢\u0006\u0004\bR\u0010>\u001a&\u0010S\u001a\u00020\u0013*\u00020\u00072\u0006\u00109\u001a\u00020\u00022\b\b\u0002\u00106\u001a\u00020\u0013H\u0086\u0002¢\u0006\u0004\bS\u0010;\u001a?\u0010W\u001a\b\u0012\u0004\u0012\u00020\u00160V*\u00020\u00072\u0006\u0010T\u001a\u00020\u00012\b\b\u0002\u0010&\u001a\u00020\n2\b\b\u0002\u00106\u001a\u00020\u00132\b\b\u0002\u0010U\u001a\u00020\nH\u0002¢\u0006\u0004\bW\u0010X\u001aG\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00160V*\u00020\u00072\u000e\u0010T\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000Y2\b\b\u0002\u0010&\u001a\u00020\n2\b\b\u0002\u00106\u001a\u00020\u00132\b\b\u0002\u0010U\u001a\u00020\nH\u0002¢\u0006\u0004\bZ\u0010[\u001a\u0017\u0010]\u001a\u00020\\2\u0006\u0010U\u001a\u00020\nH\u0000¢\u0006\u0004\b]\u0010^\u001a?\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00000_*\u00020\u00072\u0012\u0010T\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000Y\"\u00020\u00002\b\b\u0002\u00106\u001a\u00020\u00132\b\b\u0002\u0010U\u001a\u00020\n¢\u0006\u0004\b`\u0010a\u001a7\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00000_*\u00020\u00072\n\u0010T\u001a\u00020\u0001\"\u00020\u00022\b\b\u0002\u00106\u001a\u00020\u00132\b\b\u0002\u0010U\u001a\u00020\n¢\u0006\u0004\bb\u0010c\u001a1\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00000_*\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00002\u0006\u00106\u001a\u00020\u00132\u0006\u0010U\u001a\u00020\nH\u0002¢\u0006\u0004\bd\u0010e\u001a\u0017\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00000V*\u00020\u0007¢\u0006\u0004\bf\u0010g\u001a\u0017\u0010h\u001a\b\u0012\u0004\u0012\u00020\u00000_*\u00020\u0007¢\u0006\u0004\bh\u0010i\"\u0015\u0010l\u001a\u00020\u0016*\u00020\u00078F¢\u0006\u0006\u001a\u0004\bj\u0010k\"\u0015\u0010o\u001a\u00020\n*\u00020\u00078F¢\u0006\u0006\u001a\u0004\bm\u0010n¨\u0006p"}, m34231d2 = {"", "", "", "chars", "f1", "(Ljava/lang/String;[C)Ljava/lang/String;", "e1", "", "d1", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "", "length", "padChar", "q0", "(Ljava/lang/CharSequence;IC)Ljava/lang/CharSequence;", "r0", "(Ljava/lang/String;IC)Ljava/lang/String;", "n0", "o0", "", "f0", "(Ljava/lang/CharSequence;)Z", "Lkotlin/ranges/IntRange;", "range", "N0", "(Ljava/lang/CharSequence;Lkotlin/ranges/IntRange;)Ljava/lang/String;", "delimiter", "missingDelimiterValue", "W0", "(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String;", "X0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "O0", "P0", "a1", "b1", "S0", "T0", "startIndex", "endIndex", "replacement", "D0", "(Ljava/lang/CharSequence;IILjava/lang/CharSequence;)Ljava/lang/CharSequence;", "prefix", "z0", "(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/String;", "suffix", "A0", "C0", "(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "B0", "thisOffset", "other", "otherOffset", "ignoreCase", "y0", "(Ljava/lang/CharSequence;ILjava/lang/CharSequence;IIZ)Z", "char", "J0", "(Ljava/lang/CharSequence;CZ)Z", "R", "K0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z", "S", "e0", "(Ljava/lang/CharSequence;[CIZ)I", "k0", "last", "a0", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;IIZZ)I", "", "strings", "Lkotlin/Pair;", "V", "(Ljava/lang/CharSequence;Ljava/util/Collection;IZZ)Lkotlin/Pair;", "Y", "(Ljava/lang/CharSequence;CIZ)I", "string", "Z", "(Ljava/lang/CharSequence;Ljava/lang/String;IZ)I", "g0", "h0", "O", "N", "delimiters", "limit", "Lkotlin/sequences/Sequence;", "s0", "(Ljava/lang/CharSequence;[CIZI)Lkotlin/sequences/Sequence;", "", "t0", "(Ljava/lang/CharSequence;[Ljava/lang/String;IZI)Lkotlin/sequences/Sequence;", "", "E0", "(I)V", "", "G0", "(Ljava/lang/CharSequence;[Ljava/lang/String;ZI)Ljava/util/List;", "F0", "(Ljava/lang/CharSequence;[CZI)Ljava/util/List;", "H0", "(Ljava/lang/CharSequence;Ljava/lang/String;ZI)Ljava/util/List;", "l0", "(Ljava/lang/CharSequence;)Lkotlin/sequences/Sequence;", "m0", "(Ljava/lang/CharSequence;)Ljava/util/List;", "W", "(Ljava/lang/CharSequence;)Lkotlin/ranges/IntRange;", "indices", "X", "(Ljava/lang/CharSequence;)I", "lastIndex", "kotlin-stdlib"}, m34232k = 5, m34233mv = {2, 2, 0}, m34235xi = 49, m34236xs = "kotlin/text/StringsKt")
public class StringsKt__StringsKt extends C8130u {

    /* JADX INFO: renamed from: kotlin.text.StringsKt__StringsKt$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C8109a implements Sequence {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CharSequence f30877a;

        public C8109a(CharSequence charSequence) {
            this.f30877a = charSequence;
        }

        @Override // kotlin.sequences.Sequence
        public Iterator iterator() {
            return new C8115f(this.f30877a);
        }
    }

    /* JADX INFO: renamed from: A0 */
    public static String m34843A0(String str, CharSequence suffix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        if (!m34872U(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - suffix.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: B0 */
    public static String m34844B0(String str, CharSequence delimiter) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        return m34845C0(str, delimiter, delimiter);
    }

    /* JADX INFO: renamed from: C0 */
    public static final String m34845C0(String str, CharSequence prefix, CharSequence suffix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        if (str.length() < prefix.length() + suffix.length() || !m34857M0(str, prefix, false, 2, null) || !m34872U(str, suffix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length(), str.length() - suffix.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: D0 */
    public static final CharSequence m34846D0(CharSequence charSequence, int i10, int i11, CharSequence replacement) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        if (i11 >= i10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(charSequence, 0, i10);
            Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
            sb2.append(replacement);
            sb2.append(charSequence, i11, charSequence.length());
            Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
            return sb2;
        }
        throw new IndexOutOfBoundsException("End index (" + i11 + ") is less than start index (" + i10 + ").");
    }

    /* JADX INFO: renamed from: E0 */
    public static final void m34847E0(int i10) {
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i10).toString());
    }

    /* JADX INFO: renamed from: F0 */
    public static final List m34848F0(CharSequence charSequence, char[] delimiters, boolean z10, int i10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        if (delimiters.length == 1) {
            return m34850H0(charSequence, String.valueOf(delimiters[0]), z10, i10);
        }
        Iterable iterableU = AbstractC8092j.m34806u(m34910u0(charSequence, delimiters, 0, z10, i10, 2, null));
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(iterableU, 10));
        Iterator it = iterableU.iterator();
        while (it.hasNext()) {
            arrayList.add(m34859N0(charSequence, (IntRange) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: G0 */
    public static final List m34849G0(CharSequence charSequence, String[] delimiters, boolean z10, int i10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        if (delimiters.length == 1) {
            String str = delimiters[0];
            if (str.length() != 0) {
                return m34850H0(charSequence, str, z10, i10);
            }
        }
        Iterable iterableU = AbstractC8092j.m34806u(m34911v0(charSequence, delimiters, 0, z10, i10, 2, null));
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(iterableU, 10));
        Iterator it = iterableU.iterator();
        while (it.hasNext()) {
            arrayList.add(m34859N0(charSequence, (IntRange) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: H0 */
    private static final List m34850H0(CharSequence charSequence, String str, boolean z10, int i10) {
        m34847E0(i10);
        int length = 0;
        int iM34882Z = m34882Z(charSequence, str, 0, z10);
        if (iM34882Z == -1 || i10 == 1) {
            return CollectionsKt.m34519e(charSequence.toString());
        }
        boolean z11 = i10 > 0;
        ArrayList arrayList = new ArrayList(z11 ? AbstractC8056f.m34712g(i10, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iM34882Z).toString());
            length = str.length() + iM34882Z;
            if (z11 && arrayList.size() == i10 - 1) {
                break;
            }
            iM34882Z = m34882Z(charSequence, str, length, z10);
        } while (iM34882Z != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    /* JADX INFO: renamed from: I0 */
    public static /* synthetic */ List m34851I0(CharSequence charSequence, char[] cArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return m34848F0(charSequence, cArr, z10, i10);
    }

    /* JADX INFO: renamed from: J0 */
    public static final boolean m34852J0(CharSequence charSequence, char c10, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return charSequence.length() > 0 && C8110a.m34917d(charSequence.charAt(0), c10, z10);
    }

    /* JADX INFO: renamed from: K0 */
    public static final boolean m34853K0(CharSequence charSequence, CharSequence prefix, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return (!z10 && (charSequence instanceof String) && (prefix instanceof String)) ? C8130u.m35015K((String) charSequence, (String) prefix, false, 2, null) : m34914y0(charSequence, 0, prefix, 0, prefix.length(), z10);
    }

    /* JADX INFO: renamed from: L0 */
    public static /* synthetic */ boolean m34855L0(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m34852J0(charSequence, c10, z10);
    }

    /* JADX INFO: renamed from: M0 */
    public static /* synthetic */ boolean m34857M0(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m34853K0(charSequence, charSequence2, z10);
    }

    /* JADX INFO: renamed from: N */
    public static final boolean m34858N(CharSequence charSequence, char c10, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return m34888c0(charSequence, c10, 0, z10, 2, null) >= 0;
    }

    /* JADX INFO: renamed from: N0 */
    public static final String m34859N0(CharSequence charSequence, IntRange range) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        return charSequence.subSequence(range.m34688k().intValue(), range.m34687i().intValue() + 1).toString();
    }

    /* JADX INFO: renamed from: O */
    public static boolean m34860O(CharSequence charSequence, CharSequence other, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (other instanceof String) {
            return m34890d0(charSequence, (String) other, 0, z10, 2, null) >= 0;
        }
        return m34886b0(charSequence, other, 0, charSequence.length(), z10, false, 16, null) >= 0;
    }

    /* JADX INFO: renamed from: O0 */
    public static final String m34861O0(String str, char c10, String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM34888c0 = m34888c0(str, c10, 0, false, 6, null);
        if (iM34888c0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM34888c0 + 1, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: P */
    public static /* synthetic */ boolean m34862P(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m34858N(charSequence, c10, z10);
    }

    /* JADX INFO: renamed from: P0 */
    public static String m34863P0(String str, String delimiter, String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM34890d0 = m34890d0(str, delimiter, 0, false, 6, null);
        if (iM34890d0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM34890d0 + delimiter.length(), str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: Q */
    public static /* synthetic */ boolean m34864Q(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m34860O(charSequence, charSequence2, z10);
    }

    /* JADX INFO: renamed from: Q0 */
    public static /* synthetic */ String m34865Q0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return m34861O0(str, c10, str2);
    }

    /* JADX INFO: renamed from: R */
    public static final boolean m34866R(CharSequence charSequence, char c10, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return charSequence.length() > 0 && C8110a.m34917d(charSequence.charAt(m34878X(charSequence)), c10, z10);
    }

    /* JADX INFO: renamed from: R0 */
    public static /* synthetic */ String m34867R0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return m34863P0(str, str2, str3);
    }

    /* JADX INFO: renamed from: S */
    public static final boolean m34868S(CharSequence charSequence, CharSequence suffix, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        return (!z10 && (charSequence instanceof String) && (suffix instanceof String)) ? C8130u.m35021v((String) charSequence, (String) suffix, false, 2, null) : m34914y0(charSequence, charSequence.length() - suffix.length(), suffix, 0, suffix.length(), z10);
    }

    /* JADX INFO: renamed from: S0 */
    public static String m34869S0(String str, char c10, String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM34898i0 = m34898i0(str, c10, 0, false, 6, null);
        if (iM34898i0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM34898i0 + 1, str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: T */
    public static /* synthetic */ boolean m34870T(CharSequence charSequence, char c10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m34866R(charSequence, c10, z10);
    }

    /* JADX INFO: renamed from: T0 */
    public static final String m34871T0(String str, String delimiter, String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM34899j0 = m34899j0(str, delimiter, 0, false, 6, null);
        if (iM34899j0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(iM34899j0 + delimiter.length(), str.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: U */
    public static /* synthetic */ boolean m34872U(CharSequence charSequence, CharSequence charSequence2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return m34868S(charSequence, charSequence2, z10);
    }

    /* JADX INFO: renamed from: U0 */
    public static /* synthetic */ String m34873U0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return m34869S0(str, c10, str2);
    }

    /* JADX INFO: renamed from: V */
    private static final Pair m34874V(CharSequence charSequence, Collection collection, int i10, boolean z10, boolean z11) {
        CharSequence charSequence2;
        Object next;
        boolean z12;
        Object next2;
        if (!z10 && collection.size() == 1) {
            String str = (String) CollectionsKt.m34247E0(collection);
            int iM34890d0 = !z11 ? m34890d0(charSequence, str, i10, false, 4, null) : m34899j0(charSequence, str, i10, false, 4, null);
            if (iM34890d0 < 0) {
                return null;
            }
            return AbstractC8213r.m35247a(Integer.valueOf(iM34890d0), str);
        }
        CharSequence charSequence3 = charSequence;
        C8053c intRange = !z11 ? new IntRange(AbstractC8056f.m34708c(i10, 0), charSequence3.length()) : AbstractC8056f.m34718m(AbstractC8056f.m34712g(i10, m34878X(charSequence3)), 0);
        if (charSequence3 instanceof String) {
            int iM34694a = intRange.m34694a();
            int iM34695d = intRange.m34695d();
            int iM34696e = intRange.m34696e();
            if ((iM34696e > 0 && iM34694a <= iM34695d) || (iM34696e < 0 && iM34695d <= iM34694a)) {
                int i11 = iM34694a;
                while (true) {
                    Iterator it = collection.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z12 = z10;
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        String str2 = (String) next2;
                        z12 = z10;
                        if (C8130u.m35024y(str2, 0, (String) charSequence3, i11, str2.length(), z12)) {
                            break;
                        }
                        z10 = z12;
                    }
                    String str3 = (String) next2;
                    if (str3 != null) {
                        return AbstractC8213r.m35247a(Integer.valueOf(i11), str3);
                    }
                    if (i11 != iM34695d) {
                        i11 += iM34696e;
                        z10 = z12;
                    }
                }
            }
        } else {
            boolean z13 = z10;
            int iM34694a2 = intRange.m34694a();
            int iM34695d2 = intRange.m34695d();
            int iM34696e2 = intRange.m34696e();
            if ((iM34696e2 > 0 && iM34694a2 <= iM34695d2) || (iM34696e2 < 0 && iM34695d2 <= iM34694a2)) {
                int i12 = iM34694a2;
                while (true) {
                    Iterator it2 = collection.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            charSequence2 = charSequence3;
                            next = null;
                            break;
                        }
                        next = it2.next();
                        String str4 = (String) next;
                        boolean z14 = z13;
                        charSequence2 = charSequence3;
                        z13 = z14;
                        if (m34914y0(str4, 0, charSequence2, i12, str4.length(), z14)) {
                            break;
                        }
                        charSequence3 = charSequence2;
                    }
                    String str5 = (String) next;
                    if (str5 != null) {
                        return AbstractC8213r.m35247a(Integer.valueOf(i12), str5);
                    }
                    if (i12 != iM34695d2) {
                        i12 += iM34696e2;
                        charSequence3 = charSequence2;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: V0 */
    public static /* synthetic */ String m34875V0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return m34871T0(str, str2, str3);
    }

    /* JADX INFO: renamed from: W */
    public static IntRange m34876W(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return new IntRange(0, charSequence.length() - 1);
    }

    /* JADX INFO: renamed from: W0 */
    public static final String m34877W0(String str, char c10, String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM34888c0 = m34888c0(str, c10, 0, false, 6, null);
        if (iM34888c0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM34888c0);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: X */
    public static int m34878X(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    /* JADX INFO: renamed from: X0 */
    public static final String m34879X0(String str, String delimiter, String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM34890d0 = m34890d0(str, delimiter, 0, false, 6, null);
        if (iM34890d0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM34890d0);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: Y */
    public static final int m34880Y(CharSequence charSequence, char c10, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return (z10 || !(charSequence instanceof String)) ? m34892e0(charSequence, new char[]{c10}, i10, z10) : ((String) charSequence).indexOf(c10, i10);
    }

    /* JADX INFO: renamed from: Y0 */
    public static /* synthetic */ String m34881Y0(String str, char c10, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = str;
        }
        return m34877W0(str, c10, str2);
    }

    /* JADX INFO: renamed from: Z */
    public static final int m34882Z(CharSequence charSequence, String string, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        return (z10 || !(charSequence instanceof String)) ? m34886b0(charSequence, string, i10, charSequence.length(), z10, false, 16, null) : ((String) charSequence).indexOf(string, i10);
    }

    /* JADX INFO: renamed from: Z0 */
    public static /* synthetic */ String m34883Z0(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return m34879X0(str, str2, str3);
    }

    /* JADX INFO: renamed from: a0 */
    private static final int m34884a0(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11) {
        C8053c intRange = !z11 ? new IntRange(AbstractC8056f.m34708c(i10, 0), AbstractC8056f.m34712g(i11, charSequence.length())) : AbstractC8056f.m34718m(AbstractC8056f.m34712g(i10, m34878X(charSequence)), AbstractC8056f.m34708c(i11, 0));
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            int iM34694a = intRange.m34694a();
            int iM34695d = intRange.m34695d();
            int iM34696e = intRange.m34696e();
            if ((iM34696e <= 0 || iM34694a > iM34695d) && (iM34696e >= 0 || iM34695d > iM34694a)) {
                return -1;
            }
            int i12 = iM34694a;
            while (true) {
                String str = (String) charSequence2;
                boolean z12 = z10;
                if (C8130u.m35024y(str, 0, (String) charSequence, i12, str.length(), z12)) {
                    return i12;
                }
                if (i12 == iM34695d) {
                    return -1;
                }
                i12 += iM34696e;
                z10 = z12;
            }
        } else {
            boolean z13 = z10;
            int iM34694a2 = intRange.m34694a();
            int iM34695d2 = intRange.m34695d();
            int iM34696e2 = intRange.m34696e();
            if ((iM34696e2 <= 0 || iM34694a2 > iM34695d2) && (iM34696e2 >= 0 || iM34695d2 > iM34694a2)) {
                return -1;
            }
            int i13 = iM34694a2;
            while (true) {
                boolean z14 = z13;
                CharSequence charSequence3 = charSequence;
                CharSequence charSequence4 = charSequence2;
                z13 = z14;
                if (m34914y0(charSequence4, 0, charSequence3, i13, charSequence2.length(), z14)) {
                    return i13;
                }
                if (i13 == iM34695d2) {
                    return -1;
                }
                i13 += iM34696e2;
                charSequence2 = charSequence4;
                charSequence = charSequence3;
            }
        }
    }

    /* JADX INFO: renamed from: a1 */
    public static String m34885a1(String str, char c10, String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM34898i0 = m34898i0(str, c10, 0, false, 6, null);
        if (iM34898i0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM34898i0);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: b0 */
    static /* synthetic */ int m34886b0(CharSequence charSequence, CharSequence charSequence2, int i10, int i11, boolean z10, boolean z11, int i12, Object obj) {
        if ((i12 & 16) != 0) {
            z11 = false;
        }
        return m34884a0(charSequence, charSequence2, i10, i11, z10, z11);
    }

    /* JADX INFO: renamed from: b1 */
    public static String m34887b1(String str, String delimiter, String missingDelimiterValue) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iM34899j0 = m34899j0(str, delimiter, 0, false, 6, null);
        if (iM34899j0 == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = str.substring(0, iM34899j0);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: renamed from: c0 */
    public static /* synthetic */ int m34888c0(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return m34880Y(charSequence, c10, i10, z10);
    }

    /* JADX INFO: renamed from: c1 */
    public static /* synthetic */ String m34889c1(String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str3 = str;
        }
        return m34887b1(str, str2, str3);
    }

    /* JADX INFO: renamed from: d0 */
    public static /* synthetic */ int m34890d0(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return m34882Z(charSequence, str, i10, z10);
    }

    /* JADX INFO: renamed from: d1 */
    public static CharSequence m34891d1(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean zM34821b = CharsKt__CharJVMKt.m34821b(charSequence.charAt(!z10 ? i10 : length));
            if (z10) {
                if (!zM34821b) {
                    break;
                }
                length--;
            } else if (zM34821b) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return charSequence.subSequence(i10, length + 1);
    }

    /* JADX INFO: renamed from: e0 */
    public static final int m34892e0(CharSequence charSequence, char[] chars, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(chars, "chars");
        if (!z10 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(AbstractC7967j.m34503s0(chars), i10);
        }
        int iC = AbstractC8056f.m34708c(i10, 0);
        int iM34878X = m34878X(charSequence);
        if (iC > iM34878X) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(iC);
            for (char c10 : chars) {
                if (C8110a.m34917d(c10, cCharAt, z10)) {
                    return iC;
                }
            }
            if (iC == iM34878X) {
                return -1;
            }
            iC++;
        }
    }

    /* JADX INFO: renamed from: e1 */
    public static String m34893e1(String str, char... chars) {
        CharSequence charSequenceSubSequence;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(chars, "chars");
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i10 = length - 1;
            if (!AbstractC7967j.m34432A(chars, str.charAt(length))) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i10 < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i10;
        }
        return charSequenceSubSequence.toString();
    }

    /* JADX INFO: renamed from: f0 */
    public static boolean m34894f0(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        for (int i10 = 0; i10 < charSequence.length(); i10++) {
            if (!CharsKt__CharJVMKt.m34821b(charSequence.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f1 */
    public static String m34895f1(String str, char... chars) {
        CharSequence charSequenceSubSequence;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(chars, "chars");
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (!AbstractC7967j.m34432A(chars, str.charAt(i10))) {
                charSequenceSubSequence = str.subSequence(i10, str.length());
                return charSequenceSubSequence.toString();
            }
        }
        charSequenceSubSequence = "";
        return charSequenceSubSequence.toString();
    }

    /* JADX INFO: renamed from: g0 */
    public static final int m34896g0(CharSequence charSequence, char c10, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return (z10 || !(charSequence instanceof String)) ? m34900k0(charSequence, new char[]{c10}, i10, z10) : ((String) charSequence).lastIndexOf(c10, i10);
    }

    /* JADX INFO: renamed from: h0 */
    public static final int m34897h0(CharSequence charSequence, String string, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        return (z10 || !(charSequence instanceof String)) ? m34884a0(charSequence, string, i10, 0, z10, true) : ((String) charSequence).lastIndexOf(string, i10);
    }

    /* JADX INFO: renamed from: i0 */
    public static /* synthetic */ int m34898i0(CharSequence charSequence, char c10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = m34878X(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return m34896g0(charSequence, c10, i10, z10);
    }

    /* JADX INFO: renamed from: j0 */
    public static /* synthetic */ int m34899j0(CharSequence charSequence, String str, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = m34878X(charSequence);
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return m34897h0(charSequence, str, i10, z10);
    }

    /* JADX INFO: renamed from: k0 */
    public static final int m34900k0(CharSequence charSequence, char[] chars, int i10, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(chars, "chars");
        if (!z10 && chars.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(AbstractC7967j.m34503s0(chars), i10);
        }
        for (int iG = AbstractC8056f.m34712g(i10, m34878X(charSequence)); -1 < iG; iG--) {
            char cCharAt = charSequence.charAt(iG);
            for (char c10 : chars) {
                if (C8110a.m34917d(c10, cCharAt, z10)) {
                    return iG;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: l0 */
    public static final Sequence m34901l0(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return new C8109a(charSequence);
    }

    /* JADX INFO: renamed from: m0 */
    public static final List m34902m0(CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        return AbstractC8092j.m34803Q(m34901l0(charSequence));
    }

    /* JADX INFO: renamed from: n0 */
    public static final CharSequence m34903n0(CharSequence charSequence, int i10, char c10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException("Desired length " + i10 + " is less than zero.");
        }
        if (i10 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb2 = new StringBuilder(i10);
        sb2.append(charSequence);
        int length = i10 - charSequence.length();
        int i11 = 1;
        if (1 <= length) {
            while (true) {
                sb2.append(c10);
                if (i11 == length) {
                    break;
                }
                i11++;
            }
        }
        return sb2;
    }

    /* JADX INFO: renamed from: o0 */
    public static final String m34904o0(String str, int i10, char c10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return m34903n0(str, i10, c10).toString();
    }

    /* JADX INFO: renamed from: p0 */
    public static /* synthetic */ String m34905p0(String str, int i10, char c10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            c10 = ' ';
        }
        return m34904o0(str, i10, c10);
    }

    /* JADX INFO: renamed from: q0 */
    public static final CharSequence m34906q0(CharSequence charSequence, int i10, char c10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException("Desired length " + i10 + " is less than zero.");
        }
        if (i10 <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb2 = new StringBuilder(i10);
        int length = i10 - charSequence.length();
        int i11 = 1;
        if (1 <= length) {
            while (true) {
                sb2.append(c10);
                if (i11 == length) {
                    break;
                }
                i11++;
            }
        }
        sb2.append(charSequence);
        return sb2;
    }

    /* JADX INFO: renamed from: r0 */
    public static String m34907r0(String str, int i10, char c10) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return m34906q0(str, i10, c10).toString();
    }

    /* JADX INFO: renamed from: s0 */
    private static final Sequence m34908s0(CharSequence charSequence, final char[] cArr, int i10, final boolean z10, int i11) {
        m34847E0(i11);
        return new C8111b(charSequence, i10, i11, new Function2() { // from class: kotlin.text.v
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return StringsKt__StringsKt.m34912w0(cArr, z10, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }

    public static /* synthetic */ List split$default(CharSequence charSequence, String[] strArr, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return m34849G0(charSequence, strArr, z10, i10);
    }

    /* JADX INFO: renamed from: t0 */
    private static final Sequence m34909t0(CharSequence charSequence, String[] strArr, int i10, final boolean z10, int i11) {
        m34847E0(i11);
        final List listD = AbstractC7967j.m34408d(strArr);
        return new C8111b(charSequence, i10, i11, new Function2() { // from class: kotlin.text.w
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return StringsKt__StringsKt.m34913x0(listD, z10, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }

    /* JADX INFO: renamed from: u0 */
    static /* synthetic */ Sequence m34910u0(CharSequence charSequence, char[] cArr, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return m34908s0(charSequence, cArr, i10, z10, i11);
    }

    /* JADX INFO: renamed from: v0 */
    static /* synthetic */ Sequence m34911v0(CharSequence charSequence, String[] strArr, int i10, boolean z10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            z10 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return m34909t0(charSequence, strArr, i10, z10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w0 */
    public static final Pair m34912w0(char[] cArr, boolean z10, CharSequence DelimitedRangesSequence, int i10) {
        Intrinsics.checkNotNullParameter(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
        int iM34892e0 = m34892e0(DelimitedRangesSequence, cArr, i10, z10);
        if (iM34892e0 < 0) {
            return null;
        }
        return AbstractC8213r.m35247a(Integer.valueOf(iM34892e0), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x0 */
    public static final Pair m34913x0(List list, boolean z10, CharSequence DelimitedRangesSequence, int i10) {
        Intrinsics.checkNotNullParameter(DelimitedRangesSequence, "$this$DelimitedRangesSequence");
        Pair pairM34874V = m34874V(DelimitedRangesSequence, list, i10, z10, false);
        if (pairM34874V != null) {
            return AbstractC8213r.m35247a(pairM34874V.m34239c(), Integer.valueOf(((String) pairM34874V.m34240d()).length()));
        }
        return null;
    }

    /* JADX INFO: renamed from: y0 */
    public static final boolean m34914y0(CharSequence charSequence, int i10, CharSequence other, int i11, int i12, boolean z10) {
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (i11 < 0 || i10 < 0 || i10 > charSequence.length() - i12 || i11 > other.length() - i12) {
            return false;
        }
        for (int i13 = 0; i13 < i12; i13++) {
            if (!C8110a.m34917d(charSequence.charAt(i10 + i13), other.charAt(i11 + i13), z10)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: z0 */
    public static String m34915z0(String str, CharSequence prefix) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        if (!m34857M0(str, prefix, false, 2, null)) {
            return str;
        }
        String strSubstring = str.substring(prefix.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }
}
