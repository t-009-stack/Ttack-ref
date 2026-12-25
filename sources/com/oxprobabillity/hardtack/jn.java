package com.oxprobabillity.hardtack;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class jn {
    public static final jn R;
    public static final jn S;
    public static final jn T;
    public static final jn U;
    public static final /* synthetic */ jn[] V;
    public static final /* synthetic */ k8.b W;
    public final String P;
    public final String Q;

    static {
        jn jnVar = new jn(0, "kit", "Home", "square.grid.2x2.fill");
        R = jnVar;
        jn jnVar2 = new jn(1, "library", "Library", "books.vertical.fill");
        S = jnVar2;
        jn jnVar3 = new jn(2, "map", "Map", "map.fill");
        T = jnVar3;
        jn jnVar4 = new jn(3, "ask", "Ask", "text.bubble.fill");
        U = jnVar4;
        jn[] jnVarArr = {jnVar, jnVar2, jnVar3, jnVar4, new jn(4, "tools", "Tools", "wrench.and.screwdriver.fill")};
        V = jnVarArr;
        W = f2.e.t(jnVarArr);
    }

    public jn(int i10, String str, String str2, String str3) {
        this.P = str2;
        this.Q = str3;
    }

    public static jn valueOf(String str) {
        return (jn) Enum.valueOf(jn.class, str);
    }

    public static jn[] values() {
        return (jn[]) V.clone();
    }
}
