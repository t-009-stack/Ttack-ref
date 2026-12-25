package com.oxprobabillity.hardtack;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class hk extends j8.i implements r8.e {
    public final /* synthetic */ t3 T;
    public final /* synthetic */ np U;
    public final /* synthetic */ String V;
    public final /* synthetic */ long W;
    public final /* synthetic */ long X;
    public final /* synthetic */ long Y;
    public final /* synthetic */ k2.z0 Z;

    /* renamed from: a0, reason: collision with root package name */
    public final /* synthetic */ k2.z0 f1738a0;

    /* renamed from: b0, reason: collision with root package name */
    public final /* synthetic */ k2.z0 f1739b0;

    /* renamed from: c0, reason: collision with root package name */
    public final /* synthetic */ k2.z0 f1740c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hk(t3 t3Var, np npVar, String str, long j7, long j9, long j10, k2.z0 z0Var, k2.z0 z0Var2, k2.z0 z0Var3, k2.z0 z0Var4, h8.c cVar) {
        super(2, cVar);
        this.T = t3Var;
        this.U = npVar;
        this.V = str;
        this.W = j7;
        this.X = j9;
        this.Y = j10;
        this.Z = z0Var;
        this.f1738a0 = z0Var2;
        this.f1739b0 = z0Var3;
        this.f1740c0 = z0Var4;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        hk hkVar = (hk) m((h8.c) obj2, (d9.x) obj);
        c8.a0 a0Var = c8.a0.f1343a;
        hkVar.o(a0Var);
        return a0Var;
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        return new hk(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.f1738a0, this.f1739b0, this.f1740c0, cVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v2, types: [i4.d] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [int] */
    @Override // j8.a
    public final Object o(Object obj) {
        x8.c cVar;
        c8.a0 a0Var;
        ArrayList arrayList;
        boolean z3;
        c8.a0 a0Var2;
        int i10;
        boolean Q;
        c8.a0 a0Var3;
        int min;
        int i11;
        f3.s sVar;
        i8.a aVar = i8.a.P;
        za.b.H(obj);
        b2.s sVar2 = this.T.f2211a;
        np npVar = this.U;
        byte[] C = sVar2.C(npVar, 16777216);
        k2.z0 z0Var = this.Z;
        c8.a0 a0Var4 = c8.a0.f1343a;
        boolean z10 = false;
        if (C == null) {
            String F1 = e9.F1("Couldn't read this file.", new Object[0], null, null, 28);
            Set set = lk.f1908a;
            z0Var.setValue(F1);
            return a0Var4;
        }
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(C, 0, C.length);
        if (decodeByteArray != null) {
            Set set2 = lk.f1908a;
            this.f1738a0.setValue(decodeByteArray);
            return a0Var4;
        }
        Iterable T = f2.e.T(0, Math.min(4000, C.length));
        if (!(T instanceof Collection) || !((Collection) T).isEmpty()) {
            Iterator it = T.iterator();
            do {
                cVar = (x8.c) it;
                if (cVar.R) {
                }
            } while (C[cVar.nextInt()] != 0);
            String F12 = e9.F1("Not a text file, {0}.", new Object[]{h7.h(npVar.f1973d)}, null, null, 28);
            Set set3 = lk.f1908a;
            z0Var.setValue(F12);
            return a0Var4;
        }
        String str = new String(C, a9.b.f263a);
        Set set4 = lk.f1908a;
        k2.z0 z0Var2 = this.f1739b0;
        z0Var2.setValue(str);
        Set set5 = in.f1803a;
        String str2 = (String) z0Var2.getValue();
        String lowerCase = a9.n.u0(this.V, '.', BuildConfig.FLAVOR).toLowerCase(Locale.ROOT);
        s8.j.e("toLowerCase(...)", lowerCase);
        s8.j.f("s", str2);
        boolean z11 = true;
        List q02 = a9.n.q0(str2, new char[]{'\n'}, 6);
        ArrayList arrayList2 = new ArrayList(d8.p.T(q02, 10));
        Iterator it2 = q02.iterator();
        while (it2.hasNext()) {
            arrayList2.add(a9.n.B0(a9.u.P((String) it2.next(), "\t", "    "), '\r'));
        }
        if (d8.l.q0(new String[]{"md", "txt", "rst", "json", "csv", BuildConfig.FLAVOR}).contains(lowerCase) || arrayList2.size() >= 12000) {
            a0Var = a0Var4;
            List C0 = d8.o.C0(arrayList2, 60000);
            arrayList = new ArrayList(d8.p.T(C0, 10));
            Iterator it3 = C0.iterator();
            while (it3.hasNext()) {
                arrayList.add(new i4.g((String) it3.next()));
            }
        } else {
            boolean contains = d8.l.q0(new String[]{"py", "sh", "rb", "yml", "yaml", "toml", "mk", "cmake", "pl"}).contains(lowerCase);
            arrayList = new ArrayList(d8.p.T(arrayList2, 10));
            int size = arrayList2.size();
            boolean z12 = false;
            int i12 = 0;
            while (i12 < size) {
                Object obj2 = arrayList2.get(i12);
                i12++;
                ?? r11 = (String) obj2;
                ?? dVar = new i4.d();
                ?? r13 = z10;
                while (r13 < r11.length()) {
                    char charAt = r11.charAt(r13);
                    i10 = size;
                    long j7 = this.Y;
                    if (z12) {
                        z3 = z11;
                        int f02 = a9.n.f0(r11, "*/", r13, z10, 4);
                        if (f02 >= 0) {
                            int i13 = f02 + 2;
                            in.a(dVar, r11, r13, i13, new f3.s(j7));
                            i11 = i13;
                            z12 = z10;
                            size = i10;
                            z11 = z3;
                            r13 = i11;
                        } else {
                            in.a(dVar, r11, r13, r11.length(), new f3.s(j7));
                            a0Var2 = a0Var4;
                            break;
                        }
                    } else {
                        z3 = z11;
                        if (!contains && a9.u.Q(r11, "/*", r13, z10)) {
                            int i14 = r13 + 2;
                            in.a(dVar, r11, r13, i14, new f3.s(j7));
                            i11 = i14;
                            size = i10;
                            z11 = z3;
                            z12 = z11;
                        } else {
                            if (contains) {
                                if (charAt == '#') {
                                    Q = z3;
                                } else {
                                    Q = z10;
                                }
                            } else {
                                Q = a9.u.Q(r11, "//", r13, z10);
                            }
                            if (Q) {
                                in.a(dVar, r11, r13, r11.length(), new f3.s(j7));
                                a0Var2 = a0Var4;
                                break;
                                break;
                            }
                            if (charAt == '\"' || charAt == '\'') {
                                a0Var3 = a0Var4;
                                int i15 = r13 + 1;
                                while (i15 < r11.length() && r11.charAt(i15) != charAt) {
                                    if (r11.charAt(i15) == '\\') {
                                        i15++;
                                    }
                                    i15++;
                                }
                                min = Math.min(r11.length(), i15 + 1);
                                in.a(dVar, r11, r13, min, new f3.s(this.X));
                            } else if (!Character.isLetter(charAt) && charAt != '_') {
                                int i16 = r13 + 1;
                                while (i16 < r11.length() && !Character.isLetter(r11.charAt(i16)) && !a9.n.W("_\"'/#", r11.charAt(i16))) {
                                    i16++;
                                }
                                dVar.c(r11, r13, i16);
                                i11 = i16;
                                size = i10;
                                z11 = z3;
                            } else {
                                min = r13;
                                while (min < r11.length() && (Character.isLetterOrDigit(r11.charAt(min)) || r11.charAt(min) == '_')) {
                                    min++;
                                }
                                Set set6 = in.f1803a;
                                String substring = r11.substring(r13, min);
                                s8.j.e("substring(...)", substring);
                                if (set6.contains(substring)) {
                                    a0Var3 = a0Var4;
                                    sVar = new f3.s(this.W);
                                } else {
                                    a0Var3 = a0Var4;
                                    sVar = null;
                                }
                                in.a(dVar, r11, r13, min, sVar);
                            }
                            i11 = min;
                            size = i10;
                            z11 = z3;
                            a0Var4 = a0Var3;
                            z10 = false;
                        }
                        r13 = i11;
                    }
                }
                z3 = z11;
                a0Var2 = a0Var4;
                i10 = size;
                arrayList.add(dVar.f());
                size = i10;
                z11 = z3;
                a0Var4 = a0Var2;
                z10 = false;
            }
            a0Var = a0Var4;
        }
        this.f1740c0.setValue(arrayList);
        return a0Var;
    }
}
