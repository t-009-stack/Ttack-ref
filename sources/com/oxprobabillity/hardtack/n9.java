package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n9 {
    public static final m9 Companion = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final String f1946a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1947b;

    public /* synthetic */ n9(int i10, String str, String str2) {
        if (1 != (i10 & 1)) {
            q9.q0.f(i10, 1, l9.f1895a.d());
            throw null;
        }
        this.f1946a = str;
        if ((i10 & 2) == 0) {
            this.f1947b = null;
        } else {
            this.f1947b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n9)) {
            return false;
        }
        n9 n9Var = (n9) obj;
        if (s8.j.b(this.f1946a, n9Var.f1946a) && s8.j.b(this.f1947b, n9Var.f1947b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.f1946a.hashCode() * 31;
        String str = this.f1947b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return s.y.d("Item(text=", this.f1946a, ", detail=", this.f1947b, ")");
    }

    public n9(String str, String str2) {
        s8.j.f("text", str);
        this.f1946a = str;
        this.f1947b = str2;
    }
}
