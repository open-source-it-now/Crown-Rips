package p202Q9;

import android.os.Looper;
import java.util.List;
import p190P9.AbstractC1951L0;
import p250U9.InterfaceC2604s;

/* JADX INFO: renamed from: Q9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2093a implements InterfaceC2604s {
    @Override // p250U9.InterfaceC2604s
    /* JADX INFO: renamed from: a */
    public String mo8105a() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // p250U9.InterfaceC2604s
    /* JADX INFO: renamed from: b */
    public AbstractC1951L0 mo8106b(List list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new C2098f(AbstractC2100h.m8116a(mainLooper, true), null, 2, null);
        }
        throw new IllegalStateException("The main looper is not available");
    }

    @Override // p250U9.InterfaceC2604s
    /* JADX INFO: renamed from: c */
    public int mo8107c() {
        return 1073741823;
    }
}
