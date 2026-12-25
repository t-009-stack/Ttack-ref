package com.oxprobabillity.hardtack;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class on {
    public static final on P;
    public static final on Q;
    public static final /* synthetic */ on[] R;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, com.oxprobabillity.hardtack.on] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, com.oxprobabillity.hardtack.on] */
    static {
        ?? r02 = new Enum("chatML", 0);
        P = r02;
        ?? r12 = new Enum("gemma", 1);
        Q = r12;
        on[] onVarArr = {r02, r12};
        R = onVarArr;
        f2.e.t(onVarArr);
    }

    public static on valueOf(String str) {
        return (on) Enum.valueOf(on.class, str);
    }

    public static on[] values() {
        return (on[]) R.clone();
    }
}
