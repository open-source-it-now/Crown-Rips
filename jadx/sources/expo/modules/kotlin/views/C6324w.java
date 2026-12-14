package expo.modules.kotlin.views;

import android.view.View;
import expo.modules.kotlin.jni.ExpectedType;
import expo.modules.kotlin.types.AbstractC6297a;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;
import p357d7.C6024e;
import p357d7.C6027h;
import p357d7.C6030k;
import p384f7.EnumC6485a;
import p535r7.C8884d;

/* JADX INFO: renamed from: expo.modules.kotlin.views.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6324w extends AbstractC6297a {

    /* JADX INFO: renamed from: a */
    private final C8884d f24012a;

    public C6324w(C8884d typeDescriptor) {
        Intrinsics.checkNotNullParameter(typeDescriptor, "typeDescriptor");
        this.f24012a = typeDescriptor;
    }

    @Override // expo.modules.kotlin.types.AbstractC6297a, expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: b */
    public boolean mo26961b() {
        return false;
    }

    @Override // expo.modules.kotlin.types.InterfaceC6298b
    /* JADX INFO: renamed from: c */
    public ExpectedType mo26963c() {
        return new ExpectedType(EnumC6485a.f25041e, EnumC6485a.f25056z);
    }

    @Override // expo.modules.kotlin.types.AbstractC6297a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public View mo26962d(Object value, C2676d c2676d, boolean z10) throws C6027h, C6024e, C6030k {
        Intrinsics.checkNotNullParameter(value, "value");
        if (c2676d == null) {
            throw new C6024e();
        }
        c2676d.m10361g();
        int iIntValue = ((Integer) value).intValue();
        View viewM10364k = c2676d.m10364k(iIntValue);
        if (viewM10364k != null) {
            return viewM10364k;
        }
        throw new C6030k(this.f24012a.m38010c().mo38003b(), iIntValue);
    }
}
