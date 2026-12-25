package com.oxprobabillity.hardtack;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ib {
    public static final ib P;
    public static final ib Q;
    public static final ib R;
    public static final /* synthetic */ ib[] S;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, com.oxprobabillity.hardtack.ib] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, com.oxprobabillity.hardtack.ib] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, com.oxprobabillity.hardtack.ib] */
    static {
        ?? r02 = new Enum("latin", 0);
        P = r02;
        ?? r12 = new Enum("cyrillic", 1);
        Q = r12;
        ?? r22 = new Enum("other", 2);
        R = r22;
        ib[] ibVarArr = {r02, r12, r22};
        S = ibVarArr;
        f2.e.t(ibVarArr);
    }

    public static ib valueOf(String str) {
        return (ib) Enum.valueOf(ib.class, str);
    }

    public static ib[] values() {
        return (ib[]) S.clone();
    }
}
