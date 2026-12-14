package com.facebook.soloader;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.soloader.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5066q {

    /* JADX INFO: renamed from: a */
    public final String f20170a;

    /* JADX INFO: renamed from: b */
    public final List f20171b;

    C5066q(String str, List list) {
        this.f20170a = str;
        this.f20171b = Collections.unmodifiableList(list);
    }

    /* JADX INFO: renamed from: a */
    public static C5066q m22189a(DataInputStream dataInputStream) throws IOException {
        String strM22191c = m22191c(dataInputStream);
        int i10 = dataInputStream.readShort() & 65535;
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(m22192d(dataInputStream));
        }
        return new C5066q(strM22191c, arrayList);
    }

    /* JADX INFO: renamed from: b */
    public static C5066q m22190b(InputStream inputStream) {
        return m22189a(new DataInputStream(inputStream));
    }

    /* JADX INFO: renamed from: c */
    private static String m22191c(DataInputStream dataInputStream) throws IOException {
        byte b10 = dataInputStream.readByte();
        if (b10 == 1) {
            return "arm64-v8a";
        }
        if (b10 == 2) {
            return "armeabi-v7a";
        }
        if (b10 == 3) {
            return "x86_64";
        }
        if (b10 == 4) {
            return "x86";
        }
        throw new RuntimeException("Unrecognized arch id: " + ((int) b10));
    }

    /* JADX INFO: renamed from: d */
    private static String m22192d(DataInputStream dataInputStream) throws IOException {
        byte[] bArr = new byte[dataInputStream.readShort() & 65535];
        dataInputStream.readFully(bArr);
        return new String(bArr, StandardCharsets.UTF_8);
    }
}
