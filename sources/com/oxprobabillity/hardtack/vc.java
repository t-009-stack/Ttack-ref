package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class vc implements r8.c {
    public final /* synthetic */ int P;

    public /* synthetic */ vc(int i10) {
        this.P = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r8.c
    public final Object g(Object obj) {
        char c10;
        int i10;
        int i11 = this.P;
        int i12 = 1;
        int i13 = 2;
        c8.a0 a0Var = c8.a0.f1343a;
        switch (i11) {
            case 0:
                ((Boolean) obj).booleanValue();
                wc.f2330a.l();
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                ni niVar = (ni) obj;
                s8.j.f("it", niVar);
                String uuid = niVar.f1955a.toString();
                s8.j.e("toString(...)", uuid);
                return uuid;
            case Logger.VERBOSE /* 2 */:
                rd rdVar = rd.f2111a;
                y7.c3 c3Var = (y7.c3) y7.c3.T.get(((Integer) obj).intValue());
                s8.j.f("m", c3Var);
                rd.f2123n.setValue(c3Var);
                od odVar = (od) rd.f2122m.getValue();
                if (odVar != null) {
                    rd.d(odVar);
                }
                return a0Var;
            case Logger.DEBUG /* 3 */:
                return Integer.valueOf(((Integer) obj).intValue() / 4);
            case Logger.INFO /* 4 */:
                return Integer.valueOf(((Integer) obj).intValue() / 4);
            case 5:
                rd rdVar2 = rd.f2111a;
                ni niVar2 = (ni) obj;
                s8.j.f("it", niVar2);
                rd.s(niVar2);
                return a0Var;
            case 6:
                s8.j.f("$this$semantics", (f4.a0) obj);
                return a0Var;
            case 7:
                lh lhVar = (lh) obj;
                s8.j.f("it", lhVar);
                rk.b(lhVar);
                return a0Var;
            case 8:
                rd rdVar3 = rd.f2111a;
                String str = (String) obj;
                s8.j.f("it", str);
                rd.H.setValue(str);
                return a0Var;
            case j1.d.f4947d /* 9 */:
                rd rdVar4 = rd.f2111a;
                String str2 = (String) obj;
                s8.j.f("it", str2);
                rd.o(str2);
                return a0Var;
            case j1.d.f4948f /* 10 */:
                rd rdVar5 = rd.f2111a;
                rd.G.setValue((y7.o1) obj);
                return a0Var;
            case 11:
                return a0Var;
            case 12:
                a9.j jVar = (a9.j) obj;
                s8.j.f("it", jVar);
                return Boolean.valueOf(a9.u.R((String) ((a9.h) jVar.a()).get(2), "https:", false));
            case 13:
                a9.j jVar2 = (a9.j) obj;
                s8.j.f("m", jVar2);
                Integer T = a9.u.T((String) ((a9.h) jVar2.a()).get(1));
                if (T == null) {
                    return null;
                }
                return new c8.j(Integer.valueOf(T.intValue()), ((a9.h) jVar2.a()).get(2));
            case 14:
                c8.j jVar3 = (c8.j) obj;
                s8.j.f("it", jVar3);
                return (String) jVar3.Q;
            case j1.d.f4950h /* 15 */:
                return a9.u.H(f2.c.O((InputStream) obj));
            case 16:
                String str3 = (String) obj;
                s8.j.f("w", str3);
                List q02 = a9.n.q0(a9.n.y0(str3).toString(), new char[]{' '}, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : q02) {
                    if (((String) obj2).length() > 0) {
                        arrayList.add(obj2);
                    }
                }
                return d8.o.n0(arrayList, BuildConfig.FLAVOR, null, null, new vc(17), 30);
            case 17:
                String str4 = (String) obj;
                s8.j.f("it", str4);
                Character ch = (Character) pf.f2042b.get(str4);
                if (ch != null) {
                    c10 = ch.charValue();
                } else {
                    c10 = '?';
                }
                return String.valueOf(c10);
            case 18:
                return a9.u.H(f2.c.O((InputStream) obj));
            case 19:
                ((Boolean) obj).getClass();
                return a0Var;
            case 20:
                String str5 = (String) obj;
                s8.j.f("it", str5);
                uk.f2252a.getClass();
                uk.q(str5);
                return a0Var;
            case 21:
                String str6 = (String) obj;
                s8.j.f("it", str6);
                k2.j1 j1Var = ui.f2238a;
                ui.c(str6);
                return a0Var;
            case 22:
                a1.y yVar = (a1.y) obj;
                s8.j.f("$this$AnimatedContent", yVar);
                if (((fo) yVar.c()).compareTo((fo) yVar.b()) > 0) {
                    i10 = 1;
                } else {
                    i10 = -1;
                }
                List list = jb.f1817a;
                if (jb.f().f1660d) {
                    i12 = -1;
                }
                int i14 = i10 * i12;
                b1.u uVar = b1.a0.f561a;
                b1.y1 p5 = b1.e.p(340, 2, uVar);
                c cVar = new c(i14, i13);
                b1.z1 z1Var = a1.z0.f102a;
                a1.e1 e1Var = new a1.e1(new a1.r1((a1.g1) null, new a1.o1(new a1.y0(cVar, 2), p5), (a1.n0) null, (a1.l1) null, (LinkedHashMap) null, 125));
                a1.f1 f1Var = new a1.f1(new a1.r1((a1.g1) null, new a1.o1(new a1.y0(new c(i14, 3), 4), b1.e.p(340, 2, uVar)), (a1.n0) null, (a1.l1) null, (LinkedHashMap) (0 == true ? 1 : 0), 125));
                int i15 = a1.p.f71b;
                return new a1.o0(e1Var, f1Var);
            case 23:
                s8.j.f("$this$AnimatedContent", (a1.y) obj);
                a1.e1 a10 = a1.z0.a(b1.e.p(300, 6, null), 2);
                a1.f1 b10 = a1.z0.b(b1.e.p(300, 6, null), 2);
                int i16 = a1.p.f71b;
                return new a1.o0(a10, b10);
            case 24:
                Throwable th = (Throwable) obj;
                s8.j.f("it", th);
                return th.getCause();
            case 25:
                b8.b1 b1Var = (b8.b1) obj;
                s8.j.f("it", b1Var);
                return b1Var.f870a;
            case 26:
                String str7 = (String) obj;
                s8.j.f("it", str7);
                return "d".concat(str7);
            case 27:
                np npVar = (np) obj;
                s8.j.f("it", npVar);
                return npVar.f1970a;
            case 28:
                qh qhVar = (qh) obj;
                s8.j.f("it", qhVar);
                return "[" + qhVar.f2068a + "] " + qhVar.e + " (" + qhVar.f2072f + ")\n" + qhVar.f2073g;
            default:
                Long l10 = (Long) obj;
                l10.longValue();
                return l10;
        }
    }
}
