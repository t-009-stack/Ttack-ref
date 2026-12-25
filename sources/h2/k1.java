package h2;

import android.graphics.drawable.Drawable;
import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import java.util.concurrent.CancellationException;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class k1 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ k1(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        l1.p pVar;
        m1.n nVar;
        boolean z3;
        String str;
        String concat;
        StringBuilder sb2;
        int i10;
        float f10;
        boolean z10;
        int i11;
        int i12 = this.P;
        Object obj2 = this.Q;
        switch (i12) {
            case 0:
                f4.x.c((f4.a0) obj, (String) ((c8.j) obj2).P);
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                w3 w3Var = (w3) obj2;
                w3Var.show();
                return new c.b(7, w3Var);
            case Logger.VERBOSE /* 2 */:
                i4.m0 m0Var = (i4.m0) obj2;
                i4.e eVar = (i4.e) obj;
                i4.b bVar = (i4.b) eVar.f4692a;
                if (bVar instanceof i4.m) {
                    i4.m mVar = (i4.m) bVar;
                    if (mVar.f4767b == null) {
                        return i4.e.a(eVar, new i4.m(mVar.f4766a, m0Var), 0, 14);
                    }
                }
                if (bVar instanceof i4.l) {
                    i4.l lVar = (i4.l) bVar;
                    if (lVar.f4760b == null) {
                        return i4.e.a(eVar, new i4.l(lVar.f4759a, m0Var), 0, 14);
                    }
                    return eVar;
                }
                return eVar;
            case Logger.DEBUG /* 3 */:
                return new c.b(8, (j8) obj2);
            case Logger.INFO /* 4 */:
                ((f3.l0) obj).d(((Number) ((k2.u2) obj2).getValue()).floatValue());
                return c8.a0.f1343a;
            case 5:
                m2.e eVar2 = (m2.e) obj2;
                Object[] objArr = eVar2.P;
                int i13 = eVar2.R;
                for (int i14 = 0; i14 < i13; i14++) {
                    ((v3.o0) objArr[i14]).e();
                }
                return c8.a0.f1343a;
            case 6:
                ((k2.z) obj2).z(obj);
                return c8.a0.f1343a;
            case 7:
                k2.x1 x1Var = (k2.x1) obj2;
                Throwable th = (Throwable) obj;
                CancellationException cancellationException = new CancellationException("Recomposer effect job completed");
                cancellationException.initCause(th);
                synchronized (x1Var.f5696c) {
                    try {
                        d9.b1 b1Var = x1Var.f5697d;
                        if (b1Var != null) {
                            g9.d0 d0Var = x1Var.f5713u;
                            k2.v1 v1Var = k2.v1.Q;
                            d0Var.getClass();
                            d0Var.h(null, v1Var);
                            b1Var.e(cancellationException);
                            x1Var.f5710r = null;
                            b1Var.m(new d2.d0(21, x1Var, th));
                        } else {
                            x1Var.e = cancellationException;
                            g9.d0 d0Var2 = x1Var.f5713u;
                            k2.v1 v1Var2 = k2.v1.P;
                            d0Var2.getClass();
                            d0Var2.h(null, v1Var2);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return c8.a0.f1343a;
            case 8:
                y0.i0 i0Var = (y0.i0) obj2;
                if (obj instanceof w2.z) {
                    ((w2.z) obj).g(4);
                }
                i0Var.a(obj);
                return c8.a0.f1343a;
            case j1.d.f4947d /* 9 */:
                l1.m mVar2 = (l1.m) obj2;
                return mVar2.e(mVar2.f6017d, ((Integer) obj).intValue());
            case j1.d.f4948f /* 10 */:
                l1.w wVar = (l1.w) obj2;
                float f11 = -((Float) obj).floatValue();
                if ((f11 < 0.0f && !wVar.c()) || (f11 > 0.0f && !wVar.a())) {
                    f11 = 0.0f;
                } else {
                    if (Math.abs(wVar.f6090h) > 0.5f) {
                        i1.b.c("entered drag with non-zero pending scroll");
                    }
                    wVar.f6087d = true;
                    float f12 = wVar.f6090h + f11;
                    wVar.f6090h = f12;
                    if (Math.abs(f12) > 0.5f) {
                        float f13 = wVar.f6090h;
                        int round = Math.round(f13);
                        l1.p c10 = ((l1.p) wVar.f6088f.getValue()).c(round, !wVar.f6085b);
                        if (c10 != null && (pVar = wVar.f6086c) != null) {
                            l1.p c11 = pVar.c(round, true);
                            if (c11 != null) {
                                wVar.f6086c = c11;
                            } else {
                                c10 = null;
                            }
                        }
                        if (c10 != null) {
                            wVar.g(c10, wVar.f6085b, true);
                            wVar.f6104v.setValue(c8.a0.f1343a);
                            wVar.i(f13 - wVar.f6090h, c10);
                        } else {
                            x3.f0 f0Var = wVar.f6093k;
                            if (f0Var != null) {
                                f0Var.k();
                            }
                            wVar.i(f13 - wVar.f6090h, wVar.h());
                        }
                    }
                    if (Math.abs(wVar.f6090h) > 0.5f) {
                        f11 -= wVar.f6090h;
                        wVar.f6090h = 0.0f;
                    }
                }
                return Float.valueOf(-f11);
            case 11:
                ((l9.c) obj2).f(null);
                return c8.a0.f1343a;
            case 12:
                return Integer.valueOf(((f3.g) obj2).s(((Integer) obj).intValue()));
            case 13:
                m1.v vVar = (m1.v) obj2;
                float f14 = -((Float) obj).floatValue();
                if ((f14 < 0.0f && !vVar.c()) || (f14 > 0.0f && !vVar.a())) {
                    f14 = 0.0f;
                } else {
                    if (Math.abs(vVar.f6547g) > 0.5f) {
                        i1.b.c("entered drag with non-zero pending scroll");
                    }
                    float f15 = vVar.f6547g + f14;
                    vVar.f6547g = f15;
                    if (Math.abs(f15) > 0.5f) {
                        float f16 = vVar.f6547g;
                        int I = u8.b.I(f16);
                        m1.n c12 = ((m1.n) vVar.e.getValue()).c(I, !vVar.f6543b);
                        if (c12 != null && (nVar = vVar.f6544c) != null) {
                            m1.n c13 = nVar.c(I, true);
                            if (c13 != null) {
                                vVar.f6544c = c13;
                            } else {
                                c12 = null;
                            }
                        }
                        if (c12 != null) {
                            vVar.f(c12, vVar.f6543b, true);
                            vVar.f6558r.setValue(c8.a0.f1343a);
                            vVar.h(f16 - vVar.f6547g, c12);
                        } else {
                            x3.f0 f0Var2 = vVar.f6550j;
                            if (f0Var2 != null) {
                                f0Var2.k();
                            }
                            vVar.h(f16 - vVar.f6547g, vVar.g());
                        }
                    }
                    if (Math.abs(vVar.f6547g) > 0.5f) {
                        f14 -= vVar.f6547g;
                        vVar.f6547g = 0.0f;
                    }
                }
                return Float.valueOf(-f14);
            case 14:
                m4.h0 h0Var = (m4.h0) obj;
                return ((m4.q) obj2).a(new m4.h0(null, h0Var.f6580b, h0Var.f6581c, h0Var.f6582d, h0Var.e)).getValue();
            case j1.d.f4950h /* 15 */:
                return new c.b(9, (n1.y) obj2);
            case 16:
                return new c.b(11, (n1.k0) obj2);
            case 17:
                v2.g gVar = (v2.g) obj2;
                if (gVar != null) {
                    z3 = gVar.c(obj);
                } else {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case 18:
                n4.g gVar2 = (n4.g) obj;
                if (((n4.g) obj2) == gVar2) {
                    str = " > ";
                } else {
                    str = "   ";
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                if (gVar2 instanceof n4.a) {
                    sb2 = new StringBuilder("CommitTextCommand(text.length=");
                    n4.a aVar = (n4.a) gVar2;
                    sb2.append(aVar.f6818a.Q.length());
                    sb2.append(", newCursorPosition=");
                    i10 = aVar.f6819b;
                } else if (gVar2 instanceof n4.t) {
                    sb2 = new StringBuilder("SetComposingTextCommand(text.length=");
                    n4.t tVar = (n4.t) gVar2;
                    sb2.append(tVar.f6866a.Q.length());
                    sb2.append(", newCursorPosition=");
                    i10 = tVar.f6867b;
                } else {
                    if (gVar2 instanceof n4.s) {
                        concat = ((n4.s) gVar2).toString();
                    } else if (gVar2 instanceof n4.e) {
                        concat = ((n4.e) gVar2).toString();
                    } else if (gVar2 instanceof n4.f) {
                        concat = ((n4.f) gVar2).toString();
                    } else if (gVar2 instanceof n4.u) {
                        concat = ((n4.u) gVar2).toString();
                    } else if (gVar2 instanceof n4.h) {
                        concat = "FinishComposingTextCommand()";
                    } else if (gVar2 instanceof n4.d) {
                        concat = "DeleteAllCommand()";
                    } else {
                        String b10 = s8.u.a(gVar2.getClass()).b();
                        if (b10 == null) {
                            b10 = "{anonymous EditCommand}";
                        }
                        concat = "Unknown EditCommand: ".concat(b10);
                    }
                    sb3.append(concat);
                    return sb3.toString();
                }
                concat = a1.a.o(sb2, i10, ')');
                sb3.append(concat);
                return sb3.toString();
            case 19:
                float floatValue = ((Float) obj).floatValue();
                o1.b bVar2 = ((o1.f0) obj2).f6988b;
                if (bVar2.o() != 0) {
                    f10 = floatValue / bVar2.o();
                } else {
                    f10 = 0.0f;
                }
                bVar2.f6961s.i(bVar2.k(((k2.g1) bVar2.f6947d.f7035c).h() + u8.b.I(f10)));
                return c8.a0.f1343a;
            case 20:
                ((f4.a0) obj).a(d2.s0.f2741c, new d2.r0(s1.e0.P, ((d2.p) obj2).a(), d2.q0.Q, true));
                return c8.a0.f1343a;
            case 21:
                s1.f1 f1Var = (s1.f1) obj2;
                float floatValue2 = ((Float) obj).floatValue();
                k2.f1 f1Var2 = f1Var.f8305a;
                float h6 = f1Var2.h() + floatValue2;
                k2.f1 f1Var3 = f1Var.f8306b;
                if (h6 > f1Var3.h()) {
                    floatValue2 = f1Var3.h() - f1Var2.h();
                } else if (h6 < 0.0f) {
                    floatValue2 = -f1Var2.h();
                }
                f1Var2.i(f1Var2.h() + floatValue2);
                return Float.valueOf(floatValue2);
            case 22:
                return ((z.s) obj2).f10557m;
            case 23:
                v2.g gVar3 = ((v2.e) obj2).R;
                if (gVar3 != null) {
                    z10 = gVar3.c(obj);
                } else {
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            case 24:
                w2.u uVar = (w2.u) obj2;
                synchronized (uVar.f9186g) {
                    w2.t tVar2 = uVar.f9188i;
                    s8.j.c(tVar2);
                    Object obj3 = tVar2.f9170b;
                    s8.j.c(obj3);
                    int i15 = tVar2.f9172d;
                    y0.c0 c0Var = tVar2.f9171c;
                    if (c0Var == null) {
                        c0Var = new y0.c0();
                        tVar2.f9171c = c0Var;
                        tVar2.f9173f.m(obj3, c0Var);
                    }
                    tVar2.b(obj, i15, obj3, c0Var);
                }
                return c8.a0.f1343a;
            case 25:
                Drawable drawable = (Drawable) obj2;
                h3.e eVar3 = (h3.e) obj;
                f3.r n9 = eVar3.G().n();
                drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (eVar3.c() >> 32)), (int) Float.intBitsToFloat((int) (eVar3.c() & 4294967295L)));
                drawable.draw(f3.b.a(n9));
                return c8.a0.f1343a;
            case 26:
                y1.c cVar = (y1.c) obj2;
                cVar.f9628f0.e((u1.a) obj, x3.l.h(cVar, y3.k0.f9746b));
                return c8.a0.f1343a;
            case 27:
                ((r8.c) obj).g((u1.a) obj2);
                return c8.a0.f1343a;
            case 28:
                k1 k1Var = (k1) obj2;
                x3.a2 a2Var = (x3.a2) obj;
                if (a2Var instanceof y1.a) {
                    k1Var.g(((y1.a) a2Var).f9626d0);
                    return Boolean.TRUE;
                }
                throw new IllegalStateException("TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode.");
            default:
                y7.o1 o1Var = (y7.o1) obj2;
                y7.g2 g2Var = (y7.g2) obj;
                s8.j.f("db", g2Var);
                long[] jArr = new long[1024];
                int i16 = o1Var.f10123b;
                int i17 = 1;
                int i18 = 0;
                if (i16 >= 0) {
                    int i19 = 0;
                    int i20 = 0;
                    while (true) {
                        int i21 = (i17 << i19) - i17;
                        for (y7.s2 s2Var : y7.j.c(o1Var.f10122a, i19)) {
                            y7.o2 g5 = g2Var.g("SELECT tile_column, tile_row FROM tiles WHERE zoom_level=? AND tile_column BETWEEN ? AND ? AND tile_row BETWEEN ? AND ?");
                            g5.b(i17, i19);
                            g5.b(2, s2Var.f10195b);
                            g5.b(3, s2Var.f10196c);
                            g5.b(4, i21 - s2Var.e);
                            g5.b(5, i21 - s2Var.f10197d);
                            while (g5.i()) {
                                try {
                                    long f17 = (g5.f(i18) << 24) | (i19 << 48) | (i21 - g5.f(i17));
                                    if (i20 == jArr.length) {
                                        jArr = Arrays.copyOf(jArr, i20 * 2);
                                        s8.j.e("copyOf(...)", jArr);
                                    }
                                    int i22 = i20 + 1;
                                    jArr[i20] = f17;
                                    i20 = i22;
                                    i17 = 1;
                                    i18 = 0;
                                } catch (Throwable th3) {
                                    g5.g();
                                    throw th3;
                                }
                            }
                            g5.g();
                            i17 = 1;
                            i18 = 0;
                        }
                        if (i19 != i16) {
                            i19++;
                            i17 = 1;
                            i18 = 0;
                        } else {
                            i11 = i20;
                        }
                    }
                } else {
                    i11 = 0;
                }
                long[] copyOf = Arrays.copyOf(jArr, i11);
                s8.j.e("copyOf(...)", copyOf);
                if (copyOf.length > 1) {
                    Arrays.sort(copyOf);
                }
                return copyOf;
        }
    }

    public /* synthetic */ k1(int i10, Object obj, Object obj2) {
        this.P = i10;
        this.Q = obj;
    }
}
