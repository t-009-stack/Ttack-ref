package q4;

import a8.u0;
import android.text.Layout;
import android.text.TextPaint;
import com.oxprobabillity.hardtack.q3;
import i4.p0;
import i4.t;
import java.text.BreakIterator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import k2.u2;
import m4.o;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements t {

    /* renamed from: a, reason: collision with root package name */
    public final String f7658a;

    /* renamed from: b, reason: collision with root package name */
    public final p0 f7659b;

    /* renamed from: c, reason: collision with root package name */
    public final List f7660c;

    /* renamed from: d, reason: collision with root package name */
    public final List f7661d;
    public final o e;

    /* renamed from: f, reason: collision with root package name */
    public final u4.c f7662f;

    /* renamed from: g, reason: collision with root package name */
    public final d f7663g;

    /* renamed from: h, reason: collision with root package name */
    public final CharSequence f7664h;

    /* renamed from: i, reason: collision with root package name */
    public final j4.e f7665i;

    /* renamed from: j, reason: collision with root package name */
    public u0 f7666j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f7667k;

    /* renamed from: l, reason: collision with root package name */
    public final int f7668l;

    /* JADX WARN: Code restructure failed: missing block: B:151:0x04bb, code lost:
    
        if ((r3.f4788b.f4803c & 1095216660480L) == 0) goto L498;
     */
    /* JADX WARN: Code restructure failed: missing block: B:508:0x009d, code lost:
    
        if (r7 == 1) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x04dd  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0638  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x066b  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x078c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x08da  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0955  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x097f A[LOOP:7: B:335:0x097d->B:336:0x097f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0990  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x09ba  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x06f0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0569  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:486:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:491:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00ad  */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, q4.c] */
    /* JADX WARN: Type inference failed for: r11v60, types: [u5.u, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3, types: [android.text.TextPaint, android.graphics.Paint, q4.d] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.List, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v95, types: [android.text.Spannable] */
    /* JADX WARN: Type inference failed for: r9v22, types: [java.lang.CharSequence, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c(java.lang.String r39, i4.p0 r40, java.util.List r41, java.util.List r42, m4.o r43, u4.c r44) {
        /*
            Method dump skipped, instructions count: 2523
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q4.c.<init>(java.lang.String, i4.p0, java.util.List, java.util.List, m4.o, u4.c):void");
    }

    @Override // i4.t
    public final float a() {
        float f10;
        j4.e eVar = this.f7665i;
        float f11 = eVar.e;
        TextPaint textPaint = eVar.f5460b;
        if (!Float.isNaN(f11)) {
            return eVar.e;
        }
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = eVar.f5459a;
        lineInstance.setText(new j4.b(charSequence, charSequence.length()));
        PriorityQueue priorityQueue = new PriorityQueue(10, new q3(3));
        int i10 = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new c8.j(Integer.valueOf(i10), Integer.valueOf(next)));
            } else {
                c8.j jVar = (c8.j) priorityQueue.peek();
                if (jVar != null && ((Number) jVar.Q).intValue() - ((Number) jVar.P).intValue() < next - i10) {
                    priorityQueue.poll();
                    priorityQueue.add(new c8.j(Integer.valueOf(i10), Integer.valueOf(next)));
                }
            }
            i10 = next;
        }
        if (priorityQueue.isEmpty()) {
            f10 = 0.0f;
        } else {
            Iterator it = priorityQueue.iterator();
            if (it.hasNext()) {
                c8.j jVar2 = (c8.j) it.next();
                float desiredWidth = Layout.getDesiredWidth(eVar.b(), ((Number) jVar2.P).intValue(), ((Number) jVar2.Q).intValue(), textPaint);
                while (it.hasNext()) {
                    c8.j jVar3 = (c8.j) it.next();
                    desiredWidth = Math.max(desiredWidth, Layout.getDesiredWidth(eVar.b(), ((Number) jVar3.P).intValue(), ((Number) jVar3.Q).intValue(), textPaint));
                }
                f10 = desiredWidth;
            } else {
                throw new NoSuchElementException();
            }
        }
        eVar.e = f10;
        return f10;
    }

    @Override // i4.t
    public final boolean b() {
        boolean z3;
        u0 u0Var = this.f7666j;
        if (u0Var != null) {
            z3 = u0Var.C();
        } else {
            z3 = false;
        }
        if (!z3) {
            if (!this.f7667k && i.a(this.f7659b)) {
                h3.c cVar = h.f7680a;
                h3.c cVar2 = h.f7680a;
                u2 u2Var = (u2) cVar2.Q;
                if (u2Var == null) {
                    if (u5.h.d()) {
                        u2Var = cVar2.l();
                        cVar2.Q = u2Var;
                    } else {
                        u2Var = i.f7681a;
                    }
                }
                if (((Boolean) u2Var.getValue()).booleanValue()) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    @Override // i4.t
    public final float c() {
        return this.f7665i.c();
    }
}
