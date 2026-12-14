package p335b8;

import kotlin.enums.EnumEntries;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: b8.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC4008h {
    Idle("idle"),
    Checking("checking"),
    Downloading("downloading"),
    Restarting("restarting");


    /* JADX INFO: renamed from: i */
    private static final /* synthetic */ EnumEntries f16609i = AbstractC8800a.m37687a(m18261a());

    /* JADX INFO: renamed from: a */
    private final String f16610a;

    EnumC4008h(String str) {
        this.f16610a = str;
    }

    /* JADX INFO: renamed from: b */
    public static EnumEntries m18262b() {
        return f16609i;
    }
}
