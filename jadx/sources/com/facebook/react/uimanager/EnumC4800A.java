package com.facebook.react.uimanager;

import java.util.Locale;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: com.facebook.react.uimanager.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC4800A {
    NONE,
    BOX_NONE,
    BOX_ONLY,
    AUTO;


    /* JADX INFO: renamed from: i */
    private static final /* synthetic */ EnumEntries f19125i = AbstractC8800a.m37687a(m20948a());

    /* JADX INFO: renamed from: a */
    public static final a f19119a = new a(null);

    /* JADX INFO: renamed from: com.facebook.react.uimanager.A$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m20951a(EnumC4800A pointerEvents) {
            Intrinsics.checkNotNullParameter(pointerEvents, "pointerEvents");
            return pointerEvents == EnumC4800A.AUTO || pointerEvents == EnumC4800A.BOX_ONLY;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m20952b(EnumC4800A pointerEvents) {
            Intrinsics.checkNotNullParameter(pointerEvents, "pointerEvents");
            return pointerEvents == EnumC4800A.AUTO || pointerEvents == EnumC4800A.BOX_NONE;
        }

        /* JADX INFO: renamed from: c */
        public final EnumC4800A m20953c(String str) {
            if (str == null) {
                return EnumC4800A.AUTO;
            }
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String upperCase = str.toUpperCase(US);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return EnumC4800A.valueOf(StringsKt.m35009E(upperCase, "-", "_", false, 4, null));
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m20949b(EnumC4800A enumC4800A) {
        return f19119a.m20951a(enumC4800A);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m20950c(EnumC4800A enumC4800A) {
        return f19119a.m20952b(enumC4800A);
    }
}
