package com.oxprobabillity.hardtack;

import android.content.pm.PackageInfo;
import com.github.luben.zstd.BuildConfig;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class yo extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ uj V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yo(uj ujVar, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = ujVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((yo) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((yo) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new yo(this.V, cVar, 0);
            default:
                return new yo(this.V, cVar, 1);
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        String str;
        int i10 = this.T;
        c8.a0 a0Var = c8.a0.f1343a;
        int i11 = 0;
        h8.c cVar = null;
        uj ujVar = this.V;
        switch (i10) {
            case 0:
                i8.a aVar = i8.a.P;
                int i12 = this.U;
                if (i12 != 0) {
                    if (i12 == 1) {
                        za.b.H(obj);
                        return a0Var;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                za.b.H(obj);
                k2.j1 j1Var = zo.f2448a;
                this.U = 1;
                h8.h hVar = this.Q;
                s8.j.c(hVar);
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                long j7 = ujVar.f2250i;
                if (j7 > 0) {
                    long j9 = j7 * 3;
                    if (ym.b().getUsableSpace() < j9) {
                        throw new bj(e9.F1("The update needs {0} of free space for a moment. Delete something and try again.", new Object[]{h7.h(j9)}, null, null, 28));
                    }
                }
                c8.o oVar = gg.f1669a;
                gg.a(ujVar.f2249h, new q2(hVar, messageDigest, ujVar, 7));
                byte[] digest = messageDigest.digest();
                s8.j.e("digest(...)", digest);
                StringBuilder sb2 = new StringBuilder();
                sb2.append((CharSequence) BuildConfig.FLAVOR);
                int i13 = 0;
                for (byte b10 : digest) {
                    i13++;
                    if (i13 > 1) {
                        sb2.append((CharSequence) BuildConfig.FLAVOR);
                    }
                    sb2.append((CharSequence) String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1)));
                }
                sb2.append((CharSequence) BuildConfig.FLAVOR);
                String sb3 = sb2.toString();
                String lowerCase = ujVar.f2251j.toLowerCase(Locale.ROOT);
                s8.j.e("toLowerCase(...)", lowerCase);
                if (s8.j.b(sb3, lowerCase)) {
                    PackageInfo packageArchiveInfo = h7.g().getPackageManager().getPackageArchiveInfo(zo.c().getPath(), 0);
                    if (packageArchiveInfo != null) {
                        str = packageArchiveInfo.packageName;
                    } else {
                        str = null;
                    }
                    if (s8.j.b(str, h7.g().getPackageName()) && packageArchiveInfo.getLongVersionCode() > 6) {
                        if (a0Var == aVar) {
                            return aVar;
                        }
                        return a0Var;
                    }
                    throw new bj(e9.F1("This file is not a newer Hardtack.", new Object[0], null, null, 28));
                }
                throw new bj(e9.F1("The file arrived damaged. Try again.", new Object[0], null, null, 28));
            default:
                i8.a aVar2 = i8.a.P;
                int i14 = this.U;
                try {
                    if (i14 != 0) {
                        if (i14 == 1) {
                            za.b.H(obj);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        za.b.H(obj);
                        k9.e eVar = d9.j0.f2961a;
                        k9.d dVar = k9.d.R;
                        yo yoVar = new yo(ujVar, cVar, i11);
                        this.U = 1;
                        if (d9.z.z(dVar, yoVar, this) == aVar2) {
                            return aVar2;
                        }
                    }
                    k2.j1 j1Var2 = zo.f2448a;
                    zo.f(xo.S);
                    zo.e();
                    return a0Var;
                } catch (Exception e) {
                    zo.c().delete();
                    zo.f(xo.P);
                    if (!(e instanceof CancellationException)) {
                        zo.f2451d.setValue(h7.i(e));
                        return a0Var;
                    }
                    throw e;
                }
        }
    }
}
