package p523q7;

import expo.modules.kotlin.exception.CodedException;

/* JADX INFO: renamed from: q7.F */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8748F extends CodedException {
    public C8748F(int i10) {
        super("Color components array must contain at least 3 values (red, green, blue), but got " + i10, null, 2, null);
    }
}
