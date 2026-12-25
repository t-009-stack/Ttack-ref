package j0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import z.p1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f4897a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f4898b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f4899c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f4900d;
    public final ArrayList e;

    /* renamed from: f, reason: collision with root package name */
    public final r0.d f4901f;

    /* renamed from: g, reason: collision with root package name */
    public final p1 f4902g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f4903h;

    /* renamed from: i, reason: collision with root package name */
    public final j f4904i;

    /* renamed from: j, reason: collision with root package name */
    public final j f4905j;

    public b(LinkedHashSet linkedHashSet, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, r0.d dVar, p1 p1Var, HashMap hashMap, j jVar, j jVar2) {
        s8.j.f("primaryStreamSpecResult", jVar);
        this.f4897a = linkedHashSet;
        this.f4898b = arrayList;
        this.f4899c = arrayList2;
        this.f4900d = arrayList3;
        this.e = arrayList4;
        this.f4901f = dVar;
        this.f4902g = p1Var;
        this.f4903h = hashMap;
        this.f4904i = jVar;
        this.f4905j = jVar2;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (!this.f4897a.equals(bVar.f4897a) || !this.f4898b.equals(bVar.f4898b) || !this.f4899c.equals(bVar.f4899c) || !this.f4900d.equals(bVar.f4900d) || !this.e.equals(bVar.e) || !s8.j.b(this.f4901f, bVar.f4901f) || !s8.j.b(this.f4902g, bVar.f4902g) || !this.f4903h.equals(bVar.f4903h) || !s8.j.b(this.f4904i, bVar.f4904i) || !s8.j.b(this.f4905j, bVar.f4905j)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = (this.e.hashCode() + ((this.f4900d.hashCode() + ((this.f4899c.hashCode() + ((this.f4898b.hashCode() + (this.f4897a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31;
        int i10 = 0;
        r0.d dVar = this.f4901f;
        if (dVar == null) {
            hashCode = 0;
        } else {
            hashCode = dVar.hashCode();
        }
        int i11 = (hashCode3 + hashCode) * 31;
        p1 p1Var = this.f4902g;
        if (p1Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = p1Var.hashCode();
        }
        int hashCode4 = (this.f4904i.hashCode() + ((this.f4903h.hashCode() + ((i11 + hashCode2) * 31)) * 31)) * 31;
        j jVar = this.f4905j;
        if (jVar != null) {
            i10 = jVar.hashCode();
        }
        return hashCode4 + i10;
    }

    public final String toString() {
        return "CalculatedUseCaseInfo(appUseCases=" + this.f4897a + ", cameraUseCases=" + this.f4898b + ", cameraUseCasesToAttach=" + this.f4899c + ", cameraUseCasesToKeep=" + this.f4900d + ", cameraUseCasesToDetach=" + this.e + ", streamSharing=" + this.f4901f + ", placeholderForExtensions=" + this.f4902g + ", useCaseConfigs=" + this.f4903h + ", primaryStreamSpecResult=" + this.f4904i + ", secondaryStreamSpecResult=" + this.f4905j + ')';
    }
}
