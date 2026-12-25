package com.oxprobabillity.hardtack;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e3 {
    public static final e3 P;
    public static final e3 Q;
    public static final /* synthetic */ e3[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oxprobabillity.hardtack.e3, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.oxprobabillity.hardtack.e3, java.lang.Enum] */
    static {
        ?? r02 = new Enum("user", 0);
        P = r02;
        ?? r12 = new Enum("assistant", 1);
        Q = r12;
        e3[] e3VarArr = {r02, r12};
        R = e3VarArr;
        f2.e.t(e3VarArr);
    }

    public static e3 valueOf(String str) {
        return (e3) Enum.valueOf(e3.class, str);
    }

    public static e3[] values() {
        return (e3[]) R.clone();
    }
}
