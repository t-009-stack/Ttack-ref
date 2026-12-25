package com.oxprobabillity.hardtack;

import java.io.File;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o7 {
    public static final m7 Companion = new Object();

    /* renamed from: k, reason: collision with root package name */
    public static final c8.g[] f1978k;

    /* renamed from: a, reason: collision with root package name */
    public final of f1979a;

    /* renamed from: b, reason: collision with root package name */
    public final n7 f1980b;

    /* renamed from: c, reason: collision with root package name */
    public final long f1981c;

    /* renamed from: d, reason: collision with root package name */
    public final long f1982d;
    public final Set e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f1983f;

    /* renamed from: g, reason: collision with root package name */
    public final String f1984g;

    /* renamed from: h, reason: collision with root package name */
    public final long f1985h;

    /* renamed from: i, reason: collision with root package name */
    public final int f1986i;

    /* renamed from: j, reason: collision with root package name */
    public final String f1987j;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oxprobabillity.hardtack.m7, java.lang.Object] */
    static {
        c8.h hVar = c8.h.P;
        f1978k = new c8.g[]{null, z.c.H(hVar, new i3(18)), null, null, z.c.H(hVar, new i3(19)), z.c.H(hVar, new i3(20)), null, null, null, null};
    }

    public /* synthetic */ o7(int i10, of ofVar, n7 n7Var, long j7, long j9, Set set, Map map, String str, long j10, int i11, String str2) {
        if (15 != (i10 & 15)) {
            q9.q0.f(i10, 15, l7.f1891a.d());
            throw null;
        }
        this.f1979a = ofVar;
        this.f1980b = n7Var;
        this.f1981c = j7;
        this.f1982d = j9;
        if ((i10 & 16) == 0) {
            this.e = d8.x.P;
        } else {
            this.e = set;
        }
        if ((i10 & 32) == 0) {
            this.f1983f = d8.w.P;
        } else {
            this.f1983f = map;
        }
        if ((i10 & 64) == 0) {
            this.f1984g = null;
        } else {
            this.f1984g = str;
        }
        if ((i10 & 128) == 0) {
            this.f1985h = System.currentTimeMillis();
        } else {
            this.f1985h = j10;
        }
        this.f1986i = (i10 & 256) == 0 ? 0 : i11;
        this.f1987j = (i10 & 512) == 0 ? "phone" : str2;
    }

    public static o7 a(o7 o7Var, n7 n7Var, long j7, Set set, Map map, String str, int i10, int i11) {
        n7 n7Var2;
        long j9;
        Set set2;
        Map map2;
        String str2;
        int i12;
        of ofVar = o7Var.f1979a;
        if ((i11 & 2) != 0) {
            n7Var2 = o7Var.f1980b;
        } else {
            n7Var2 = n7Var;
        }
        if ((i11 & 4) != 0) {
            j9 = o7Var.f1981c;
        } else {
            j9 = j7;
        }
        long j10 = o7Var.f1982d;
        if ((i11 & 16) != 0) {
            set2 = o7Var.e;
        } else {
            set2 = set;
        }
        if ((i11 & 32) != 0) {
            map2 = o7Var.f1983f;
        } else {
            map2 = map;
        }
        if ((i11 & 64) != 0) {
            str2 = o7Var.f1984g;
        } else {
            str2 = str;
        }
        long j11 = o7Var.f1985h;
        if ((i11 & 256) != 0) {
            i12 = o7Var.f1986i;
        } else {
            i12 = i10;
        }
        String str3 = o7Var.f1987j;
        o7Var.getClass();
        s8.j.f("source", ofVar);
        s8.j.f("state", n7Var2);
        s8.j.f("done", set2);
        s8.j.f("partial", map2);
        s8.j.f("place", str3);
        return new o7(ofVar, n7Var2, j9, j10, set2, map2, str2, j11, i12, str3);
    }

    public final int b() {
        if (!this.f1979a.f2007o) {
            long j7 = this.f1981c;
            if (j7 > 0) {
                long j9 = this.f1982d;
                return (int) (((j7 + j9) - 1) / j9);
            }
            return 1;
        }
        return 1;
    }

    public final File c() {
        k2.j1 j1Var = ui.f2238a;
        return new File(ui.n(this.f1987j), e2.a.i(this.f1979a.f2001i, ".part"));
    }

    public final boolean d() {
        k2.j1 j1Var = ui.f2238a;
        return ui.o(this.f1987j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o7)) {
            return false;
        }
        o7 o7Var = (o7) obj;
        if (s8.j.b(this.f1979a, o7Var.f1979a) && this.f1980b == o7Var.f1980b && this.f1981c == o7Var.f1981c && this.f1982d == o7Var.f1982d && s8.j.b(this.e, o7Var.e) && s8.j.b(this.f1983f, o7Var.f1983f) && s8.j.b(this.f1984g, o7Var.f1984g) && this.f1985h == o7Var.f1985h && this.f1986i == o7Var.f1986i && s8.j.b(this.f1987j, o7Var.f1987j)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (this.f1983f.hashCode() + ((this.e.hashCode() + a1.a.g(this.f1982d, a1.a.g(this.f1981c, (this.f1980b.hashCode() + (this.f1979a.hashCode() * 31)) * 31, 31), 31)) * 31)) * 31;
        String str = this.f1984g;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return this.f1987j.hashCode() + a1.a.c(this.f1986i, a1.a.g(this.f1985h, (hashCode2 + hashCode) * 31, 31), 31);
    }

    public final String toString() {
        return "DownloadItem(source=" + this.f1979a + ", state=" + this.f1980b + ", total=" + this.f1981c + ", chunkSize=" + this.f1982d + ", done=" + this.e + ", partial=" + this.f1983f + ", error=" + this.f1984g + ", addedAt=" + this.f1985h + ", retries=" + this.f1986i + ", place=" + this.f1987j + ")";
    }

    public o7(of ofVar, n7 n7Var, long j7, long j9, Set set, Map map, String str, long j10, int i10, String str2) {
        s8.j.f("source", ofVar);
        s8.j.f("place", str2);
        this.f1979a = ofVar;
        this.f1980b = n7Var;
        this.f1981c = j7;
        this.f1982d = j9;
        this.e = set;
        this.f1983f = map;
        this.f1984g = str;
        this.f1985h = j10;
        this.f1986i = i10;
        this.f1987j = str2;
    }

    public /* synthetic */ o7(of ofVar, long j7, long j9, long j10, String str, int i10) {
        this(ofVar, n7.Q, j7, j9, d8.x.P, d8.w.P, null, (i10 & 128) != 0 ? System.currentTimeMillis() : j10, 0, str);
    }
}
