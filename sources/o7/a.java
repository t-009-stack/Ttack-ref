package o7;

import java.util.Objects;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final n7.b f7077a;

    /* renamed from: b, reason: collision with root package name */
    public final n7.b f7078b;

    /* renamed from: c, reason: collision with root package name */
    public final n7.c f7079c;

    public a(n7.b bVar, n7.b bVar2, n7.c cVar) {
        this.f7077a = bVar;
        this.f7078b = bVar2;
        this.f7079c = cVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!Objects.equals(this.f7077a, aVar.f7077a) || !Objects.equals(this.f7078b, aVar.f7078b) || !Objects.equals(this.f7079c, aVar.f7079c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f7079c) ^ (Objects.hashCode(this.f7077a) ^ Objects.hashCode(this.f7078b));
    }

    public final String toString() {
        Object valueOf;
        StringBuilder sb2 = new StringBuilder("[ ");
        sb2.append(this.f7077a);
        sb2.append(" , ");
        sb2.append(this.f7078b);
        sb2.append(" : ");
        n7.c cVar = this.f7079c;
        if (cVar == null) {
            valueOf = "null";
        } else {
            valueOf = Integer.valueOf(cVar.f6900a);
        }
        sb2.append(valueOf);
        sb2.append(" ]");
        return sb2.toString();
    }
}
