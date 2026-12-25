package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class x implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ k2.z0 Q;

    public /* synthetic */ x(k2.z0 z0Var, int i10) {
        this.P = i10;
        this.Q = z0Var;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        String F1;
        Object D;
        int i10 = this.P;
        Object obj2 = null;
        String F12 = null;
        c8.a0 a0Var = c8.a0.f1343a;
        k2.z0 z0Var = this.Q;
        switch (i10) {
            case 0:
                Object obj3 = (String) obj;
                s8.j.f("it", obj3);
                z0Var.setValue(obj3);
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                Object obj4 = (String) obj;
                s8.j.f("it", obj4);
                z0Var.setValue(obj4);
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                Object obj5 = (String) obj;
                s8.j.f("it", obj5);
                z0Var.setValue(obj5);
                return a0Var;
            case Logger.DEBUG /* 3 */:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                z0Var.setValue(bool);
                return a0Var;
            case Logger.INFO /* 4 */:
                String str = (String) obj;
                s8.j.f("it", str);
                z0Var.setValue(a9.n.x0(2000, str));
                return a0Var;
            case 5:
                Object obj6 = (String) obj;
                s8.j.f("it", obj6);
                z0Var.setValue(obj6);
                return a0Var;
            case 6:
                Object obj7 = (String) obj;
                s8.j.f("it", obj7);
                z0Var.setValue(obj7);
                return a0Var;
            case 7:
                Object obj8 = (String) obj;
                s8.j.f("it", obj8);
                z0Var.setValue(obj8);
                return a0Var;
            case 8:
                Object obj9 = (String) obj;
                s8.j.f("it", obj9);
                z0Var.setValue(obj9);
                return a0Var;
            case j1.d.f4947d /* 9 */:
                String str2 = (String) obj;
                s8.j.f("it", str2);
                z0Var.setValue(a9.n.x0(600, str2));
                return a0Var;
            case j1.d.f4948f /* 10 */:
                String str3 = (String) obj;
                s8.j.f("id", str3);
                fe feVar = fe.f1630a;
                Iterator it = fe.m().iterator();
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        if (s8.j.b(((ni) next).f1955a.toString(), str3)) {
                            obj2 = next;
                        }
                    }
                }
                z0Var.setValue((ni) obj2);
                return a0Var;
            case 11:
                String str4 = (String) obj;
                s8.j.f("it", str4);
                x5.M(z0Var, z8.a((z8) z0Var.getValue(), str4, null, null, null, null, null, null, null, 254));
                return a0Var;
            case 12:
                String str5 = (String) obj;
                s8.j.f("it", str5);
                x5.M(z0Var, z8.a((z8) z0Var.getValue(), null, null, null, null, null, str5, null, null, 223));
                return a0Var;
            case 13:
                String str6 = (String) obj;
                s8.j.f("it", str6);
                x5.M(z0Var, z8.a((z8) z0Var.getValue(), null, str6, null, null, null, null, null, null, 253));
                return a0Var;
            case 14:
                String str7 = (String) obj;
                s8.j.f("it", str7);
                x5.M(z0Var, z8.a((z8) z0Var.getValue(), null, null, str7, null, null, null, null, null, 251));
                return a0Var;
            case j1.d.f4950h /* 15 */:
                String str8 = (String) obj;
                s8.j.f("it", str8);
                x5.M(z0Var, z8.a((z8) z0Var.getValue(), null, null, null, str8, null, null, null, null, 247));
                return a0Var;
            case 16:
                String str9 = (String) obj;
                s8.j.f("it", str9);
                x5.M(z0Var, z8.a((z8) z0Var.getValue(), null, null, null, null, str9, null, null, null, 239));
                return a0Var;
            case 17:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                z0Var.setValue(bool2);
                return a0Var;
            case 18:
                f4.a0 a0Var2 = (f4.a0) obj;
                s8.j.f("$this$clearAndSetSemantics", a0Var2);
                if (((Boolean) z0Var.getValue()).booleanValue()) {
                    F1 = e9.F1("Stop rhythm", new Object[0], null, null, 28);
                } else {
                    F1 = e9.F1("Start rhythm", new Object[0], null, null, 28);
                }
                f4.x.c(a0Var2, F1);
                return a0Var;
            case 19:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                z0Var.setValue(Boolean.FALSE);
                k2.j1 j1Var = rk.f2143a;
                if (!booleanValue) {
                    F12 = e9.F1("Could not reach oxdev.net. Try again when you have internet.", new Object[0], null, null, 28);
                } else if (zo.b() == null) {
                    F12 = e9.F1("You have the newest version.", new Object[0], null, null, 28);
                }
                rk.c(F12);
                return a0Var;
            case 20:
                String str10 = (String) obj;
                s8.j.f("it", str10);
                z0Var.setValue(a9.n.x0(14, str10));
                return a0Var;
            case 21:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                z0Var.setValue(bool3);
                return a0Var;
            case 22:
                String str11 = (String) obj;
                s8.j.f("k", str11);
                if (((Set) z0Var.getValue()).contains(str11)) {
                    D = d8.h0.A((Set) z0Var.getValue(), str11);
                } else {
                    D = d8.h0.D((Set) z0Var.getValue(), str11);
                }
                z0Var.setValue(D);
                ka.a(2);
                return a0Var;
            case 23:
                s8.j.f("$this$DisposableEffect", (k2.i0) obj);
                return new c.b(4, z0Var);
            case 24:
                z0Var.setValue((y7.o1) obj);
                return a0Var;
            case 25:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                z0Var.setValue(bool4);
                return a0Var;
            case 26:
                Object obj10 = (ni) obj;
                s8.j.f("it", obj10);
                z0Var.setValue(obj10);
                return a0Var;
            case 27:
                String str12 = (String) obj;
                s8.j.f("it", str12);
                z0Var.setValue(ni.a((ni) z0Var.getValue(), str12, null, null, 61));
                return a0Var;
            case 28:
                String str13 = (String) obj;
                s8.j.f("it", str13);
                z0Var.setValue(ni.a((ni) z0Var.getValue(), null, null, str13, 47));
                return a0Var;
            default:
                hf hfVar = (hf) obj;
                s8.j.f("n", hfVar);
                List<hf> list = (List) z0Var.getValue();
                ArrayList arrayList = new ArrayList(d8.p.T(list, 10));
                for (hf hfVar2 : list) {
                    if (s8.j.b(hfVar2.f1728a, hfVar.f1728a)) {
                        hfVar2 = hfVar;
                    }
                    arrayList.add(hfVar2);
                }
                e9.d0(z0Var, arrayList);
                return a0Var;
        }
    }
}
