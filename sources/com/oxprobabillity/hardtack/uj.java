package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class uj {
    public static final tj Companion = new Object();

    /* renamed from: k, reason: collision with root package name */
    public static final c8.g[] f2242k;

    /* renamed from: a, reason: collision with root package name */
    public final int f2243a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2244b;

    /* renamed from: c, reason: collision with root package name */
    public final List f2245c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2246d;
    public final List e;

    /* renamed from: f, reason: collision with root package name */
    public final String f2247f;

    /* renamed from: g, reason: collision with root package name */
    public final int f2248g;

    /* renamed from: h, reason: collision with root package name */
    public final String f2249h;

    /* renamed from: i, reason: collision with root package name */
    public final long f2250i;

    /* renamed from: j, reason: collision with root package name */
    public final String f2251j;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oxprobabillity.hardtack.tj, java.lang.Object] */
    static {
        c8.h hVar = c8.h.P;
        f2242k = new c8.g[]{null, null, z.c.H(hVar, new rj(0)), null, z.c.H(hVar, new rj(1)), null, null, null, null, null};
    }

    public /* synthetic */ uj(int i10, int i11, String str, List list, int i12, List list2, String str2, int i13, String str3, long j7, String str4) {
        if (3 == (i10 & 3)) {
            this.f2243a = i11;
            this.f2244b = str;
            int i14 = i10 & 4;
            d8.v vVar = d8.v.P;
            if (i14 == 0) {
                this.f2245c = vVar;
            } else {
                this.f2245c = list;
            }
            if ((i10 & 8) == 0) {
                this.f2246d = 1;
            } else {
                this.f2246d = i12;
            }
            if ((i10 & 16) == 0) {
                this.e = vVar;
            } else {
                this.e = list2;
            }
            if ((i10 & 32) == 0) {
                this.f2247f = BuildConfig.FLAVOR;
            } else {
                this.f2247f = str2;
            }
            if ((i10 & 64) == 0) {
                this.f2248g = 0;
            } else {
                this.f2248g = i13;
            }
            if ((i10 & 128) == 0) {
                this.f2249h = BuildConfig.FLAVOR;
            } else {
                this.f2249h = str3;
            }
            if ((i10 & 256) == 0) {
                this.f2250i = 0L;
            } else {
                this.f2250i = j7;
            }
            if ((i10 & 512) == 0) {
                this.f2251j = BuildConfig.FLAVOR;
                return;
            } else {
                this.f2251j = str4;
                return;
            }
        }
        q9.q0.f(i10, 3, sj.f2179a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uj)) {
            return false;
        }
        uj ujVar = (uj) obj;
        if (this.f2243a == ujVar.f2243a && s8.j.b(this.f2244b, ujVar.f2244b) && s8.j.b(this.f2245c, ujVar.f2245c) && this.f2246d == ujVar.f2246d && s8.j.b(this.e, ujVar.e) && s8.j.b(this.f2247f, ujVar.f2247f) && this.f2248g == ujVar.f2248g && s8.j.b(this.f2249h, ujVar.f2249h) && this.f2250i == ujVar.f2250i && s8.j.b(this.f2251j, ujVar.f2251j)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2251j.hashCode() + a1.a.g(this.f2250i, a1.a.e(a1.a.c(this.f2248g, a1.a.e((this.e.hashCode() + a1.a.c(this.f2246d, (this.f2245c.hashCode() + a1.a.e(Integer.hashCode(this.f2243a) * 31, 31, this.f2244b)) * 31, 31)) * 31, 31, this.f2247f), 31), 31, this.f2249h), 31);
    }

    public final String toString() {
        return "ReleaseInfo(latest=" + this.f2243a + ", name=" + this.f2244b + ", notes=" + this.f2245c + ", minimum=" + this.f2246d + ", recalled=" + this.e + ", reason=" + this.f2247f + ", android=" + this.f2248g + ", url=" + this.f2249h + ", bytes=" + this.f2250i + ", sha256=" + this.f2251j + ")";
    }
}
