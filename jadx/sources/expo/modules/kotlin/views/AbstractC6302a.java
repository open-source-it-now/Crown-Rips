package expo.modules.kotlin.views;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;
import p523q7.C8770b;

/* JADX INFO: renamed from: expo.modules.kotlin.views.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6302a {

    /* JADX INFO: renamed from: a */
    private final String f23961a;

    /* JADX INFO: renamed from: b */
    private final C8770b f23962b;

    public AbstractC6302a(String name, C8770b type) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        this.f23961a = name;
        this.f23962b = type;
    }

    /* JADX INFO: renamed from: a */
    public final String m26972a() {
        return this.f23961a;
    }

    /* JADX INFO: renamed from: b */
    public final C8770b m26973b() {
        return this.f23962b;
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo26974c();

    /* JADX INFO: renamed from: d */
    public abstract void mo26975d(Dynamic dynamic, View view, C2676d c2676d);

    /* JADX INFO: renamed from: e */
    public abstract void mo26976e(Object obj, View view, C2676d c2676d);
}
