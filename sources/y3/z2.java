package y3;

import android.view.ViewGroup;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class z2 {

    /* renamed from: a, reason: collision with root package name */
    public static final ViewGroup.LayoutParams f9881a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ad  */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.Collection, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final y3.x2 a(y3.a r6, k2.w r7, s2.d r8) {
        /*
            java.util.concurrent.atomic.AtomicBoolean r0 = y3.k1.f9750a
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r1, r2)
            r3 = 0
            if (r0 == 0) goto L3f
            r0 = 6
            f9.c r0 = f9.j.a(r2, r0, r3)
            c8.o r2 = y3.p0.f9771b0
            java.lang.Object r2 = r2.getValue()
            h8.h r2 = (h8.h) r2
            i9.d r2 = d9.z.a(r2)
            y3.j1 r4 = new y3.j1
            r4.<init>(r0, r3)
            r5 = 3
            d9.z.r(r2, r3, r3, r4, r5)
            a1.h r2 = new a1.h
            r4 = 25
            r2.<init>(r4, r0)
            java.lang.Object r0 = w2.l.f9156c
            monitor-enter(r0)
            java.lang.Object r4 = w2.l.f9161i     // Catch: java.lang.Throwable -> L3c
            java.util.ArrayList r2 = d8.o.w0(r4, r2)     // Catch: java.lang.Throwable -> L3c
            w2.l.f9161i = r2     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r0)
            w2.l.a()
            goto L3f
        L3c:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        L3f:
            int r0 = r6.getChildCount()
            if (r0 <= 0) goto L52
            android.view.View r0 = r6.getChildAt(r1)
            boolean r1 = r0 instanceof y3.t
            if (r1 == 0) goto L50
            y3.t r0 = (y3.t) r0
            goto L56
        L50:
            r0 = r3
            goto L56
        L52:
            r6.removeAllViews()
            goto L50
        L56:
            if (r0 != 0) goto L6e
            y3.t r0 = new y3.t
            android.content.Context r1 = r6.getContext()
            h8.h r2 = r7.j()
            r0.<init>(r1, r2)
            android.view.View r1 = r0.getView()
            android.view.ViewGroup$LayoutParams r2 = y3.z2.f9881a
            r6.addView(r1, r2)
        L6e:
            android.view.View r6 = r0.getView()
            r1 = 2131296496(0x7f0900f0, float:1.821091E38)
            java.lang.Object r6 = r6.getTag(r1)
            boolean r2 = r6 instanceof y3.x2
            if (r2 == 0) goto L80
            r3 = r6
            y3.x2 r3 = (y3.x2) r3
        L80:
            if (r3 != 0) goto L9c
            y3.x2 r3 = new y3.x2
            x3.b2 r6 = new x3.b2
            x3.f0 r2 = r0.getRoot()
            r6.<init>(r2)
            k2.z r2 = new k2.z
            r2.<init>(r7, r6)
            r3.<init>(r0, r2)
            android.view.View r6 = r0.getView()
            r6.setTag(r1, r3)
        L9c:
            r3.b(r8)
            h8.h r6 = r0.getCoroutineContext()
            h8.h r8 = r7.j()
            boolean r6 = s8.j.b(r6, r8)
            if (r6 != 0) goto Lb4
            h8.h r6 = r7.j()
            r0.setCoroutineContext(r6)
        Lb4:
            y3.y2 r6 = new y3.y2
            r6.<init>(r7)
            r0.setFrameEndScheduler$ui(r6)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.z2.a(y3.a, k2.w, s2.d):y3.x2");
    }
}
