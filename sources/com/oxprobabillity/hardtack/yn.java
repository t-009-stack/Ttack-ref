package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class yn implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ String R;

    public /* synthetic */ yn(String str, String str2, int i10) {
        this.P = i10;
        this.Q = str;
        this.R = str2;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        f4.a0 a0Var = (f4.a0) obj;
        switch (this.P) {
            case 0:
                s8.j.f("$this$clearAndSetSemantics", a0Var);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.Q);
                sb2.append(" ");
                String str = this.R;
                sb2.append(str);
                f4.x.c(a0Var, sb2.toString());
                f4.x.f(a0Var, 0);
                a0Var.a(f4.m.f3638b, new f4.a(null, new v(18, str, false)));
                break;
            default:
                f4.x.c(a0Var, this.Q + ", " + this.R);
                break;
        }
        return c8.a0.f1343a;
    }
}
