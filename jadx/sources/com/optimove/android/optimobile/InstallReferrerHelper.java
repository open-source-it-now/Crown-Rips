package com.optimove.android.optimobile;

import android.content.Context;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class InstallReferrerHelper {
    private static final String INSTALL_REFERRER_CLIENT_CLASS = "com.android.installreferrer.api.InstallReferrerClient";

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InstallReferrerCallback {
        void onInstallReferrerFailed();

        void onInstallReferrerReceived(String str);
    }

    public static String extractDeepLinkFromReferrer(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        if (str.startsWith("http://") || str.startsWith("https://")) {
            return str;
        }
        return null;
    }

    public static void getInstallReferrer(Context context, final InstallReferrerCallback installReferrerCallback) {
        if (!isInstallReferrerAvailable()) {
            installReferrerCallback.onInstallReferrerFailed();
            return;
        }
        try {
            final InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(context).build();
            installReferrerClientBuild.startConnection(new InstallReferrerStateListener() { // from class: com.optimove.android.optimobile.InstallReferrerHelper.1
                @Override // com.android.installreferrer.api.InstallReferrerStateListener
                public void onInstallReferrerServiceDisconnected() {
                    installReferrerClientBuild.endConnection();
                    installReferrerCallback.onInstallReferrerFailed();
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v3, types: [com.android.installreferrer.api.InstallReferrerClient] */
                @Override // com.android.installreferrer.api.InstallReferrerStateListener
                public void onInstallReferrerSetupFinished(int i10) {
                    try {
                        if (i10 == 0) {
                            installReferrerCallback.onInstallReferrerReceived(installReferrerClientBuild.getInstallReferrer().getInstallReferrer());
                        } else {
                            installReferrerCallback.onInstallReferrerFailed();
                        }
                    } catch (Exception e10) {
                        e10.printStackTrace();
                        installReferrerCallback.onInstallReferrerFailed();
                    } finally {
                        installReferrerClientBuild.endConnection();
                    }
                }
            });
        } catch (Exception e10) {
            e10.printStackTrace();
            installReferrerCallback.onInstallReferrerFailed();
        }
    }

    public static boolean isInstallReferrerAvailable() {
        return true;
    }
}
