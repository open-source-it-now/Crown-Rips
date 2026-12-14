package com.facebook.yoga;

import com.google.android.gms.common.api.Api;

/* JADX INFO: renamed from: com.facebook.yoga.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC5092i {
    NONE(0),
    STRETCH_FLEX_BASIS(1),
    ABSOLUTE_POSITION_WITHOUT_INSETS_EXCLUDES_PADDING(2),
    ABSOLUTE_PERCENT_AGAINST_INNER_SIZE(4),
    ALL(Api.BaseClientBuilder.API_PRIORITY_OTHER),
    CLASSIC(2147483646);


    /* JADX INFO: renamed from: a */
    private final int f20268a;

    EnumC5092i(int i10) {
        this.f20268a = i10;
    }

    /* JADX INFO: renamed from: b */
    public int m22287b() {
        return this.f20268a;
    }
}
