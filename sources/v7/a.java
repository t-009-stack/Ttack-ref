package v7;

import a8.p0;
import e7.h;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final char[] f9095a = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ $%*+-./:".toCharArray();

    public static void a(p0 p0Var, StringBuilder sb2, int i10, boolean z3) {
        while (i10 > 1) {
            if (p0Var.b() >= 11) {
                int c10 = p0Var.c(11);
                sb2.append(f(c10 / 45));
                sb2.append(f(c10 % 45));
                i10 -= 2;
            } else {
                throw a7.f.a();
            }
        }
        if (i10 == 1) {
            if (p0Var.b() >= 6) {
                sb2.append(f(p0Var.c(6)));
            } else {
                throw a7.f.a();
            }
        }
        if (z3) {
            for (int length = sb2.length(); length < sb2.length(); length++) {
                if (sb2.charAt(length) == '%') {
                    if (length < sb2.length() - 1) {
                        int i11 = length + 1;
                        if (sb2.charAt(i11) == '%') {
                            sb2.deleteCharAt(i11);
                        }
                    }
                    sb2.setCharAt(length, (char) 29);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(a8.p0 r23, java.lang.StringBuilder r24, int r25, e7.c r26, java.util.ArrayList r27, java.util.Map r28) {
        /*
            Method dump skipped, instructions count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v7.a.b(a8.p0, java.lang.StringBuilder, int, e7.c, java.util.ArrayList, java.util.Map):void");
    }

    public static void c(p0 p0Var, StringBuilder sb2, int i10) {
        int i11;
        if (h.f3102c != null) {
            if (i10 * 13 <= p0Var.b()) {
                byte[] bArr = new byte[i10 * 2];
                int i12 = 0;
                while (i10 > 0) {
                    int c10 = p0Var.c(13);
                    int i13 = (c10 % 96) | ((c10 / 96) << 8);
                    if (i13 < 2560) {
                        i11 = 41377;
                    } else {
                        i11 = 42657;
                    }
                    int i14 = i13 + i11;
                    bArr[i12] = (byte) ((i14 >> 8) & 255);
                    bArr[i12 + 1] = (byte) (i14 & 255);
                    i12 += 2;
                    i10--;
                }
                sb2.append(new String(bArr, h.f3102c));
                return;
            }
            throw a7.f.a();
        }
        throw a7.f.a();
    }

    public static void d(p0 p0Var, StringBuilder sb2, int i10) {
        int i11;
        if (h.f3101b != null) {
            if (i10 * 13 <= p0Var.b()) {
                byte[] bArr = new byte[i10 * 2];
                int i12 = 0;
                while (i10 > 0) {
                    int c10 = p0Var.c(13);
                    int i13 = (c10 % 192) | ((c10 / 192) << 8);
                    if (i13 < 7936) {
                        i11 = 33088;
                    } else {
                        i11 = 49472;
                    }
                    int i14 = i13 + i11;
                    bArr[i12] = (byte) (i14 >> 8);
                    bArr[i12 + 1] = (byte) i14;
                    i12 += 2;
                    i10--;
                }
                sb2.append(new String(bArr, h.f3101b));
                return;
            }
            throw a7.f.a();
        }
        throw a7.f.a();
    }

    public static void e(p0 p0Var, StringBuilder sb2, int i10) {
        while (i10 >= 3) {
            if (p0Var.b() >= 10) {
                int c10 = p0Var.c(10);
                if (c10 < 1000) {
                    sb2.append(f(c10 / 100));
                    sb2.append(f((c10 / 10) % 10));
                    sb2.append(f(c10 % 10));
                    i10 -= 3;
                } else {
                    throw a7.f.a();
                }
            } else {
                throw a7.f.a();
            }
        }
        if (i10 == 2) {
            if (p0Var.b() >= 7) {
                int c11 = p0Var.c(7);
                if (c11 < 100) {
                    sb2.append(f(c11 / 10));
                    sb2.append(f(c11 % 10));
                    return;
                }
                throw a7.f.a();
            }
            throw a7.f.a();
        }
        if (i10 == 1) {
            if (p0Var.b() >= 4) {
                int c12 = p0Var.c(4);
                if (c12 < 10) {
                    sb2.append(f(c12));
                    return;
                }
                throw a7.f.a();
            }
            throw a7.f.a();
        }
    }

    public static char f(int i10) {
        char[] cArr = f9095a;
        if (i10 < cArr.length) {
            return cArr[i10];
        }
        throw a7.f.a();
    }
}
