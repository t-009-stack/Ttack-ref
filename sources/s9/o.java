package s9;

import q9.u0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final e0.i f8528a;

    /* renamed from: b, reason: collision with root package name */
    public final r9.c f8529b;

    /* renamed from: c, reason: collision with root package name */
    public final r f8530c;

    /* renamed from: d, reason: collision with root package name */
    public final o[] f8531d;
    public final r9.j e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f8532f;

    /* renamed from: g, reason: collision with root package name */
    public String f8533g;

    /* renamed from: h, reason: collision with root package name */
    public String f8534h;

    public o(e0.i iVar, r9.c cVar, r rVar, o[] oVarArr) {
        s8.j.f("composer", iVar);
        this.f8528a = iVar;
        this.f8529b = cVar;
        this.f8530c = rVar;
        this.f8531d = oVarArr;
        this.e = cVar.f8010a;
        int ordinal = rVar.ordinal();
        if (oVarArr != null) {
            o oVar = oVarArr[ordinal];
            if (oVar != null || oVar != this) {
                oVarArr[ordinal] = this;
            }
        }
    }

    public final o a(o9.e eVar) {
        o oVar;
        s8.j.f("descriptor", eVar);
        r9.c cVar = this.f8529b;
        r j7 = i.j(eVar, cVar);
        char c10 = j7.P;
        e0.i iVar = this.f8528a;
        iVar.f(c10);
        iVar.P = true;
        String str = this.f8533g;
        if (str != null) {
            String str2 = this.f8534h;
            if (str2 == null) {
                str2 = eVar.b();
            }
            iVar.d();
            u(str);
            iVar.f(':');
            u(str2);
            this.f8533g = null;
            this.f8534h = null;
        }
        if (this.f8530c == j7) {
            return this;
        }
        o[] oVarArr = this.f8531d;
        if (oVarArr != null && (oVar = oVarArr[j7.ordinal()]) != null) {
            return oVar;
        }
        return new o(iVar, cVar, j7, oVarArr);
    }

    public final void b(boolean z3) {
        if (this.f8532f) {
            u(String.valueOf(z3));
        } else {
            ((d5.d) this.f8528a.Q).d(String.valueOf(z3));
        }
    }

    public final void c(o9.e eVar, int i10, boolean z3) {
        s8.j.f("descriptor", eVar);
        h(eVar, i10);
        b(z3);
    }

    public final void d(byte b10) {
        if (this.f8532f) {
            u(String.valueOf((int) b10));
        } else {
            this.f8528a.e(b10);
        }
    }

    public final void e(char c10) {
        u(String.valueOf(c10));
    }

    public final void f(double d10) {
        boolean z3 = this.f8532f;
        e0.i iVar = this.f8528a;
        if (z3) {
            u(String.valueOf(d10));
        } else {
            ((d5.d) iVar.Q).d(String.valueOf(d10));
        }
        if (Math.abs(d10) <= Double.MAX_VALUE) {
            return;
        }
        throw i.a(((d5.d) iVar.Q).toString(), Double.valueOf(d10));
    }

    public final void g(o9.e eVar, int i10, double d10) {
        s8.j.f("descriptor", eVar);
        h(eVar, i10);
        f(d10);
    }

    public final void h(o9.e eVar, int i10) {
        s8.j.f("descriptor", eVar);
        int ordinal = this.f8530c.ordinal();
        e0.i iVar = this.f8528a;
        boolean z3 = true;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (!iVar.P) {
                        iVar.f(',');
                    }
                    iVar.d();
                    i.i(eVar, this.f8529b);
                    u(eVar.e(i10));
                    iVar.f(':');
                    iVar.n();
                    return;
                }
                if (i10 == 0) {
                    this.f8532f = true;
                }
                if (i10 == 1) {
                    iVar.f(',');
                    iVar.n();
                    this.f8532f = false;
                    return;
                }
                return;
            }
            if (!iVar.P) {
                if (i10 % 2 == 0) {
                    iVar.f(',');
                    iVar.d();
                } else {
                    iVar.f(':');
                    iVar.n();
                    z3 = false;
                }
                this.f8532f = z3;
                return;
            }
            this.f8532f = true;
            iVar.d();
            return;
        }
        if (!iVar.P) {
            iVar.f(',');
        }
        iVar.d();
    }

    public final void i(float f10) {
        boolean z3 = this.f8532f;
        e0.i iVar = this.f8528a;
        if (z3) {
            u(String.valueOf(f10));
        } else {
            ((d5.d) iVar.Q).d(String.valueOf(f10));
        }
        if (Math.abs(f10) <= Float.MAX_VALUE) {
            return;
        }
        throw i.a(((d5.d) iVar.Q).toString(), Float.valueOf(f10));
    }

    public final o j(o9.e eVar) {
        s8.j.f("descriptor", eVar);
        boolean a10 = p.a(eVar);
        r rVar = this.f8530c;
        r9.c cVar = this.f8529b;
        e0.i iVar = this.f8528a;
        if (a10) {
            if (!(iVar instanceof e)) {
                iVar = new e((d5.d) iVar.Q, this.f8532f);
            }
            return new o(iVar, cVar, rVar, null);
        }
        if (eVar.f() && eVar.equals(r9.m.f8031a)) {
            if (!(iVar instanceof d)) {
                iVar = new d((d5.d) iVar.Q, this.f8532f);
            }
            return new o(iVar, cVar, rVar, null);
        }
        if (this.f8533g != null) {
            this.f8534h = eVar.b();
        }
        return this;
    }

    public final o k(u0 u0Var, int i10) {
        s8.j.f("descriptor", u0Var);
        h(u0Var, i10);
        return j(u0Var.j(i10));
    }

    public final void l(int i10) {
        if (this.f8532f) {
            u(String.valueOf(i10));
        } else {
            this.f8528a.h(i10);
        }
    }

    public final void m(int i10, int i11, o9.e eVar) {
        s8.j.f("descriptor", eVar);
        h(eVar, i10);
        l(i11);
    }

    public final void n(long j7) {
        if (this.f8532f) {
            u(String.valueOf(j7));
        } else {
            this.f8528a.i(j7);
        }
    }

    public final void o(o9.e eVar, int i10, long j7) {
        s8.j.f("descriptor", eVar);
        h(eVar, i10);
        n(j7);
    }

    public final void p() {
        this.f8528a.j("null");
    }

    public final void q(o9.e eVar, int i10, m9.a aVar, Object obj) {
        s8.j.f("descriptor", eVar);
        s8.j.f("serializer", aVar);
        if (obj == null && !this.e.f8027d) {
            return;
        }
        s8.j.f("descriptor", eVar);
        s8.j.f("serializer", aVar);
        h(eVar, i10);
        if (aVar.d().h()) {
            s(aVar, obj);
        } else if (obj == null) {
            p();
        } else {
            s(aVar, obj);
        }
    }

    public final void r(o9.e eVar, int i10, m9.a aVar, Object obj) {
        s8.j.f("descriptor", eVar);
        s8.j.f("serializer", aVar);
        h(eVar, i10);
        s(aVar, obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0014, code lost:
    
        if (r2 != r9.a.P) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0040, code lost:
    
        if (s8.j.b(r2, o9.i.f7133k) == false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s(m9.a r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s9.o.s(m9.a, java.lang.Object):void");
    }

    public final void t(short s10) {
        if (this.f8532f) {
            u(String.valueOf((int) s10));
        } else {
            this.f8528a.k(s10);
        }
    }

    public final void u(String str) {
        s8.j.f("value", str);
        this.f8528a.l(str);
    }

    public final void v(o9.e eVar, int i10, String str) {
        s8.j.f("descriptor", eVar);
        s8.j.f("value", str);
        h(eVar, i10);
        u(str);
    }

    public final void w(o9.e eVar) {
        s8.j.f("descriptor", eVar);
        e0.i iVar = this.f8528a;
        iVar.getClass();
        iVar.P = false;
        iVar.f(this.f8530c.Q);
    }

    public final boolean x(o9.e eVar) {
        s8.j.f("descriptor", eVar);
        return this.e.f8024a;
    }
}
