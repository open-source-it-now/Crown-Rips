package com.facebook.react.views.textinput;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p381f4.AbstractC6457e;

/* JADX INFO: renamed from: com.facebook.react.views.textinput.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4987o extends AbstractC6457e {

    /* JADX INFO: renamed from: j */
    public static final a f19937j = new a(null);

    /* JADX INFO: renamed from: i */
    private final String f19938i;

    /* JADX INFO: renamed from: com.facebook.react.views.textinput.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4987o(int i10, int i11, String key) {
        super(i10, i11);
        Intrinsics.checkNotNullParameter(key, "key");
        this.f19938i = key;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: a */
    public boolean mo18476a() {
        return false;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: i */
    protected WritableMap mo4909i() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("key", this.f19938i);
        return writableMapCreateMap;
    }

    @Override // p381f4.AbstractC6457e
    /* JADX INFO: renamed from: j */
    public String mo4910j() {
        return "topKeyPress";
    }
}
