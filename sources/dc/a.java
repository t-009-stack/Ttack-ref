package dc;

import com.github.luben.zstd.BuildConfig;
import java.util.Arrays;
import l2.l0;
import org.maplibre.android.log.Logger;
import wb.f;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2997a;

    /* renamed from: b, reason: collision with root package name */
    public int f2998b;

    /* renamed from: c, reason: collision with root package name */
    public int f2999c;

    /* renamed from: d, reason: collision with root package name */
    public int f3000d;
    public Object e;

    public /* synthetic */ a() {
        this.f2997a = 2;
    }

    public static final void f(short[] sArr) {
        Arrays.fill(sArr, (short) 1024);
    }

    public int a(short[] sArr, int i10) {
        g();
        short s10 = sArr[i10];
        int i11 = (this.f2998b >>> 11) * s10;
        if (Integer.compareUnsigned(this.f2999c, i11) < 0) {
            this.f2998b = i11;
            sArr[i10] = (short) (s10 + ((2048 - s10) >>> 5));
            return 0;
        }
        this.f2998b -= i11;
        this.f2999c -= i11;
        sArr[i10] = (short) (s10 - (s10 >>> 5));
        return 1;
    }

    public int b(short[] sArr) {
        int i10 = 1;
        do {
            i10 = a(sArr, i10) | (i10 << 1);
        } while (i10 < sArr.length);
        return i10 - sArr.length;
    }

    public int c() {
        return this.f3000d - this.f2999c;
    }

    public int d(int i10) {
        return ((l0) this.e).f6143j[this.f2999c + i10];
    }

    public Object e(int i10) {
        return ((l0) this.e).f6145l[this.f3000d + i10];
    }

    public void g() {
        int i10 = this.f2998b;
        if (((-16777216) & i10) == 0) {
            try {
                int i11 = this.f2999c << 8;
                byte[] bArr = (byte[]) this.e;
                int i12 = this.f3000d;
                this.f3000d = i12 + 1;
                this.f2999c = i11 | (bArr[i12] & 255);
                this.f2998b = i10 << 8;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new f();
            }
        }
    }

    public String toString() {
        switch (this.f2997a) {
            case Logger.VERBOSE /* 2 */:
                return BuildConfig.FLAVOR;
            default:
                return super.toString();
        }
    }

    public a(wb.a aVar) {
        this.f2997a = 0;
        this.f2998b = 0;
        this.f2999c = 0;
        byte[] a10 = aVar.a(65531);
        this.e = a10;
        this.f3000d = a10.length;
    }

    public a(l0 l0Var) {
        this.f2997a = 1;
        this.e = l0Var;
    }
}
