package s;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final Context f8203a;

    /* renamed from: b, reason: collision with root package name */
    public final x.a f8204b;

    /* renamed from: c, reason: collision with root package name */
    public final f0.f f8205c;

    /* renamed from: d, reason: collision with root package name */
    public final f0.l0 f8206d;
    public final t.d e;

    /* renamed from: f, reason: collision with root package name */
    public final u0 f8207f;

    /* renamed from: g, reason: collision with root package name */
    public final long f8208g;

    /* renamed from: i, reason: collision with root package name */
    public final z.u f8210i;

    /* renamed from: j, reason: collision with root package name */
    public final d6.a f8211j;

    /* renamed from: k, reason: collision with root package name */
    public final z.p f8212k;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f8209h = new HashMap();

    /* renamed from: l, reason: collision with root package name */
    public final Object f8213l = new Object();

    /* renamed from: m, reason: collision with root package name */
    public ArrayList f8214m = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [t.e] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    public m(Context context, f0.f fVar, z.p pVar, long j7, z.u uVar, b2.s sVar) {
        ?? r02;
        this.f8203a = context;
        this.f8205c = fVar;
        if (Build.VERSION.SDK_INT >= 30) {
            r02 = new p7.f(context, (f2.a) null);
        } else {
            r02 = new p7.f(context, (f2.a) null);
        }
        t.d dVar = new t.d(r02);
        this.e = dVar;
        this.f8207f = u0.b(context);
        x.a aVar = new x.a(dVar);
        this.f8204b = aVar;
        f0.l0 l0Var = new f0.l0(aVar);
        this.f8206d = l0Var;
        synchronized (aVar.f9223a) {
            aVar.f9225c.add(l0Var);
        }
        this.f8208g = j7;
        this.f8210i = uVar;
        this.f8212k = pVar;
        try {
            List asList = Arrays.asList(dVar.b());
            this.f8211j = new d6.a(asList, dVar, fVar.f3165a);
            e(asList);
        } catch (t.a e) {
            throw new Exception(new Exception(e));
        }
    }

    public final LinkedHashSet a() {
        LinkedHashSet linkedHashSet;
        synchronized (this.f8213l) {
            linkedHashSet = new LinkedHashSet(this.f8214m);
        }
        return linkedHashSet;
    }

    public final ArrayList b(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            String str = (String) obj;
            if (!str.equals("0") && !str.equals("1")) {
                if (f2.a.C(str, this.e)) {
                    arrayList2.add(str);
                } else {
                    f2.c.q("Camera2CameraFactory", "Camera " + str + " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.");
                }
            } else {
                arrayList2.add(str);
            }
        }
        return arrayList2;
    }

    public final b0 c(String str) {
        synchronized (this.f8213l) {
            if (!this.f8214m.contains(str)) {
                throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
            }
        }
        Context context = this.f8203a;
        t.d dVar = this.e;
        c0 d10 = d(str);
        x.a aVar = this.f8204b;
        f0.l0 l0Var = this.f8206d;
        f0.f fVar = this.f8205c;
        return new b0(context, dVar, str, d10, aVar, l0Var, fVar.f3165a, fVar.f3166b, this.f8207f, this.f8208g, this.f8210i);
    }

    public final c0 d(String str) {
        HashMap hashMap = this.f8209h;
        try {
            c0 c0Var = (c0) hashMap.get(str);
            if (c0Var == null) {
                c0 c0Var2 = new c0(str, this.e);
                hashMap.put(str, c0Var2);
                return c0Var2;
            }
            return c0Var;
        } catch (t.a e) {
            throw new Exception(e);
        }
    }

    public final void e(List list) {
        try {
            ArrayList b10 = b(f2.b.m(this, this.f8212k, new ArrayList(list)));
            synchronized (this.f8213l) {
                try {
                    if (this.f8214m.equals(b10)) {
                        return;
                    }
                    f2.c.q("Camera2CameraFactory", "Updated available camera list: " + this.f8214m + " -> " + b10);
                    this.f8214m = b10;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (z.z0 e) {
            Log.e("Camera2CameraFactory", "Unable to get backward compatible camera ids", e);
            throw e;
        }
    }
}
