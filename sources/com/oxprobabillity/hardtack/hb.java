package com.oxprobabillity.hardtack;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class hb {
    public static final hb P;
    public static final hb Q;
    public static final /* synthetic */ hb[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, com.oxprobabillity.hardtack.hb] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, com.oxprobabillity.hardtack.hb] */
    static {
        ?? r02 = new Enum("app", 0);
        P = r02;
        ?? r12 = new Enum("guides", 1);
        Q = r12;
        hb[] hbVarArr = {r02, r12};
        R = hbVarArr;
        f2.e.t(hbVarArr);
    }

    public static hb valueOf(String str) {
        return (hb) Enum.valueOf(hb.class, str);
    }

    public static hb[] values() {
        return (hb[]) R.clone();
    }
}
