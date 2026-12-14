package p157N0;

import android.net.Uri;
import android.os.Build;
import androidx.work.C3925d;
import androidx.work.EnumC3922a;
import androidx.work.EnumC3954n;
import androidx.work.EnumC3957q;
import androidx.work.EnumC3963w;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/* JADX INFO: renamed from: N0.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1695v {

    /* JADX INFO: renamed from: N0.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f5563a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f5564b;

        /* JADX INFO: renamed from: c */
        static final /* synthetic */ int[] f5565c;

        /* JADX INFO: renamed from: d */
        static final /* synthetic */ int[] f5566d;

        static {
            int[] iArr = new int[EnumC3957q.values().length];
            f5566d = iArr;
            try {
                iArr[EnumC3957q.RUN_AS_NON_EXPEDITED_WORK_REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5566d[EnumC3957q.DROP_WORK_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EnumC3954n.values().length];
            f5565c = iArr2;
            try {
                iArr2[EnumC3954n.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5565c[EnumC3954n.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5565c[EnumC3954n.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5565c[EnumC3954n.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5565c[EnumC3954n.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[EnumC3922a.values().length];
            f5564b = iArr3;
            try {
                iArr3[EnumC3922a.EXPONENTIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5564b[EnumC3922a.LINEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr4 = new int[EnumC3963w.values().length];
            f5563a = iArr4;
            try {
                iArr4[EnumC3963w.ENQUEUED.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f5563a[EnumC3963w.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f5563a[EnumC3963w.SUCCEEDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f5563a[EnumC3963w.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f5563a[EnumC3963w.BLOCKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f5563a[EnumC3963w.CANCELLED.ordinal()] = 6;
            } catch (NoSuchFieldError unused15) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m6538a(EnumC3922a enumC3922a) {
        int i10 = a.f5564b[enumC3922a.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        throw new IllegalArgumentException("Could not convert " + enumC3922a + " to int");
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static C3925d m6539b(byte[] bArr) throws Throwable {
        Throwable th;
        ObjectInputStream objectInputStream;
        IOException e10;
        C3925d c3925d = new C3925d();
        if (bArr != null) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            ObjectInputStream objectInputStream2 = null;
            try {
                try {
                    objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        for (int i10 = objectInputStream.readInt(); i10 > 0; i10--) {
                            c3925d.m17828a(Uri.parse(objectInputStream.readUTF()), objectInputStream.readBoolean());
                        }
                    } catch (IOException e11) {
                        e10 = e11;
                        e10.printStackTrace();
                        if (objectInputStream != null) {
                        }
                        byteArrayInputStream.close();
                        return c3925d;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (0 != 0) {
                        try {
                            objectInputStream2.close();
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                    try {
                        byteArrayInputStream.close();
                        throw th;
                    } catch (IOException e13) {
                        e13.printStackTrace();
                        throw th;
                    }
                }
            } catch (IOException e14) {
                objectInputStream = null;
                e10 = e14;
            } catch (Throwable th3) {
                th = th3;
                if (0 != 0) {
                    objectInputStream2.close();
                }
                byteArrayInputStream.close();
                throw th;
            }
            try {
                objectInputStream.close();
            } catch (IOException e15) {
                e15.printStackTrace();
            }
            try {
                byteArrayInputStream.close();
            } catch (IOException e16) {
                e16.printStackTrace();
            }
        }
        return c3925d;
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m6540c(C3925d c3925d) throws Throwable {
        ObjectOutputStream objectOutputStream = null;
        if (c3925d.m17830c() == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                try {
                    ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
                    try {
                        try {
                            objectOutputStream2.writeInt(c3925d.m17830c());
                            for (C3925d.a aVar : c3925d.m17829b()) {
                                objectOutputStream2.writeUTF(aVar.m17831a().toString());
                                objectOutputStream2.writeBoolean(aVar.m17832b());
                            }
                            objectOutputStream2.close();
                        } catch (IOException e10) {
                            e = e10;
                            objectOutputStream = objectOutputStream2;
                            e.printStackTrace();
                            if (objectOutputStream != null) {
                                objectOutputStream.close();
                            }
                            byteArrayOutputStream.close();
                            return byteArrayOutputStream.toByteArray();
                        } catch (Throwable th) {
                            th = th;
                            objectOutputStream = objectOutputStream2;
                            if (objectOutputStream != null) {
                                try {
                                    objectOutputStream.close();
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                }
                            }
                            try {
                                byteArrayOutputStream.close();
                                throw th;
                            } catch (IOException e12) {
                                e12.printStackTrace();
                                throw th;
                            }
                        }
                        byteArrayOutputStream.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                } catch (IOException e14) {
                    e = e14;
                }
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e15) {
            e15.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    public static EnumC3922a m6541d(int i10) {
        if (i10 == 0) {
            return EnumC3922a.EXPONENTIAL;
        }
        if (i10 == 1) {
            return EnumC3922a.LINEAR;
        }
        throw new IllegalArgumentException("Could not convert " + i10 + " to BackoffPolicy");
    }

    /* JADX INFO: renamed from: e */
    public static EnumC3954n m6542e(int i10) {
        if (i10 == 0) {
            return EnumC3954n.NOT_REQUIRED;
        }
        if (i10 == 1) {
            return EnumC3954n.CONNECTED;
        }
        if (i10 == 2) {
            return EnumC3954n.UNMETERED;
        }
        if (i10 == 3) {
            return EnumC3954n.NOT_ROAMING;
        }
        if (i10 == 4) {
            return EnumC3954n.METERED;
        }
        if (Build.VERSION.SDK_INT >= 30 && i10 == 5) {
            return EnumC3954n.TEMPORARILY_UNMETERED;
        }
        throw new IllegalArgumentException("Could not convert " + i10 + " to NetworkType");
    }

    /* JADX INFO: renamed from: f */
    public static EnumC3957q m6543f(int i10) {
        if (i10 == 0) {
            return EnumC3957q.RUN_AS_NON_EXPEDITED_WORK_REQUEST;
        }
        if (i10 == 1) {
            return EnumC3957q.DROP_WORK_REQUEST;
        }
        throw new IllegalArgumentException("Could not convert " + i10 + " to OutOfQuotaPolicy");
    }

    /* JADX INFO: renamed from: g */
    public static EnumC3963w m6544g(int i10) {
        if (i10 == 0) {
            return EnumC3963w.ENQUEUED;
        }
        if (i10 == 1) {
            return EnumC3963w.RUNNING;
        }
        if (i10 == 2) {
            return EnumC3963w.SUCCEEDED;
        }
        if (i10 == 3) {
            return EnumC3963w.FAILED;
        }
        if (i10 == 4) {
            return EnumC3963w.BLOCKED;
        }
        if (i10 == 5) {
            return EnumC3963w.CANCELLED;
        }
        throw new IllegalArgumentException("Could not convert " + i10 + " to State");
    }

    /* JADX INFO: renamed from: h */
    public static int m6545h(EnumC3954n enumC3954n) {
        int i10 = a.f5565c[enumC3954n.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        if (i10 == 5) {
            return 4;
        }
        if (Build.VERSION.SDK_INT >= 30 && enumC3954n == EnumC3954n.TEMPORARILY_UNMETERED) {
            return 5;
        }
        throw new IllegalArgumentException("Could not convert " + enumC3954n + " to int");
    }

    /* JADX INFO: renamed from: i */
    public static int m6546i(EnumC3957q enumC3957q) {
        int i10 = a.f5566d[enumC3957q.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        throw new IllegalArgumentException("Could not convert " + enumC3957q + " to int");
    }

    /* JADX INFO: renamed from: j */
    public static int m6547j(EnumC3963w enumC3963w) {
        switch (a.f5563a[enumC3963w.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            default:
                throw new IllegalArgumentException("Could not convert " + enumC3963w + " to int");
        }
    }
}
