package j1;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h implements g, i {

    /* renamed from: a, reason: collision with root package name */
    public final float f4997a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f4998b;

    /* renamed from: c, reason: collision with root package name */
    public final r8.e f4999c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5000d;

    public h(float f10, boolean z3, r8.e eVar) {
        this.f4997a = f10;
        this.f4998b = z3;
        this.f4999c = eVar;
        this.f5000d = f10;
    }

    @Override // j1.g, j1.i
    public final float a() {
        return this.f5000d;
    }

    @Override // j1.g
    public final void b(u4.c cVar, int i10, int[] iArr, u4.m mVar, int[] iArr2) {
        boolean z3;
        int i11;
        int i12;
        if (iArr.length != 0) {
            int P = cVar.P(this.f4997a);
            if (this.f4998b && mVar == u4.m.Q) {
                z3 = true;
            } else {
                z3 = false;
            }
            u uVar = j.f5011a;
            if (!z3) {
                int length = iArr.length;
                int i13 = 0;
                i11 = 0;
                i12 = 0;
                int i14 = 0;
                while (i13 < length) {
                    int i15 = iArr[i13];
                    int min = Math.min(i11, i10 - i15);
                    iArr2[i14] = min;
                    int min2 = Math.min(P, (i10 - min) - i15);
                    int i16 = iArr2[i14] + i15 + min2;
                    i13++;
                    i12 = min2;
                    i11 = i16;
                    i14++;
                }
            } else {
                i11 = 0;
                i12 = 0;
                for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                    int i17 = iArr[length2];
                    int min3 = Math.min(i11, i10 - i17);
                    iArr2[length2] = min3;
                    i12 = Math.min(P, (i10 - min3) - i17);
                    i11 = iArr2[length2] + i17 + i12;
                }
            }
            int i18 = i11 - i12;
            r8.e eVar = this.f4999c;
            if (eVar != null && i18 < i10) {
                int intValue = ((Number) eVar.e(Integer.valueOf(i10 - i18), mVar)).intValue();
                int length3 = iArr2.length;
                for (int i19 = 0; i19 < length3; i19++) {
                    iArr2[i19] = iArr2[i19] + intValue;
                }
            }
        }
    }

    @Override // j1.i
    public final void c(u4.c cVar, int i10, int[] iArr, int[] iArr2) {
        b(cVar, i10, iArr, u4.m.P, iArr2);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof h) {
                h hVar = (h) obj;
                if (!u4.f.b(this.f4997a, hVar.f4997a) || this.f4998b != hVar.f4998b || !s8.j.b(this.f4999c, hVar.f4999c)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int f10 = a1.a.f(Float.hashCode(this.f4997a) * 31, 31, this.f4998b);
        r8.e eVar = this.f4999c;
        if (eVar == null) {
            hashCode = 0;
        } else {
            hashCode = eVar.hashCode();
        }
        return f10 + hashCode;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        if (this.f4998b) {
            str = BuildConfig.FLAVOR;
        } else {
            str = "Absolute";
        }
        sb2.append(str);
        sb2.append("Arrangement#spacedAligned(");
        sb2.append((Object) u4.f.c(this.f4997a));
        sb2.append(", ");
        sb2.append(this.f4999c);
        sb2.append(')');
        return sb2.toString();
    }
}
