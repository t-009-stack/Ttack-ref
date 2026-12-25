package com.oxprobabillity.hardtack;

import java.io.File;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ab {
    public static final za Companion = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final of f1444a;

    /* renamed from: b, reason: collision with root package name */
    public final long f1445b;

    /* renamed from: c, reason: collision with root package name */
    public final long f1446c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f1447d;
    public final String e;

    public /* synthetic */ ab(int i10, of ofVar, long j7, long j9, boolean z3, String str) {
        if (7 != (i10 & 7)) {
            q9.q0.f(i10, 7, ya.f2400a.d());
            throw null;
        }
        this.f1444a = ofVar;
        this.f1445b = j7;
        this.f1446c = j9;
        if ((i10 & 8) == 0) {
            this.f1447d = false;
        } else {
            this.f1447d = z3;
        }
        if ((i10 & 16) == 0) {
            this.e = "phone";
        } else {
            this.e = str;
        }
    }

    public final File a() {
        k2.j1 j1Var = ui.f2238a;
        return new File(ui.m(this.e), this.f1444a.f2001i);
    }

    public final lh b() {
        of ofVar = this.f1444a;
        lf lfVar = ofVar.f1995b;
        String str = ofVar.f1994a;
        int ordinal = lfVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        if (ordinal == 4) {
                            return new sg(str);
                        }
                        throw new RuntimeException();
                    }
                    return new ch(str);
                }
                return zg.f2442a;
            }
            return yg.f2405a;
        }
        return new bh(str, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ab)) {
            return false;
        }
        ab abVar = (ab) obj;
        if (s8.j.b(this.f1444a, abVar.f1444a) && this.f1445b == abVar.f1445b && this.f1446c == abVar.f1446c && this.f1447d == abVar.f1447d && s8.j.b(this.e, abVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + a1.a.f(a1.a.g(this.f1446c, a1.a.g(this.f1445b, this.f1444a.hashCode() * 31, 31), 31), 31, this.f1447d);
    }

    public final String toString() {
        return "InstalledModule(source=" + this.f1444a + ", bytes=" + this.f1445b + ", installedAt=" + this.f1446c + ", imported=" + this.f1447d + ", place=" + this.e + ")";
    }

    public ab(of ofVar, long j7, long j9, boolean z3, String str) {
        s8.j.f("source", ofVar);
        s8.j.f("place", str);
        this.f1444a = ofVar;
        this.f1445b = j7;
        this.f1446c = j9;
        this.f1447d = z3;
        this.e = str;
    }
}
