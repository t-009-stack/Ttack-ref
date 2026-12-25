package r1;

import f3.f0;
import f3.g0;
import f3.o0;
import f3.y;
import s8.j;
import u4.m;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements o0 {

    /* renamed from: a, reason: collision with root package name */
    public final a f7863a;

    /* renamed from: b, reason: collision with root package name */
    public final a f7864b;

    /* renamed from: c, reason: collision with root package name */
    public final a f7865c;

    /* renamed from: d, reason: collision with root package name */
    public final a f7866d;

    public d(a aVar, a aVar2, a aVar3, a aVar4) {
        this.f7863a = aVar;
        this.f7864b = aVar2;
        this.f7865c = aVar3;
        this.f7866d = aVar4;
    }

    public static d b(d dVar, a aVar, a aVar2, a aVar3, a aVar4, int i10) {
        if ((i10 & 1) != 0) {
            aVar = dVar.f7863a;
        }
        if ((i10 & 2) != 0) {
            aVar2 = dVar.f7864b;
        }
        if ((i10 & 4) != 0) {
            aVar3 = dVar.f7865c;
        }
        if ((i10 & 8) != 0) {
            aVar4 = dVar.f7866d;
        }
        dVar.getClass();
        return new d(aVar, aVar2, aVar3, aVar4);
    }

    @Override // f3.o0
    public final y a(long j7, m mVar, u4.c cVar) {
        float f10;
        float f11;
        float a10 = this.f7863a.a(j7, cVar);
        float a11 = this.f7864b.a(j7, cVar);
        float a12 = this.f7865c.a(j7, cVar);
        float a13 = this.f7866d.a(j7, cVar);
        float b10 = e3.e.b(j7);
        float f12 = a10 + a13;
        if (f12 > b10) {
            float f13 = b10 / f12;
            a10 *= f13;
            a13 *= f13;
        }
        float f14 = a11 + a12;
        if (f14 > b10) {
            float f15 = b10 / f14;
            a11 *= f15;
            a12 *= f15;
        }
        if (a10 < 0.0f || a11 < 0.0f || a12 < 0.0f || a13 < 0.0f) {
            i1.b.a("Corner size in Px can't be negative(topStart = " + a10 + ", topEnd = " + a11 + ", bottomEnd = " + a12 + ", bottomStart = " + a13 + ")!");
        }
        if (a10 + a11 + a12 + a13 == 0.0f) {
            return new f0(g0.d.a(0L, j7));
        }
        e3.c a14 = g0.d.a(0L, j7);
        m mVar2 = m.P;
        if (mVar == mVar2) {
            f10 = a10;
        } else {
            f10 = a11;
        }
        long floatToRawIntBits = (Float.floatToRawIntBits(f10) << 32) | (Float.floatToRawIntBits(f10) & 4294967295L);
        if (mVar == mVar2) {
            a10 = a11;
        }
        long floatToRawIntBits2 = (Float.floatToRawIntBits(a10) << 32) | (Float.floatToRawIntBits(a10) & 4294967295L);
        if (mVar == mVar2) {
            f11 = a12;
        } else {
            f11 = a13;
        }
        long floatToRawIntBits3 = (Float.floatToRawIntBits(f11) << 32) | (Float.floatToRawIntBits(f11) & 4294967295L);
        if (mVar != mVar2) {
            a13 = a12;
        }
        return new g0(new e3.d(a14.f3042a, a14.f3043b, a14.f3044c, a14.f3045d, floatToRawIntBits, floatToRawIntBits2, floatToRawIntBits3, (Float.floatToRawIntBits(a13) << 32) | (Float.floatToRawIntBits(a13) & 4294967295L)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (j.b(this.f7863a, dVar.f7863a) && j.b(this.f7864b, dVar.f7864b) && j.b(this.f7865c, dVar.f7865c) && j.b(this.f7866d, dVar.f7866d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f7866d.hashCode() + ((this.f7865c.hashCode() + ((this.f7864b.hashCode() + (this.f7863a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.f7863a + ", topEnd = " + this.f7864b + ", bottomEnd = " + this.f7865c + ", bottomStart = " + this.f7866d + ')';
    }
}
