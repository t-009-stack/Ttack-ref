package s9;

import com.oxprobabillity.hardtack.xc;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import q9.t;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n extends f2.h implements p9.b, p9.a {

    /* renamed from: h, reason: collision with root package name */
    public final r9.c f8522h;

    /* renamed from: i, reason: collision with root package name */
    public final r f8523i;

    /* renamed from: j, reason: collision with root package name */
    public final f3.g f8524j;

    /* renamed from: k, reason: collision with root package name */
    public int f8525k;

    /* renamed from: l, reason: collision with root package name */
    public final r9.j f8526l;

    /* renamed from: m, reason: collision with root package name */
    public final h f8527m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(r9.c cVar, r rVar, f3.g gVar, o9.e eVar) {
        super(16);
        h hVar;
        s8.j.f("descriptor", eVar);
        this.f8522h = cVar;
        this.f8523i = rVar;
        this.f8524j = gVar;
        this.f8525k = -1;
        r9.j jVar = cVar.f8010a;
        this.f8526l = jVar;
        if (jVar.f8027d) {
            hVar = null;
        } else {
            hVar = new h(eVar);
        }
        this.f8527m = hVar;
    }

    @Override // p9.b
    public final Object A(m9.a aVar) {
        s8.j.f("deserializer", aVar);
        try {
            if (!(aVar instanceof q9.b)) {
                return aVar.c(this);
            }
            throw null;
        } catch (m9.b e) {
            String message = e.getMessage();
            s8.j.c(message);
            if (a9.n.V(message, "at path", false)) {
                throw e;
            }
            String str = e.getMessage() + " at path: " + ((d2.h) this.f8524j.f3530c).e();
            s8.j.f("message", str);
            throw new m9.b(str, e, e.P, e.Q);
        }
    }

    @Override // f2.h, p9.b
    public final double B() {
        f3.g gVar = this.f8524j;
        String j7 = gVar.j();
        try {
            double parseDouble = Double.parseDouble(j7);
            if (Math.abs(parseDouble) <= Double.MAX_VALUE) {
                return parseDouble;
            }
            i.k(gVar, Double.valueOf(parseDouble));
            throw null;
        } catch (IllegalArgumentException unused) {
            f3.g.n(gVar, "Failed to parse type 'double' for input '" + j7 + '\'', 0, 6);
            throw null;
        }
    }

    @Override // f2.h, p9.b
    public final long b() {
        return this.f8524j.h();
    }

    @Override // f2.h, p9.b
    public final p9.b c(o9.e eVar) {
        s8.j.f("descriptor", eVar);
        if (p.a(eVar)) {
            return new f(this.f8524j, this.f8522h);
        }
        return this;
    }

    @Override // f2.h, p9.b
    public final boolean g() {
        boolean z3;
        boolean z10;
        f3.g gVar = this.f8524j;
        int K = gVar.K();
        String str = (String) gVar.f3532f;
        if (K != str.length()) {
            if (str.charAt(K) == '\"') {
                K++;
                z3 = true;
            } else {
                z3 = false;
            }
            int x10 = gVar.x(K);
            if (x10 < str.length() && x10 != -1) {
                int i10 = x10 + 1;
                int charAt = str.charAt(x10) | ' ';
                if (charAt != 102) {
                    if (charAt == 116) {
                        gVar.c(i10, "rue");
                        z10 = true;
                    } else {
                        f3.g.n(gVar, "Expected valid boolean literal prefix, but had '" + gVar.j() + '\'', 0, 6);
                        throw null;
                    }
                } else {
                    gVar.c(i10, "alse");
                    z10 = false;
                }
                if (z3) {
                    if (gVar.f3529b != str.length()) {
                        if (str.charAt(gVar.f3529b) == '\"') {
                            gVar.f3529b++;
                            return z10;
                        }
                        f3.g.n(gVar, "Expected closing quotation mark", 0, 6);
                        throw null;
                    }
                    f3.g.n(gVar, "EOF", 0, 6);
                    throw null;
                }
                return z10;
            }
            f3.g.n(gVar, "EOF", 0, 6);
            throw null;
        }
        f3.g.n(gVar, "EOF", 0, 6);
        throw null;
    }

    @Override // f2.h, p9.b
    public final boolean h() {
        boolean z3;
        h hVar = this.f8527m;
        if (hVar != null) {
            z3 = hVar.f8516b;
        } else {
            z3 = false;
        }
        if (!z3) {
            f3.g gVar = this.f8524j;
            int x10 = gVar.x(gVar.K());
            String str = (String) gVar.f3532f;
            int length = str.length() - x10;
            boolean z10 = false;
            if (length >= 4 && x10 != -1) {
                int i10 = 0;
                while (true) {
                    if (i10 < 4) {
                        if ("null".charAt(i10) != str.charAt(x10 + i10)) {
                            break;
                        }
                        i10++;
                    } else if (length <= 4 || i.d(str.charAt(x10 + 4)) != 0) {
                        z10 = true;
                        gVar.f3529b = x10 + 4;
                    }
                }
            }
            if (!z10) {
                return true;
            }
        }
        return false;
    }

    @Override // f2.h, p9.b
    public final char i() {
        f3.g gVar = this.f8524j;
        String j7 = gVar.j();
        if (j7.length() == 1) {
            return j7.charAt(0);
        }
        f3.g.n(gVar, "Expected single char, but got '" + j7 + '\'', 0, 6);
        throw null;
    }

    @Override // f2.h, p9.a
    public final Object l(o9.e eVar, int i10, m9.a aVar, Object obj) {
        boolean z3;
        d2.h hVar = (d2.h) this.f8524j.f3530c;
        s8.j.f("descriptor", eVar);
        s8.j.f("deserializer", aVar);
        if (this.f8523i == r.T && (i10 & 1) == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            int[] iArr = (int[]) hVar.f2682d;
            int i11 = hVar.f2680b;
            if (iArr[i11] == -2) {
                ((Object[]) hVar.f2681c)[i11] = j.f8518a;
            }
        }
        Object l10 = super.l(eVar, i10, aVar, obj);
        if (z3) {
            int[] iArr2 = (int[]) hVar.f2682d;
            int i12 = hVar.f2680b;
            if (iArr2[i12] != -2) {
                int i13 = i12 + 1;
                hVar.f2680b = i13;
                if (i13 == ((Object[]) hVar.f2681c).length) {
                    hVar.i();
                }
            }
            Object[] objArr = (Object[]) hVar.f2681c;
            int i14 = hVar.f2680b;
            objArr[i14] = l10;
            ((int[]) hVar.f2682d)[i14] = -2;
        }
        return l10;
    }

    @Override // f2.h, p9.b
    public final p9.a n(o9.e eVar) {
        s8.j.f("descriptor", eVar);
        r9.c cVar = this.f8522h;
        r j7 = i.j(eVar, cVar);
        f3.g gVar = this.f8524j;
        d2.h hVar = (d2.h) gVar.f3530c;
        int i10 = hVar.f2680b + 1;
        hVar.f2680b = i10;
        if (i10 == ((Object[]) hVar.f2681c).length) {
            hVar.i();
        }
        ((Object[]) hVar.f2681c)[i10] = eVar;
        gVar.g(j7.P);
        if (gVar.w() != 4) {
            int ordinal = j7.ordinal();
            if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                if (this.f8523i == j7 && cVar.f8010a.f8027d) {
                    return this;
                }
                return new n(cVar, j7, gVar, eVar);
            }
            return new n(cVar, j7, gVar, eVar);
        }
        f3.g.n(gVar, "Unexpected leading comma", 0, 6);
        throw null;
    }

    @Override // f2.h, p9.b
    public final int o() {
        f3.g gVar = this.f8524j;
        long h6 = gVar.h();
        int i10 = (int) h6;
        if (h6 == i10) {
            return i10;
        }
        f3.g.n(gVar, "Failed to parse int for input '" + h6 + '\'', 0, 6);
        throw null;
    }

    @Override // f2.h, p9.b
    public final int p(o9.e eVar) {
        s8.j.f("enumDescriptor", eVar);
        String u10 = u();
        String str = " at path " + ((d2.h) this.f8524j.f3530c).e();
        s8.j.f("<this>", eVar);
        r9.c cVar = this.f8522h;
        s8.j.f("json", cVar);
        s8.j.f("name", u10);
        s8.j.f("suffix", str);
        int e = i.e(eVar, cVar, u10);
        if (e != -3) {
            return e;
        }
        throw new IllegalArgumentException(eVar.b() + " does not contain element with name '" + u10 + '\'' + str);
    }

    @Override // f2.h, p9.b
    public final byte q() {
        f3.g gVar = this.f8524j;
        long h6 = gVar.h();
        byte b10 = (byte) h6;
        if (h6 == b10) {
            return b10;
        }
        f3.g.n(gVar, "Failed to parse byte for input '" + h6 + '\'', 0, 6);
        throw null;
    }

    public final r9.l r0() {
        return new m(this.f8522h.f8010a, this.f8524j).b();
    }

    @Override // f2.h, p9.b
    public final short t() {
        f3.g gVar = this.f8524j;
        long h6 = gVar.h();
        short s10 = (short) h6;
        if (h6 == s10) {
            return s10;
        }
        f3.g.n(gVar, "Failed to parse short for input '" + h6 + '\'', 0, 6);
        throw null;
    }

    @Override // f2.h, p9.b
    public final String u() {
        boolean z3 = this.f8526l.f8026c;
        f3.g gVar = this.f8524j;
        if (z3) {
            return gVar.k();
        }
        return gVar.i();
    }

    @Override // f2.h, p9.b
    public final float v() {
        f3.g gVar = this.f8524j;
        String j7 = gVar.j();
        try {
            float parseFloat = Float.parseFloat(j7);
            if (Math.abs(parseFloat) <= Float.MAX_VALUE) {
                return parseFloat;
            }
            i.k(gVar, Float.valueOf(parseFloat));
            throw null;
        } catch (IllegalArgumentException unused) {
            f3.g.n(gVar, "Failed to parse type 'float' for input '" + j7 + '\'', 0, 6);
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p9.a
    public final int x(o9.e eVar) {
        String d10;
        char c10;
        Object[] objArr;
        f3.g gVar = this.f8524j;
        d2.h hVar = (d2.h) gVar.f3530c;
        String str = (String) gVar.f3532f;
        s8.j.f("descriptor", eVar);
        r rVar = this.f8523i;
        int ordinal = rVar.ordinal();
        Throwable th = null;
        char c11 = ':';
        int i10 = 0;
        r11 = false;
        boolean z3 = false;
        byte b10 = 1;
        int i11 = -1;
        if (ordinal != 0) {
            if (ordinal != 2) {
                boolean M = gVar.M();
                if (gVar.b()) {
                    int i12 = this.f8525k;
                    if (i12 != -1 && !M) {
                        f3.g.n(gVar, "Expected end of the array or comma", 0, 6);
                        throw null;
                    }
                    i11 = i12 + 1;
                    this.f8525k = i11;
                } else if (M) {
                    i.g(gVar, "array");
                    throw null;
                }
            } else {
                int i13 = this.f8525k;
                if (i13 % 2 != 0) {
                    objArr = true;
                } else {
                    objArr = false;
                }
                if (objArr != false) {
                    if (i13 != -1) {
                        z3 = gVar.M();
                    }
                } else {
                    gVar.g(':');
                }
                if (gVar.b()) {
                    if (objArr != false) {
                        if (this.f8525k == -1) {
                            int i14 = gVar.f3529b;
                            if (z3) {
                                f3.g.n(gVar, "Unexpected leading comma", i14, 4);
                                throw null;
                            }
                        } else {
                            int i15 = gVar.f3529b;
                            if (!z3) {
                                f3.g.n(gVar, "Expected comma after the key-value pair", i15, 4);
                                throw null;
                            }
                        }
                    }
                    i11 = this.f8525k + 1;
                    this.f8525k = i11;
                } else if (z3) {
                    i.g(gVar, "object");
                    throw null;
                }
            }
        } else {
            boolean M2 = gVar.M();
            while (true) {
                boolean b11 = gVar.b();
                Throwable th2 = th;
                h hVar2 = this.f8527m;
                if (b11) {
                    boolean z10 = this.f8526l.f8026c;
                    if (z10) {
                        d10 = gVar.k();
                    } else {
                        d10 = gVar.d();
                    }
                    gVar.g(c11);
                    r9.c cVar = this.f8522h;
                    byte b12 = b10;
                    int e = i.e(eVar, cVar, d10);
                    if (e != -3) {
                        if (hVar2 != null) {
                            t tVar = hVar2.f8515a;
                            if (e < 64) {
                                tVar.f7798c |= 1 << e;
                            } else {
                                int i16 = (e >>> 6) - 1;
                                long[] jArr = tVar.f7799d;
                                jArr[i16] = jArr[i16] | (1 << (e & 63));
                            }
                        }
                        i11 = e;
                    } else {
                        if (!i.f(eVar, cVar)) {
                            int i17 = hVar.f2680b;
                            int[] iArr = (int[]) hVar.f2682d;
                            if (iArr[i17] == -2) {
                                iArr[i17] = -1;
                                hVar.f2680b = i17 - 1;
                            }
                            int i18 = hVar.f2680b;
                            if (i18 != -1) {
                                hVar.f2680b = i18 - 1;
                            }
                            int i02 = a9.n.i0(6, str.subSequence(0, gVar.f3529b).toString(), d10);
                            throw new g("Encountered an unknown key '" + d10 + "' at offset " + i02 + " at path: " + hVar.e() + "\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: " + ((Object) i.h(str, i02)), 0);
                        }
                        ArrayList arrayList = new ArrayList();
                        byte w10 = gVar.w();
                        if (w10 == 8 || w10 == 6) {
                            while (true) {
                                byte w11 = gVar.w();
                                b10 = b12;
                                if (w11 == b10) {
                                    if (z10) {
                                        gVar.j();
                                    } else {
                                        gVar.d();
                                    }
                                } else {
                                    c10 = 6;
                                    if (w11 != 8 && w11 != 6) {
                                        if (w11 == 9) {
                                            if (((Number) d8.o.o0(arrayList)).byteValue() == 8) {
                                                if (!arrayList.isEmpty()) {
                                                    arrayList.remove(z.c.v(arrayList));
                                                } else {
                                                    throw new NoSuchElementException("List is empty.");
                                                }
                                            } else {
                                                throw i.b(gVar.f3529b, str, "found ] instead of } at path: " + hVar);
                                            }
                                        } else if (w11 == 7) {
                                            if (((Number) d8.o.o0(arrayList)).byteValue() == 6) {
                                                if (!arrayList.isEmpty()) {
                                                    arrayList.remove(z.c.v(arrayList));
                                                } else {
                                                    throw new NoSuchElementException("List is empty.");
                                                }
                                            } else {
                                                throw i.b(gVar.f3529b, str, "found } instead of ] at path: " + hVar);
                                            }
                                        } else if (w11 == 10) {
                                            f3.g.n(gVar, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, 6);
                                            throw th2;
                                        }
                                        c10 = 6;
                                    } else {
                                        arrayList.add(Byte.valueOf(w11));
                                    }
                                    gVar.e();
                                    if (arrayList.size() == 0) {
                                        break;
                                    }
                                }
                                b12 = b10;
                            }
                        } else {
                            gVar.j();
                            b10 = b12;
                            c10 = 6;
                        }
                        M2 = gVar.M();
                        th = th2;
                        c11 = ':';
                    }
                } else if (!M2) {
                    if (hVar2 != null) {
                        t tVar2 = hVar2.f8515a;
                        xc xcVar = tVar2.f7797b;
                        o9.e eVar2 = tVar2.f7796a;
                        int d11 = eVar2.d();
                        while (true) {
                            long j7 = tVar2.f7798c;
                            long j9 = -1;
                            if (j7 != -1) {
                                int numberOfTrailingZeros = Long.numberOfTrailingZeros(~j7);
                                tVar2.f7798c |= 1 << numberOfTrailingZeros;
                                if (((Boolean) xcVar.e(eVar2, Integer.valueOf(numberOfTrailingZeros))).booleanValue()) {
                                    i11 = numberOfTrailingZeros;
                                    break;
                                }
                            } else if (d11 > 64) {
                                long[] jArr2 = tVar2.f7799d;
                                int length = jArr2.length;
                                loop3: while (true) {
                                    if (i10 >= length) {
                                        break;
                                    }
                                    int i19 = i10 + 1;
                                    int i20 = i19 * 64;
                                    long j10 = jArr2[i10];
                                    while (j10 != j9) {
                                        int numberOfTrailingZeros2 = Long.numberOfTrailingZeros(~j10);
                                        j10 |= 1 << numberOfTrailingZeros2;
                                        int i21 = numberOfTrailingZeros2 + i20;
                                        if (((Boolean) xcVar.e(eVar2, Integer.valueOf(i21))).booleanValue()) {
                                            jArr2[i10] = j10;
                                            i11 = i21;
                                            break loop3;
                                        }
                                        j9 = -1;
                                    }
                                    jArr2[i10] = j10;
                                    i10 = i19;
                                    j9 = -1;
                                }
                            }
                        }
                    }
                } else {
                    i.g(gVar, "object");
                    throw th2;
                }
            }
        }
        if (rVar != r.T) {
            ((int[]) hVar.f2682d)[hVar.f2680b] = i11;
        }
        return i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if (s9.i.f(r5, r4.f8522h) != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0018, code lost:
    
        if (x(r5) != (-1)) goto L20;
     */
    @Override // f2.h, p9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void y(o9.e r5) {
        /*
            r4 = this;
            java.lang.String r0 = "descriptor"
            s8.j.f(r0, r5)
            int r0 = r5.d()
            r1 = -1
            if (r0 != 0) goto L1a
            r9.c r0 = r4.f8522h
            boolean r0 = s9.i.f(r5, r0)
            if (r0 == 0) goto L1a
        L14:
            int r0 = r4.x(r5)
            if (r0 != r1) goto L14
        L1a:
            f3.g r5 = r4.f8524j
            boolean r0 = r5.M()
            if (r0 != 0) goto L45
            s9.r r4 = r4.f8523i
            char r4 = r4.Q
            r5.g(r4)
            java.lang.Object r4 = r5.f3530c
            d2.h r4 = (d2.h) r4
            int r5 = r4.f2680b
            java.lang.Object r0 = r4.f2682d
            int[] r0 = (int[]) r0
            r2 = r0[r5]
            r3 = -2
            if (r2 != r3) goto L3d
            r0[r5] = r1
            int r5 = r5 + r1
            r4.f2680b = r5
        L3d:
            int r5 = r4.f2680b
            if (r5 == r1) goto L44
            int r5 = r5 + r1
            r4.f2680b = r5
        L44:
            return
        L45:
            java.lang.String r4 = ""
            s9.i.g(r5, r4)
            r4 = 0
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: s9.n.y(o9.e):void");
    }
}
