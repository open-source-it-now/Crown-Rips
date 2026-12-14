package io.sentry.android.replay;

import kotlin.jvm.internal.Intrinsics;
import p462l8.C8206k;

/* JADX INFO: renamed from: io.sentry.android.replay.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7294m {

    /* JADX INFO: renamed from: a */
    private volatile EnumC7295n f28742a = EnumC7295n.INITIAL;

    /* JADX INFO: renamed from: io.sentry.android.replay.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f28743a;

        static {
            int[] iArr = new int[EnumC7295n.values().length];
            try {
                iArr[EnumC7295n.INITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC7295n.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC7295n.RESUMED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC7295n.PAUSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC7295n.STOPPED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC7295n.CLOSED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f28743a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public final EnumC7295n m31683a() {
        return this.f28742a;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m31684b(EnumC7295n newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        switch (a.f28743a[this.f28742a.ordinal()]) {
            case 1:
                return newState == EnumC7295n.STARTED || newState == EnumC7295n.CLOSED;
            case 2:
                return newState == EnumC7295n.PAUSED || newState == EnumC7295n.STOPPED || newState == EnumC7295n.CLOSED;
            case 3:
                return newState == EnumC7295n.PAUSED || newState == EnumC7295n.STOPPED || newState == EnumC7295n.CLOSED;
            case 4:
                return newState == EnumC7295n.RESUMED || newState == EnumC7295n.STOPPED || newState == EnumC7295n.CLOSED;
            case 5:
                return newState == EnumC7295n.STARTED || newState == EnumC7295n.CLOSED;
            case 6:
                return false;
            default:
                throw new C8206k();
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m31685c() {
        return this.f28742a == EnumC7295n.STARTED || this.f28742a == EnumC7295n.RESUMED;
    }

    /* JADX INFO: renamed from: d */
    public final void m31686d(EnumC7295n enumC7295n) {
        Intrinsics.checkNotNullParameter(enumC7295n, "<set-?>");
        this.f28742a = enumC7295n;
    }
}
