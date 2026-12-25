package com.oxprobabillity.hardtack;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class cm implements r8.c {
    public final /* synthetic */ int P;

    public /* synthetic */ cm(int i10) {
        this.P = i10;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        int read;
        int i10 = this.P;
        boolean z3 = false;
        c8.a0 a0Var = c8.a0.f1343a;
        switch (i10) {
            case 0:
                f3.l0 l0Var = (f3.l0) obj;
                s8.j.f("$this$graphicsLayer", l0Var);
                l0Var.g(4.0f);
                l0Var.h(4.0f);
                l0Var.n(f3.y.h(0.0f, 0.0f));
                if (l0Var.f3547c0 != 1) {
                    l0Var.P |= 32768;
                    l0Var.f3547c0 = 1;
                }
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                c8.j jVar = (c8.j) obj;
                s8.j.f("it", jVar);
                return jVar.P.toString();
            case Logger.VERBOSE /* 2 */:
                List list = (List) obj;
                s8.j.f("it", list);
                return e9.h1(((Number) list.get(0)).doubleValue(), ((Number) list.get(1)).doubleValue());
            case Logger.DEBUG /* 3 */:
                List list2 = (List) obj;
                s8.j.f("it", list2);
                return new wm(e9.h1(((Number) list2.get(0)).doubleValue(), ((Number) list2.get(1)).doubleValue()), (int) ((Number) list2.get(2)).doubleValue());
            case Logger.INFO /* 4 */:
                f4.a0 a0Var2 = (f4.a0) obj;
                s8.j.f("$this$semantics", a0Var2);
                f4.x.b(a0Var2);
                return a0Var;
            case 5:
                String str = (String) obj;
                s8.j.f("it", str);
                uk.f2252a.getClass();
                uk.f2260j.E(uk.f2253b[7], str);
                return a0Var;
            case 6:
                s8.j.f("$this$AnimatedContent", (a1.y) obj);
                b1.y1 p5 = b1.e.p(260, 6, null);
                cm cmVar = new cm(11);
                b1.z1 z1Var = a1.z0.f102a;
                a1.e1 a10 = new a1.e1(new a1.r1((a1.g1) null, new a1.o1(new a1.y0(cmVar, 2), p5), (a1.n0) null, (a1.l1) null, (LinkedHashMap) null, 125)).a(a1.z0.a(b1.e.p(220, 6, null), 2));
                a1.f1 b10 = a1.z0.b(b1.e.p(120, 6, null), 2);
                int i11 = a1.p.f71b;
                return new a1.o0(a10, b10);
            case 7:
                s8.j.f("$this$AnimatedContent", (a1.y) obj);
                a1.e1 a11 = a1.z0.c(b1.e.p(220, 6, null), 0.85f).a(a1.z0.a(b1.e.p(220, 6, null), 2));
                a1.f1 b11 = a1.z0.b(b1.e.p(100, 6, null), 2);
                int i12 = a1.p.f71b;
                return new a1.o0(a11, b11);
            case 8:
                s8.j.f("$this$clearAndSetSemantics", (f4.a0) obj);
                return a0Var;
            case j1.d.f4947d /* 9 */:
                s8.j.f("$this$clearAndSetSemantics", (f4.a0) obj);
                return a0Var;
            case j1.d.f4948f /* 10 */:
                s8.j.f("$this$semantics", (f4.a0) obj);
                return a0Var;
            case 11:
                int intValue = ((Integer) obj).intValue();
                List list3 = jb.f1817a;
                if (jb.f().f1660d) {
                    intValue = -intValue;
                }
                return Integer.valueOf(intValue / 3);
            case 12:
                f4.a0 a0Var3 = (f4.a0) obj;
                s8.j.f("$this$semantics", a0Var3);
                f4.x.c(a0Var3, e9.F1("You are here", new Object[0], null, null, 28));
                return a0Var;
            case 13:
                s8.j.f("$this$semantics", (f4.a0) obj);
                return a0Var;
            case 14:
                InputStream inputStream = (InputStream) obj;
                k2.j1 j1Var = zo.f2448a;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[8192];
                while (byteArrayOutputStream.size() < 100000 && (read = inputStream.read(bArr)) >= 0) {
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                s8.j.e("toByteArray(...)", byteArray);
                return a9.u.H(byteArray);
            case j1.d.f4950h /* 15 */:
                ((x3.h0) obj).a();
                return a0Var;
            case 16:
                return a0Var;
            case 17:
                ((Long) obj).getClass();
                return a0Var;
            case 18:
                k2.o1 o1Var = (k2.o1) obj;
                int i13 = d1.k.f2528a;
                k2.v2 v2Var = y3.k0.f9746b;
                o1Var.getClass();
                Context context = (Context) k2.s.y(o1Var, v2Var);
                u4.c cVar = (u4.c) k2.s.y(o1Var, y3.e1.f9699h);
                d1.l1 l1Var = (d1.l1) k2.s.y(o1Var, d1.m1.f2555a);
                if (l1Var == null) {
                    return null;
                }
                return new d1.j(context, cVar, l1Var.f2542a, l1Var.f2543b);
            case 19:
                f4.i iVar = f4.i.f3617d;
                y8.d[] dVarArr = f4.x.f3704a;
                f4.z zVar = f4.v.f3679c;
                y8.d dVar = f4.x.f3704a[1];
                ((f4.a0) obj).a(zVar, iVar);
                return a0Var;
            case 20:
                return new d1.t1(((Integer) obj).intValue());
            case 21:
                e3.b bVar = (e3.b) obj;
                long j7 = bVar.f3041a;
                if ((9223372034707292159L & j7) != 9205357640488583168L) {
                    return new b1.p(Float.intBitsToFloat((int) (j7 >> 32)), Float.intBitsToFloat((int) (bVar.f3041a & 4294967295L)));
                }
                return d2.x0.f2796a;
            case 22:
                b1.p pVar = (b1.p) obj;
                return new e3.b((Float.floatToRawIntBits(pVar.f652a) << 32) | (Float.floatToRawIntBits(pVar.f653b) & 4294967295L));
            case 23:
                return new d2.h1(((Long) obj).longValue());
            case 24:
                h8.f fVar = (h8.f) obj;
                if (!(fVar instanceof d9.t)) {
                    return null;
                }
                return (d9.t) fVar;
            case 25:
                k2.o1 o1Var2 = (k2.o1) obj;
                k2.v2 v2Var2 = y3.k0.f9746b;
                o1Var2.getClass();
                if (!((Context) k2.s.y(o1Var2, v2Var2)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    f1.d.f3343a.getClass();
                    return f1.c.f3336c;
                }
                return f1.f.f3360b;
            case 26:
                float f10 = f1.h0.f3364a;
                return a0Var;
            case 27:
                return Boolean.TRUE;
            case 28:
                r3.d0 d0Var = (r3.d0) obj;
                if (d0Var != null && d0Var.f7886a == 2) {
                    z3 = true;
                }
                return Boolean.valueOf(!z3);
            default:
                ((Float) obj).getClass();
                return a0Var;
        }
    }
}
