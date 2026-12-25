package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class om {

    /* renamed from: a, reason: collision with root package name */
    public int f2022a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2023b;

    /* renamed from: c, reason: collision with root package name */
    public final w2.p f2024c;

    public om(String str) {
        s8.j.f("name", str);
        this.f2023b = str;
        m8[] m8VarArr = {new m8(null, str)};
        w2.p pVar = new w2.p();
        pVar.addAll(d8.l.p0(m8VarArr));
        this.f2024c = pVar;
    }

    public final void a() {
        w2.p pVar = this.f2024c;
        if (pVar.size() > 1) {
            d9.z.r(h7.f1718b, null, null, new xa((m8) pVar.remove(z.c.v(pVar)), null, 6), 3);
        }
    }

    public final void b(lh lhVar) {
        s8.j.f("p", lhVar);
        w2.p pVar = this.f2024c;
        if (!s8.j.b(((m8) d8.o.o0(pVar)).f1914a, lhVar)) {
            int i10 = this.f2022a + 1;
            this.f2022a = i10;
            pVar.add(new m8(lhVar, this.f2023b + "-" + i10));
        }
    }

    public final void c() {
        while (this.f2024c.size() > 1) {
            a();
        }
    }
}
