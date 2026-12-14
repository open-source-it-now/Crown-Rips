package com.facebook.react.views.textinput;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p381f4.AbstractC6457e;

/* JADX INFO: renamed from: com.facebook.react.views.textinput.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4984l extends AbstractC6457e {

    /* JADX INFO: renamed from: m */
    public static final a f19925m = new a(null);

    /* JADX INFO: renamed from: i */
    private final String f19926i;

    /* JADX INFO: renamed from: j */
    private final int f19927j;

    /* JADX INFO: renamed from: k */
    private final int f19928k;

    /* JADX INFO: renamed from: l */
    private final int f19929l;

    /* JADX INFO: renamed from: com.facebook.react.views.textinput.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4984l(int i10, int i11, String text, int i12, int i13, int i14) {
        super(i10, i11);
        Intrinsics.checkNotNullParameter(text, "text");
        this.f19926i = text;
        this.f19927j = i12;
        this.f19928k = i13;
        this.f19929l = i14;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: i */
    protected WritableMap mo4909i() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("text", this.f19926i);
        writableMapCreateMap.putInt("eventCount", this.f19927j);
        writableMapCreateMap.putInt("target", m27472m());
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putInt("start", this.f19928k);
        writableMapCreateMap2.putInt("end", this.f19929l);
        writableMapCreateMap.putMap("selection", writableMapCreateMap2);
        return writableMapCreateMap;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: j */
    public String mo4910j() {
        return "topChange";
    }
}
