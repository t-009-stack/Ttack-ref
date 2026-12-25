package j3;

import f3.f;
import f3.m;
import h3.e;
import s8.j;
import u4.l;
import x3.h0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends b {
    public final f e;

    /* renamed from: f, reason: collision with root package name */
    public final long f5445f;

    /* renamed from: g, reason: collision with root package name */
    public int f5446g = 1;

    /* renamed from: h, reason: collision with root package name */
    public final long f5447h;

    /* renamed from: i, reason: collision with root package name */
    public float f5448i;

    /* renamed from: j, reason: collision with root package name */
    public m f5449j;

    public a(f fVar, long j7) {
        int i10;
        int i11;
        this.e = fVar;
        this.f5445f = j7;
        if (((int) 0) >= 0 && ((int) 0) >= 0 && (i10 = (int) (j7 >> 32)) >= 0 && (i11 = (int) (4294967295L & j7)) >= 0 && i10 <= fVar.f3526a.getWidth() && i11 <= fVar.f3526a.getHeight()) {
            this.f5447h = j7;
            this.f5448i = 1.0f;
            return;
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    @Override // j3.b
    public final void a(float f10) {
        this.f5448i = f10;
    }

    @Override // j3.b
    public final void b(m mVar) {
        this.f5449j = mVar;
    }

    @Override // j3.b
    public final long d() {
        return f2.b.G(this.f5447h);
    }

    @Override // j3.b
    public final void e(h0 h0Var) {
        h3.b bVar = h0Var.P;
        e.s(h0Var, this.e, this.f5445f, (Math.round(Float.intBitsToFloat((int) (bVar.c() >> 32))) << 32) | (Math.round(Float.intBitsToFloat((int) (bVar.c() & 4294967295L))) & 4294967295L), this.f5448i, this.f5449j, this.f5446g, 328);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (j.b(this.e, aVar.e) && u4.j.a(0L, 0L) && l.a(this.f5445f, aVar.f5445f) && this.f5446g == aVar.f5446g) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f5446g) + a1.a.g(this.f5445f, a1.a.g(0L, this.e.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("BitmapPainter(image=");
        sb2.append(this.e);
        sb2.append(", srcOffset=");
        sb2.append((Object) u4.j.d(0L));
        sb2.append(", srcSize=");
        sb2.append((Object) l.b(this.f5445f));
        sb2.append(", filterQuality=");
        int i10 = this.f5446g;
        if (i10 == 0) {
            str = "None";
        } else if (i10 == 1) {
            str = "Low";
        } else if (i10 == 2) {
            str = "Medium";
        } else if (i10 == 3) {
            str = "High";
        } else {
            str = "Unknown";
        }
        sb2.append((Object) str);
        sb2.append(')');
        return sb2.toString();
    }
}
