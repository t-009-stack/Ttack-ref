package m7;

import a7.n;
import com.github.luben.zstd.BuildConfig;
import java.util.Map;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends k {

    /* renamed from: j, reason: collision with root package name */
    public static final int[] f6636j = {0, 11, 13, 14, 19, 25, 28, 21, 22, 26};

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f6637k = {1, 1, 1, 1, 1, 1};

    /* renamed from: l, reason: collision with root package name */
    public static final int[][] f6638l = {new int[]{56, 52, 50, 49, 44, 38, 35, 42, 41, 37}, new int[]{7, 11, 13, 14, 19, 25, 28, 21, 22, 26}};

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f6639h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f6640i;

    public e(int i10) {
        this.f6639h = i10;
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                this.f6640i = new int[4];
                return;
            case Logger.VERBOSE /* 2 */:
                this.f6640i = new int[4];
                return;
            case Logger.DEBUG /* 3 */:
                this.f6640i = new e(0);
                return;
            default:
                this.f6640i = new int[4];
                return;
        }
    }

    public static n o(n nVar) {
        String str = nVar.f149a;
        if (str.charAt(0) == '0') {
            n nVar2 = new n(str.substring(1), null, nVar.f151c, a7.a.f134d0);
            Map map = nVar.e;
            if (map != null) {
                nVar2.a(map);
            }
            return nVar2;
        }
        throw a7.f.a();
    }

    @Override // m7.h, a7.l
    public n a(a7.b bVar, Map map) {
        switch (this.f6639h) {
            case Logger.DEBUG /* 3 */:
                return o(((e) this.f6640i).a(bVar, map));
            default:
                return super.a(bVar, map);
        }
    }

    @Override // m7.k, m7.h
    public n b(int i10, e7.a aVar, Map map) {
        switch (this.f6639h) {
            case Logger.DEBUG /* 3 */:
                return o(((e) this.f6640i).b(i10, aVar, map));
            default:
                return super.b(i10, aVar, map);
        }
    }

    @Override // m7.k
    public boolean g(String str) {
        switch (this.f6639h) {
            case BuildConfig.VERSION_CODE /* 1 */:
                char[] cArr = new char[6];
                str.getChars(1, 7, cArr, 0);
                StringBuilder sb2 = new StringBuilder(12);
                sb2.append(str.charAt(0));
                char c10 = cArr[5];
                switch (c10) {
                    case '0':
                    case '1':
                    case '2':
                        sb2.append(cArr, 0, 2);
                        sb2.append(c10);
                        sb2.append("0000");
                        sb2.append(cArr, 2, 3);
                        break;
                    case '3':
                        sb2.append(cArr, 0, 3);
                        sb2.append("00000");
                        sb2.append(cArr, 3, 2);
                        break;
                    case '4':
                        sb2.append(cArr, 0, 4);
                        sb2.append("00000");
                        sb2.append(cArr[4]);
                        break;
                    default:
                        sb2.append(cArr, 0, 5);
                        sb2.append("0000");
                        sb2.append(c10);
                        break;
                }
                if (str.length() >= 8) {
                    sb2.append(str.charAt(7));
                }
                return super.g(sb2.toString());
            default:
                return super.g(str);
        }
    }

    @Override // m7.k
    public int[] i(e7.a aVar, int i10) {
        switch (this.f6639h) {
            case BuildConfig.VERSION_CODE /* 1 */:
                return k.l(aVar, i10, true, f6637k, new int[6]);
            default:
                return super.i(aVar, i10);
        }
    }

    @Override // m7.k
    public final int j(e7.a aVar, int[] iArr, StringBuilder sb2) {
        int[][] iArr2;
        switch (this.f6639h) {
            case 0:
                int[] iArr3 = (int[]) this.f6640i;
                iArr3[0] = 0;
                iArr3[1] = 0;
                iArr3[2] = 0;
                iArr3[3] = 0;
                int i10 = aVar.Q;
                int i11 = iArr[1];
                int i12 = 0;
                for (int i13 = 0; i13 < 6 && i11 < i10; i13++) {
                    int h6 = k.h(aVar, iArr3, i11, k.f6657g);
                    sb2.append((char) ((h6 % 10) + 48));
                    for (int i14 : iArr3) {
                        i11 += i14;
                    }
                    if (h6 >= 10) {
                        i12 |= 1 << (5 - i13);
                    }
                }
                for (int i15 = 0; i15 < 10; i15++) {
                    if (i12 == f6636j[i15]) {
                        sb2.insert(0, (char) (i15 + 48));
                        int i16 = k.l(aVar, i11, true, k.e, new int[5])[1];
                        for (int i17 = 0; i17 < 6 && i16 < i10; i17++) {
                            sb2.append((char) (k.h(aVar, iArr3, i16, k.f6656f) + 48));
                            for (int i18 : iArr3) {
                                i16 += i18;
                            }
                        }
                        return i16;
                    }
                }
                throw a7.j.a();
            case BuildConfig.VERSION_CODE /* 1 */:
                int[] iArr4 = (int[]) this.f6640i;
                iArr4[0] = 0;
                iArr4[1] = 0;
                iArr4[2] = 0;
                iArr4[3] = 0;
                int i19 = aVar.Q;
                int i20 = iArr[1];
                int i21 = 0;
                for (int i22 = 0; i22 < 6 && i20 < i19; i22++) {
                    int h10 = k.h(aVar, iArr4, i20, k.f6657g);
                    sb2.append((char) ((h10 % 10) + 48));
                    for (int i23 : iArr4) {
                        i20 += i23;
                    }
                    if (h10 >= 10) {
                        i21 |= 1 << (5 - i22);
                    }
                }
                for (int i24 = 0; i24 <= 1; i24++) {
                    for (int i25 = 0; i25 < 10; i25++) {
                        if (i21 == f6638l[i24][i25]) {
                            sb2.insert(0, (char) (i24 + 48));
                            sb2.append((char) (i25 + 48));
                            return i20;
                        }
                    }
                }
                throw a7.j.a();
            case Logger.VERBOSE /* 2 */:
                int[] iArr5 = (int[]) this.f6640i;
                iArr5[0] = 0;
                iArr5[1] = 0;
                iArr5[2] = 0;
                iArr5[3] = 0;
                int i26 = aVar.Q;
                int i27 = iArr[1];
                int i28 = 0;
                while (true) {
                    iArr2 = k.f6656f;
                    if (i28 < 4 && i27 < i26) {
                        sb2.append((char) (k.h(aVar, iArr5, i27, iArr2) + 48));
                        for (int i29 : iArr5) {
                            i27 += i29;
                        }
                        i28++;
                    }
                }
                int i30 = k.l(aVar, i27, true, k.e, new int[5])[1];
                for (int i31 = 0; i31 < 4 && i30 < i26; i31++) {
                    sb2.append((char) (k.h(aVar, iArr5, i30, iArr2) + 48));
                    for (int i32 : iArr5) {
                        i30 += i32;
                    }
                }
                return i30;
            default:
                return ((e) this.f6640i).j(aVar, iArr, sb2);
        }
    }

    @Override // m7.k
    public n k(int i10, e7.a aVar, int[] iArr, Map map) {
        switch (this.f6639h) {
            case Logger.DEBUG /* 3 */:
                return o(((e) this.f6640i).k(i10, aVar, iArr, map));
            default:
                return super.k(i10, aVar, iArr, map);
        }
    }

    @Override // m7.k
    public final a7.a n() {
        switch (this.f6639h) {
            case 0:
                return a7.a.W;
            case BuildConfig.VERSION_CODE /* 1 */:
                return a7.a.f135e0;
            case Logger.VERBOSE /* 2 */:
                return a7.a.V;
            default:
                return a7.a.f134d0;
        }
    }
}
