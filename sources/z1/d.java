package z1;

import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class d implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ d(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        int i10 = this.P;
        Object obj2 = this.Q;
        switch (i10) {
            case 0:
                return new c.b(17, (c) obj2);
            default:
                j.f("it", obj);
                return ((f.c) obj2).a();
        }
    }
}
