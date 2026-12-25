package q9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q1 implements m9.a {

    /* renamed from: a, reason: collision with root package name */
    public static final q1 f7780a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final w0 f7781b = new w0("kotlin.uuid.Uuid", o9.c.f7117p);

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        c9.a aVar = (c9.a) obj;
        s8.j.f("value", aVar);
        oVar.u(aVar.toString());
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        String concat;
        String u10 = bVar.u();
        s8.j.f("uuidString", u10);
        int length = u10.length();
        int i10 = 0;
        if (length != 32) {
            if (length != 36) {
                StringBuilder sb2 = new StringBuilder("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"");
                if (u10.length() <= 64) {
                    concat = u10;
                } else {
                    String substring = u10.substring(0, 64);
                    s8.j.e("substring(...)", substring);
                    concat = substring.concat("...");
                }
                sb2.append(concat);
                sb2.append("\" of length ");
                sb2.append(u10.length());
                throw new IllegalArgumentException(sb2.toString());
            }
            long j7 = 0;
            while (i10 < 8) {
                long j9 = j7 << 4;
                char charAt = u10.charAt(i10);
                if ((charAt >>> '\b') == 0) {
                    long j10 = a9.e.f269b[charAt];
                    if (j10 >= 0) {
                        j7 = j9 | j10;
                        i10++;
                    }
                }
                d8.h0.J(i10, u10, "a hexadecimal digit");
                throw null;
            }
            if (u10.charAt(8) == '-') {
                long j11 = 0;
                for (int i11 = 9; i11 < 13; i11++) {
                    long j12 = j11 << 4;
                    char charAt2 = u10.charAt(i11);
                    if ((charAt2 >>> '\b') == 0) {
                        long j13 = a9.e.f269b[charAt2];
                        if (j13 >= 0) {
                            j11 = j12 | j13;
                        }
                    }
                    d8.h0.J(i11, u10, "a hexadecimal digit");
                    throw null;
                }
                if (u10.charAt(13) == '-') {
                    long j14 = 0;
                    for (int i12 = 14; i12 < 18; i12++) {
                        long j15 = j14 << 4;
                        char charAt3 = u10.charAt(i12);
                        if ((charAt3 >>> '\b') == 0) {
                            long j16 = a9.e.f269b[charAt3];
                            if (j16 >= 0) {
                                j14 = j15 | j16;
                            }
                        }
                        d8.h0.J(i12, u10, "a hexadecimal digit");
                        throw null;
                    }
                    if (u10.charAt(18) == '-') {
                        long j17 = 0;
                        for (int i13 = 19; i13 < 23; i13++) {
                            long j18 = j17 << 4;
                            char charAt4 = u10.charAt(i13);
                            if ((charAt4 >>> '\b') == 0) {
                                long j19 = a9.e.f269b[charAt4];
                                if (j19 >= 0) {
                                    j17 = j18 | j19;
                                }
                            }
                            d8.h0.J(i13, u10, "a hexadecimal digit");
                            throw null;
                        }
                        if (u10.charAt(23) == '-') {
                            long j20 = 0;
                            for (int i14 = 24; i14 < 36; i14++) {
                                long j21 = j20 << 4;
                                char charAt5 = u10.charAt(i14);
                                if ((charAt5 >>> '\b') == 0) {
                                    long j22 = a9.e.f269b[charAt5];
                                    if (j22 >= 0) {
                                        j20 = j21 | j22;
                                    }
                                }
                                d8.h0.J(i14, u10, "a hexadecimal digit");
                                throw null;
                            }
                            long j23 = (j7 << 32) | (j11 << 16) | j14;
                            long j24 = (j17 << 48) | j20;
                            if (j23 != 0 || j24 != 0) {
                                return new c9.a(j23, j24);
                            }
                        } else {
                            d8.h0.J(23, u10, "'-' (hyphen)");
                            throw null;
                        }
                    } else {
                        d8.h0.J(18, u10, "'-' (hyphen)");
                        throw null;
                    }
                } else {
                    d8.h0.J(13, u10, "'-' (hyphen)");
                    throw null;
                }
            } else {
                d8.h0.J(8, u10, "'-' (hyphen)");
                throw null;
            }
        } else {
            long j25 = 0;
            while (i10 < 16) {
                long j26 = j25 << 4;
                char charAt6 = u10.charAt(i10);
                if ((charAt6 >>> '\b') == 0) {
                    long j27 = a9.e.f269b[charAt6];
                    if (j27 >= 0) {
                        j25 = j26 | j27;
                        i10++;
                    }
                }
                d8.h0.J(i10, u10, "a hexadecimal digit");
                throw null;
            }
            long j28 = 0;
            for (int i15 = 16; i15 < 32; i15++) {
                long j29 = j28 << 4;
                char charAt7 = u10.charAt(i15);
                if ((charAt7 >>> '\b') == 0) {
                    long j30 = a9.e.f269b[charAt7];
                    if (j30 >= 0) {
                        j28 = j29 | j30;
                    }
                }
                d8.h0.J(i15, u10, "a hexadecimal digit");
                throw null;
            }
            if (j25 != 0 || j28 != 0) {
                return new c9.a(j25, j28);
            }
        }
        return c9.a.R;
    }

    @Override // m9.a
    public final o9.e d() {
        return f7781b;
    }
}
