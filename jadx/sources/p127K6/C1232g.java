package p127K6;

import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: renamed from: K6.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1232g extends CodedException {
    public C1232g() {
        super("Unable to store the response body as a blob because React Native's BlobModule is not available. Make sure your app includes the React Native blob support or read the body with arrayBuffer() instead", null, 2, null);
    }
}
