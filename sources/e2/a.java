package e2;

import c8.f;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.i1;
import f3.q0;
import java.util.ArrayList;
import java.util.HashMap;
import k2.r;
import k3.d;
import org.maplibre.android.log.Logger;
import p3.c;
import r6.l;
import r6.u;
import s.y;
import s8.j;
import x3.e;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract /* synthetic */ class a {
    public static boolean a(int i10, int i11, int i12) {
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                if (((i11 + i12) & 1) == 0) {
                    return true;
                }
                return false;
            case Logger.VERBOSE /* 2 */:
                if ((i11 & 1) == 0) {
                    return true;
                }
                return false;
            case Logger.DEBUG /* 3 */:
                if (i12 % 3 == 0) {
                    return true;
                }
                return false;
            case Logger.INFO /* 4 */:
                if ((i11 + i12) % 3 == 0) {
                    return true;
                }
                return false;
            case 5:
                if ((((i12 / 3) + (i11 / 2)) & 1) == 0) {
                    return true;
                }
                return false;
            case 6:
                if ((i11 * i12) % 6 == 0) {
                    return true;
                }
                return false;
            case 7:
                if ((i11 * i12) % 6 < 3) {
                    return true;
                }
                return false;
            default:
                if (((((i11 * i12) % 3) + i11 + i12) & 1) == 0) {
                    return true;
                }
                return false;
        }
    }

    public static long b(long j7, long j9, long j10, long j11) {
        return (j7 * j9) + j10 + j11;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [c8.f, java.lang.RuntimeException] */
    public static f c(String str) {
        u3.a.c(str);
        return new RuntimeException();
    }

    public static i1 d(float f10, float f11, float f12) {
        i1 i1Var = new i1(3);
        i1Var.q(f10, f11);
        i1Var.m(f12);
        return i1Var;
    }

    public static i1 e(float f10, float f11, float f12, float f13) {
        i1 i1Var = new i1(3);
        i1Var.q(f10, f11);
        i1Var.p(f12, f13);
        return i1Var;
    }

    public static q0 f(d dVar, ArrayList arrayList, q0 q0Var, long j7) {
        d.a(dVar, arrayList, q0Var);
        return new q0(j7);
    }

    public static String g(int i10, int i11, String str, String str2) {
        return str + i10 + str2 + i11;
    }

    public static String h(int i10, String str, String str2) {
        return str + i10 + str2;
    }

    public static String i(String str, String str2) {
        return str + str2;
    }

    public static String j(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String k(StringBuilder sb2, String str, char c10) {
        sb2.append(str);
        sb2.append(c10);
        return sb2.toString();
    }

    public static StringBuilder l(int i10, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(i10);
        sb2.append(str2);
        return sb2;
    }

    public static StringBuilder m(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2;
    }

    public static u n(l lVar, Class cls) {
        lVar.getClass();
        return lVar.c(new y6.a(cls));
    }

    public static /* synthetic */ void o(int i10) {
        if (i10 != 0) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException();
        j.j(nullPointerException, j.class.getName());
        throw nullPointerException;
    }

    public static void p(int i10, int i11, int i12, int i13, int i14) {
        c.a(i10);
        c.a(i11);
        c.a(i12);
        c.a(i13);
        c.a(i14);
    }

    public static /* synthetic */ void q(int i10, String str) {
        if (i10 == 0) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = j.class.getName();
            int i11 = 0;
            while (!stackTrace[i11].getClassName().equals(name)) {
                i11++;
            }
            while (stackTrace[i11].getClassName().equals(name)) {
                i11++;
            }
            StackTraceElement stackTraceElement = stackTrace[i11];
            StringBuilder e = y.e("Parameter specified as non-null is null: method ", stackTraceElement.getClassName(), ".", stackTraceElement.getMethodName(), ", parameter ");
            e.append(str);
            NullPointerException nullPointerException = new NullPointerException(e.toString());
            j.j(nullPointerException, j.class.getName());
            throw nullPointerException;
        }
    }

    public static void r(int i10, HashMap hashMap, String str, int i11, String str2) {
        hashMap.put(str, p7.l.b(i10));
        hashMap.put(str2, p7.l.b(i11));
    }

    public static void s(int i10, r rVar, int i11, e eVar) {
        rVar.m0(Integer.valueOf(i10));
        rVar.b(Integer.valueOf(i11), eVar);
    }

    public static String t(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static /* synthetic */ String u(int i10) {
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 != 4) {
                        if (i10 != 5) {
                            return "null";
                        }
                        return "CLOSED";
                    }
                    return "CLOSING";
                }
                return "OPEN";
            }
            return "OPENING";
        }
        return "PENDING_OPEN";
    }

    public static /* synthetic */ String v(int i10) {
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                return "BEGIN_ARRAY";
            case Logger.VERBOSE /* 2 */:
                return "END_ARRAY";
            case Logger.DEBUG /* 3 */:
                return "BEGIN_OBJECT";
            case Logger.INFO /* 4 */:
                return "END_OBJECT";
            case 5:
                return "NAME";
            case 6:
                return "STRING";
            case 7:
                return "NUMBER";
            case 8:
                return "BOOLEAN";
            case j1.d.f4947d /* 9 */:
                return "NULL";
            case j1.d.f4948f /* 10 */:
                return "END_DOCUMENT";
            default:
                return "null";
        }
    }
}
