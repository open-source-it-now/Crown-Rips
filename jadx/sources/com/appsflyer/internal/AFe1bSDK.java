package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import com.appsflyer.internal.components.network.http.exceptions.ParsingException;
import com.appsflyer.internal.components.queue.exceptions.CreateHttpCallException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AFe1bSDK<Result> extends AFe1uSDK<AFe1ySDK<Result>> {
    protected final AFd1lSDK areAllFieldsValid;
    public final AFf1kSDK component1;
    private AFc1vSDK component2;
    protected final AFd1mSDK component3;
    public AFe1ySDK<Result> component4;
    private String copydefault;

    private AFe1bSDK(AFe1lSDK aFe1lSDK, AFe1lSDK[] aFe1lSDKArr, AFd1mSDK aFd1mSDK, AFf1kSDK aFf1kSDK, AFd1lSDK aFd1lSDK, AFc1vSDK aFc1vSDK, String str) {
        super(aFe1lSDK, aFe1lSDKArr, str);
        this.component3 = aFd1mSDK;
        this.component1 = aFf1kSDK;
        this.areAllFieldsValid = aFd1lSDK;
        this.component2 = aFc1vSDK;
    }

    @Override // com.appsflyer.internal.AFe1uSDK
    public boolean AFAdRevenueData() {
        if (component2() instanceof AFe1nSDK) {
            return false;
        }
        if (this.AFAdRevenueData == AFe1rSDK.TIMEOUT) {
            return true;
        }
        Throwable thComponent2 = component2();
        return (thComponent2 instanceof IOException) && !(thComponent2 instanceof ParsingException);
    }

    /* JADX INFO: renamed from: a_ */
    protected boolean mo18861a_() {
        return true;
    }

    protected abstract AppsFlyerRequestListener component1();

    protected abstract boolean copy();

    @Override // com.appsflyer.internal.AFe1uSDK
    public final void getCurrencyIso4217Code() {
        String monetizationNetwork;
        super.getCurrencyIso4217Code();
        if (!copy() || (monetizationNetwork = this.component1.getMonetizationNetwork()) == null || monetizationNetwork.trim().isEmpty()) {
            return;
        }
        AFd1fSDK<Result> revenue = getRevenue(monetizationNetwork);
        if (revenue != null) {
            getCurrencyIso4217Code(revenue.getMediationNetwork);
        } else {
            AFLogger.INSTANCE.m18871e(AFg1cSDK.HTTP_CLIENT, "Failed to create a cached HTTP call", new CreateHttpCallException("createHttpCall returned null"), false, false);
        }
    }

    @Override // com.appsflyer.internal.AFe1uSDK
    public AFe1rSDK getMediationNetwork() {
        if (mo18861a_() && this.component1.getRevenue()) {
            AppsFlyerRequestListener appsFlyerRequestListenerComponent1 = component1();
            if (appsFlyerRequestListenerComponent1 != null) {
                appsFlyerRequestListenerComponent1.onError(11, "Skipping event because 'isStopped' is true");
            }
            throw new AFe1nSDK();
        }
        String monetizationNetwork = this.component1.getMonetizationNetwork();
        if (monetizationNetwork == null || monetizationNetwork.trim().isEmpty()) {
            AppsFlyerRequestListener appsFlyerRequestListenerComponent2 = component1();
            if (appsFlyerRequestListenerComponent2 != null) {
                appsFlyerRequestListenerComponent2.onError(41, "No dev key");
            }
            throw new AFe1pSDK();
        }
        AFd1fSDK<Result> revenue = getRevenue(monetizationNetwork);
        if (revenue == null) {
            AFLogger.INSTANCE.m18871e(AFg1cSDK.HTTP_CLIENT, "Failed to create a cached HTTP call", new CreateHttpCallException("createHttpCall returned null"), false, false);
            return AFe1rSDK.FAILURE;
        }
        if (copy()) {
            getCurrencyIso4217Code(revenue.getMediationNetwork);
        }
        AFe1ySDK<Result> revenue2 = revenue.getRevenue();
        this.component4 = revenue2;
        this.areAllFieldsValid.getRevenue(revenue.getMediationNetwork.AFAdRevenueData, revenue2.getStatusCode(), revenue2.getBody().toString());
        AppsFlyerRequestListener appsFlyerRequestListenerComponent3 = component1();
        if (appsFlyerRequestListenerComponent3 != null) {
            if (revenue2.isSuccessful()) {
                appsFlyerRequestListenerComponent3.onSuccess();
            } else {
                StringBuilder sb2 = new StringBuilder("Status code failure ");
                sb2.append(revenue2.getStatusCode());
                appsFlyerRequestListenerComponent3.onError(50, sb2.toString());
            }
        }
        return revenue2.isSuccessful() ? AFe1rSDK.SUCCESS : AFe1rSDK.FAILURE;
    }

    @Override // com.appsflyer.internal.AFe1uSDK
    public final void getMonetizationNetwork(Throwable th) {
        Throwable th2;
        boolean z10 = !(th instanceof HttpException);
        if (th instanceof AFe1nSDK) {
            th2 = th;
            AFLogger.INSTANCE.m18871e(AFg1cSDK.HTTP_CLIENT, "AppsFlyer SDK is stopped: the request was not sent to the server", th2, true, false);
        } else {
            th2 = th;
            AFLogger aFLogger = AFLogger.INSTANCE;
            AFg1cSDK aFg1cSDK = AFg1cSDK.HTTP_CLIENT;
            aFLogger.m18872e(aFg1cSDK, "Error while sending request to server: ".concat(String.valueOf(th2)), th2, false, false, z10);
            aFLogger.m18875w(aFg1cSDK, "Error while sending request to server: ".concat(String.valueOf(th2)));
        }
        AppsFlyerRequestListener appsFlyerRequestListenerComponent1 = component1();
        if (appsFlyerRequestListenerComponent1 != null) {
            String message = th2.getMessage();
            if (message == null) {
                message = "";
            }
            appsFlyerRequestListenerComponent1.onError(40, message);
        }
    }

    @Override // com.appsflyer.internal.AFe1uSDK
    public long getRevenue() {
        return 60000L;
    }

    protected abstract AFd1fSDK<Result> getRevenue(String str);

    public AFe1bSDK(AFe1lSDK aFe1lSDK, AFe1lSDK[] aFe1lSDKArr, AFd1zSDK aFd1zSDK, String str) {
        this(aFe1lSDK, aFe1lSDKArr, aFd1zSDK.getRevenue(), aFd1zSDK.AFInAppEventParameterName(), aFd1zSDK.copy(), aFd1zSDK.AFKeystoreWrapper(), str);
    }

    private void getCurrencyIso4217Code(AFd1cSDK aFd1cSDK) {
        String str = this.copydefault;
        this.copydefault = this.component2.getRevenue(new AFc1rSDK(aFd1cSDK.AFAdRevenueData, aFd1cSDK.getMediationNetwork(), "6.18.0", this.getMonetizationNetwork, aFd1cSDK.getRevenue));
        if (str != null) {
            this.component2.getMonetizationNetwork(str);
        }
    }

    @Override // com.appsflyer.internal.AFe1uSDK
    public void getMonetizationNetwork() {
        String str;
        if (this.AFAdRevenueData == AFe1rSDK.SUCCESS) {
            String str2 = this.copydefault;
            if (str2 != null) {
                this.component2.getMonetizationNetwork(str2);
                return;
            }
            return;
        }
        if (AFAdRevenueData() || (str = this.copydefault) == null) {
            return;
        }
        this.component2.getMonetizationNetwork(str);
    }

    public AFe1bSDK(AFe1lSDK aFe1lSDK, AFe1lSDK[] aFe1lSDKArr, AFd1zSDK aFd1zSDK, String str, String str2) {
        this(aFe1lSDK, aFe1lSDKArr, aFd1zSDK.getRevenue(), aFd1zSDK.AFInAppEventParameterName(), aFd1zSDK.copy(), aFd1zSDK.AFKeystoreWrapper(), str);
        this.copydefault = str2;
    }
}
