package com.facebook.imagepipeline.producers;

import android.content.ContentResolver;
import android.database.Cursor;
import android.graphics.Rect;
import android.media.ExifInterface;
import android.net.Uri;
import android.provider.MediaStore;
import com.facebook.imageutils.JfifUtil;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.concurrent.Executor;
import p098I1.AbstractC0924k;
import p110J1.AbstractC1026a;
import p134L1.InterfaceC1297i;
import p135L2.C1306f;
import p194Q1.AbstractC2064f;
import p207R2.C2141k;
import p279X2.C2807b;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.J */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4389J extends AbstractC4391L implements InterfaceC4442r0 {

    /* JADX INFO: renamed from: d */
    private static final Class f17752d = C4389J.class;

    /* JADX INFO: renamed from: e */
    private static final String[] f17753e = {"_id", "_data"};

    /* JADX INFO: renamed from: f */
    private static final String[] f17754f = {"_data"};

    /* JADX INFO: renamed from: g */
    private static final Rect f17755g = new Rect(0, 0, UserVerificationMethods.USER_VERIFY_NONE, 384);

    /* JADX INFO: renamed from: h */
    private static final Rect f17756h = new Rect(0, 0, 96, 96);

    /* JADX INFO: renamed from: c */
    private final ContentResolver f17757c;

    public C4389J(Executor executor, InterfaceC1297i interfaceC1297i, ContentResolver contentResolver) {
        super(executor, interfaceC1297i);
        this.f17757c = contentResolver;
    }

    /* JADX INFO: renamed from: g */
    private C2141k m19517g(Uri uri, C1306f c1306f) {
        Cursor cursorQuery;
        C2141k c2141kM19520j;
        if (c1306f == null || (cursorQuery = this.f17757c.query(uri, f17753e, null, null, null)) == null) {
            return null;
        }
        try {
            if (!cursorQuery.moveToFirst() || (c2141kM19520j = m19520j(c1306f, cursorQuery.getLong(cursorQuery.getColumnIndex("_id")))) == null) {
                return null;
            }
            int columnIndex = cursorQuery.getColumnIndex("_data");
            if (columnIndex >= 0) {
                c2141kM19520j.m8201O1(m19519i(cursorQuery.getString(columnIndex)));
            }
            return c2141kM19520j;
        } finally {
            cursorQuery.close();
        }
    }

    /* JADX INFO: renamed from: h */
    private static int m19518h(String str) {
        if (str == null) {
            return -1;
        }
        return (int) new File(str).length();
    }

    /* JADX INFO: renamed from: i */
    private static int m19519i(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return JfifUtil.getAutoRotateAngleFromOrientation(new ExifInterface(str).getAttributeInt("Orientation", 1));
        } catch (IOException e10) {
            AbstractC1026a.m3958i(f17752d, e10, "Unable to retrieve thumbnail rotation for %s", str);
            return 0;
        }
    }

    /* JADX INFO: renamed from: j */
    private C2141k m19520j(C1306f c1306f, long j10) {
        Cursor cursorQueryMiniThumbnail;
        int columnIndex;
        int iM19521k = m19521k(c1306f);
        if (iM19521k == 0 || (cursorQueryMiniThumbnail = MediaStore.Images.Thumbnails.queryMiniThumbnail(this.f17757c, j10, iM19521k, f17754f)) == null) {
            return null;
        }
        try {
            if (cursorQueryMiniThumbnail.moveToFirst() && (columnIndex = cursorQueryMiniThumbnail.getColumnIndex("_data")) >= 0) {
                String str = (String) AbstractC0924k.m3502g(cursorQueryMiniThumbnail.getString(columnIndex));
                if (new File(str).exists()) {
                    return m19524e(new FileInputStream(str), m19518h(str));
                }
            }
            return null;
        } finally {
            cursorQueryMiniThumbnail.close();
        }
    }

    /* JADX INFO: renamed from: k */
    private static int m19521k(C1306f c1306f) {
        Rect rect = f17756h;
        if (C4444s0.m19765b(rect.width(), rect.height(), c1306f)) {
            return 3;
        }
        Rect rect2 = f17755g;
        return C4444s0.m19765b(rect2.width(), rect2.height(), c1306f) ? 1 : 0;
    }

    @Override // com.facebook.imagepipeline.producers.InterfaceC4442r0
    /* JADX INFO: renamed from: b */
    public boolean mo19522b(C1306f c1306f) {
        Rect rect = f17755g;
        return C4444s0.m19765b(rect.width(), rect.height(), c1306f);
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC4391L
    /* JADX INFO: renamed from: d */
    protected C2141k mo19512d(C2807b c2807b) {
        Uri uriM10936v = c2807b.m10936v();
        if (AbstractC2064f.m7940i(uriM10936v)) {
            return m19517g(uriM10936v, c2807b.m10932r());
        }
        return null;
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC4391L
    /* JADX INFO: renamed from: f */
    protected String mo19513f() {
        return "LocalContentUriThumbnailFetchProducer";
    }
}
