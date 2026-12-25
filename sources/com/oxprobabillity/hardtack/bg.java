package com.oxprobabillity.hardtack;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class bg {
    public static final lp S;
    public static final bg T;
    public static final bg U;
    public static final bg V;
    public static final /* synthetic */ bg[] W;
    public static final /* synthetic */ k8.b X;
    public final String P;
    public final String Q;
    public final y7.s0[] R;

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, com.oxprobabillity.hardtack.lp] */
    static {
        bg bgVar = new bg("hospital", 0, "Hospital", "cross.fill", y7.s0.T, y7.s0.U);
        T = bgVar;
        bg bgVar2 = new bg("water", 1, "Water", "drop.fill", y7.s0.f10167a0, y7.s0.f10168b0);
        U = bgVar2;
        bg bgVar3 = new bg("pharmacy", 2, "Pharmacy", "pills.fill", y7.s0.W);
        bg bgVar4 = new bg("shelter", 3, "Shelter", "house.lodge.fill", y7.s0.f10169c0);
        V = bgVar4;
        bg[] bgVarArr = {bgVar, bgVar2, bgVar3, bgVar4, new bg("food", 4, "Food", "cart.fill", y7.s0.f10179m0), new bg("police", 5, "Police, fire", "shield.fill", y7.s0.f10173g0, y7.s0.f10174h0), new bg("fuel", 6, "Fuel", "fuelpump.fill", y7.s0.f10184r0), new bg("aed", 7, "Defibrillator", "bolt.heart.fill", y7.s0.X), new bg("toilets", 8, "Toilets", "toilet.fill", y7.s0.f10187u0), new bg("tools", 9, "Hardware store", "hammer.fill", y7.s0.f10182p0), new bg("camp", 10, "Campsite", "tent.fill", y7.s0.f10171e0)};
        W = bgVarArr;
        X = f2.e.t(bgVarArr);
        S = new Object();
    }

    public bg(String str, int i10, String str2, String str3, y7.s0... s0VarArr) {
        this.P = str2;
        this.Q = str3;
        this.R = s0VarArr;
    }

    public static bg valueOf(String str) {
        return (bg) Enum.valueOf(bg.class, str);
    }

    public static bg[] values() {
        return (bg[]) W.clone();
    }

    public final String a() {
        return e9.F1(this.P, new Object[0], null, null, 28);
    }
}
