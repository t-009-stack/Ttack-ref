package i8;

import j8.g;
import s8.j;
import s8.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends g {
    public int Q;
    public final /* synthetic */ r8.e R;
    public final /* synthetic */ h8.c S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(h8.c cVar, h8.c cVar2, r8.e eVar) {
        super(cVar);
        this.R = eVar;
        this.S = cVar2;
    }

    @Override // j8.a
    public final Object o(Object obj) {
        int i10 = this.Q;
        if (i10 != 0) {
            if (i10 == 1) {
                this.Q = 2;
                za.b.H(obj);
                return obj;
            }
            throw new IllegalStateException("This coroutine had already completed");
        }
        this.Q = 1;
        za.b.H(obj);
        r8.e eVar = this.R;
        j.d("null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>", eVar);
        w.b(2, eVar);
        return eVar.e(this.S, this);
    }
}
