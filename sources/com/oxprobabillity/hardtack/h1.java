package com.oxprobabillity.hardtack;

import java.util.List;
import java.util.Set;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h1 {
    public static final lp P;
    public static final List Q;
    public static final Set R;
    public static final Set S;
    public static final h1 T;
    public static final h1 U;
    public static final /* synthetic */ h1[] V;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, com.oxprobabillity.hardtack.h1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.oxprobabillity.hardtack.lp] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, com.oxprobabillity.hardtack.h1] */
    static {
        ?? r02 = new Enum("medical", 0);
        T = r02;
        ?? r12 = new Enum("danger", 1);
        U = r12;
        h1[] h1VarArr = {r02, r12};
        V = h1VarArr;
        f2.e.t(h1VarArr);
        P = new Object();
        Q = z.c.K("medic", "health", "nhs.uk", "mdwiki", "disease", "nurs", "pharma", "wikem", "surger", "zimgit-post", "hardtack_");
        R = d8.l.q0(new String[]{"morse-code", "talking-no-network", "satellite-no-network", "radio-basics", "save-documents", "phone-battery-days", "rumors-scams", "neighbors", "reading-map", "find-north-sun", "find-north-stars", "distance-daylight", "family-plan"});
        S = d8.l.q0(new String[]{"children-cope", "older-disabled", "panic-stress", "caring-for-sick", "dealing-with-death", "pandemic", "waste-disease"});
    }

    public static h1 valueOf(String str) {
        return (h1) Enum.valueOf(h1.class, str);
    }

    public static h1[] values() {
        return (h1[]) V.clone();
    }

    public final String a() {
        if (this == T) {
            return e9.F1("For information only, not medical advice. You alone are responsible for what you do with it.", new Object[0], null, null, 28);
        }
        return e9.F1("For information only. You alone are responsible for what you do with it.", new Object[0], null, null, 28);
    }
}
