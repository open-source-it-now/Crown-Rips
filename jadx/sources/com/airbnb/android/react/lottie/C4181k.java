package com.airbnb.android.react.lottie;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p381f4.AbstractC6457e;

/* JADX INFO: renamed from: com.airbnb.android.react.lottie.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4181k extends AbstractC6457e {

    /* JADX INFO: renamed from: j */
    public static final a f17000j = new a(null);

    /* JADX INFO: renamed from: i */
    private final boolean f17001i;

    /* JADX INFO: renamed from: com.airbnb.android.react.lottie.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C4181k(int i10, int i11, boolean z10) {
        super(i10, i11);
        this.f17001i = z10;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: f */
    public short mo18477f() {
        return (short) 0;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: i */
    protected WritableMap mo4909i() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putBoolean("isCancelled", this.f17001i);
        return writableMapCreateMap;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: j */
    public String mo4910j() {
        return "topAnimationFinish";
    }
}
