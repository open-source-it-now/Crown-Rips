package com.facebook.react.views.switchview;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p381f4.AbstractC6457e;

/* JADX INFO: renamed from: com.facebook.react.views.switchview.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4946b extends AbstractC6457e {

    /* JADX INFO: renamed from: j */
    private static final a f19745j = new a(null);

    /* JADX INFO: renamed from: i */
    private final boolean f19746i;

    /* JADX INFO: renamed from: com.facebook.react.views.switchview.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C4946b(int i10, int i11, boolean z10) {
        super(i10, i11);
        this.f19746i = z10;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: i */
    public WritableMap mo4909i() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("target", m27472m());
        writableMapCreateMap.putBoolean("value", this.f19746i);
        return writableMapCreateMap;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: j */
    public String mo4910j() {
        return "topChange";
    }
}
