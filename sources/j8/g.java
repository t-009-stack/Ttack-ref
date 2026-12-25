package j8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class g extends a {
    public g(h8.c cVar) {
        super(cVar);
        if (cVar != null && cVar.h() != h8.i.P) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // h8.c
    public final h8.h h() {
        return h8.i.P;
    }
}
