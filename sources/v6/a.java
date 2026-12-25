package v6;

import java.util.TimeZone;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final TimeZone f9094a = TimeZone.getTimeZone("UTC");

    public static boolean a(String str, int i10, char c10) {
        if (i10 < str.length() && str.charAt(i10) == c10) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00f4 A[Catch: IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x00bc, TRY_LEAVE, TryCatch #0 {IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x00bc, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0037, B:13:0x003d, B:18:0x0055, B:20:0x0065, B:21:0x0067, B:23:0x0073, B:24:0x0076, B:26:0x007c, B:30:0x0086, B:35:0x0096, B:37:0x009e, B:38:0x00a2, B:40:0x00a8, B:44:0x00b5, B:48:0x00c3, B:53:0x00ee, B:55:0x00f4, B:59:0x01a6, B:59:0x01a6, B:59:0x01a6, B:64:0x0106, B:64:0x0106, B:64:0x0106, B:65:0x0121, B:65:0x0121, B:65:0x0121, B:66:0x0122, B:66:0x0122, B:66:0x0122, B:69:0x013f, B:69:0x013f, B:69:0x013f, B:71:0x014c, B:71:0x014c, B:71:0x014c, B:74:0x0155, B:74:0x0155, B:74:0x0155, B:76:0x0174, B:76:0x0174, B:76:0x0174, B:79:0x0183, B:79:0x0183, B:79:0x0183, B:80:0x01a5, B:80:0x01a5, B:80:0x01a5, B:81:0x012e, B:81:0x012e, B:81:0x012e, B:82:0x01d7, B:82:0x01d7, B:82:0x01d7, B:83:0x01de, B:83:0x01de, B:83:0x01de, B:84:0x00d3, B:85:0x00d6, B:88:0x00bf), top: B:2:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01d7 A[Catch: IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x00bc, IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x00bc, IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x00bc, TryCatch #0 {IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x00bc, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0037, B:13:0x003d, B:18:0x0055, B:20:0x0065, B:21:0x0067, B:23:0x0073, B:24:0x0076, B:26:0x007c, B:30:0x0086, B:35:0x0096, B:37:0x009e, B:38:0x00a2, B:40:0x00a8, B:44:0x00b5, B:48:0x00c3, B:53:0x00ee, B:55:0x00f4, B:59:0x01a6, B:59:0x01a6, B:59:0x01a6, B:64:0x0106, B:64:0x0106, B:64:0x0106, B:65:0x0121, B:65:0x0121, B:65:0x0121, B:66:0x0122, B:66:0x0122, B:66:0x0122, B:69:0x013f, B:69:0x013f, B:69:0x013f, B:71:0x014c, B:71:0x014c, B:71:0x014c, B:74:0x0155, B:74:0x0155, B:74:0x0155, B:76:0x0174, B:76:0x0174, B:76:0x0174, B:79:0x0183, B:79:0x0183, B:79:0x0183, B:80:0x01a5, B:80:0x01a5, B:80:0x01a5, B:81:0x012e, B:81:0x012e, B:81:0x012e, B:82:0x01d7, B:82:0x01d7, B:82:0x01d7, B:83:0x01de, B:83:0x01de, B:83:0x01de, B:84:0x00d3, B:85:0x00d6, B:88:0x00bf), top: B:2:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Date b(java.lang.String r17, java.text.ParsePosition r18) {
        /*
            Method dump skipped, instructions count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v6.a.b(java.lang.String, java.text.ParsePosition):java.util.Date");
    }

    public static int c(int i10, int i11, String str) {
        int i12;
        int i13;
        if (i10 >= 0 && i11 <= str.length() && i10 <= i11) {
            if (i10 < i11) {
                i13 = i10 + 1;
                int digit = Character.digit(str.charAt(i10), 10);
                if (digit >= 0) {
                    i12 = -digit;
                } else {
                    throw new NumberFormatException("Invalid number: " + str.substring(i10, i11));
                }
            } else {
                i12 = 0;
                i13 = i10;
            }
            while (i13 < i11) {
                int i14 = i13 + 1;
                int digit2 = Character.digit(str.charAt(i13), 10);
                if (digit2 >= 0) {
                    i12 = (i12 * 10) - digit2;
                    i13 = i14;
                } else {
                    throw new NumberFormatException("Invalid number: " + str.substring(i10, i11));
                }
            }
            return -i12;
        }
        throw new NumberFormatException(str);
    }
}
