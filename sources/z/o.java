package z;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f10514a;

    /* renamed from: b, reason: collision with root package name */
    public final f0.h f10515b;

    public o(ArrayList arrayList, f0.h hVar) {
        this.f10514a = arrayList;
        this.f10515b = hVar;
        f2.c.d("Camera ID set cannot be empty.", !arrayList.isEmpty());
    }

    public final String a() {
        ArrayList arrayList = this.f10514a;
        boolean z3 = true;
        if (arrayList.size() != 1) {
            z3 = false;
        }
        f2.c.m("getInternalId() is only available for single-camera identifiers.", z3);
        return (String) d8.o.h0(arrayList);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof o) {
                o oVar = (o) obj;
                if (!this.f10514a.equals(oVar.f10514a) || !s8.j.b(this.f10515b, oVar.f10515b)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i10;
        int hashCode = this.f10514a.hashCode() * 31;
        f0.h hVar = this.f10515b;
        if (hVar != null) {
            i10 = hVar.hashCode();
        } else {
            i10 = 0;
        }
        return hashCode + i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0029, code lost:
    
        if (r8 == null) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            r8 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CameraIdentifier{cameraIds="
            r0.<init>(r1)
            r6 = 0
            r7 = 62
            java.util.ArrayList r2 = r8.f10514a
            java.lang.String r3 = ","
            r4 = 0
            r5 = 0
            java.lang.String r1 = d8.o.n0(r2, r3, r4, r5, r6, r7)
            r0.append(r1)
            f0.h r8 = r8.f10515b
            if (r8 == 0) goto L2b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = ", compatId="
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            if (r8 != 0) goto L2d
        L2b:
            java.lang.String r8 = ""
        L2d:
            r1 = 125(0x7d, float:1.75E-43)
            java.lang.String r8 = e2.a.k(r0, r8, r1)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: z.o.toString():java.lang.String");
    }
}
