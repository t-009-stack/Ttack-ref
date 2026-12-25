package com.oxprobabillity.hardtack;

import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class gp {
    public static final fp Companion = new Object();
    public static final c8.g[] e;

    /* renamed from: a, reason: collision with root package name */
    public final Set f1683a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f1684b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f1685c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f1686d;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oxprobabillity.hardtack.fp, java.lang.Object] */
    static {
        c8.h hVar = c8.h.P;
        e = new c8.g[]{z.c.H(hVar, new cn(18)), z.c.H(hVar, new cn(19)), z.c.H(hVar, new cn(20)), z.c.H(hVar, new cn(21))};
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ gp() {
        /*
            r1 = this;
            d8.x r0 = d8.x.P
            r1.<init>(r0, r0, r0, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.gp.<init>():void");
    }

    public /* synthetic */ gp(int i10, Set set, Set set2, Set set3, Set set4) {
        int i11 = i10 & 1;
        d8.x xVar = d8.x.P;
        if (i11 == 0) {
            this.f1683a = xVar;
        } else {
            this.f1683a = set;
        }
        if ((i10 & 2) == 0) {
            this.f1684b = xVar;
        } else {
            this.f1684b = set2;
        }
        if ((i10 & 4) == 0) {
            this.f1685c = xVar;
        } else {
            this.f1685c = set3;
        }
        if ((i10 & 8) == 0) {
            this.f1686d = xVar;
        } else {
            this.f1686d = set4;
        }
    }

    public gp(Set set, Set set2, Set set3, Set set4) {
        this.f1683a = set;
        this.f1684b = set2;
        this.f1685c = set3;
        this.f1686d = set4;
    }
}
