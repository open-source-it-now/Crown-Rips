package p042D5;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: renamed from: D5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0443a {

    /* JADX INFO: renamed from: a */
    private static final TimeZone f1528a = TimeZone.getTimeZone("UTC");

    /* JADX INFO: renamed from: a */
    private static boolean m1707a(String str, int i10, char c10) {
        return i10 < str.length() && str.charAt(i10) == c10;
    }

    /* JADX INFO: renamed from: b */
    private static int m1708b(String str, int i10) {
        while (i10 < str.length()) {
            char cCharAt = str.charAt(i10);
            if (cCharAt < '0' || cCharAt > '9') {
                return i10;
            }
            i10++;
        }
        return str.length();
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00d8 A[Catch: IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x004a, TryCatch #0 {IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x004a, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0036, B:13:0x003c, B:19:0x0054, B:21:0x0064, B:22:0x0066, B:24:0x0072, B:25:0x0075, B:27:0x007b, B:31:0x0085, B:36:0x0095, B:38:0x009d, B:49:0x00d2, B:51:0x00d8, B:53:0x00de, B:77:0x018b, B:57:0x00e8, B:58:0x0103, B:59:0x0104, B:63:0x0120, B:65:0x012d, B:68:0x0136, B:70:0x0155, B:73:0x0164, B:74:0x0186, B:76:0x0189, B:62:0x010f, B:79:0x01bc, B:80:0x01c3, B:42:0x00b5, B:43:0x00b8), top: B:91:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00de A[Catch: IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x004a, TryCatch #0 {IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x004a, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0036, B:13:0x003c, B:19:0x0054, B:21:0x0064, B:22:0x0066, B:24:0x0072, B:25:0x0075, B:27:0x007b, B:31:0x0085, B:36:0x0095, B:38:0x009d, B:49:0x00d2, B:51:0x00d8, B:53:0x00de, B:77:0x018b, B:57:0x00e8, B:58:0x0103, B:59:0x0104, B:63:0x0120, B:65:0x012d, B:68:0x0136, B:70:0x0155, B:73:0x0164, B:74:0x0186, B:76:0x0189, B:62:0x010f, B:79:0x01bc, B:80:0x01c3, B:42:0x00b5, B:43:0x00b8), top: B:91:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:61:0x010e  */
    /* JADX WARN: Code duplicated, block: B:62:0x010f A[Catch: IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x004a, TryCatch #0 {IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x004a, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0036, B:13:0x003c, B:19:0x0054, B:21:0x0064, B:22:0x0066, B:24:0x0072, B:25:0x0075, B:27:0x007b, B:31:0x0085, B:36:0x0095, B:38:0x009d, B:49:0x00d2, B:51:0x00d8, B:53:0x00de, B:77:0x018b, B:57:0x00e8, B:58:0x0103, B:59:0x0104, B:63:0x0120, B:65:0x012d, B:68:0x0136, B:70:0x0155, B:73:0x0164, B:74:0x0186, B:76:0x0189, B:62:0x010f, B:79:0x01bc, B:80:0x01c3, B:42:0x00b5, B:43:0x00b8), top: B:91:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0189 A[Catch: IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x004a, TryCatch #0 {IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x004a, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0036, B:13:0x003c, B:19:0x0054, B:21:0x0064, B:22:0x0066, B:24:0x0072, B:25:0x0075, B:27:0x007b, B:31:0x0085, B:36:0x0095, B:38:0x009d, B:49:0x00d2, B:51:0x00d8, B:53:0x00de, B:77:0x018b, B:57:0x00e8, B:58:0x0103, B:59:0x0104, B:63:0x0120, B:65:0x012d, B:68:0x0136, B:70:0x0155, B:73:0x0164, B:74:0x0186, B:76:0x0189, B:62:0x010f, B:79:0x01bc, B:80:0x01c3, B:42:0x00b5, B:43:0x00b8), top: B:91:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01bc A[Catch: IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x004a, TryCatch #0 {IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x004a, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0036, B:13:0x003c, B:19:0x0054, B:21:0x0064, B:22:0x0066, B:24:0x0072, B:25:0x0075, B:27:0x007b, B:31:0x0085, B:36:0x0095, B:38:0x009d, B:49:0x00d2, B:51:0x00d8, B:53:0x00de, B:77:0x018b, B:57:0x00e8, B:58:0x0103, B:59:0x0104, B:63:0x0120, B:65:0x012d, B:68:0x0136, B:70:0x0155, B:73:0x0164, B:74:0x0186, B:76:0x0189, B:62:0x010f, B:79:0x01bc, B:80:0x01c3, B:42:0x00b5, B:43:0x00b8), top: B:91:0x0004 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x010f, please report this as an issue */
    /* JADX INFO: renamed from: c */
    public static Date m1709c(String str, ParsePosition parsePosition) throws ParseException {
        String str2;
        int i10;
        int i11;
        int i12;
        int iM1710d;
        char cCharAt;
        String strSubstring;
        int length;
        TimeZone timeZone;
        char cCharAt2;
        try {
            int index = parsePosition.getIndex();
            int i13 = index + 4;
            int iM1710d2 = m1710d(str, index, i13);
            if (m1707a(str, i13, '-')) {
                i13 = index + 5;
            }
            int i14 = i13 + 2;
            int iM1710d3 = m1710d(str, i13, i14);
            if (m1707a(str, i14, '-')) {
                i14 = i13 + 3;
            }
            int i15 = i14 + 2;
            int iM1710d4 = m1710d(str, i14, i15);
            boolean zM1707a = m1707a(str, i15, 'T');
            if (!zM1707a && str.length() <= i15) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(iM1710d2, iM1710d3 - 1, iM1710d4);
                parsePosition.setIndex(i15);
                return gregorianCalendar.getTime();
            }
            if (zM1707a) {
                int i16 = i14 + 5;
                int iM1710d5 = m1710d(str, i14 + 3, i16);
                if (m1707a(str, i16, ':')) {
                    i16 = i14 + 6;
                }
                int i17 = i16 + 2;
                int iM1710d6 = m1710d(str, i16, i17);
                if (m1707a(str, i17, ':')) {
                    i17 = i16 + 3;
                }
                if (str.length() <= i17 || (cCharAt2 = str.charAt(i17)) == 'Z' || cCharAt2 == '+' || cCharAt2 == '-') {
                    i15 = i17;
                    i10 = iM1710d5;
                    i11 = iM1710d6;
                } else {
                    int i18 = i17 + 2;
                    iM1710d = m1710d(str, i17, i18);
                    if (iM1710d > 59 && iM1710d < 63) {
                        iM1710d = 59;
                    }
                    if (m1707a(str, i18, '.')) {
                        int i19 = i17 + 3;
                        int iM1708b = m1708b(str, i17 + 4);
                        int iMin = Math.min(iM1708b, i17 + 6);
                        int iM1710d7 = m1710d(str, i19, iMin);
                        int i20 = iMin - i19;
                        if (i20 == 1) {
                            iM1710d7 *= 100;
                        } else if (i20 == 2) {
                            iM1710d7 *= 10;
                        }
                        i10 = iM1710d5;
                        i15 = iM1708b;
                        i11 = iM1710d6;
                        i12 = iM1710d7;
                    } else {
                        i10 = iM1710d5;
                        i15 = i18;
                        i11 = iM1710d6;
                        i12 = 0;
                    }
                }
                if (str.length() > i15) {
                    throw new IllegalArgumentException("No time zone indicator");
                }
                cCharAt = str.charAt(i15);
                if (cCharAt == 'Z') {
                    timeZone = f1528a;
                    length = i15 + 1;
                } else {
                    if (cCharAt != '+' && cCharAt != '-') {
                        throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt + "'");
                    }
                    strSubstring = str.substring(i15);
                    if (strSubstring.length() >= 5) {
                        strSubstring = strSubstring + "00";
                    }
                    length = i15 + strSubstring.length();
                    if (!"+0000".equals(strSubstring) || "+00:00".equals(strSubstring)) {
                        timeZone = f1528a;
                    } else {
                        String str3 = "GMT" + strSubstring;
                        TimeZone timeZone2 = TimeZone.getTimeZone(str3);
                        String id = timeZone2.getID();
                        if (!id.equals(str3) && !id.replace(":", "").equals(str3)) {
                            throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + str3 + " given, resolves to " + timeZone2.getID());
                        }
                        timeZone = timeZone2;
                    }
                }
                GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
                gregorianCalendar2.setLenient(false);
                gregorianCalendar2.set(1, iM1710d2);
                gregorianCalendar2.set(2, iM1710d3 - 1);
                gregorianCalendar2.set(5, iM1710d4);
                gregorianCalendar2.set(11, i10);
                gregorianCalendar2.set(12, i11);
                gregorianCalendar2.set(13, iM1710d);
                gregorianCalendar2.set(14, i12);
                parsePosition.setIndex(length);
                return gregorianCalendar2.getTime();
            }
            i10 = 0;
            i11 = 0;
            i12 = 0;
            iM1710d = 0;
            if (str.length() > i15) {
                throw new IllegalArgumentException("No time zone indicator");
            }
            cCharAt = str.charAt(i15);
            if (cCharAt == 'Z') {
                timeZone = f1528a;
                length = i15 + 1;
            } else {
                if (cCharAt != '+') {
                    throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt + "'");
                }
                strSubstring = str.substring(i15);
                if (strSubstring.length() >= 5) {
                    strSubstring = strSubstring + "00";
                }
                length = i15 + strSubstring.length();
                if ("+0000".equals(strSubstring)) {
                    timeZone = f1528a;
                } else {
                    timeZone = f1528a;
                }
            }
            GregorianCalendar gregorianCalendar3 = new GregorianCalendar(timeZone);
            gregorianCalendar3.setLenient(false);
            gregorianCalendar3.set(1, iM1710d2);
            gregorianCalendar3.set(2, iM1710d3 - 1);
            gregorianCalendar3.set(5, iM1710d4);
            gregorianCalendar3.set(11, i10);
            gregorianCalendar3.set(12, i11);
            gregorianCalendar3.set(13, iM1710d);
            gregorianCalendar3.set(14, i12);
            parsePosition.setIndex(length);
            return gregorianCalendar3.getTime();
        } catch (IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException e10) {
            if (str == null) {
                str2 = null;
            } else {
                str2 = '\"' + str + '\"';
            }
            String message = e10.getMessage();
            if (message == null || message.isEmpty()) {
                message = "(" + e10.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException.initCause(e10);
            throw parseException;
        }
    }

    /* JADX INFO: renamed from: d */
    private static int m1710d(String str, int i10, int i11) {
        int i12;
        int i13;
        if (i10 < 0 || i11 > str.length() || i10 > i11) {
            throw new NumberFormatException(str);
        }
        if (i10 < i11) {
            i13 = i10 + 1;
            int iDigit = Character.digit(str.charAt(i10), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i10, i11));
            }
            i12 = -iDigit;
        } else {
            i12 = 0;
            i13 = i10;
        }
        while (i13 < i11) {
            int i14 = i13 + 1;
            int iDigit2 = Character.digit(str.charAt(i13), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i10, i11));
            }
            i12 = (i12 * 10) - iDigit2;
            i13 = i14;
        }
        return -i12;
    }
}
