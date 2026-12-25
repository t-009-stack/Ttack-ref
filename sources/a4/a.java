package a4;

import a1.c0;
import a8.f;
import a8.h1;
import a8.l;
import a8.o;
import a8.t0;
import android.util.Log;
import androidx.lifecycle.s0;
import androidx.lifecycle.u0;
import b0.b;
import b1.c2;
import b1.s;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.dp;
import d0.e;
import d6.d;
import d8.h0;
import d8.p;
import d8.v;
import f0.a0;
import f0.g2;
import j0.g;
import java.security.Key;
import java.security.KeyStore;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import org.maplibre.android.log.Logger;
import s8.j;
import u9.r;
import z.c;
import z.e1;
import z.p1;
import z.r0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class a implements u0, b, c2, d {
    public static a Q;
    public final /* synthetic */ int P;

    public /* synthetic */ a(int i10) {
        this.P = i10;
    }

    public static ArrayList g(List list) {
        j.f("protocols", list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((r) obj) != r.Q) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(p.T(arrayList, 10));
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            arrayList2.add(((r) obj2).P);
        }
        return arrayList2;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ha.f, java.lang.Object] */
    public static byte[] h(List list) {
        j.f("protocols", list);
        ?? obj = new Object();
        ArrayList g5 = g(list);
        int size = g5.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = g5.get(i10);
            i10++;
            String str = (String) obj2;
            obj.z(str.length());
            obj.I(str);
        }
        return obj.l(obj.Q);
    }

    public static o i() {
        SecretKey secretKey;
        byte[] doFinal;
        t0 t0Var;
        dp dpVar = dp.f1581a;
        long currentTimeMillis = System.currentTimeMillis();
        o oVar = null;
        if (!dp.a().exists()) {
            doFinal = null;
        } else {
            byte[] V = o8.j.V(dp.a());
            Key key = ((KeyStore) dp.f1582b.getValue()).getKey("hardtack-chat", null);
            if (key instanceof SecretKey) {
                secretKey = (SecretKey) key;
            } else {
                secretKey = null;
            }
            if (secretKey != null) {
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(2, secretKey, new GCMParameterSpec(128, V, 0, 12));
                doFinal = cipher.doFinal(V, 12, V.length - 12);
            } else {
                throw new Exception("no key");
            }
        }
        if (doFinal != null) {
            try {
                t0Var = new t0(0, false, doFinal);
            } catch (h1 unused) {
            }
            if (t0Var.g() == 1) {
                byte[] d10 = t0Var.d(32);
                int g5 = t0Var.g();
                ArrayList arrayList = new ArrayList(g5);
                for (int i10 = 0; i10 < g5; i10++) {
                    arrayList.add(new l((t0Var.f() << 32) | t0Var.f(), t0Var.d(32)));
                }
                o oVar2 = new o(d10, arrayList);
                if (t0Var.c() == 0 && !arrayList.isEmpty()) {
                    oVar = oVar2;
                }
                if (oVar != null) {
                    return oVar;
                }
            } else {
                throw new Exception("version");
            }
        }
        byte[] bArr = new byte[32];
        SecureRandom secureRandom = f.f189a;
        secureRandom.nextBytes(bArr);
        byte[] bArr2 = new byte[32];
        secureRandom.nextBytes(bArr2);
        o oVar3 = new o(bArr, c.J(new l(currentTimeMillis, bArr2)));
        dpVar.c(oVar3.d());
        return oVar3;
    }

    public static b0.d j(p1 p1Var) {
        j.f("<this>", p1Var);
        if (p1Var instanceof e1) {
            return b0.d.R;
        }
        if (p1Var instanceof r0) {
            return b0.d.S;
        }
        if (g.B(p1Var)) {
            return b0.d.T;
        }
        if (p1Var instanceof r0.d) {
            return b0.d.U;
        }
        return b0.d.V;
    }

    public static boolean k() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    public static b0.c p(d6.a aVar, a0 a0Var) {
        e J;
        a1.p1 p1Var = new a1.p1(13, a0Var);
        List list = (List) aVar.T;
        f2.c.q("ResolvedFeatureGroup", "resolveFeatureGroup: sessionConfig = " + aVar + ", lensFacing = " + a0Var.f());
        Set set = (Set) aVar.S;
        if (set.isEmpty() && list.isEmpty()) {
            return null;
        }
        List list2 = (List) aVar.U;
        if (set.isEmpty() && list.isEmpty()) {
            throw new IllegalArgumentException("Must have at least one required or preferred feature");
        }
        Iterator it = list2.iterator();
        while (true) {
            if (it.hasNext()) {
                p1 p1Var2 = (p1) it.next();
                b0.d.Q.getClass();
                if (j(p1Var2) == b0.d.V) {
                    J = new d0.c(p1Var2);
                    break;
                }
            } else {
                Iterator it2 = set.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        d0.d K = a1.p1.K((a0.b) it2.next(), list2);
                        if (K != null) {
                            J = K;
                            break;
                        }
                    } else {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list) {
                            d0.d K2 = a1.p1.K((a0.b) obj, list2);
                            if (K2 != null) {
                                f2.c.q("DefaultFeatureGroupResolver", "resolveFeatureGroup: filtered out preferred feature due to " + K2);
                            } else {
                                K2 = null;
                            }
                            if (K2 == null) {
                                arrayList.add(obj);
                            }
                        }
                        f2.c.q("DefaultFeatureGroupResolver", "resolveFeatureGroup: filteredPreferredFeatures = " + arrayList);
                        J = p1Var.J(aVar, arrayList, 0, v.P);
                    }
                }
            }
        }
        if (J instanceof d0.a) {
            b0.c cVar = ((d0.a) J).f2456a;
            f2.c.q("ResolvedFeatureGroup", "resolvedFeatureGroup = " + cVar);
            return cVar;
        }
        if (!(J instanceof d0.b)) {
            if (!(J instanceof d0.c)) {
                if (J instanceof d0.d) {
                    StringBuilder sb2 = new StringBuilder();
                    d0.d dVar = (d0.d) J;
                    sb2.append(dVar.f2459a);
                    sb2.append(" must be added for ");
                    sb2.append(dVar.f2460b);
                    throw new IllegalArgumentException(sb2.toString());
                }
                throw new RuntimeException();
            }
            throw new IllegalArgumentException(((d0.c) J).f2458a + " is not supported");
        }
        throw new IllegalArgumentException("Feature group is not supported");
    }

    @Override // androidx.lifecycle.u0
    public s0 a(Class cls) {
        return h0.a(cls);
    }

    @Override // b0.b
    public boolean b(g2 g2Var) {
        return false;
    }

    @Override // androidx.lifecycle.u0
    public s0 e(Class cls, z5.c cVar) {
        return a(cls);
    }

    @Override // androidx.lifecycle.u0
    public s0 f(s8.e eVar, z5.c cVar) {
        return e(f2.b.j(eVar), cVar);
    }

    @Override // b1.c2
    public int l() {
        return 0;
    }

    @Override // b1.a2
    public s q(long j7, s sVar, s sVar2, s sVar3) {
        if (j7 < 0 * 1000000) {
            return sVar;
        }
        return sVar2;
    }

    @Override // d6.d
    public void s() {
        switch (this.P) {
            case 20:
                return;
            default:
                Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
                return;
        }
    }

    @Override // d6.d
    public void u(int i10, Object obj) {
        String str;
        switch (this.P) {
            case 20:
                return;
            default:
                switch (i10) {
                    case BuildConfig.VERSION_CODE /* 1 */:
                        str = "RESULT_INSTALL_SUCCESS";
                        break;
                    case Logger.VERBOSE /* 2 */:
                        str = "RESULT_ALREADY_INSTALLED";
                        break;
                    case Logger.DEBUG /* 3 */:
                        str = "RESULT_UNSUPPORTED_ART_VERSION";
                        break;
                    case Logger.INFO /* 4 */:
                        str = "RESULT_NOT_WRITABLE";
                        break;
                    case 5:
                        str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                        break;
                    case 6:
                        str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                        break;
                    case 7:
                        str = "RESULT_IO_EXCEPTION";
                        break;
                    case 8:
                        str = "RESULT_PARSE_EXCEPTION";
                        break;
                    case j1.d.f4947d /* 9 */:
                    default:
                        str = BuildConfig.FLAVOR;
                        break;
                    case j1.d.f4948f /* 10 */:
                        str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                        break;
                    case 11:
                        str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                        break;
                }
                if (i10 != 6 && i10 != 7 && i10 != 8) {
                    Log.d("ProfileInstaller", str);
                    return;
                } else {
                    Log.e("ProfileInstaller", str, (Throwable) obj);
                    return;
                }
        }
    }

    @Override // b1.c2
    public int w() {
        return 0;
    }

    public a(c0 c0Var) {
        this.P = 0;
    }

    private final void m() {
    }

    private final void o(int i10, Object obj) {
    }

    @Override // b1.a2
    public s r(long j7, s sVar, s sVar2, s sVar3) {
        return sVar3;
    }
}
