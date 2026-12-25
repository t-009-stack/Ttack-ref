package q9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c0 implements m9.a {

    /* renamed from: a, reason: collision with root package name */
    public static final c0 f7709a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final w0 f7710b = new w0("kotlin.time.Instant", o9.c.f7117p);

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        b9.d dVar = (b9.d) obj;
        s8.j.f("value", dVar);
        oVar.u(dVar.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [b2.s] */
    /* JADX WARN: Type inference failed for: r1v13, types: [b2.s] */
    /* JADX WARN: Type inference failed for: r1v17, types: [b2.s] */
    /* JADX WARN: Type inference failed for: r1v21, types: [b2.s] */
    /* JADX WARN: Type inference failed for: r1v24, types: [b2.s] */
    /* JADX WARN: Type inference failed for: r1v27, types: [b2.s] */
    /* JADX WARN: Type inference failed for: r1v29, types: [b2.s] */
    /* JADX WARN: Type inference failed for: r1v33, types: [b2.s] */
    /* JADX WARN: Type inference failed for: r1v34, types: [java.lang.Object, b9.h] */
    /* JADX WARN: Type inference failed for: r1v37, types: [b2.s] */
    /* JADX WARN: Type inference failed for: r1v40, types: [b2.s] */
    /* JADX WARN: Type inference failed for: r1v43, types: [b2.s] */
    /* JADX WARN: Type inference failed for: r1v46, types: [b2.s] */
    /* JADX WARN: Type inference failed for: r1v49, types: [b2.s] */
    /* JADX WARN: Type inference failed for: r1v51, types: [b2.s] */
    /* JADX WARN: Type inference failed for: r1v54, types: [b2.s] */
    /* JADX WARN: Type inference failed for: r1v56, types: [b2.s] */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r1v60, types: [b2.s] */
    /* JADX WARN: Type inference failed for: r1v62, types: [b2.s] */
    /* JADX WARN: Type inference failed for: r1v64, types: [b2.s] */
    /* JADX WARN: Type inference failed for: r1v67, types: [b2.s] */
    /* JADX WARN: Type inference failed for: r1v7, types: [b2.s] */
    /* JADX WARN: Type inference failed for: r1v70, types: [b2.s] */
    /* JADX WARN: Type inference failed for: r1v73, types: [b2.s] */
    /* JADX WARN: Type inference failed for: r1v74, types: [b9.i] */
    /* JADX WARN: Type inference failed for: r1v75, types: [b2.s] */
    @Override // m9.a
    public final Object c(p9.b bVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        ?? h6;
        int i16;
        boolean z3;
        int i17;
        int i18;
        long j7;
        char charAt;
        char charAt2;
        b9.d dVar = b9.d.R;
        String u10 = bVar.u();
        s8.j.f("input", u10);
        if (u10.length() == 0) {
            h6 = new b2.s("An empty string is not a valid Instant", u10);
        } else {
            char charAt3 = u10.charAt(0);
            if (charAt3 != '+' && charAt3 != '-') {
                i10 = 0;
                charAt3 = ' ';
            } else {
                i10 = 1;
            }
            int i19 = 0;
            int i20 = i10;
            while (i20 < u10.length() && '0' <= (charAt2 = u10.charAt(i20)) && charAt2 < ':') {
                i19 = (i19 * 10) + (u10.charAt(i20) - '0');
                i20++;
            }
            int i21 = i20 - i10;
            if (i21 > 10) {
                h6 = b9.g.h(u10, "Expected at most 10 digits for the year number, got " + i21 + " digits");
            } else if (i21 == 10 && s8.j.g(u10.charAt(i10), 50) >= 0) {
                h6 = b9.g.h(u10, "Expected at most 9 digits for the year number or year 1000000000, got " + i21 + " digits");
            } else if (i21 < 4) {
                h6 = b9.g.h(u10, "The year number must be padded to 4 digits, got " + i21 + " digits");
            } else if (charAt3 == '+' && i21 == 4) {
                h6 = b9.g.h(u10, "The '+' sign at the start is only valid for year numbers longer than 4 digits");
            } else if (charAt3 == ' ' && i21 != 4) {
                h6 = b9.g.h(u10, "A '+' or '-' sign is required for year numbers longer than 4 digits");
            } else {
                if (charAt3 == '-') {
                    i19 = -i19;
                }
                int i22 = i20 + 16;
                if (u10.length() < i22) {
                    h6 = b9.g.h(u10, "The input string is too short");
                } else {
                    b2.s g5 = b9.g.g(u10, "'-'", i20, new a8.g(26));
                    if (g5 != null || (g5 = b9.g.g(u10, "'-'", i20 + 3, new a8.g(27))) != null || (g5 = b9.g.g(u10, "'T' or 't'", i20 + 6, new a8.g(28))) != null || (g5 = b9.g.g(u10, "':'", i20 + 9, new a8.g(29))) != null || (g5 = b9.g.g(u10, "':'", i20 + 12, new b9.f(0))) != null) {
                        h6 = g5;
                    } else {
                        int i23 = 0;
                        while (true) {
                            if (i23 < 10) {
                                h6 = b9.g.g(u10, "an ASCII digit", b9.g.f1060b[i23] + i20, new b9.f(1));
                                if (h6 != 0) {
                                    break;
                                }
                                i23++;
                            } else {
                                int i24 = b9.g.i(i20 + 1, u10);
                                int i25 = b9.g.i(i20 + 4, u10);
                                int i26 = b9.g.i(i20 + 7, u10);
                                int i27 = b9.g.i(i20 + 10, u10);
                                int i28 = b9.g.i(i20 + 13, u10);
                                int i29 = i20 + 15;
                                if (u10.charAt(i29) == '.') {
                                    i29 = i22;
                                    int i30 = 0;
                                    while (i29 < u10.length() && '0' <= (charAt = u10.charAt(i29)) && charAt < ':') {
                                        i30 = (i30 * 10) + (u10.charAt(i29) - '0');
                                        i29++;
                                    }
                                    int i31 = i29 - i22;
                                    if (1 <= i31 && i31 < 10) {
                                        i11 = i30 * b9.g.f1059a[9 - i31];
                                    } else {
                                        h6 = b9.g.h(u10, "1..9 digits are supported for the fraction of the second, got " + i31 + " digits");
                                    }
                                } else {
                                    i11 = 0;
                                }
                                if (i29 >= u10.length()) {
                                    h6 = b9.g.h(u10, "The UTC offset at the end of the string is missing");
                                } else {
                                    char charAt4 = u10.charAt(i29);
                                    if (charAt4 != '+' && charAt4 != '-') {
                                        if (charAt4 != 'Z' && charAt4 != 'z') {
                                            h6 = b9.g.h(u10, "Expected the UTC offset at position " + i29 + ", got '" + charAt4 + '\'');
                                        } else {
                                            int i32 = i29 + 1;
                                            if (u10.length() == i32) {
                                                i15 = 0;
                                                if (1 > i24) {
                                                }
                                                h6 = b9.g.h(u10, "Expected a month number in 1..12, got " + i24);
                                            } else {
                                                h6 = b9.g.h(u10, "Extra text after the instant at position " + i32);
                                            }
                                        }
                                    } else {
                                        int length = u10.length() - i29;
                                        if (length > 9) {
                                            h6 = b9.g.h(u10, "The UTC offset string \"" + b9.g.k(16, u10.subSequence(i29, u10.length()).toString()) + "\" is too long");
                                        } else if (length % 3 != 0) {
                                            h6 = b9.g.h(u10, "Invalid UTC offset string \"" + u10.subSequence(i29, u10.length()).toString() + '\"');
                                        } else {
                                            int i33 = 0;
                                            for (int i34 = 2; i33 < i34; i34 = 2) {
                                                int i35 = i29 + b9.g.f1061c[i33];
                                                if (i35 >= u10.length()) {
                                                    break;
                                                }
                                                if (u10.charAt(i35) != ':') {
                                                    StringBuilder l10 = e2.a.l(i35, "Expected ':' at index ", ", got '");
                                                    l10.append(u10.charAt(i35));
                                                    l10.append('\'');
                                                    h6 = b9.g.h(u10, l10.toString());
                                                    break;
                                                }
                                                i33++;
                                            }
                                            int i36 = 0;
                                            while (i36 < 6 && (i16 = b9.g.f1062d[i36] + i29) < u10.length()) {
                                                char charAt5 = u10.charAt(i16);
                                                int i37 = i36;
                                                if ('0' <= charAt5 && charAt5 < ':') {
                                                    i36 = i37 + 1;
                                                } else {
                                                    StringBuilder l11 = e2.a.l(i16, "Expected an ASCII digit at index ", ", got '");
                                                    l11.append(u10.charAt(i16));
                                                    l11.append('\'');
                                                    h6 = b9.g.h(u10, l11.toString());
                                                    break;
                                                }
                                            }
                                            int i38 = b9.g.i(i29 + 1, u10);
                                            if (length > 3) {
                                                i12 = b9.g.i(i29 + 4, u10);
                                            } else {
                                                i12 = 0;
                                            }
                                            if (length > 6) {
                                                i13 = b9.g.i(i29 + 7, u10);
                                            } else {
                                                i13 = 0;
                                            }
                                            if (i12 > 59) {
                                                h6 = b9.g.h(u10, "Expected offset-minute-of-hour in 0..59, got " + i12);
                                            } else if (i13 > 59) {
                                                h6 = b9.g.h(u10, "Expected offset-second-of-minute in 0..59, got " + i13);
                                            } else if (i38 > 17 && (i38 != 18 || i12 != 0 || i13 != 0)) {
                                                h6 = b9.g.h(u10, "Expected an offset in -18:00..+18:00, got " + u10.subSequence(i29, u10.length()).toString());
                                            } else {
                                                int i39 = (i12 * 60) + (i38 * 3600) + i13;
                                                if (charAt4 == '-') {
                                                    i14 = -1;
                                                } else {
                                                    i14 = 1;
                                                }
                                                i15 = i39 * i14;
                                                if (1 > i24 && i24 < 13) {
                                                    if (1 <= i25) {
                                                        int i40 = i19 & 3;
                                                        if (i40 == 0 && (i19 % 100 != 0 || i19 % 400 == 0)) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                        if (i24 != 2) {
                                                            if (i24 != 4 && i24 != 6 && i24 != 9 && i24 != 11) {
                                                                i17 = 31;
                                                            } else {
                                                                i17 = 30;
                                                            }
                                                        } else if (z3) {
                                                            i17 = 29;
                                                        } else {
                                                            i17 = 28;
                                                        }
                                                        if (i25 <= i17) {
                                                            if (i26 > 23) {
                                                                h6 = b9.g.h(u10, "Expected hour in 0..23, got " + i26);
                                                            } else if (i27 > 59) {
                                                                h6 = b9.g.h(u10, "Expected minute-of-hour in 0..59, got " + i27);
                                                            } else if (i28 > 59) {
                                                                h6 = b9.g.h(u10, "Expected second-of-minute in 0..59, got " + i28);
                                                            } else {
                                                                long j9 = i19;
                                                                long j10 = 365 * j9;
                                                                if (j9 >= 0) {
                                                                    i18 = i15;
                                                                    j7 = ((j9 + 399) / 400) + (((3 + j9) / 4) - ((99 + j9) / 100)) + j10;
                                                                } else {
                                                                    i18 = i15;
                                                                    j7 = j10 - ((j9 / (-400)) + ((j9 / (-4)) - (j9 / (-100))));
                                                                }
                                                                long j11 = j7 + (((i24 * 367) - 362) / 12) + (i25 - 1);
                                                                if (i24 > 2) {
                                                                    j11 = (i40 == 0 && (i19 % 100 != 0 || i19 % 400 == 0)) ? (-1) + j11 : j11 - 2;
                                                                }
                                                                h6 = new Object();
                                                                h6.P = (((j11 - 719528) * 86400) + (((i27 * 60) + (i26 * 3600)) + i28)) - i18;
                                                                h6.Q = i11;
                                                            }
                                                        }
                                                    }
                                                    h6 = b9.g.h(u10, "Expected a valid day-of-month for month " + i24 + " of year " + i19 + ", got " + i25);
                                                } else {
                                                    h6 = b9.g.h(u10, "Expected a month number in 1..12, got " + i24);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return h6.toInstant();
    }

    @Override // m9.a
    public final o9.e d() {
        return f7710b;
    }
}
