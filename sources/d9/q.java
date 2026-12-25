package d9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final Object f2963a;

    /* renamed from: b, reason: collision with root package name */
    public final i f2964b;

    /* renamed from: c, reason: collision with root package name */
    public final r8.f f2965c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f2966d;
    public final Throwable e;

    public q(Object obj, i iVar, r8.f fVar, Object obj2, Throwable th) {
        this.f2963a = obj;
        this.f2964b = iVar;
        this.f2965c = fVar;
        this.f2966d = obj2;
        this.e = th;
    }

    public static q a(q qVar, i iVar, Throwable th, int i10) {
        Object obj = qVar.f2963a;
        if ((i10 & 2) != 0) {
            iVar = qVar.f2964b;
        }
        i iVar2 = iVar;
        r8.f fVar = qVar.f2965c;
        Object obj2 = qVar.f2966d;
        if ((i10 & 16) != 0) {
            th = qVar.e;
        }
        return new q(obj, iVar2, fVar, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (s8.j.b(this.f2963a, qVar.f2963a) && s8.j.b(this.f2964b, qVar.f2964b) && s8.j.b(this.f2965c, qVar.f2965c) && s8.j.b(this.f2966d, qVar.f2966d) && s8.j.b(this.e, qVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int i10 = 0;
        Object obj = this.f2963a;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        int i11 = hashCode * 31;
        i iVar = this.f2964b;
        if (iVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = iVar.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        r8.f fVar = this.f2965c;
        if (fVar == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = fVar.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Object obj2 = this.f2966d;
        if (obj2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = obj2.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        Throwable th = this.e;
        if (th != null) {
            i10 = th.hashCode();
        }
        return i14 + i10;
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f2963a + ", cancelHandler=" + this.f2964b + ", onCancellation=" + this.f2965c + ", idempotentResume=" + this.f2966d + ", cancelCause=" + this.e + ')';
    }

    public /* synthetic */ q(Object obj, i iVar, r8.f fVar, Throwable th, int i10) {
        this(obj, (i10 & 2) != 0 ? null : iVar, (i10 & 4) != 0 ? null : fVar, (Object) null, (i10 & 16) != 0 ? null : th);
    }
}
