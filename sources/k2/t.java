package k2;

import android.app.RemoteAction;
import android.view.textclassifier.TextClassification;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.jp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class t implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ t(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        char c10;
        long j7;
        char c11;
        long j9;
        int i10;
        Collection v0;
        char c12 = 7;
        long j10 = -9187201950435737472L;
        d9.j jVar = null;
        switch (this.P) {
            case 0:
                s2.j jVar2 = (s2.j) this.Q;
                ((Integer) obj).getClass();
                if (obj2 instanceof i) {
                    i iVar = (i) obj2;
                    y0.i0 i0Var = (y0.i0) jVar2.f8481h;
                    if (i0Var == null) {
                        y0.i0 i0Var2 = y0.p0.f9598a;
                        i0Var = new y0.i0();
                        jVar2.f8481h = i0Var;
                    }
                    i0Var.j(iVar);
                    ((m2.e) jVar2.e).b(iVar);
                }
                if (obj2 instanceof b2) {
                    jVar2.e((b2) obj2);
                }
                if (obj2 instanceof t1) {
                    ((t1) obj2).d();
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                x1 x1Var = (x1) this.Q;
                Set set = (Set) obj;
                synchronized (x1Var.f5696c) {
                    try {
                        if (((v1) x1Var.f5713u.getValue()).compareTo(v1.T) >= 0) {
                            y0.i0 i0Var3 = x1Var.f5700h;
                            if (set instanceof m2.h) {
                                y0.i0 i0Var4 = ((m2.h) set).P;
                                Object[] objArr = i0Var4.f9577b;
                                long[] jArr = i0Var4.f9576a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i11 = 0;
                                    while (true) {
                                        long j11 = jArr[i11];
                                        if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i12 = 8 - ((~(i11 - length)) >>> 31);
                                            for (int i13 = 0; i13 < i12; i13++) {
                                                if ((j11 & 255) < 128) {
                                                    Object obj3 = objArr[(i11 << 3) + i13];
                                                    if (!(obj3 instanceof w2.z) || ((w2.z) obj3).f(1)) {
                                                        i0Var3.a(obj3);
                                                    }
                                                }
                                                j11 >>= 8;
                                            }
                                            if (i12 != 8) {
                                            }
                                        }
                                        if (i11 != length) {
                                            i11++;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj4 : set) {
                                    if (!(obj4 instanceof w2.z) || ((w2.z) obj4).f(1)) {
                                        i0Var3.a(obj4);
                                    }
                                }
                            }
                            jVar = x1Var.y();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (jVar != null) {
                    ((d9.k) jVar).q(c8.a0.f1343a);
                }
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                f9.c cVar = (f9.c) this.Q;
                Set set2 = (Set) obj;
                if (set2 instanceof m2.h) {
                    y0.i0 i0Var5 = ((m2.h) set2).P;
                    Object[] objArr2 = i0Var5.f9577b;
                    long[] jArr2 = i0Var5.f9576a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i14 = 0;
                        while (true) {
                            long j12 = jArr2[i14];
                            if ((((~j12) << c12) & j12 & j10) != j10) {
                                int i15 = 8 - ((~(i14 - length2)) >>> 31);
                                int i16 = 0;
                                while (i16 < i15) {
                                    if ((j12 & 255) < 128) {
                                        c11 = c12;
                                        Object obj5 = objArr2[(i14 << 3) + i16];
                                        j9 = j10;
                                        if ((obj5 instanceof w2.z) && !((w2.z) obj5).f(4)) {
                                        }
                                    } else {
                                        c11 = c12;
                                        j9 = j10;
                                    }
                                    j12 >>= 8;
                                    i16++;
                                    c12 = c11;
                                    j10 = j9;
                                }
                                c10 = c12;
                                j7 = j10;
                                if (i15 != 8) {
                                }
                            } else {
                                c10 = c12;
                                j7 = j10;
                            }
                            if (i14 != length2) {
                                i14++;
                                c12 = c10;
                                j10 = j7;
                            }
                        }
                        cVar.r(set2);
                    }
                    return c8.a0.f1343a;
                }
                Set set3 = set2;
                if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                    for (Object obj6 : set3) {
                        if ((obj6 instanceof w2.z) && !((w2.z) obj6).f(4)) {
                        }
                        cVar.r(set2);
                    }
                }
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                j1.g gVar = (j1.g) this.Q;
                u4.c cVar2 = (u4.c) obj;
                u4.a aVar = (u4.a) obj2;
                if (u4.a.h(aVar.f8670a) == Integer.MAX_VALUE) {
                    i1.b.a("LazyVerticalGrid's width should be bound by parent.");
                }
                int h6 = u4.a.h(aVar.f8670a);
                int P = h6 - (cVar2.P(gVar.a()) * 2);
                int i17 = P / 3;
                int i18 = P % 3;
                ArrayList arrayList = new ArrayList(3);
                for (int i19 = 0; i19 < 3; i19++) {
                    if (i19 < i18) {
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    arrayList.add(Integer.valueOf(i10 + i17));
                }
                int[] G0 = d8.o.G0(arrayList);
                int[] iArr = new int[G0.length];
                gVar.b(cVar2, h6, G0, u4.m.P, iArr);
                return new m1.r(G0, iArr);
            case Logger.INFO /* 4 */:
                Long l10 = (Long) obj2;
                if (!d2.i1.a((d2.h1) this.Q, l10.longValue())) {
                    return null;
                }
                return l10;
            case 5:
                ((Integer) obj2).getClass();
                s1.m0.k((d2.v1) this.Q, (r) obj, s.G(1));
                return c8.a0.f1343a;
            case 6:
                ((s1.w0) this.Q).e(((e3.b) obj2).f3041a);
                return c8.a0.f1343a;
            case 7:
                ((Integer) obj2).getClass();
                ((s1.k1) this.Q).a(s.G(1), (r) obj);
                return c8.a0.f1343a;
            case 8:
                w2.u uVar = (w2.u) this.Q;
                Collection collection = (Set) obj;
                AtomicReference atomicReference = uVar.f9182b;
                while (true) {
                    Object obj7 = atomicReference.get();
                    if (obj7 == null) {
                        v0 = collection;
                    } else if (obj7 instanceof Set) {
                        v0 = z.c.K(obj7, collection);
                    } else if (obj7 instanceof List) {
                        v0 = d8.o.v0((Collection) obj7, z.c.J(collection));
                    } else {
                        u.b("Unexpected notification");
                        throw new RuntimeException();
                    }
                    while (!atomicReference.compareAndSet(obj7, v0)) {
                        if (atomicReference.get() != obj7) {
                            break;
                        }
                    }
                    if (uVar.b()) {
                        uVar.f9181a.g(new jp(23, uVar));
                    }
                    return c8.a0.f1343a;
                    break;
                }
            case j1.d.f4947d /* 9 */:
                v1.d dVar = (v1.d) this.Q;
                r rVar = (r) obj;
                ((Integer) obj2).getClass();
                rVar.c0(666084174);
                String str = dVar.f8986b;
                rVar.q(false);
                return str;
            case j1.d.f4948f /* 10 */:
                TextClassification textClassification = (TextClassification) this.Q;
                r rVar2 = (r) obj;
                ((Integer) obj2).intValue();
                rVar2.c0(950061013);
                String valueOf = String.valueOf(textClassification.getLabel());
                rVar2.q(false);
                return valueOf;
            default:
                RemoteAction remoteAction = (RemoteAction) this.Q;
                r rVar3 = (r) obj;
                ((Integer) obj2).intValue();
                rVar3.c0(-1376593684);
                String obj8 = remoteAction.getTitle().toString();
                rVar3.q(false);
                return obj8;
        }
    }

    public /* synthetic */ t(Object obj, int i10, int i11) {
        this.P = i11;
        this.Q = obj;
    }

    public /* synthetic */ t(m1.a aVar, j1.g gVar) {
        this.P = 3;
        this.Q = gVar;
    }
}
