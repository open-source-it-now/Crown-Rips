package com.appsflyer.internal;

import android.content.Intent;
import android.os.Parcelable;
import com.appsflyer.AFLogger;
import java.util.ConcurrentModificationException;
import kotlin.Metadata;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import p462l8.AbstractC8209n;
import p462l8.C8208m;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class AFj1nSDK {
    final Intent getMediationNetwork;

    /* JADX INFO: renamed from: com.appsflyer.internal.AFj1nSDK$1 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @Metadata(m34230d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m34231d2 = {"Landroid/content/Intent;", "K_", "()Landroid/content/Intent;"}, m34232k = 3, m34233mv = {1, 8, 0}, m34235xi = 48)
    static final class C42401 extends AbstractC8033o implements Function0<Intent> {
        private /* synthetic */ long $getMediationNetwork;
        private /* synthetic */ String $getMonetizationNetwork;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C42401(String str, long j10) {
            super(0);
            this.$getMonetizationNetwork = str;
            this.$getMediationNetwork = j10;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: K_, reason: merged with bridge method [inline-methods] */
        public final Intent invoke() {
            return AFj1nSDK.this.getMediationNetwork.putExtra(this.$getMonetizationNetwork, this.$getMediationNetwork);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.appsflyer.internal.AFj1nSDK$3 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @Metadata(m34230d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m34231d2 = {"Landroid/os/Parcelable;", "T", "J_", "()Landroid/os/Parcelable;"}, m34232k = 3, m34233mv = {1, 8, 0}, m34235xi = 48)
    static final class C42413<T> extends AbstractC8033o implements Function0<T> {
        private /* synthetic */ String $AFAdRevenueData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C42413(String str) {
            super(0);
            this.$AFAdRevenueData = str;
        }

        /* JADX WARN: Incorrect return type in method signature: ()TT; */
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: J_, reason: merged with bridge method [inline-methods] */
        public final Parcelable invoke() {
            return AFj1nSDK.this.getMediationNetwork.getParcelableExtra(this.$AFAdRevenueData);
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFj1nSDK$4 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @Metadata(m34230d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m34231d2 = {"", "getMediationNetwork", "()Ljava/lang/Boolean;"}, m34232k = 3, m34233mv = {1, 8, 0}, m34235xi = 48)
    static final class C42424 extends AbstractC8033o implements Function0<Boolean> {
        private /* synthetic */ String $getRevenue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C42424(String str) {
            super(0);
            this.$getRevenue = str;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(AFj1nSDK.this.getMediationNetwork.hasExtra(this.$getRevenue));
        }
    }

    /* JADX INFO: renamed from: com.appsflyer.internal.AFj1nSDK$5 */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @Metadata(m34230d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m34231d2 = {"", "getMediationNetwork", "()Ljava/lang/String;"}, m34232k = 3, m34233mv = {1, 8, 0}, m34235xi = 48)
    static final class C42435 extends AbstractC8033o implements Function0<String> {
        private /* synthetic */ String $AFAdRevenueData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C42435(String str) {
            super(0);
            this.$AFAdRevenueData = str;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return AFj1nSDK.this.getMediationNetwork.getStringExtra(this.$AFAdRevenueData);
        }
    }

    public AFj1nSDK(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "");
        this.getMediationNetwork = intent;
    }

    private final <T> T getCurrencyIso4217Code(Function0<? extends T> function0, String str, T t10, boolean z10) {
        Object objM35233b;
        Object objM35233b2;
        Object currencyIso4217Code;
        synchronized (this.getMediationNetwork) {
            try {
                C8208m.a aVar = C8208m.f31136b;
                objM35233b = C8208m.m35233b(function0.invoke());
            } catch (Throwable th) {
                C8208m.a aVar2 = C8208m.f31136b;
                objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
            }
            InterfaceC8064d[] interfaceC8064dArr = {C8010F.m34599b(ConcurrentModificationException.class), C8010F.m34599b(ArrayIndexOutOfBoundsException.class)};
            Throwable thM35235d = C8208m.m35235d(objM35233b);
            if (thM35235d != null) {
                try {
                    if (!AbstractC7967j.m34436C(interfaceC8064dArr, C8010F.m34599b(thM35235d.getClass()))) {
                        throw thM35235d;
                    }
                    if (z10) {
                        currencyIso4217Code = getCurrencyIso4217Code(function0, str, t10, false);
                    } else {
                        AFLogger.afErrorLog(str, thM35235d, false, false);
                        currencyIso4217Code = t10;
                    }
                    objM35233b2 = C8208m.m35233b(currencyIso4217Code);
                    objM35233b = objM35233b2;
                } catch (Throwable th2) {
                    C8208m.a aVar3 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(AbstractC8209n.m35241a(th2));
                }
            }
            Throwable thM35235d2 = C8208m.m35235d(objM35233b);
            if (thM35235d2 == null) {
                t10 = (T) objM35233b;
            } else {
                AFLogger.afErrorLog(str, thM35235d2, false, false);
            }
        }
        return t10;
    }

    public final boolean AFAdRevenueData(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        Boolean bool = (Boolean) getCurrencyIso4217Code(new C42424(str), "Error while trying to check presence of " + str + " extra from intent", Boolean.TRUE, true);
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* JADX INFO: renamed from: H_ */
    public final <T extends Parcelable> T m18895H_(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return (T) getCurrencyIso4217Code(new C42413(str), "Error while trying to read " + str + " extra from intent", null, true);
    }

    /* JADX INFO: renamed from: I_ */
    public final Intent m18896I_(String str, long j10) {
        Intrinsics.checkNotNullParameter(str, "");
        return (Intent) getCurrencyIso4217Code(new C42401(str, j10), "Error while trying to write " + str + " extra to intent", null, true);
    }

    public final String getMediationNetwork(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return (String) getCurrencyIso4217Code(new C42435(str), "Error while trying to read " + str + " extra from intent", null, true);
    }
}
