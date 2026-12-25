package m7;

import a7.m;
import a7.n;
import a7.o;
import a7.p;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.EnumMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j {

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f6652c = {1, 1, 2};

    /* renamed from: a, reason: collision with root package name */
    public final Object f6653a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f6654b;

    public j(int i10) {
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                this.f6653a = new ArrayList();
                this.f6654b = new ArrayList();
                return;
            default:
                this.f6653a = new i(1);
                this.f6654b = new i(0);
                return;
        }
    }

    public void a(int[] iArr, String str) {
        ((ArrayList) this.f6653a).add(iArr);
        ((ArrayList) this.f6654b).add(str);
    }

    public n b(int i10, int i11, e7.a aVar) {
        EnumMap enumMap;
        int[] l10 = k.l(aVar, i11, false, f6652c, new int[3]);
        try {
            return ((i) this.f6654b).a(i10, aVar, l10);
        } catch (m unused) {
            i iVar = (i) this.f6653a;
            StringBuilder sb2 = iVar.f6651b;
            sb2.setLength(0);
            int[] iArr = iVar.f6650a;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            iArr[3] = 0;
            int i12 = aVar.Q;
            int i13 = l10[1];
            int i14 = 0;
            for (int i15 = 0; i15 < 2 && i13 < i12; i15++) {
                int h6 = k.h(aVar, iArr, i13, k.f6657g);
                sb2.append((char) ((h6 % 10) + 48));
                for (int i16 : iArr) {
                    i13 += i16;
                }
                if (h6 >= 10) {
                    i14 |= 1 << (1 - i15);
                }
                if (i15 != 1) {
                    i13 = aVar.f(aVar.e(i13));
                }
            }
            if (sb2.length() == 2) {
                if (Integer.parseInt(sb2.toString()) % 4 == i14) {
                    String sb3 = sb2.toString();
                    if (sb3.length() != 2) {
                        enumMap = null;
                    } else {
                        enumMap = new EnumMap(o.class);
                        enumMap.put((EnumMap) o.U, (o) Integer.valueOf(sb3));
                    }
                    float f10 = i10;
                    n nVar = new n(sb3, null, new p[]{new p((l10[0] + l10[1]) / 2.0f, f10), new p(i13, f10)}, a7.a.f136f0);
                    if (enumMap != null) {
                        nVar.a(enumMap);
                    }
                    return nVar;
                }
                throw a7.j.a();
            }
            throw a7.j.a();
        }
    }
}
