package gb;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends i {
    public static final HashSet A;

    /* renamed from: v, reason: collision with root package name */
    public PointF f3960v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f3961w;

    /* renamed from: x, reason: collision with root package name */
    public RectF f3962x;

    /* renamed from: y, reason: collision with root package name */
    public float f3963y;

    /* renamed from: z, reason: collision with root package name */
    public final HashMap f3964z;

    static {
        HashSet hashSet = new HashSet();
        A = hashSet;
        hashSet.add(13);
    }

    public d(Context context, a aVar) {
        super(context, aVar);
        this.f3964z = new HashMap();
    }

    @Override // gb.i, gb.f, gb.b
    public final boolean a(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        HashMap hashMap = this.f3964z;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 3) {
                    if (actionMasked != 5) {
                        if (actionMasked == 6) {
                            this.f3961w = true;
                            hashMap.remove(Integer.valueOf(motionEvent.getPointerId(motionEvent.getActionIndex())));
                        }
                    }
                } else {
                    hashMap.clear();
                }
            } else {
                hashMap.clear();
            }
            return super.a(motionEvent);
        }
        this.f3961w = true;
        hashMap.put(Integer.valueOf(motionEvent.getPointerId(motionEvent.getActionIndex())), new c(motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex())));
        return super.a(motionEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004a, code lost:
    
        if (r1.contains(r4.x, r4.y) != false) goto L20;
     */
    @Override // gb.f, gb.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(int r5) {
        /*
            r4 = this;
            r5 = 13
            boolean r5 = super.b(r5)
            r0 = 0
            if (r5 == 0) goto L50
            java.util.HashMap r5 = r4.f3964z
            java.util.Collection r5 = r5.values()
            java.util.Iterator r5 = r5.iterator()
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L50
            java.lang.Object r5 = r5.next()
            gb.c r5 = (gb.c) r5
            float r1 = r5.f3959d
            float r1 = java.lang.Math.abs(r1)
            float r2 = r4.f3963y
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r2 = 1
            if (r1 >= 0) goto L3b
            float r5 = r5.e
            float r5 = java.lang.Math.abs(r5)
            float r1 = r4.f3963y
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 < 0) goto L39
            goto L3b
        L39:
            r5 = r0
            goto L3c
        L3b:
            r5 = r2
        L3c:
            android.graphics.RectF r1 = r4.f3962x
            if (r1 == 0) goto L4d
            android.graphics.PointF r4 = r4.f3974n
            float r3 = r4.x
            float r4 = r4.y
            boolean r4 = r1.contains(r3, r4)
            if (r4 == 0) goto L4d
            goto L50
        L4d:
            if (r5 == 0) goto L50
            return r2
        L50:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: gb.d.b(int):boolean");
    }

    @Override // gb.f
    public final boolean c() {
        RectF rectF;
        ArrayList arrayList = this.f3972l;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            Integer num = (Integer) obj;
            int intValue = num.intValue();
            c cVar = (c) this.f3964z.get(num);
            MotionEvent motionEvent = this.f3952d;
            float x10 = motionEvent.getX(motionEvent.findPointerIndex(intValue));
            MotionEvent motionEvent2 = this.f3952d;
            float y5 = motionEvent2.getY(motionEvent2.findPointerIndex(intValue));
            float f10 = cVar.f3958c;
            cVar.f3958c = x10;
            cVar.f3959d = cVar.f3956a - x10;
            cVar.e = cVar.f3957b - y5;
        }
        if (this.f3982q) {
            PointF pointF = this.f3974n;
            PointF pointF2 = this.f3960v;
            float f11 = pointF2.x - pointF.x;
            float f12 = pointF2.y - pointF.y;
            this.f3960v = pointF;
            if (this.f3961w) {
                this.f3961w = false;
                ((org.maplibre.android.maps.g) this.f3955h).a(this, 0.0f, 0.0f);
                return true;
            }
            ((org.maplibre.android.maps.g) this.f3955h).a(this, f11, f12);
            return true;
        }
        if (b(13)) {
            org.maplibre.android.maps.n nVar = ((org.maplibre.android.maps.g) this.f3955h).f7372a;
            if (nVar.f7406c.f7436n) {
                if (nVar.f()) {
                    nVar.f7404a.c();
                }
                Iterator it = nVar.f7411i.iterator();
                while (it.hasNext()) {
                    org.maplibre.android.location.h hVar = (org.maplibre.android.location.h) it.next();
                    org.maplibre.android.location.l lVar = hVar.f7175b;
                    if (lVar.e.f7281o0 && lVar.d()) {
                        if (arrayList.size() > 1) {
                            RectF rectF2 = this.f3962x;
                            if (rectF2 != null && !rectF2.equals(lVar.e.f7284r0)) {
                                this.f3962x = lVar.e.f7284r0;
                                hVar.f7174a = true;
                            } else if (rectF2 == null && (rectF = lVar.e.f7284r0) != null) {
                                this.f3962x = rectF;
                                hVar.f7174a = true;
                            }
                            float f13 = this.f3963y;
                            float f14 = lVar.e.f7283q0;
                            if (f13 != f14) {
                                this.f3963y = f14;
                                hVar.f7174a = true;
                            }
                        } else {
                            float f15 = this.f3963y;
                            float f16 = lVar.e.f7282p0;
                            if (f15 != f16) {
                                this.f3963y = f16;
                                hVar.f7174a = true;
                            }
                        }
                    } else {
                        lVar.e(8, null, 750L, null, null, null);
                    }
                }
                h();
                this.f3960v = this.f3974n;
                this.f3961w = false;
                return true;
            }
        }
        return false;
    }

    @Override // gb.f
    public final int d() {
        return 1;
    }

    @Override // gb.i
    public final void i() {
        super.i();
        org.maplibre.android.maps.n nVar = ((org.maplibre.android.maps.g) this.f3955h).f7372a;
        nVar.c();
        Iterator it = nVar.f7411i.iterator();
        while (it.hasNext()) {
            org.maplibre.android.location.h hVar = (org.maplibre.android.location.h) it.next();
            org.maplibre.android.location.l lVar = hVar.f7175b;
            if (lVar.e.f7281o0 && !hVar.f7174a && lVar.d()) {
                this.f3963y = lVar.e.f7282p0;
                this.f3962x = null;
            }
            hVar.f7174a = false;
        }
    }

    @Override // gb.i
    public final HashSet j() {
        return A;
    }

    @Override // gb.f
    public final void g() {
    }
}
