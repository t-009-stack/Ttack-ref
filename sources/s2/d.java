package s2;

import b1.j1;
import com.oxprobabillity.hardtack.j2;
import com.oxprobabillity.hardtack.z3;
import f1.g2;
import h2.k7;
import java.util.ArrayList;
import k2.r;
import k2.t1;
import s8.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements c {
    public final int P;
    public final boolean Q;
    public Object R;
    public t1 S;
    public ArrayList T;

    public d(Object obj, boolean z3, int i10) {
        this.P = i10;
        this.Q = z3;
        this.R = obj;
    }

    @Override // r8.f
    public final /* bridge */ /* synthetic */ Object c(Object obj, Object obj2, Object obj3) {
        return k(obj, (r) obj2, ((Number) obj3).intValue());
    }

    public final Object d(int i10, r rVar) {
        int a10;
        rVar.d0(this.P);
        n(rVar);
        if (rVar.g(this)) {
            a10 = i.a(2, 0);
        } else {
            a10 = i.a(1, 0);
        }
        int i11 = i10 | a10;
        Object obj = this.R;
        s8.j.d("null cannot be cast to non-null type kotlin.Function2<@[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>", obj);
        w.b(2, obj);
        Object e = ((r8.e) obj).e(rVar, Integer.valueOf(i11));
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new g2(2, this, d.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8, 1);
        }
        return e;
    }

    @Override // r8.e
    public final /* bridge */ /* synthetic */ Object e(Object obj, Object obj2) {
        return d(((Number) obj2).intValue(), (r) obj);
    }

    public final Object f(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, r rVar, int i10) {
        int a10;
        rVar.d0(this.P);
        n(rVar);
        if (rVar.g(this)) {
            a10 = i.a(2, 6);
        } else {
            a10 = i.a(1, 6);
        }
        Object obj5 = this.R;
        s8.j.d("null cannot be cast to non-null type kotlin.Function8<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"p3\")] kotlin.Any?, @[ParameterName(name = \"p4\")] kotlin.Any?, @[ParameterName(name = \"p5\")] kotlin.Any?, @[ParameterName(name = \"p6\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>", obj5);
        w.b(8, obj5);
        Object l10 = ((r8.j) obj5).l(obj, bool, obj2, obj3, obj4, rVar, Integer.valueOf(i10 | a10));
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new k7(this, obj, bool, obj2, obj3, obj4, i10);
        }
        return l10;
    }

    public final Object h(Object obj, Object obj2, r rVar, int i10) {
        int a10;
        rVar.d0(this.P);
        n(rVar);
        if (rVar.g(this)) {
            a10 = i.a(2, 2);
        } else {
            a10 = i.a(1, 2);
        }
        Object obj3 = this.R;
        s8.j.d("null cannot be cast to non-null type kotlin.Function4<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>", obj3);
        w.b(4, obj3);
        Object j7 = ((r8.g) obj3).j(obj, obj2, rVar, Integer.valueOf(a10 | i10));
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new j2(this, obj, obj2, i10, 10);
        }
        return j7;
    }

    @Override // r8.h
    public final /* bridge */ /* synthetic */ Object i(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return m((z1.b) obj, obj2, obj3, (r) obj4, ((Number) obj5).intValue());
    }

    @Override // r8.g
    public final /* bridge */ /* synthetic */ Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        return h(obj, obj2, (r) obj3, ((Number) obj4).intValue());
    }

    public final Object k(Object obj, r rVar, int i10) {
        int a10;
        rVar.d0(this.P);
        n(rVar);
        if (rVar.g(this)) {
            a10 = i.a(2, 1);
        } else {
            a10 = i.a(1, 1);
        }
        Object obj2 = this.R;
        s8.j.d("null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>", obj2);
        w.b(3, obj2);
        Object c10 = ((r8.f) obj2).c(obj, rVar, Integer.valueOf(a10 | i10));
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new j1(this, obj, i10, 16);
        }
        return c10;
    }

    @Override // r8.j
    public final /* bridge */ /* synthetic */ Object l(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, r rVar, Integer num) {
        return f(obj, bool, obj2, obj3, obj4, rVar, num.intValue());
    }

    public final Object m(z1.b bVar, Object obj, Object obj2, r rVar, int i10) {
        int a10;
        rVar.d0(this.P);
        n(rVar);
        if (rVar.g(this)) {
            a10 = i.a(2, 3);
        } else {
            a10 = i.a(1, 3);
        }
        Object obj3 = this.R;
        s8.j.d("null cannot be cast to non-null type kotlin.Function5<@[ParameterName(name = \"p1\")] kotlin.Any?, @[ParameterName(name = \"p2\")] kotlin.Any?, @[ParameterName(name = \"p3\")] kotlin.Any?, @[ParameterName(name = \"c\")] androidx.compose.runtime.Composer, @[ParameterName(name = \"changed\")] kotlin.Int, kotlin.Any?>", obj3);
        w.b(5, obj3);
        Object i11 = ((r8.h) obj3).i(bVar, obj, obj2, rVar, Integer.valueOf(a10 | i10));
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new z3(this, bVar, obj, obj2, i10);
        }
        return i11;
    }

    public final void n(r rVar) {
        t1 B;
        if (this.Q && (B = rVar.B()) != null) {
            rVar.getClass();
            B.f5677b |= 1;
            if (i.d(this.S, B)) {
                this.S = B;
                return;
            }
            ArrayList arrayList = this.T;
            if (arrayList == null) {
                ArrayList arrayList2 = new ArrayList();
                this.T = arrayList2;
                arrayList2.add(B);
                return;
            }
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (i.d((t1) arrayList.get(i10), B)) {
                    arrayList.set(i10, B);
                    return;
                }
            }
            arrayList.add(B);
        }
    }
}
