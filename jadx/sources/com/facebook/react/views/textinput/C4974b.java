package com.facebook.react.views.textinput;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p381f4.AbstractC6457e;

/* JADX INFO: renamed from: com.facebook.react.views.textinput.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4974b extends AbstractC6457e {

    /* JADX INFO: renamed from: k */
    public static final a f19868k = new a(null);

    /* JADX INFO: renamed from: i */
    private final float f19869i;

    /* JADX INFO: renamed from: j */
    private final float f19870j;

    /* JADX INFO: renamed from: com.facebook.react.views.textinput.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C4974b(int i10, int i11, float f10, float f11) {
        super(i10, i11);
        this.f19869i = f10;
        this.f19870j = f11;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: i */
    protected WritableMap mo4909i() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("width", this.f19869i);
        readableMapBuilder.put("height", this.f19870j);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putMap("contentSize", writableMapCreateMap);
        writableMapCreateMap2.putInt("target", m27472m());
        return writableMapCreateMap2;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: j */
    public String mo4910j() {
        return "topContentSizeChange";
    }
}
