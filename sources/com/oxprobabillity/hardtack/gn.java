package com.oxprobabillity.hardtack;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class gn {
    public static final gn R;
    public static final gn S;
    public static final /* synthetic */ gn[] T;
    public static final /* synthetic */ k8.b U;
    public final String P;
    public final String Q;

    static {
        gn gnVar = new gn(0, "water", "Water", "drop.fill");
        R = gnVar;
        gn gnVar2 = new gn(1, "food", "Food", "fork.knife");
        S = gnVar2;
        gn[] gnVarArr = {gnVar, gnVar2, new gn(2, "medicine", "Medicine", "pills.fill"), new gn(3, "gear", "Gear", "backpack.fill")};
        T = gnVarArr;
        U = f2.e.t(gnVarArr);
    }

    public gn(int i10, String str, String str2, String str3) {
        this.P = str2;
        this.Q = str3;
    }

    public static gn valueOf(String str) {
        return (gn) Enum.valueOf(gn.class, str);
    }

    public static gn[] values() {
        return (gn[]) T.clone();
    }
}
