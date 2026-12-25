package b1;

import android.os.SystemClock;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g2 implements a2 {
    public final long P;
    public long Q;
    public final Object R;

    public g2(long j7) {
        this.P = j7;
        this.R = new LinkedHashMap(64, 0.75f, true);
    }

    public int a() {
        if (!((s.a0) this.R).c()) {
            return 700;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.Q == -1) {
            this.Q = uptimeMillis;
        }
        long j7 = uptimeMillis - this.Q;
        if (j7 <= 120000) {
            return 1000;
        }
        if (j7 <= 300000) {
            return 2000;
        }
        return 4000;
    }

    public int b() {
        boolean c10 = ((s.a0) this.R).c();
        long j7 = this.P;
        if (!c10) {
            if (j7 <= 0) {
                return 10000;
            }
            return Math.min((int) j7, 10000);
        }
        if (j7 <= 0) {
            return 1800000;
        }
        return Math.min((int) j7, 1800000);
    }

    @Override // b1.a2
    public boolean c() {
        return true;
    }

    @Override // b1.a2
    public long d(s sVar, s sVar2, s sVar3) {
        return Long.MAX_VALUE;
    }

    public long e(long j7) {
        long j9 = j7 + this.Q;
        if (j9 <= 0) {
            return 0L;
        }
        long j10 = this.P;
        v0 v0Var = v0.P;
        return j9 - ((j9 / j10) * j10);
    }

    public s f(long j7, s sVar, s sVar2, s sVar3) {
        long j9 = this.Q;
        long j10 = j7 + j9;
        long j11 = this.P;
        if (j10 > j11) {
            return ((c2) this.R).r(j11 - j9, sVar, sVar3, sVar2);
        }
        return sVar2;
    }

    @Override // b1.a2
    public s q(long j7, s sVar, s sVar2, s sVar3) {
        return ((c2) this.R).q(e(j7), sVar, sVar2, f(j7, sVar, sVar3, sVar2));
    }

    @Override // b1.a2
    public s r(long j7, s sVar, s sVar2, s sVar3) {
        return ((c2) this.R).r(e(j7), sVar, sVar2, f(j7, sVar, sVar3, sVar2));
    }

    public g2(c2 c2Var, long j7) {
        v0 v0Var = v0.P;
        this.R = c2Var;
        this.P = (c2Var.w() + c2Var.l()) * 1000000;
        this.Q = j7 * 1000000;
    }

    public g2(s.a0 a0Var, long j7) {
        this.R = a0Var;
        this.Q = -1L;
        this.P = j7;
    }
}
