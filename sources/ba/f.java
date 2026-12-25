package ba;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final ha.i f1095a;

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f1096b;

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f1097c;

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f1098d;

    static {
        ha.i iVar = ha.i.S;
        f1095a = e0.g.g("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        f1096b = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        f1097c = new String[64];
        String[] strArr = new String[256];
        for (int i10 = 0; i10 < 256; i10++) {
            String binaryString = Integer.toBinaryString(i10);
            s8.j.e("toBinaryString(it)", binaryString);
            strArr[i10] = a9.u.O(v9.b.h("%8s", binaryString), ' ', '0');
        }
        f1098d = strArr;
        String[] strArr2 = f1097c;
        strArr2[0] = BuildConfig.FLAVOR;
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i11 = iArr[0];
        strArr2[i11 | 8] = a1.a.p(new StringBuilder(), strArr2[i11], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i12 = 0; i12 < 3; i12++) {
            int i13 = iArr2[i12];
            int i14 = iArr[0];
            String[] strArr3 = f1097c;
            int i15 = i14 | i13;
            strArr3[i15] = strArr3[i14] + '|' + strArr3[i13];
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strArr3[i14]);
            sb2.append('|');
            strArr3[i15 | 8] = a1.a.p(sb2, strArr3[i13], "|PADDED");
        }
        int length = f1097c.length;
        for (int i16 = 0; i16 < length; i16++) {
            String[] strArr4 = f1097c;
            if (strArr4[i16] == null) {
                strArr4[i16] = f1098d[i16];
            }
        }
    }

    public static String a(boolean z3, int i10, int i11, int i12, int i13) {
        String h6;
        String str;
        String str2;
        String str3;
        String[] strArr = f1096b;
        if (i12 < strArr.length) {
            h6 = strArr[i12];
        } else {
            h6 = v9.b.h("0x%02x", Integer.valueOf(i12));
        }
        if (i13 == 0) {
            str = BuildConfig.FLAVOR;
        } else {
            String[] strArr2 = f1098d;
            if (i12 != 2 && i12 != 3) {
                if (i12 != 4 && i12 != 6) {
                    if (i12 != 7 && i12 != 8) {
                        String[] strArr3 = f1097c;
                        if (i13 < strArr3.length) {
                            str2 = strArr3[i13];
                            s8.j.c(str2);
                        } else {
                            str2 = strArr2[i13];
                        }
                        if (i12 == 5 && (i13 & 4) != 0) {
                            str = a9.u.P(str2, "HEADERS", "PUSH_PROMISE");
                        } else if (i12 == 0 && (i13 & 32) != 0) {
                            str = a9.u.P(str2, "PRIORITY", "COMPRESSED");
                        } else {
                            str = str2;
                        }
                    }
                } else if (i13 == 1) {
                    str = "ACK";
                } else {
                    str = strArr2[i13];
                }
            }
            str = strArr2[i13];
        }
        if (z3) {
            str3 = "<<";
        } else {
            str3 = ">>";
        }
        return v9.b.h("%s 0x%08x %5d %-13s %s", str3, Integer.valueOf(i10), Integer.valueOf(i11), h6, str);
    }
}
