package com.oxprobabillity.hardtack;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q8 {

    /* renamed from: a */
    public static final m4.z f2058a;

    /* renamed from: b */
    public static final m4.z f2059b;

    /* renamed from: c */
    public static final m4.z f2060c;

    static {
        m4.z zVar = m4.z.Q;
        f2058a = m4.z.U;
        f2059b = m4.z.V;
        f2060c = m4.z.W;
    }

    public static i4.p0 a(double d10) {
        return new i4.p0(0L, f2.c.B(d10), null, m4.p.R, 0L, null, 0, f2.c.x(1.35d), null, 16646109);
    }

    public static i4.p0 b(int i10, boolean z3) {
        m4.z zVar;
        List list = jb.f1817a;
        p4.b bVar = (p4.b) jb.f().e.getValue();
        long C = f2.c.C(i10);
        if (z3) {
            zVar = f2059b;
        } else {
            zVar = m4.z.T;
        }
        return new i4.p0(0L, C, zVar, null, 0L, bVar, 0, 0L, null, 16776121);
    }

    public static i4.p0 c() {
        return i(16.0d, m4.z.T);
    }

    public static i4.p0 d() {
        return i(12.0d, m4.z.T);
    }

    public static i4.p0 e() {
        return i(13.0d, m4.z.T);
    }

    public static i4.p0 f() {
        return i(16.0d, f2059b);
    }

    public static i4.p0 g() {
        return i(14.5d, m4.z.T);
    }

    public static i4.p0 h() {
        return i(18.5d, m4.z.T);
    }

    public static i4.p0 i(double d10, m4.z zVar) {
        List list = jb.f1817a;
        return new i4.p0(0L, f2.c.B(d10), zVar, null, 0L, (p4.b) jb.f().e.getValue(), 0, f2.c.x(1.36d), null, 16645113);
    }

    public static i4.p0 j(int i10, m4.z zVar) {
        m4.p pVar;
        double d10;
        double d11;
        s8.j.f("weight", zVar);
        List list = jb.f1817a;
        p4.b bVar = (p4.b) jb.f().e.getValue();
        int ordinal = jb.f().f1661f.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    pVar = m4.p.P;
                } else {
                    throw new RuntimeException();
                }
            } else {
                pVar = pn.f2050b;
            }
        } else {
            pVar = pn.f2049a;
        }
        m4.p pVar2 = pVar;
        double d12 = i10;
        int ordinal2 = jb.f().f1661f.ordinal();
        if (ordinal2 != 0) {
            if (ordinal2 != 1) {
                if (ordinal2 == 2) {
                    if (i10 > 30) {
                        d10 = 0.76d;
                    } else {
                        d10 = 0.84d;
                    }
                } else {
                    throw new RuntimeException();
                }
            } else {
                d10 = 0.9d;
            }
        } else {
            d10 = 1.0d;
        }
        long B = f2.c.B(d12 * d10);
        int ordinal3 = jb.f().f1661f.ordinal();
        if (ordinal3 != 0) {
            if (ordinal3 != 1) {
                if (ordinal3 == 2) {
                    d11 = 1.3d;
                } else {
                    throw new RuntimeException();
                }
            } else {
                d11 = 1.12d;
            }
        } else {
            d11 = 1.08d;
        }
        return new i4.p0(0L, B, zVar, pVar2, 0L, bVar, 0, f2.c.x(d11), new t4.i(t4.f.f8568b, 0, 0), 15596505);
    }

    public static /* synthetic */ i4.p0 k(int i10) {
        return j(i10, f2059b);
    }
}
