package q9;

import com.oxprobabillity.hardtack.zl;
import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v implements m9.a {

    /* renamed from: a, reason: collision with root package name */
    public final Enum[] f7803a;

    /* renamed from: b, reason: collision with root package name */
    public final c8.o f7804b;

    public v(String str, Enum[] enumArr) {
        s8.j.f("values", enumArr);
        this.f7803a = enumArr;
        this.f7804b = z.c.I(new zl(18, this, str));
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        Enum r52 = (Enum) obj;
        s8.j.f("value", r52);
        Enum[] enumArr = this.f7803a;
        int j02 = d8.l.j0(enumArr, r52);
        if (j02 != -1) {
            o9.e d10 = d();
            oVar.getClass();
            s8.j.f("enumDescriptor", d10);
            oVar.u(d10.e(j02));
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(r52);
        sb2.append(" is not a valid enum ");
        sb2.append(d().b());
        sb2.append(", must be one of ");
        String arrays = Arrays.toString(enumArr);
        s8.j.e("toString(...)", arrays);
        sb2.append(arrays);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        int p5 = bVar.p(d());
        Enum[] enumArr = this.f7803a;
        if (p5 >= 0 && p5 < enumArr.length) {
            return enumArr[p5];
        }
        throw new IllegalArgumentException(p5 + " is not among valid " + d().b() + " enum values, values size is " + enumArr.length);
    }

    @Override // m9.a
    public final o9.e d() {
        return (o9.e) this.f7804b.getValue();
    }

    public final String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + d().b() + '>';
    }
}
