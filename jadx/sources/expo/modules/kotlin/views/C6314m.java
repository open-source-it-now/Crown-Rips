package expo.modules.kotlin.views;

import com.facebook.react.bridge.ReadableMapKeySetIterator;
import kotlin.jvm.internal.Intrinsics;
import p259V6.InterfaceC2683k;

/* JADX INFO: renamed from: expo.modules.kotlin.views.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6314m implements ReadableMapKeySetIterator {

    /* JADX INFO: renamed from: a */
    private final ReadableMapKeySetIterator f23974a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2683k f23975b;

    /* JADX INFO: renamed from: c */
    private String f23976c;

    public C6314m(ReadableMapKeySetIterator iterator, InterfaceC2683k filter) {
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.f23974a = iterator;
        this.f23975b = filter;
        m26990a();
    }

    /* JADX INFO: renamed from: a */
    private final void m26990a() {
        while (this.f23974a.hasNextKey()) {
            String strNextKey = this.f23974a.nextKey();
            this.f23976c = strNextKey;
            if (this.f23975b.apply(strNextKey)) {
                return;
            }
        }
        this.f23976c = null;
    }

    @Override // com.facebook.react.bridge.ReadableMapKeySetIterator
    public boolean hasNextKey() {
        return this.f23976c != null;
    }

    @Override // com.facebook.react.bridge.ReadableMapKeySetIterator
    public String nextKey() {
        String str = this.f23976c;
        Intrinsics.m34619d(str);
        m26990a();
        return str;
    }
}
