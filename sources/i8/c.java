package i8;

import h8.h;
import s8.j;
import s8.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends j8.c {
    public int S;
    public final /* synthetic */ r8.e T;
    public final /* synthetic */ h8.c U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h8.c cVar, h hVar, r8.e eVar, h8.c cVar2) {
        super(cVar, hVar);
        this.T = eVar;
        this.U = cVar2;
    }

    @Override // j8.a
    public final Object o(Object obj) {
        int i10 = this.S;
        if (i10 != 0) {
            if (i10 == 1) {
                this.S = 2;
                za.b.H(obj);
                return obj;
            }
            throw new IllegalStateException("This coroutine had already completed");
        }
        this.S = 1;
        za.b.H(obj);
        r8.e eVar = this.T;
        j.d("null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>", eVar);
        w.b(2, eVar);
        return eVar.e(this.U, this);
    }
}
