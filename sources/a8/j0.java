package a8;

import com.oxprobabillity.hardtack.dp;
import com.oxprobabillity.hardtack.u1;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public String f213a;

    /* renamed from: b, reason: collision with root package name */
    public final File f214b;

    /* renamed from: c, reason: collision with root package name */
    public final dp f215c;

    /* renamed from: d, reason: collision with root package name */
    public final r8.a f216d;
    public volatile u1 e;

    /* renamed from: f, reason: collision with root package name */
    public final n0 f217f;

    /* renamed from: g, reason: collision with root package name */
    public final b f218g;

    /* renamed from: h, reason: collision with root package name */
    public o f219h;

    /* renamed from: i, reason: collision with root package name */
    public volatile c f220i;

    /* renamed from: j, reason: collision with root package name */
    public final HashMap f221j;

    /* renamed from: k, reason: collision with root package name */
    public final Set f222k;

    /* renamed from: l, reason: collision with root package name */
    public final HashMap f223l;

    /* renamed from: m, reason: collision with root package name */
    public int f224m;

    /* renamed from: n, reason: collision with root package name */
    public final HashMap f225n;

    /* renamed from: o, reason: collision with root package name */
    public final HashMap f226o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f227p;

    /* renamed from: q, reason: collision with root package name */
    public final LinkedHashSet f228q;

    public j0(o oVar, String str, ArrayList arrayList, Set set, File file) {
        LinkedHashSet linkedHashSet;
        g1 g1Var;
        dp dpVar = dp.f1581a;
        w wVar = w.W;
        s8.j.f("name", str);
        this.f213a = str;
        this.f214b = file;
        this.f215c = dpVar;
        this.f216d = wVar;
        this.e = null;
        this.f217f = new n0(0);
        byte[] bArr = new byte[8];
        f.f189a.nextBytes(bArr);
        this.f218g = new b(bArr);
        o oVar2 = oVar;
        o c10 = oVar2.c(((Number) wVar.a()).longValue());
        oVar2 = c10 != null ? c10 : oVar2;
        this.f219h = oVar2;
        byte[] bArr2 = c.f159g;
        this.f220i = ca.k.B(oVar2, this.f213a, ((Number) wVar.a()).longValue());
        this.f221j = new HashMap();
        Set set2 = set;
        if (set2 instanceof Collection) {
            linkedHashSet = new LinkedHashSet(set2);
        } else {
            linkedHashSet = new LinkedHashSet();
            d8.o.E0(set2, linkedHashSet);
        }
        this.f222k = linkedHashSet;
        this.f223l = new HashMap();
        this.f225n = new HashMap();
        this.f226o = new HashMap();
        this.f228q = new LinkedHashSet();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            c cVar = (c) obj;
            this.f221j.put(cVar.f164f, cVar);
        }
        try {
            File file2 = this.f214b;
            if (file2 != null) {
                if (!file2.exists()) {
                    file2 = null;
                }
                if (file2 != null) {
                    byte[] V = o8.j.V(file2);
                    long longValue = ((Number) this.f216d.a()).longValue();
                    DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(V));
                    try {
                        if (dataInputStream.readInt() == 1213483825) {
                            int readInt = dataInputStream.readInt();
                            for (int i11 = 0; i11 < readInt; i11++) {
                                byte[] bArr3 = new byte[dataInputStream.readUnsignedShort()];
                                dataInputStream.readFully(bArr3);
                                j c11 = g0.d.c(bArr3);
                                boolean readBoolean = dataInputStream.readBoolean();
                                int readUnsignedByte = dataInputStream.readUnsignedByte();
                                ArrayList arrayList2 = new ArrayList(readUnsignedByte);
                                for (int i12 = 0; i12 < readUnsignedByte; i12++) {
                                    byte[] bArr4 = new byte[16];
                                    dataInputStream.readFully(bArr4);
                                    arrayList2.add(u8.b.L(bArr4));
                                }
                                if (dataInputStream.readBoolean()) {
                                    byte[] bArr5 = new byte[16];
                                    dataInputStream.readFully(bArr5);
                                    g1Var = new g1(u8.b.G(bArr5));
                                } else {
                                    g1Var = null;
                                }
                                if (c11 != null && c11.b(longValue)) {
                                    l(this, c11, g1Var, readBoolean, arrayList2, null, 16);
                                }
                            }
                            int readInt2 = dataInputStream.readInt();
                            for (int i13 = 0; i13 < readInt2; i13++) {
                                byte[] bArr6 = new byte[16];
                                dataInputStream.readFully(bArr6);
                                b bVar = new b(bArr6);
                                long readLong = dataInputStream.readLong();
                                if (readLong > longValue) {
                                    this.f225n.put(bVar, Long.valueOf(readLong));
                                }
                            }
                        }
                        dataInputStream.close();
                    } finally {
                    }
                }
            }
        } catch (IOException unused) {
        }
        this.f217f.b(new s(this, 2));
    }

    public static final List g(byte[] bArr) {
        if (bArr.length % 16 == 0) {
            int length = bArr.length / 16;
            ArrayList arrayList = new ArrayList(length);
            for (int i10 = 0; i10 < length; i10++) {
                int i11 = i10 * 16;
                arrayList.add(new b(d8.l.Z(bArr, i11, i11 + 16)));
            }
            return arrayList;
        }
        return d8.v.P;
    }

    public static byte[] k(List list) {
        byte[] bArr = new byte[list.size() * 16];
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 >= 0) {
                d8.l.X(((b) obj).P, i10 * 16, 0, bArr, 0, 12);
                i10 = i11;
            } else {
                z.c.P();
                throw null;
            }
        }
        return bArr;
    }

    public static void l(j0 j0Var, j jVar, g1 g1Var, boolean z3, List list, h0 h0Var, int i10) {
        boolean z10;
        List list2;
        h0 h0Var2;
        long j7;
        b bVar;
        u0 u0Var;
        int i11 = 0;
        if ((i10 & 4) != 0) {
            z10 = false;
        } else {
            z10 = z3;
        }
        if ((i10 & 8) != 0) {
            list2 = d8.v.P;
        } else {
            list2 = list;
        }
        Object obj = null;
        if ((i10 & 16) != 0) {
            h0Var2 = null;
        } else {
            h0Var2 = h0Var;
        }
        HashMap hashMap = j0Var.f223l;
        b bVar2 = jVar.e;
        long min = Math.min(jVar.f211c * 1000, ((Number) j0Var.f216d.a()).longValue());
        if (jVar.f209a == i.R) {
            j7 = 86400000;
        } else {
            j7 = 259200000;
        }
        long j9 = j7 + min;
        if (h0Var2 != null && (u0Var = h0Var2.f204a.f175g) != null) {
            bVar = new b((byte[]) u0Var.Q);
        } else {
            bVar = null;
        }
        hashMap.put(bVar2, new f0(jVar, j9, z10, list2, g1Var, bVar));
        j0Var.f224m += jVar.f212d.length;
        if (hashMap.size() > 3000 || j0Var.f224m > 6000000) {
            Collection values = hashMap.values();
            s8.j.e("<get-values>(...)", values);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : values) {
                if (!((f0) obj2).f192c) {
                    arrayList.add(obj2);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = arrayList.size();
            while (i11 < size) {
                Object obj3 = arrayList.get(i11);
                i11++;
                b bVar3 = ((f0) obj3).f194f;
                Object obj4 = linkedHashMap.get(bVar3);
                if (obj4 == null) {
                    obj4 = new ArrayList();
                    linkedHashMap.put(bVar3, obj4);
                }
                ((List) obj4).add(obj3);
            }
            Iterator it = linkedHashMap.values().iterator();
            if (it.hasNext()) {
                obj = it.next();
                if (it.hasNext()) {
                    int size2 = ((List) obj).size();
                    do {
                        Object next = it.next();
                        int size3 = ((List) next).size();
                        if (size2 < size3) {
                            obj = next;
                            size2 = size3;
                        }
                    } while (it.hasNext());
                }
            }
            List list3 = (List) obj;
            if (list3 != null) {
                Iterator it2 = d8.o.C0(d8.o.A0(list3, new i0(0)), 300).iterator();
                while (it2.hasNext()) {
                    j0Var.f(((f0) it2.next()).f190a.e);
                }
            }
        }
    }

    public static final boolean q(j0 j0Var, u0 u0Var, d1 d1Var) {
        b bVar = j0Var.f218g;
        if (d1Var.f172c) {
            if (bVar.compareTo((b) u0Var.R) < 0) {
                return true;
            }
            return false;
        }
        if (((b) u0Var.R).compareTo(bVar) < 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(a8.j r17, a8.h0 r18) {
        /*
            Method dump skipped, instructions count: 1084
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a8.j0.a(a8.j, a8.h0):void");
    }

    public final void b(a aVar, p pVar, boolean z3, s1.h hVar) {
        d1 d1Var = new d1(aVar, pVar, z3, this.f219h, this.f218g);
        h0 h0Var = new h0(d1Var);
        this.f228q.add(h0Var);
        d1Var.f177i = new r(d1Var, this, h0Var, hVar);
        int i10 = 0;
        d1Var.f178j = new t(i10, this, h0Var);
        d1Var.f179k = new u(i10, this, h0Var);
        this.f217f.a(12000L, new a0.a(2, d1Var));
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        b1 b1Var = new b1(1, d1Var, d1.class, "take", "take([B)V", i13, i11, i12);
        a aVar2 = d1Var.f170a;
        aVar2.c(b1Var);
        aVar2.b(new c1(0, d1Var, d1.class, "close", "close()V", i13, i11, i12));
        byte[] bArr = d1.f169t;
        byte[] bArr2 = d1Var.f181m;
        s8.j.e("mine", bArr2);
        aVar2.a(d8.l.l0(bArr, bArr2));
        if (!d1Var.f180l) {
            aVar2.start();
        }
    }

    public final void c() {
        boolean z3;
        LinkedHashSet linkedHashSet = this.f228q;
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedHashSet) {
            if (((h0) obj).f204a.f175g != null) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj2 = arrayList.get(i11);
            i11++;
            u0 u0Var = ((h0) obj2).f204a.f175g;
            s8.j.c(u0Var);
            b bVar = (b) u0Var.R;
            Object obj3 = linkedHashMap.get(bVar);
            if (obj3 == null) {
                obj3 = new ArrayList();
                linkedHashMap.put(bVar, obj3);
            }
            ((List) obj3).add(obj2);
        }
        for (List<h0> list : linkedHashMap.values()) {
            Iterator it = list.iterator();
            if (it.hasNext()) {
                Object next = it.next();
                if (it.hasNext()) {
                    p pVar = ((h0) next).f204a.f171b;
                    do {
                        Object next2 = it.next();
                        p pVar2 = ((h0) next2).f204a.f171b;
                        if (pVar.compareTo(pVar2) > 0) {
                            next = next2;
                            pVar = pVar2;
                        }
                    } while (it.hasNext());
                }
                h0 h0Var = (h0) next;
                for (h0 h0Var2 : list) {
                    boolean z10 = h0Var2.f207d;
                    if (h0Var2 == h0Var) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    h0Var2.f207d = z3;
                    if (z3 && !z10) {
                        n();
                        Set keySet = this.f223l.keySet();
                        s8.j.e("<get-keys>(...)", keySet);
                        d8.o.c0(keySet, 1000, new m(1, h0Var2, this));
                    }
                }
            } else {
                throw new NoSuchElementException();
            }
        }
        u1 u1Var = this.e;
        if (u1Var != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            int size2 = arrayList.size();
            while (i10 < size2) {
                Object obj4 = arrayList.get(i10);
                i10++;
                u0 u0Var2 = ((h0) obj4).f204a.f175g;
                s8.j.c(u0Var2);
                g1 g1Var = (g1) u0Var2.S;
                Object obj5 = linkedHashMap2.get(g1Var);
                if (obj5 == null) {
                    obj5 = new ArrayList();
                    linkedHashMap2.put(g1Var, obj5);
                }
                ((List) obj5).add(obj4);
            }
            ArrayList arrayList2 = new ArrayList(linkedHashMap2.size());
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                g1 g1Var2 = (g1) entry.getKey();
                List list2 = (List) entry.getValue();
                HashSet hashSet = new HashSet();
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    hashSet.add(((h0) it2.next()).f204a.f171b);
                }
                arrayList2.add(new g0(g1Var2, hashSet));
            }
            u1Var.g(new c0(arrayList2));
        }
    }

    public final void d(p pVar) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f228q) {
            if (((h0) obj).f204a.f171b == pVar) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            ((h0) obj2).f204a.c();
        }
    }

    public final int e(p pVar) {
        int i10 = 0;
        LinkedHashSet linkedHashSet = this.f228q;
        if (linkedHashSet != null && linkedHashSet.isEmpty()) {
            return 0;
        }
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            if (((h0) it.next()).f204a.f171b == pVar && (i10 = i10 + 1) < 0) {
                z.c.O();
                throw null;
            }
        }
        return i10;
    }

    public final void f(b bVar) {
        f0 f0Var = (f0) this.f223l.remove(bVar);
        if (f0Var != null) {
            this.f224m -= f0Var.f190a.f212d.length;
        }
    }

    public final ArrayList h() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f228q) {
            if (((h0) obj).f207d) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void i() {
        byte[] bArr = c.f159g;
        this.f220i = ca.k.B(this.f219h, this.f213a, Math.max(((Number) this.f216d.a()).longValue(), this.f220i.f162c + 1000));
        Collection values = this.f223l.values();
        s8.j.e("<get-values>(...)", values);
        ArrayList arrayList = new ArrayList();
        for (Object obj : values) {
            f0 f0Var = (f0) obj;
            if (f0Var.f192c && f0Var.f190a.f209a == i.Q) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            f(((f0) obj2).f190a.e);
        }
        o(new j(i.Q, this.f220i.e, u8.b.F(this.f220i.f162c)), d8.v.P);
    }

    public final boolean j(b bVar, p pVar) {
        b bVar2;
        s8.j.f("node", bVar);
        LinkedHashSet linkedHashSet = this.f228q;
        if (linkedHashSet == null || !linkedHashSet.isEmpty()) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                d1 d1Var = ((h0) it.next()).f204a;
                if (d1Var.f171b == pVar) {
                    u0 u0Var = d1Var.f175g;
                    if (u0Var != null) {
                        bVar2 = (b) u0Var.R;
                    } else {
                        bVar2 = null;
                    }
                    if (s8.j.b(bVar2, bVar)) {
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }

    public final void m() {
        try {
            dp dpVar = this.f215c;
            if (dpVar != null) {
                dpVar.c(this.f219h.d());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        u1 u1Var = this.e;
        if (u1Var != null) {
            s8.j.f("identity", this.f219h);
            u1Var.g(new Object());
        }
    }

    public final void n() {
        boolean z3;
        long longValue = ((Number) this.f216d.a()).longValue();
        HashMap hashMap = this.f223l;
        Collection values = hashMap.values();
        s8.j.e("<get-values>(...)", values);
        ArrayList arrayList = new ArrayList();
        for (Object obj : values) {
            if (((f0) obj).f191b < longValue) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            f(((f0) obj2).f190a.e);
        }
        HashMap hashMap2 = this.f225n;
        Collection values2 = hashMap2.values();
        s8.j.e("<get-values>(...)", values2);
        Iterator it = values2.iterator();
        while (it.hasNext()) {
            Long l10 = (Long) it.next();
            s8.j.f("it", l10);
            if (l10.longValue() <= longValue) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                it.remove();
            }
        }
        if (hashMap2.size() > 60000) {
            Set keySet = hashMap2.keySet();
            Set keySet2 = hashMap.keySet();
            s8.j.e("<get-keys>(...)", keySet2);
            keySet.retainAll(keySet2);
        }
    }

    public final void o(j jVar, List list) {
        long j7;
        u1 u1Var;
        HashMap hashMap = this.f225n;
        b bVar = jVar.e;
        long min = Math.min(jVar.f211c * 1000, ((Number) this.f216d.a()).longValue());
        if (jVar.f209a == i.R) {
            j7 = 86400000;
        } else {
            j7 = 259200000;
        }
        hashMap.put(bVar, Long.valueOf(j7 + min + 86400000));
        l(this, jVar, this.f219h.b(), true, list, null, 16);
        ArrayList h6 = h();
        int size = h6.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = h6.get(i10);
            i10++;
            ((h0) obj).f204a.e(a1.S, jVar.f212d);
        }
        if (!h6.isEmpty() && !list.isEmpty() && (u1Var = this.e) != null) {
            u1Var.g(new x(list));
        }
        s();
    }

    public final void p(h0 h0Var) {
        boolean z3 = h0Var.f206c;
        ArrayList arrayList = h0Var.f205b;
        if (!z3) {
            ArrayList arrayList2 = new ArrayList();
            while (arrayList2.size() < 24 && !arrayList.isEmpty()) {
                Object remove = arrayList.remove(z.c.v(arrayList));
                s8.j.e("removeAt(...)", remove);
                b bVar = (b) remove;
                if (!this.f225n.containsKey(bVar)) {
                    arrayList2.add(bVar);
                }
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            h0Var.f206c = true;
            h0Var.f204a.e(a1.R, k(arrayList2));
        }
    }

    public final void r() {
        boolean z3;
        HashMap hashMap = this.f225n;
        HashMap hashMap2 = this.f223l;
        this.f227p = false;
        File file = this.f214b;
        if (file != null) {
            File file2 = new File(e2.a.i(file.getPath(), ".new"));
            try {
                DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(file2), 8192));
                try {
                    dataOutputStream.writeInt(1213483825);
                    dataOutputStream.writeInt(hashMap2.size());
                    for (Object obj : hashMap2.values()) {
                        s8.j.e("next(...)", obj);
                        f0 f0Var = (f0) obj;
                        g1 g1Var = f0Var.e;
                        List list = f0Var.f193d;
                        byte[] bArr = f0Var.f190a.f212d;
                        dataOutputStream.writeShort(bArr.length);
                        dataOutputStream.write(bArr);
                        dataOutputStream.writeBoolean(f0Var.f192c);
                        dataOutputStream.writeByte(list.size());
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            dataOutputStream.write(u8.b.k((UUID) it.next()));
                        }
                        if (g1Var != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        dataOutputStream.writeBoolean(z3);
                        if (g1Var != null) {
                            byte[] K = u8.b.K(g1Var.f203a);
                            s8.j.c(K);
                            dataOutputStream.write(K);
                        }
                    }
                    dataOutputStream.writeInt(hashMap.size());
                    for (Map.Entry entry : hashMap.entrySet()) {
                        b bVar = (b) entry.getKey();
                        long longValue = ((Number) entry.getValue()).longValue();
                        dataOutputStream.write(bVar.P);
                        dataOutputStream.writeLong(longValue);
                    }
                    dataOutputStream.close();
                    if (!file2.renameTo(file)) {
                        file.delete();
                        file2.renameTo(file);
                    }
                } finally {
                }
            } catch (IOException e) {
                file2.delete();
                e.printStackTrace();
            }
        }
    }

    public final void s() {
        if (this.f214b != null && !this.f227p) {
            this.f227p = true;
            this.f217f.a(5000L, new s(this, 0));
        }
    }
}
