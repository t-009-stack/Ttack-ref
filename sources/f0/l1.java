package f0;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class l1 implements androidx.lifecycle.c0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3236a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3237b;

    public /* synthetic */ l1(int i10, Object obj) {
        this.f3236a = i10;
        this.f3237b = obj;
    }

    @Override // androidx.lifecycle.c0
    public final void a(Object obj) {
        HashMap hashMap;
        int i10 = this.f3236a;
        Object obj2 = this.f3237b;
        switch (i10) {
            case 0:
                a8.u0 u0Var = (a8.u0) obj2;
                m1 m1Var = (m1) obj;
                synchronized (((HashMap) u0Var.Q)) {
                    hashMap = new HashMap((HashMap) u0Var.Q);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    ((Executor) entry.getValue()).execute(new a3.d(10, entry, m1Var));
                }
                return;
            default:
                ((a8.m) obj2).g(obj);
                return;
        }
    }
}
