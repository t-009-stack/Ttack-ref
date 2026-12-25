package aa;

import a9.n;
import b8.x;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.i1;
import f1.n1;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import s8.j;
import u9.k;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public long f276a;

    /* renamed from: b, reason: collision with root package name */
    public Object f277b;

    public a(long j7, n1 n1Var) {
        this.f277b = n1Var;
        this.f276a = j7;
    }

    public long a(long j7, long j9, float f10) {
        float abs;
        long j10;
        long f11 = e3.b.f(this.f276a, e3.b.e(j7, j9));
        this.f276a = f11;
        if (((n1) this.f277b) == null) {
            abs = e3.b.d(f11);
        } else {
            abs = Math.abs(b(f11));
        }
        if (abs >= f10) {
            if (((n1) this.f277b) == null) {
                long j11 = this.f276a;
                return e3.b.e(this.f276a, e3.b.g(f10, e3.b.b(e3.b.d(j11), j11)));
            }
            float b10 = b(this.f276a) - (Math.signum(b(this.f276a)) * f10);
            long j12 = this.f276a;
            n1 n1Var = (n1) this.f277b;
            n1 n1Var2 = n1.Q;
            if (n1Var == n1Var2) {
                j10 = j12 & 4294967295L;
            } else {
                j10 = j12 >> 32;
            }
            float intBitsToFloat = Float.intBitsToFloat((int) j10);
            if (((n1) this.f277b) == n1Var2) {
                return (Float.floatToRawIntBits(b10) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L);
            }
            return (Float.floatToRawIntBits(b10) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
        }
        return 9205357640488583168L;
    }

    public float b(long j7) {
        long j9;
        if (((n1) this.f277b) == n1.Q) {
            j9 = j7 >> 32;
        } else {
            j9 = j7 & 4294967295L;
        }
        return Float.intBitsToFloat((int) j9);
    }

    public k c() {
        i1 i1Var = new i1(4);
        while (true) {
            String x10 = ((ha.h) this.f277b).x(this.f276a);
            this.f276a -= x10.length();
            if (x10.length() == 0) {
                return i1Var.d();
            }
            int e02 = n.e0(x10, ':', 1, 4);
            if (e02 != -1) {
                String substring = x10.substring(0, e02);
                j.e("this as java.lang.String…ing(startIndex, endIndex)", substring);
                String substring2 = x10.substring(e02 + 1);
                j.e("this as java.lang.String).substring(startIndex)", substring2);
                i1Var.a(substring, substring2);
            } else if (x10.charAt(0) == ':') {
                String substring3 = x10.substring(1);
                j.e("this as java.lang.String).substring(startIndex)", substring3);
                i1Var.a(BuildConfig.FLAVOR, substring3);
            } else {
                i1Var.a(BuildConfig.FLAVOR, x10);
            }
        }
    }

    public void d() {
        ArrayList arrayList;
        synchronized (((LinkedHashMap) this.f277b)) {
            this.f276a = 0L;
            arrayList = new ArrayList(((LinkedHashMap) this.f277b).values());
            ((LinkedHashMap) this.f277b).clear();
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            b8.e eVar = (b8.e) obj;
            synchronized (eVar.f892b) {
                eVar.f897h = true;
                x xVar = eVar.e;
                if (xVar != null) {
                    xVar.d();
                }
            }
        }
    }

    public /* synthetic */ a(n1 n1Var, int i10) {
        this(0L, (i10 & 1) != 0 ? null : n1Var);
    }
}
