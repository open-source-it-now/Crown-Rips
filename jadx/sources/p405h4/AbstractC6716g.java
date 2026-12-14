package p405h4;

import android.content.Context;
import com.facebook.react.modules.i18nmanager.C4734a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h4.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6716g {
    /* JADX INFO: renamed from: a */
    public static Integer[] m29483a(Integer[] edgeColors) {
        Intrinsics.checkNotNullParameter(edgeColors, "edgeColors");
        return edgeColors;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Integer[] m29484b(Integer[] numArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            numArr = new Integer[EnumC6729t.values().length];
        }
        return m29483a(numArr);
    }

    /* JADX INFO: renamed from: c */
    public static final C6722m m29485c(Integer[] numArr, int i10, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iIntValue = -16777216;
        if (i10 == 0) {
            Integer num = numArr[EnumC6729t.START.ordinal()];
            int iIntValue2 = (num == null && (num = numArr[EnumC6729t.LEFT.ordinal()]) == null && (num = numArr[EnumC6729t.HORIZONTAL.ordinal()]) == null && (num = numArr[EnumC6729t.ALL.ordinal()]) == null) ? -16777216 : num.intValue();
            Integer num2 = numArr[EnumC6729t.BLOCK_START.ordinal()];
            int iIntValue3 = (num2 == null && (num2 = numArr[EnumC6729t.TOP.ordinal()]) == null && (num2 = numArr[EnumC6729t.BLOCK.ordinal()]) == null && (num2 = numArr[EnumC6729t.VERTICAL.ordinal()]) == null && (num2 = numArr[EnumC6729t.ALL.ordinal()]) == null) ? -16777216 : num2.intValue();
            Integer num3 = numArr[EnumC6729t.END.ordinal()];
            int iIntValue4 = (num3 == null && (num3 = numArr[EnumC6729t.RIGHT.ordinal()]) == null && (num3 = numArr[EnumC6729t.HORIZONTAL.ordinal()]) == null && (num3 = numArr[EnumC6729t.ALL.ordinal()]) == null) ? -16777216 : num3.intValue();
            Integer num4 = numArr[EnumC6729t.BLOCK_END.ordinal()];
            if (num4 == null && (num4 = numArr[EnumC6729t.BOTTOM.ordinal()]) == null && (num4 = numArr[EnumC6729t.BLOCK.ordinal()]) == null && (num4 = numArr[EnumC6729t.VERTICAL.ordinal()]) == null) {
                Integer num5 = numArr[EnumC6729t.ALL.ordinal()];
                if (num5 != null) {
                    iIntValue = num5.intValue();
                }
            } else {
                iIntValue = num4.intValue();
            }
            return new C6722m(iIntValue2, iIntValue3, iIntValue4, iIntValue);
        }
        if (i10 != 1) {
            throw new IllegalArgumentException("Expected resolved layout direction");
        }
        if (C4734a.f18910a.m20693b().m20688d(context)) {
            Integer num6 = numArr[EnumC6729t.END.ordinal()];
            int iIntValue5 = (num6 == null && (num6 = numArr[EnumC6729t.RIGHT.ordinal()]) == null && (num6 = numArr[EnumC6729t.HORIZONTAL.ordinal()]) == null && (num6 = numArr[EnumC6729t.ALL.ordinal()]) == null) ? -16777216 : num6.intValue();
            Integer num7 = numArr[EnumC6729t.BLOCK_START.ordinal()];
            int iIntValue6 = (num7 == null && (num7 = numArr[EnumC6729t.TOP.ordinal()]) == null && (num7 = numArr[EnumC6729t.BLOCK.ordinal()]) == null && (num7 = numArr[EnumC6729t.VERTICAL.ordinal()]) == null && (num7 = numArr[EnumC6729t.ALL.ordinal()]) == null) ? -16777216 : num7.intValue();
            Integer num8 = numArr[EnumC6729t.START.ordinal()];
            int iIntValue7 = (num8 == null && (num8 = numArr[EnumC6729t.LEFT.ordinal()]) == null && (num8 = numArr[EnumC6729t.HORIZONTAL.ordinal()]) == null && (num8 = numArr[EnumC6729t.ALL.ordinal()]) == null) ? -16777216 : num8.intValue();
            Integer num9 = numArr[EnumC6729t.BLOCK_END.ordinal()];
            if (num9 == null && (num9 = numArr[EnumC6729t.BOTTOM.ordinal()]) == null && (num9 = numArr[EnumC6729t.BLOCK.ordinal()]) == null && (num9 = numArr[EnumC6729t.VERTICAL.ordinal()]) == null) {
                Integer num10 = numArr[EnumC6729t.ALL.ordinal()];
                if (num10 != null) {
                    iIntValue = num10.intValue();
                }
            } else {
                iIntValue = num9.intValue();
            }
            return new C6722m(iIntValue5, iIntValue6, iIntValue7, iIntValue);
        }
        Integer num11 = numArr[EnumC6729t.END.ordinal()];
        int iIntValue8 = (num11 == null && (num11 = numArr[EnumC6729t.LEFT.ordinal()]) == null && (num11 = numArr[EnumC6729t.HORIZONTAL.ordinal()]) == null && (num11 = numArr[EnumC6729t.ALL.ordinal()]) == null) ? -16777216 : num11.intValue();
        Integer num12 = numArr[EnumC6729t.BLOCK_START.ordinal()];
        int iIntValue9 = (num12 == null && (num12 = numArr[EnumC6729t.TOP.ordinal()]) == null && (num12 = numArr[EnumC6729t.BLOCK.ordinal()]) == null && (num12 = numArr[EnumC6729t.VERTICAL.ordinal()]) == null && (num12 = numArr[EnumC6729t.ALL.ordinal()]) == null) ? -16777216 : num12.intValue();
        Integer num13 = numArr[EnumC6729t.START.ordinal()];
        int iIntValue10 = (num13 == null && (num13 = numArr[EnumC6729t.RIGHT.ordinal()]) == null && (num13 = numArr[EnumC6729t.HORIZONTAL.ordinal()]) == null && (num13 = numArr[EnumC6729t.ALL.ordinal()]) == null) ? -16777216 : num13.intValue();
        Integer num14 = numArr[EnumC6729t.BLOCK_END.ordinal()];
        if (num14 == null && (num14 = numArr[EnumC6729t.BOTTOM.ordinal()]) == null && (num14 = numArr[EnumC6729t.BLOCK.ordinal()]) == null && (num14 = numArr[EnumC6729t.VERTICAL.ordinal()]) == null) {
            Integer num15 = numArr[EnumC6729t.ALL.ordinal()];
            if (num15 != null) {
                iIntValue = num15.intValue();
            }
        } else {
            iIntValue = num14.intValue();
        }
        return new C6722m(iIntValue8, iIntValue9, iIntValue10, iIntValue);
    }
}
