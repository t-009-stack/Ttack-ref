package a1;

import android.content.res.TypedArray;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract /* synthetic */ class a {
    public static void A(com.oxprobabillity.hardtack.i1 i1Var, float f10, float f11, float f12, float f13) {
        i1Var.e();
        i1Var.q(f10, f11);
        i1Var.p(f12, f13);
    }

    public static void B(com.oxprobabillity.hardtack.i1 i1Var, float f10, float f11, float f12, float f13) {
        i1Var.o(f10, f11);
        i1Var.e();
        i1Var.q(f12, f13);
    }

    public static float a(float f10, float f11, float f12, float f13) {
        return ((f10 - f11) * f12) + f13;
    }

    public static int b(float f10, int i10, int i11) {
        return (Float.hashCode(f10) + i10) * i11;
    }

    public static int c(int i10, int i11, int i12) {
        return (Integer.hashCode(i10) + i11) * i12;
    }

    public static int d(int i10, int i11, i4.p0 p0Var) {
        return (p0Var.hashCode() + i10) * i11;
    }

    public static int e(int i10, int i11, String str) {
        return (str.hashCode() + i10) * i11;
    }

    public static int f(int i10, int i11, boolean z3) {
        return (Boolean.hashCode(z3) + i10) * i11;
    }

    public static int g(long j7, int i10, int i11) {
        return (Long.hashCode(j7) + i10) * i11;
    }

    public static com.oxprobabillity.hardtack.i1 h(float f10, float f11) {
        com.oxprobabillity.hardtack.i1 i1Var = new com.oxprobabillity.hardtack.i1(3);
        i1Var.q(f10, f11);
        return i1Var;
    }

    public static com.oxprobabillity.hardtack.i1 i(float f10, float f11, float f12, float f13) {
        com.oxprobabillity.hardtack.i1 i1Var = new com.oxprobabillity.hardtack.i1(3);
        i1Var.q(f10, f11);
        i1Var.o(f12, f13);
        return i1Var;
    }

    public static ClassCastException j(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    public static ClassCastException k(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    public static String l(String str, Class cls, String str2) {
        return str + cls + str2;
    }

    public static String m(String str, String str2) {
        return str + str2;
    }

    public static String n(StringBuilder sb2, float f10, char c10) {
        sb2.append(f10);
        sb2.append(c10);
        return sb2.toString();
    }

    public static String o(StringBuilder sb2, int i10, char c10) {
        sb2.append(i10);
        sb2.append(c10);
        return sb2.toString();
    }

    public static String p(StringBuilder sb2, String str, String str2) {
        sb2.append(str);
        sb2.append(str2);
        return sb2.toString();
    }

    public static void q(int i10, k2.r rVar, x3.e eVar, k2.r rVar2, x3.d dVar) {
        k2.s.u(rVar, Integer.valueOf(i10), eVar);
        k2.s.z(rVar2, dVar);
    }

    public static void r(long j7, StringBuilder sb2, String str) {
        sb2.append((Object) f3.s.i(j7));
        sb2.append(str);
    }

    public static void s(a8.u0 u0Var, long j7) {
        u0Var.n().j();
        u0Var.O(j7);
    }

    public static void t(com.oxprobabillity.hardtack.i1 i1Var, float f10, float f11, float f12) {
        i1Var.e();
        i1Var.q(f10, f11);
        i1Var.m(f12);
    }

    public static void u(com.oxprobabillity.hardtack.i1 i1Var, float f10, float f11, float f12, float f13) {
        i1Var.e();
        i1Var.q(f10, f11);
        i1Var.o(f12, f13);
    }

    public static /* synthetic */ void v(AutoCloseable autoCloseable) {
        boolean isTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (autoCloseable instanceof ExecutorService) {
            ExecutorService executorService = (ExecutorService) autoCloseable;
            if (executorService != ForkJoinPool.commonPool() && !(isTerminated = executorService.isTerminated())) {
                executorService.shutdown();
                boolean z3 = false;
                while (!isTerminated) {
                    try {
                        isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                    } catch (InterruptedException unused) {
                        if (!z3) {
                            executorService.shutdownNow();
                            z3 = true;
                        }
                    }
                }
                if (z3) {
                    Thread.currentThread().interrupt();
                    return;
                }
                return;
            }
            return;
        }
        if (autoCloseable instanceof TypedArray) {
            ((TypedArray) autoCloseable).recycle();
            return;
        }
        throw new IllegalArgumentException();
    }

    public static /* synthetic */ void w(Object obj) {
        if (obj == null) {
        } else {
            throw new ClassCastException();
        }
    }

    public static void x(StringBuilder sb2, String str, String str2, String str3, String str4) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        sb2.append(str4);
    }

    public static void y(k2.r rVar, boolean z3, boolean z10, boolean z11) {
        rVar.q(z3);
        rVar.q(z10);
        rVar.q(z11);
    }

    public static void z(com.oxprobabillity.hardtack.i1 i1Var, float f10, float f11, float f12, float f13) {
        i1Var.e();
        i1Var.q(f10, f11);
        i1Var.m(f12);
        i1Var.w(f13);
    }
}
