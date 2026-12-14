package p499oa;

import com.facebook.imageutils.JfifUtil;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.lang.reflect.Array;
import la.AbstractC8229g;
import la.AbstractC8231i;
import la.C8230h;
import la.C8234l;
import la.InterfaceC8224b;
import la.InterfaceC8233k;
import ma.C8313a;
import p575ub.AbstractC9170a;
import p575ub.AbstractC9176g;
import qa.C8839f;

/* JADX INFO: renamed from: oa.a */
/* JADX INFO: loaded from: classes3.dex */
public class C8513a extends AbstractC8231i {

    /* JADX INFO: renamed from: e */
    private static final byte[] f32233e = {99, 124, 119, 123, -14, 107, 111, -59, 48, 1, 103, 43, -2, -41, -85, 118, -54, -126, -55, 125, -6, 89, 71, -16, -83, -44, -94, -81, -100, -92, 114, -64, -73, -3, -109, 38, 54, 63, -9, -52, 52, -91, -27, -15, 113, -40, 49, 21, 4, -57, 35, -61, 24, -106, 5, -102, 7, 18, -128, -30, -21, 39, -78, 117, 9, -125, 44, 26, 27, 110, 90, -96, 82, 59, -42, -77, 41, -29, 47, -124, 83, -47, 0, -19, 32, -4, -79, 91, 106, -53, -66, 57, 74, 76, 88, -49, -48, -17, -86, -5, 67, 77, 51, -123, 69, -7, 2, 127, 80, 60, -97, -88, 81, -93, 64, -113, -110, -99, 56, -11, -68, -74, -38, 33, 16, -1, -13, -46, -51, 12, 19, -20, 95, -105, 68, 23, -60, -89, 126, 61, 100, 93, 25, 115, 96, -127, 79, -36, 34, 42, -112, -120, 70, -18, -72, 20, -34, 94, 11, -37, -32, 50, 58, 10, 73, 6, 36, 92, -62, -45, -84, 98, -111, -107, -28, 121, -25, -56, 55, 109, -115, -43, 78, -87, 108, 86, -12, -22, 101, 122, -82, 8, -70, 120, 37, 46, 28, -90, -76, -58, -24, -35, 116, 31, 75, -67, -117, -118, 112, 62, -75, 102, 72, 3, -10, 14, 97, 53, 87, -71, -122, -63, 29, -98, -31, -8, -104, 17, 105, -39, -114, -108, -101, 30, -121, -23, -50, 85, 40, -33, -116, -95, -119, 13, -65, -26, 66, 104, 65, -103, 45, 15, -80, 84, -69, 22};

    /* JADX INFO: renamed from: f */
    private static final byte[] f32234f = {82, 9, 106, -43, 48, 54, -91, 56, -65, 64, -93, -98, -127, -13, -41, -5, 124, -29, 57, -126, -101, 47, -1, -121, 52, -114, 67, 68, -60, -34, -23, -53, 84, 123, -108, 50, -90, -62, 35, 61, -18, 76, -107, 11, 66, -6, -61, 78, 8, 46, -95, 102, 40, -39, 36, -78, 118, 91, -94, 73, 109, -117, -47, 37, 114, -8, -10, 100, -122, 104, -104, 22, -44, -92, 92, -52, 93, 101, -74, -110, 108, 112, 72, 80, -3, -19, -71, -38, 94, 21, 70, 87, -89, -115, -99, -124, -112, -40, -85, 0, -116, -68, -45, 10, -9, -28, 88, 5, -72, -77, 69, 6, -48, 44, 30, -113, -54, 63, 15, 2, -63, -81, -67, 3, 1, 19, -118, 107, 58, -111, 17, 65, 79, 103, -36, -22, -105, -14, -49, -50, -16, -76, -26, 115, -106, -84, 116, 34, -25, -83, 53, -123, -30, -7, 55, -24, 28, 117, -33, 110, 71, -15, 26, 113, 29, 41, -59, -119, 111, -73, 98, 14, -86, 24, -66, 27, -4, 86, 62, 75, -58, -46, 121, 32, -102, -37, -64, -2, 120, -51, 90, -12, 31, -35, -88, 51, -120, 7, -57, 49, -79, 18, 16, 89, 39, -128, -20, 95, 96, 81, 127, -87, 25, -75, 74, 13, 45, -27, 122, -97, -109, -55, -100, -17, -96, -32, 59, 77, -82, 42, -11, -80, -56, -21, -69, 60, -125, 83, -103, 97, 23, 43, 4, 126, -70, 119, -42, 38, -31, 105, 20, 99, 85, 33, 12, 125};

    /* JADX INFO: renamed from: g */
    private static final int[] f32235g = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, 108, JfifUtil.MARKER_SOI, 171, 77, 154, 47, 94, 188, 99, 198, 151, 53, 106, 212, 179, 125, 250, 239, 197, 145};

    /* JADX INFO: renamed from: h */
    private static final int[] f32236h = {-1520213050, -2072216328, -1720223762, -1921287178, 234025727, -1117033514, -1318096930, 1422247313, 1345335392, 50397442, -1452841010, 2099981142, 436141799, 1658312629, -424957107, -1703512340, 1170918031, -1652391393, 1086966153, -2021818886, 368769775, -346465870, -918075506, 200339707, -324162239, 1742001331, -39673249, -357585083, -1080255453, -140204973, -1770884380, 1539358875, -1028147339, 486407649, -1366060227, 1780885068, 1513502316, 1094664062, 49805301, 1338821763, 1546925160, -190470831, 887481809, 150073849, -1821281822, 1943591083, 1395732834, 1058346282, 201589768, 1388824469, 1696801606, 1589887901, 672667696, -1583966665, 251987210, -1248159185, 151455502, 907153956, -1686077413, 1038279391, 652995533, 1764173646, -843926913, -1619692054, 453576978, -1635548387, 1949051992, 773462580, 756751158, -1301385508, -296068428, -73359269, -162377052, 1295727478, 1641469623, -827083907, 2066295122, 1055122397, 1898917726, -1752923117, -179088474, 1758581177, 0, 753790401, 1612718144, 536673507, -927878791, -312779850, -1100322092, 1187761037, -641810841, 1262041458, -565556588, -733197160, -396863312, 1255133061, 1808847035, 720367557, -441800113, 385612781, -985447546, -682799718, 1429418854, -1803188975, -817543798, 284817897, 100794884, -2122350594, -263171936, 1144798328, -1163944155, -475486133, -212774494, -22830243, -1069531008, -1970303227, -1382903233, -1130521311, 1211644016, 83228145, -541279133, -1044990345, 1977277103, 1663115586, 806359072, 452984805, 250868733, 1842533055, 1288555905, 336333848, 890442534, 804056259, -513843266, -1567123659, -867941240, 957814574, 1472513171, -223893675, -2105639172, 1195195770, -1402706744, -413311558, 723065138, -1787595802, -1604296512, -1736343271, -783331426, 2145180835, 1713513028, 2116692564, -1416589253, -2088204277, -901364084, 703524551, -742868885, 1007948840, 2044649127, -497131844, 487262998, 1994120109, 1004593371, 1446130276, 1312438900, 503974420, -615954030, 168166924, 1814307912, -463709000, 1573044895, 1859376061, -273896381, -1503501628, -1466855111, -1533700815, 937747667, -1954973198, 854058965, 1137232011, 1496790894, -1217565222, -1936880383, 1691735473, -766620004, -525751991, -1267962664, -95005012, 133494003, 636152527, -1352309302, -1904575756, -374428089, 403179536, -709182865, -2005370640, 1864705354, 1915629148, 605822008, -240736681, -944458637, 1371981463, 602466507, 2094914977, -1670089496, 555687742, -582268010, -591544991, -2037675251, -2054518257, -1871679264, 1111375484, -994724495, -1436129588, -666351472, 84083462, 32962295, 302911004, -1553899070, 1597322602, -111716434, -793134743, -1853454825, 1489093017, 656219450, -1180787161, 954327513, 335083755, -1281845205, 856756514, -1150719534, 1893325225, -1987146233, -1483434957, -1231316179, 572399164, -1836611819, 552200649, 1238290055, -11184726, 2015897680, 2061492133, -1886614525, -123625127, -2138470135, 386731290, -624967835, 837215959, -968736124, -1201116976, -1019133566, -1332111063, 1999449434, 286199582, -877612933, -61582168, -692339859, 974525996};

    /* JADX INFO: renamed from: i */
    private static final int[] f32237i = {1353184337, 1399144830, -1012656358, -1772214470, -882136261, -247096033, -1420232020, -1828461749, 1442459680, -160598355, -1854485368, 625738485, -52959921, -674551099, -2143013594, -1885117771, 1230680542, 1729870373, -1743852987, -507445667, 41234371, 317738113, -1550367091, -956705941, -413167869, -1784901099, -344298049, -631680363, 763608788, -752782248, 694804553, 1154009486, 1787413109, 2021232372, 1799248025, -579749593, -1236278850, 397248752, 1722556617, -1271214467, 407560035, -2110711067, 1613975959, 1165972322, -529046351, -2068943941, 480281086, -1809118983, 1483229296, 436028815, -2022908268, -1208452270, 601060267, -503166094, 1468997603, 715871590, 120122290, 63092015, -1703164538, -1526188077, -226023376, -1297760477, -1167457534, 1552029421, 723308426, -1833666137, -252573709, -1578997426, -839591323, -708967162, 526529745, -1963022652, -1655493068, -1604979806, 853641733, 1978398372, 971801355, -1427152832, 111112542, 1360031421, -108388034, 1023860118, -1375387939, 1186850381, -1249028975, 90031217, 1876166148, -15380384, 620468249, -1746289194, -868007799, 2006899047, -1119688528, -2004121337, 945494503, -605108103, 1191869601, -384875908, -920746760, 0, -2088337399, 1223502642, -1401941730, 1316117100, -67170563, 1446544655, 517320253, 658058550, 1691946762, 564550760, -783000677, 976107044, -1318647284, 266819475, -761860428, -1634624741, 1338359936, -1574904735, 1766553434, 370807324, 179999714, -450191168, 1138762300, 488053522, 185403662, -1379431438, -1180125651, -928440812, -2061897385, 1275557295, -1143105042, -44007517, -1624899081, -1124765092, -985962940, 880737115, 1982415755, -590994485, 1761406390, 1676797112, -891538985, 277177154, 1076008723, 538035844, 2099530373, -130171950, 288553390, 1839278535, 1261411869, -214912292, -330136051, -790380169, 1813426987, -1715900247, -95906799, 577038663, -997393240, 440397984, -668172970, -275762398, -951170681, -1043253031, -22885748, 906744984, -813566554, 685669029, 646887386, -1530942145, -459458004, 227702864, -1681105046, 1648787028, -1038905866, -390539120, 1593260334, -173030526, -1098883681, 2090061929, -1456614033, -1290656305, 999926984, -1484974064, 1852021992, 2075868123, 158869197, -199730834, 28809964, -1466282109, 1701746150, 2129067946, 147831841, -420997649, -644094022, -835293366, -737566742, -696471511, -1347247055, 824393514, 815048134, -1067015627, 935087732, -1496677636, -1328508704, 366520115, 1251476721, -136647615, 240176511, 804688151, -1915335306, 1303441219, 1414376140, -553347356, -474623586, 461924940, -1205916479, 2136040774, 82468509, 1563790337, 1937016826, 776014843, 1511876531, 1389550482, 861278441, 323475053, -1939744870, 2047648055, -1911228327, -1992551445, -299390514, 902390199, -303751967, 1018251130, 1507840668, 1064563285, 2043548696, -1086863501, -355600557, 1537932639, 342834655, -2032450440, -2114736182, 1053059257, 741614648, 1598071746, 1925389590, 203809468, -1958134744, 1100287487, 1895934009, -558691320, -1662733096, -1866377628, 1636092795, 1890988757, 1952214088, 1113045200};

    /* JADX INFO: renamed from: a */
    private int f32238a;

    /* JADX INFO: renamed from: b */
    private int[][] f32239b = null;

    /* JADX INFO: renamed from: c */
    private boolean f32240c;

    /* JADX INFO: renamed from: d */
    private byte[] f32241d;

    public C8513a() {
        AbstractC8229g.m35275a(new C8313a(m36838h(), UserVerificationMethods.USER_VERIFY_HANDPRINT));
    }

    /* JADX INFO: renamed from: b */
    private static int m36828b(int i10) {
        return (((i10 & (-2139062144)) >>> 7) * 27) ^ ((2139062143 & i10) << 1);
    }

    /* JADX INFO: renamed from: c */
    private static int m36829c(int i10) {
        int i11 = (1061109567 & i10) << 2;
        int i12 = i10 & (-1061109568);
        int i13 = i12 ^ (i12 >>> 1);
        return (i13 >>> 5) ^ (i11 ^ (i13 >>> 2));
    }

    /* JADX INFO: renamed from: d */
    private int m36830d() {
        int[][] iArr = this.f32239b;
        return iArr == null ? UserVerificationMethods.USER_VERIFY_HANDPRINT : (iArr.length - 7) << 5;
    }

    /* JADX INFO: renamed from: e */
    private void m36831e(byte[] bArr, int i10, byte[] bArr2, int i11, int[][] iArr) {
        int iM39398e = AbstractC9176g.m39398e(bArr, i10);
        int iM39398e2 = AbstractC9176g.m39398e(bArr, i10 + 4);
        int iM39398e3 = AbstractC9176g.m39398e(bArr, i10 + 8);
        int iM39398e4 = AbstractC9176g.m39398e(bArr, i10 + 12);
        int i12 = this.f32238a;
        int[] iArr2 = iArr[i12];
        char c10 = 0;
        int i13 = iM39398e ^ iArr2[0];
        int i14 = 1;
        int i15 = iM39398e2 ^ iArr2[1];
        char c11 = 2;
        int i16 = iM39398e3 ^ iArr2[2];
        int i17 = i12 - 1;
        char c12 = 3;
        int iM36836m = iM39398e4 ^ iArr2[3];
        while (i17 > i14) {
            int[] iArr3 = f32237i;
            char c13 = c10;
            int i18 = i14;
            int iM36836m2 = (((iArr3[i13 & JfifUtil.MARKER_FIRST_BYTE] ^ m36836m(iArr3[(iM36836m >> 8) & JfifUtil.MARKER_FIRST_BYTE], 24)) ^ m36836m(iArr3[(i16 >> 16) & JfifUtil.MARKER_FIRST_BYTE], 16)) ^ m36836m(iArr3[(i15 >> 24) & JfifUtil.MARKER_FIRST_BYTE], 8)) ^ iArr[i17][c13];
            char c14 = c11;
            int iM36836m3 = (((iArr3[i15 & JfifUtil.MARKER_FIRST_BYTE] ^ m36836m(iArr3[(i13 >> 8) & JfifUtil.MARKER_FIRST_BYTE], 24)) ^ m36836m(iArr3[(iM36836m >> 16) & JfifUtil.MARKER_FIRST_BYTE], 16)) ^ m36836m(iArr3[(i16 >> 24) & JfifUtil.MARKER_FIRST_BYTE], 8)) ^ iArr[i17][i18];
            char c15 = c12;
            int iM36836m4 = (((iArr3[i16 & JfifUtil.MARKER_FIRST_BYTE] ^ m36836m(iArr3[(i15 >> 8) & JfifUtil.MARKER_FIRST_BYTE], 24)) ^ m36836m(iArr3[(i13 >> 16) & JfifUtil.MARKER_FIRST_BYTE], 16)) ^ m36836m(iArr3[(iM36836m >> 24) & JfifUtil.MARKER_FIRST_BYTE], 8)) ^ iArr[i17][c14];
            int iM36836m5 = ((iArr3[iM36836m & JfifUtil.MARKER_FIRST_BYTE] ^ m36836m(iArr3[(i16 >> 8) & JfifUtil.MARKER_FIRST_BYTE], 24)) ^ m36836m(iArr3[(i15 >> 16) & JfifUtil.MARKER_FIRST_BYTE], 16)) ^ m36836m(iArr3[(i13 >> 24) & JfifUtil.MARKER_FIRST_BYTE], 8);
            int i19 = i17 - 1;
            int i20 = iM36836m5 ^ iArr[i17][c15];
            int iM36836m6 = (((iArr3[iM36836m2 & JfifUtil.MARKER_FIRST_BYTE] ^ m36836m(iArr3[(i20 >> 8) & JfifUtil.MARKER_FIRST_BYTE], 24)) ^ m36836m(iArr3[(iM36836m4 >> 16) & JfifUtil.MARKER_FIRST_BYTE], 16)) ^ m36836m(iArr3[(iM36836m3 >> 24) & JfifUtil.MARKER_FIRST_BYTE], 8)) ^ iArr[i19][c13];
            int iM36836m7 = (((iArr3[iM36836m3 & JfifUtil.MARKER_FIRST_BYTE] ^ m36836m(iArr3[(iM36836m2 >> 8) & JfifUtil.MARKER_FIRST_BYTE], 24)) ^ m36836m(iArr3[(i20 >> 16) & JfifUtil.MARKER_FIRST_BYTE], 16)) ^ m36836m(iArr3[(iM36836m4 >> 24) & JfifUtil.MARKER_FIRST_BYTE], 8)) ^ iArr[i19][i18];
            int iM36836m8 = (((iArr3[iM36836m4 & JfifUtil.MARKER_FIRST_BYTE] ^ m36836m(iArr3[(iM36836m3 >> 8) & JfifUtil.MARKER_FIRST_BYTE], 24)) ^ m36836m(iArr3[(iM36836m2 >> 16) & JfifUtil.MARKER_FIRST_BYTE], 16)) ^ m36836m(iArr3[(i20 >> 24) & JfifUtil.MARKER_FIRST_BYTE], 8)) ^ iArr[i19][c14];
            i17 -= 2;
            iM36836m = (((iArr3[i20 & JfifUtil.MARKER_FIRST_BYTE] ^ m36836m(iArr3[(iM36836m4 >> 8) & JfifUtil.MARKER_FIRST_BYTE], 24)) ^ m36836m(iArr3[(iM36836m3 >> 16) & JfifUtil.MARKER_FIRST_BYTE], 16)) ^ m36836m(iArr3[(iM36836m2 >> 24) & JfifUtil.MARKER_FIRST_BYTE], 8)) ^ iArr[i19][c15];
            c10 = c13;
            i14 = i18;
            i13 = iM36836m6;
            i15 = iM36836m7;
            i16 = iM36836m8;
            c11 = c14;
            c12 = c15;
        }
        char c16 = c10;
        int i21 = i14;
        char c17 = c11;
        char c18 = c12;
        int[] iArr4 = f32237i;
        int iM36836m9 = (((iArr4[i13 & JfifUtil.MARKER_FIRST_BYTE] ^ m36836m(iArr4[(iM36836m >> 8) & JfifUtil.MARKER_FIRST_BYTE], 24)) ^ m36836m(iArr4[(i16 >> 16) & JfifUtil.MARKER_FIRST_BYTE], 16)) ^ m36836m(iArr4[(i15 >> 24) & JfifUtil.MARKER_FIRST_BYTE], 8)) ^ iArr[i17][c16];
        int iM36836m10 = (((iArr4[i15 & JfifUtil.MARKER_FIRST_BYTE] ^ m36836m(iArr4[(i13 >> 8) & JfifUtil.MARKER_FIRST_BYTE], 24)) ^ m36836m(iArr4[(iM36836m >> 16) & JfifUtil.MARKER_FIRST_BYTE], 16)) ^ m36836m(iArr4[(i16 >> 24) & JfifUtil.MARKER_FIRST_BYTE], 8)) ^ iArr[i17][i21];
        int iM36836m11 = (((iArr4[i16 & JfifUtil.MARKER_FIRST_BYTE] ^ m36836m(iArr4[(i15 >> 8) & JfifUtil.MARKER_FIRST_BYTE], 24)) ^ m36836m(iArr4[(i13 >> 16) & JfifUtil.MARKER_FIRST_BYTE], 16)) ^ m36836m(iArr4[(iM36836m >> 24) & JfifUtil.MARKER_FIRST_BYTE], 8)) ^ iArr[i17][c17];
        int iM36836m12 = (((iArr4[iM36836m & JfifUtil.MARKER_FIRST_BYTE] ^ m36836m(iArr4[(i16 >> 8) & JfifUtil.MARKER_FIRST_BYTE], 24)) ^ m36836m(iArr4[(i15 >> 16) & JfifUtil.MARKER_FIRST_BYTE], 16)) ^ m36836m(iArr4[(i13 >> 24) & JfifUtil.MARKER_FIRST_BYTE], 8)) ^ iArr[i17][c18];
        byte[] bArr3 = f32234f;
        int i22 = bArr3[iM36836m9 & JfifUtil.MARKER_FIRST_BYTE] & 255;
        byte[] bArr4 = this.f32241d;
        int i23 = ((i22 ^ ((bArr4[(iM36836m12 >> 8) & JfifUtil.MARKER_FIRST_BYTE] & 255) << 8)) ^ ((bArr4[(iM36836m11 >> 16) & JfifUtil.MARKER_FIRST_BYTE] & 255) << 16)) ^ (bArr3[(iM36836m10 >> 24) & JfifUtil.MARKER_FIRST_BYTE] << 24);
        int[] iArr5 = iArr[c16];
        int i24 = i23 ^ iArr5[c16];
        int i25 = ((((bArr4[iM36836m10 & JfifUtil.MARKER_FIRST_BYTE] & 255) ^ ((bArr4[(iM36836m9 >> 8) & JfifUtil.MARKER_FIRST_BYTE] & 255) << 8)) ^ ((bArr3[(iM36836m12 >> 16) & JfifUtil.MARKER_FIRST_BYTE] & 255) << 16)) ^ (bArr4[(iM36836m11 >> 24) & JfifUtil.MARKER_FIRST_BYTE] << 24)) ^ iArr5[i21];
        int i26 = ((((bArr4[iM36836m11 & JfifUtil.MARKER_FIRST_BYTE] & 255) ^ ((bArr3[(iM36836m10 >> 8) & JfifUtil.MARKER_FIRST_BYTE] & 255) << 8)) ^ ((bArr3[(iM36836m9 >> 16) & JfifUtil.MARKER_FIRST_BYTE] & 255) << 16)) ^ (bArr4[(iM36836m12 >> 24) & JfifUtil.MARKER_FIRST_BYTE] << 24)) ^ iArr5[c17];
        int i27 = ((bArr4[(iM36836m9 >> 24) & JfifUtil.MARKER_FIRST_BYTE] << 24) ^ (((bArr3[iM36836m12 & JfifUtil.MARKER_FIRST_BYTE] & 255) ^ ((bArr4[(iM36836m11 >> 8) & JfifUtil.MARKER_FIRST_BYTE] & 255) << 8)) ^ ((bArr4[(iM36836m10 >> 16) & JfifUtil.MARKER_FIRST_BYTE] & 255) << 16))) ^ iArr5[c18];
        AbstractC9176g.m39397d(i24, bArr2, i11);
        AbstractC9176g.m39397d(i25, bArr2, i11 + 4);
        AbstractC9176g.m39397d(i26, bArr2, i11 + 8);
        AbstractC9176g.m39397d(i27, bArr2, i11 + 12);
    }

    /* JADX INFO: renamed from: f */
    private void m36832f(byte[] bArr, int i10, byte[] bArr2, int i11, int[][] iArr) {
        int iM39398e = AbstractC9176g.m39398e(bArr, i10);
        int iM39398e2 = AbstractC9176g.m39398e(bArr, i10 + 4);
        int iM39398e3 = AbstractC9176g.m39398e(bArr, i10 + 8);
        int iM39398e4 = AbstractC9176g.m39398e(bArr, i10 + 12);
        char c10 = 0;
        int[] iArr2 = iArr[0];
        int i12 = iM39398e ^ iArr2[0];
        int i13 = 1;
        int i14 = iM39398e2 ^ iArr2[1];
        char c11 = 2;
        int i15 = iM39398e3 ^ iArr2[2];
        char c12 = 3;
        int iM36836m = iM39398e4 ^ iArr2[3];
        int i16 = 1;
        while (i16 < this.f32238a - i13) {
            int[] iArr3 = f32236h;
            char c13 = c10;
            int i17 = i13;
            int iM36836m2 = (((iArr3[i12 & JfifUtil.MARKER_FIRST_BYTE] ^ m36836m(iArr3[(i14 >> 8) & JfifUtil.MARKER_FIRST_BYTE], 24)) ^ m36836m(iArr3[(i15 >> 16) & JfifUtil.MARKER_FIRST_BYTE], 16)) ^ m36836m(iArr3[(iM36836m >> 24) & JfifUtil.MARKER_FIRST_BYTE], 8)) ^ iArr[i16][c13];
            char c14 = c11;
            int iM36836m3 = (((iArr3[i14 & JfifUtil.MARKER_FIRST_BYTE] ^ m36836m(iArr3[(i15 >> 8) & JfifUtil.MARKER_FIRST_BYTE], 24)) ^ m36836m(iArr3[(iM36836m >> 16) & JfifUtil.MARKER_FIRST_BYTE], 16)) ^ m36836m(iArr3[(i12 >> 24) & JfifUtil.MARKER_FIRST_BYTE], 8)) ^ iArr[i16][i17];
            char c15 = c12;
            int iM36836m4 = (((iArr3[i15 & JfifUtil.MARKER_FIRST_BYTE] ^ m36836m(iArr3[(iM36836m >> 8) & JfifUtil.MARKER_FIRST_BYTE], 24)) ^ m36836m(iArr3[(i12 >> 16) & JfifUtil.MARKER_FIRST_BYTE], 16)) ^ m36836m(iArr3[(i14 >> 24) & JfifUtil.MARKER_FIRST_BYTE], 8)) ^ iArr[i16][c14];
            int iM36836m5 = ((iArr3[iM36836m & JfifUtil.MARKER_FIRST_BYTE] ^ m36836m(iArr3[(i12 >> 8) & JfifUtil.MARKER_FIRST_BYTE], 24)) ^ m36836m(iArr3[(i14 >> 16) & JfifUtil.MARKER_FIRST_BYTE], 16)) ^ m36836m(iArr3[(i15 >> 24) & JfifUtil.MARKER_FIRST_BYTE], 8);
            int i18 = i16 + 1;
            int i19 = iM36836m5 ^ iArr[i16][c15];
            int iM36836m6 = (((iArr3[iM36836m2 & JfifUtil.MARKER_FIRST_BYTE] ^ m36836m(iArr3[(iM36836m3 >> 8) & JfifUtil.MARKER_FIRST_BYTE], 24)) ^ m36836m(iArr3[(iM36836m4 >> 16) & JfifUtil.MARKER_FIRST_BYTE], 16)) ^ m36836m(iArr3[(i19 >> 24) & JfifUtil.MARKER_FIRST_BYTE], 8)) ^ iArr[i18][c13];
            int iM36836m7 = (((iArr3[iM36836m3 & JfifUtil.MARKER_FIRST_BYTE] ^ m36836m(iArr3[(iM36836m4 >> 8) & JfifUtil.MARKER_FIRST_BYTE], 24)) ^ m36836m(iArr3[(i19 >> 16) & JfifUtil.MARKER_FIRST_BYTE], 16)) ^ m36836m(iArr3[(iM36836m2 >> 24) & JfifUtil.MARKER_FIRST_BYTE], 8)) ^ iArr[i18][i17];
            int iM36836m8 = (((iArr3[iM36836m4 & JfifUtil.MARKER_FIRST_BYTE] ^ m36836m(iArr3[(i19 >> 8) & JfifUtil.MARKER_FIRST_BYTE], 24)) ^ m36836m(iArr3[(iM36836m2 >> 16) & JfifUtil.MARKER_FIRST_BYTE], 16)) ^ m36836m(iArr3[(iM36836m3 >> 24) & JfifUtil.MARKER_FIRST_BYTE], 8)) ^ iArr[i18][c14];
            i16 += 2;
            iM36836m = (((iArr3[i19 & JfifUtil.MARKER_FIRST_BYTE] ^ m36836m(iArr3[(iM36836m2 >> 8) & JfifUtil.MARKER_FIRST_BYTE], 24)) ^ m36836m(iArr3[(iM36836m3 >> 16) & JfifUtil.MARKER_FIRST_BYTE], 16)) ^ m36836m(iArr3[(iM36836m4 >> 24) & JfifUtil.MARKER_FIRST_BYTE], 8)) ^ iArr[i18][c15];
            c10 = c13;
            i13 = i17;
            i12 = iM36836m6;
            i14 = iM36836m7;
            i15 = iM36836m8;
            c11 = c14;
            c12 = c15;
        }
        char c16 = c10;
        int i20 = i13;
        char c17 = c11;
        char c18 = c12;
        int[] iArr4 = f32236h;
        int iM36836m9 = (((iArr4[i12 & JfifUtil.MARKER_FIRST_BYTE] ^ m36836m(iArr4[(i14 >> 8) & JfifUtil.MARKER_FIRST_BYTE], 24)) ^ m36836m(iArr4[(i15 >> 16) & JfifUtil.MARKER_FIRST_BYTE], 16)) ^ m36836m(iArr4[(iM36836m >> 24) & JfifUtil.MARKER_FIRST_BYTE], 8)) ^ iArr[i16][c16];
        int iM36836m10 = (((iArr4[i14 & JfifUtil.MARKER_FIRST_BYTE] ^ m36836m(iArr4[(i15 >> 8) & JfifUtil.MARKER_FIRST_BYTE], 24)) ^ m36836m(iArr4[(iM36836m >> 16) & JfifUtil.MARKER_FIRST_BYTE], 16)) ^ m36836m(iArr4[(i12 >> 24) & JfifUtil.MARKER_FIRST_BYTE], 8)) ^ iArr[i16][i20];
        int iM36836m11 = (((iArr4[i15 & JfifUtil.MARKER_FIRST_BYTE] ^ m36836m(iArr4[(iM36836m >> 8) & JfifUtil.MARKER_FIRST_BYTE], 24)) ^ m36836m(iArr4[(i12 >> 16) & JfifUtil.MARKER_FIRST_BYTE], 16)) ^ m36836m(iArr4[(i14 >> 24) & JfifUtil.MARKER_FIRST_BYTE], 8)) ^ iArr[i16][c17];
        int iM36836m12 = (((iArr4[iM36836m & JfifUtil.MARKER_FIRST_BYTE] ^ m36836m(iArr4[(i12 >> 8) & JfifUtil.MARKER_FIRST_BYTE], 24)) ^ m36836m(iArr4[(i14 >> 16) & JfifUtil.MARKER_FIRST_BYTE], 16)) ^ m36836m(iArr4[(i15 >> 24) & JfifUtil.MARKER_FIRST_BYTE], 8)) ^ iArr[i16][c18];
        byte[] bArr3 = f32233e;
        int i21 = (bArr3[iM36836m9 & JfifUtil.MARKER_FIRST_BYTE] & 255) ^ ((bArr3[(iM36836m10 >> 8) & JfifUtil.MARKER_FIRST_BYTE] & 255) << 8);
        byte[] bArr4 = this.f32241d;
        int i22 = (i21 ^ ((bArr4[(iM36836m11 >> 16) & JfifUtil.MARKER_FIRST_BYTE] & 255) << 16)) ^ (bArr4[(iM36836m12 >> 24) & JfifUtil.MARKER_FIRST_BYTE] << 24);
        int[] iArr5 = iArr[i16 + 1];
        int i23 = i22 ^ iArr5[c16];
        int i24 = ((((bArr4[iM36836m10 & JfifUtil.MARKER_FIRST_BYTE] & 255) ^ ((bArr3[(iM36836m11 >> 8) & JfifUtil.MARKER_FIRST_BYTE] & 255) << 8)) ^ ((bArr3[(iM36836m12 >> 16) & JfifUtil.MARKER_FIRST_BYTE] & 255) << 16)) ^ (bArr4[(iM36836m9 >> 24) & JfifUtil.MARKER_FIRST_BYTE] << 24)) ^ iArr5[i20];
        int i25 = ((((bArr4[iM36836m11 & JfifUtil.MARKER_FIRST_BYTE] & 255) ^ ((bArr3[(iM36836m12 >> 8) & JfifUtil.MARKER_FIRST_BYTE] & 255) << 8)) ^ ((bArr3[(iM36836m9 >> 16) & JfifUtil.MARKER_FIRST_BYTE] & 255) << 16)) ^ (bArr3[(iM36836m10 >> 24) & JfifUtil.MARKER_FIRST_BYTE] << 24)) ^ iArr5[c17];
        int i26 = ((((bArr4[(iM36836m10 >> 16) & JfifUtil.MARKER_FIRST_BYTE] & 255) << 16) ^ ((bArr4[iM36836m12 & JfifUtil.MARKER_FIRST_BYTE] & 255) ^ ((bArr4[(iM36836m9 >> 8) & JfifUtil.MARKER_FIRST_BYTE] & 255) << 8))) ^ (bArr3[(iM36836m11 >> 24) & JfifUtil.MARKER_FIRST_BYTE] << 24)) ^ iArr5[c18];
        AbstractC9176g.m39397d(i23, bArr2, i11);
        AbstractC9176g.m39397d(i24, bArr2, i11 + 4);
        AbstractC9176g.m39397d(i25, bArr2, i11 + 8);
        AbstractC9176g.m39397d(i26, bArr2, i11 + 12);
    }

    /* JADX INFO: renamed from: g */
    private int[][] m36833g(byte[] bArr, boolean z10) {
        int i10;
        int length = bArr.length;
        if (length < 16 || length > 32 || (length & 7) != 0) {
            throw new IllegalArgumentException("Key length not 128/192/256 bits.");
        }
        int i11 = length >>> 2;
        this.f32238a = i11 + 6;
        int i12 = 1;
        int[][] iArr = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i11 + 7, 4);
        char c10 = 3;
        if (i11 == 4) {
            i10 = 1;
            int iM39398e = AbstractC9176g.m39398e(bArr, 0);
            iArr[0][0] = iM39398e;
            int iM39398e2 = AbstractC9176g.m39398e(bArr, 4);
            iArr[0][1] = iM39398e2;
            int iM39398e3 = AbstractC9176g.m39398e(bArr, 8);
            iArr[0][2] = iM39398e3;
            int iM39398e4 = AbstractC9176g.m39398e(bArr, 12);
            iArr[0][3] = iM39398e4;
            for (int i13 = 1; i13 <= 10; i13++) {
                iM39398e ^= m36837n(m36836m(iM39398e4, 8)) ^ f32235g[i13 - 1];
                int[] iArr2 = iArr[i13];
                iArr2[0] = iM39398e;
                iM39398e2 ^= iM39398e;
                iArr2[1] = iM39398e2;
                iM39398e3 ^= iM39398e2;
                iArr2[2] = iM39398e3;
                iM39398e4 ^= iM39398e3;
                iArr2[3] = iM39398e4;
            }
        } else if (i11 == 6) {
            i10 = 1;
            int iM39398e5 = AbstractC9176g.m39398e(bArr, 0);
            iArr[0][0] = iM39398e5;
            int iM39398e6 = AbstractC9176g.m39398e(bArr, 4);
            iArr[0][1] = iM39398e6;
            int iM39398e7 = AbstractC9176g.m39398e(bArr, 8);
            iArr[0][2] = iM39398e7;
            int iM39398e8 = AbstractC9176g.m39398e(bArr, 12);
            iArr[0][3] = iM39398e8;
            int iM39398e9 = AbstractC9176g.m39398e(bArr, 16);
            int iM39398e10 = AbstractC9176g.m39398e(bArr, 20);
            int i14 = 1;
            int i15 = 1;
            while (true) {
                int[] iArr3 = iArr[i14];
                iArr3[0] = iM39398e9;
                iArr3[1] = iM39398e10;
                int iM36837n = iM39398e5 ^ (m36837n(m36836m(iM39398e10, 8)) ^ i15);
                int[] iArr4 = iArr[i14];
                iArr4[2] = iM36837n;
                int i16 = iM39398e6 ^ iM36837n;
                iArr4[3] = i16;
                int i17 = iM39398e7 ^ i16;
                int[] iArr5 = iArr[i14 + 1];
                iArr5[0] = i17;
                int i18 = iM39398e8 ^ i17;
                iArr5[1] = i18;
                int i19 = iM39398e9 ^ i18;
                iArr5[2] = i19;
                int i20 = iM39398e10 ^ i19;
                iArr5[3] = i20;
                int iM36837n2 = m36837n(m36836m(i20, 8)) ^ (i15 << 1);
                i15 <<= 2;
                iM39398e5 = iM36837n ^ iM36837n2;
                int[] iArr6 = iArr[i14 + 2];
                iArr6[0] = iM39398e5;
                iM39398e6 = i16 ^ iM39398e5;
                iArr6[1] = iM39398e6;
                iM39398e7 = i17 ^ iM39398e6;
                iArr6[2] = iM39398e7;
                iM39398e8 = i18 ^ iM39398e7;
                iArr6[3] = iM39398e8;
                i14 += 3;
                if (i14 >= 13) {
                    break;
                }
                iM39398e9 = i19 ^ iM39398e8;
                iM39398e10 = i20 ^ iM39398e9;
            }
        } else {
            if (i11 != 8) {
                throw new IllegalStateException("Should never get here");
            }
            int iM39398e11 = AbstractC9176g.m39398e(bArr, 0);
            iArr[0][0] = iM39398e11;
            int iM39398e12 = AbstractC9176g.m39398e(bArr, 4);
            iArr[0][1] = iM39398e12;
            int iM39398e13 = AbstractC9176g.m39398e(bArr, 8);
            iArr[0][2] = iM39398e13;
            int iM39398e14 = AbstractC9176g.m39398e(bArr, 12);
            iArr[0][3] = iM39398e14;
            int iM39398e15 = AbstractC9176g.m39398e(bArr, 16);
            iArr[1][0] = iM39398e15;
            int iM39398e16 = AbstractC9176g.m39398e(bArr, 20);
            iArr[1][1] = iM39398e16;
            int iM39398e17 = AbstractC9176g.m39398e(bArr, 24);
            iArr[1][2] = iM39398e17;
            int iM39398e18 = AbstractC9176g.m39398e(bArr, 28);
            iArr[1][3] = iM39398e18;
            int i21 = 1;
            int i22 = 2;
            while (true) {
                int iM36837n3 = m36837n(m36836m(iM39398e18, 8)) ^ i21;
                i21 <<= i12;
                iM39398e11 ^= iM36837n3;
                int[] iArr7 = iArr[i22];
                iArr7[0] = iM39398e11;
                iM39398e12 ^= iM39398e11;
                iArr7[i12] = iM39398e12;
                iM39398e13 ^= iM39398e12;
                iArr7[2] = iM39398e13;
                iM39398e14 ^= iM39398e13;
                iArr7[c10] = iM39398e14;
                i10 = i12;
                int i23 = i22 + 1;
                char c11 = c10;
                if (i23 >= 15) {
                    break;
                }
                iM39398e15 ^= m36837n(iM39398e14);
                int[] iArr8 = iArr[i23];
                iArr8[0] = iM39398e15;
                iM39398e16 ^= iM39398e15;
                iArr8[i10] = iM39398e16;
                iM39398e17 ^= iM39398e16;
                iArr8[2] = iM39398e17;
                iM39398e18 ^= iM39398e17;
                iArr8[c11] = iM39398e18;
                i22 += 2;
                i12 = i10;
                c10 = c11;
            }
        }
        if (!z10) {
            for (int i24 = i10; i24 < this.f32238a; i24++) {
                for (int i25 = 0; i25 < 4; i25++) {
                    int[] iArr9 = iArr[i24];
                    iArr9[i25] = m36834j(iArr9[i25]);
                }
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: j */
    private static int m36834j(int i10) {
        int iM36836m = m36836m(i10, 8) ^ i10;
        int iM36828b = i10 ^ m36828b(iM36836m);
        int iM36829c = iM36836m ^ m36829c(iM36828b);
        return iM36828b ^ (iM36829c ^ m36836m(iM36829c, 16));
    }

    /* JADX INFO: renamed from: k */
    public static InterfaceC8233k m36835k() {
        return new C8513a();
    }

    /* JADX INFO: renamed from: m */
    private static int m36836m(int i10, int i11) {
        return (i10 << (-i11)) | (i10 >>> i11);
    }

    /* JADX INFO: renamed from: n */
    private static int m36837n(int i10) {
        byte[] bArr = f32233e;
        return (bArr[(i10 >> 24) & JfifUtil.MARKER_FIRST_BYTE] << 24) | (bArr[i10 & JfifUtil.MARKER_FIRST_BYTE] & 255) | ((bArr[(i10 >> 8) & JfifUtil.MARKER_FIRST_BYTE] & 255) << 8) | ((bArr[(i10 >> 16) & JfifUtil.MARKER_FIRST_BYTE] & 255) << 16);
    }

    @Override // la.InterfaceC8223a
    /* JADX INFO: renamed from: a */
    public int mo35272a() {
        return 16;
    }

    /* JADX INFO: renamed from: h */
    public String m36838h() {
        return "AES";
    }

    /* JADX INFO: renamed from: i */
    public void m36839i(boolean z10, InterfaceC8224b interfaceC8224b) {
        if (!(interfaceC8224b instanceof C8839f)) {
            throw new IllegalArgumentException("invalid parameter passed to AES init - " + interfaceC8224b.getClass().getName());
        }
        this.f32239b = m36833g(((C8839f) interfaceC8224b).m37756a(), z10);
        this.f32240c = z10;
        if (z10) {
            this.f32241d = AbstractC9170a.m39372f(f32233e);
        } else {
            this.f32241d = AbstractC9170a.m39372f(f32234f);
        }
        AbstractC8229g.m35275a(new C8313a(m36838h(), m36830d(), interfaceC8224b, AbstractC8514b.m36841a(z10)));
    }

    /* JADX INFO: renamed from: l */
    public int m36840l(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[][] iArr = this.f32239b;
        if (iArr == null) {
            throw new IllegalStateException("AES engine not initialised");
        }
        if (i10 > bArr.length - 16) {
            throw new C8230h("input buffer too short");
        }
        if (i11 > bArr2.length - 16) {
            throw new C8234l("output buffer too short");
        }
        if (this.f32240c) {
            m36832f(bArr, i10, bArr2, i11, iArr);
        } else {
            m36831e(bArr, i10, bArr2, i11, iArr);
        }
        return 16;
    }
}
