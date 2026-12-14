package com.facebook.react.views.text;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: com.facebook.react.views.text.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC4970p {
    NONE,
    UPPERCASE,
    LOWERCASE,
    CAPITALIZE,
    UNSET;


    /* JADX INFO: renamed from: n */
    private static final /* synthetic */ EnumEntries f19866n = AbstractC8800a.m37687a(m21840a());

    /* JADX INFO: renamed from: a */
    public static final a f19859a = new a(null);

    /* JADX INFO: renamed from: com.facebook.react.views.text.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m21841a(String text, EnumC4970p enumC4970p) {
            Intrinsics.checkNotNullParameter(text, "text");
            return AbstractC4971q.m21842a(text, enumC4970p);
        }

        private a() {
        }
    }
}
