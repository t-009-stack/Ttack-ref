package com.oxprobabillity.hardtack;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.speech.tts.TextToSpeech;
import com.github.luben.zstd.BuildConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class rj implements r8.a {
    public final /* synthetic */ int P;

    public /* synthetic */ rj(int i10) {
        this.P = i10;
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [android.speech.tts.TextToSpeech$OnInitListener, java.lang.Object] */
    @Override // r8.a
    public final Object a() {
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        int i11 = 0;
        switch (i10) {
            case 0:
                return new q9.d(q9.c1.f7711a, 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new q9.d(q9.f0.f7724a, 0);
            case Logger.VERBOSE /* 2 */:
                return new b9();
            case Logger.DEBUG /* 3 */:
                pk.f2047c.setValue(null);
                return a0Var;
            case Logger.INFO /* 4 */:
                uk ukVar = uk.f2252a;
                return BuildConfig.FLAVOR;
            case 5:
                uk ukVar2 = uk.f2252a;
                return "walk";
            case 6:
                uk ukVar3 = uk.f2252a;
                return "dark";
            case 7:
                uk ukVar4 = uk.f2252a;
                return "eng";
            case 8:
                List list = jb.f1817a;
                return jb.h();
            case j1.d.f4947d /* 9 */:
                Set q02 = d8.l.q0(new String[]{"US", "LR", "MM", "GB"});
                List list2 = jb.f1817a;
                if (q02.contains(jb.h())) {
                    return "us";
                }
                return "metric";
            case j1.d.f4948f /* 10 */:
                uk ukVar5 = uk.f2252a;
                return "phone";
            case 11:
                List J = z.c.J(ll.f1909a);
                k8.b bVar = wi.Z;
                ArrayList arrayList = new ArrayList(d8.p.T(bVar, 10));
                Iterator it = bVar.iterator();
                while (it.hasNext()) {
                    arrayList.add(new ol((wi) it.next()));
                }
                ArrayList v0 = d8.o.v0(J, arrayList);
                c8.o oVar = xm.f2380i;
                ArrayList w02 = d8.o.w0(v0, new ml(((Number) d8.c0.E("Polaris", e9.l1().f2386f)).intValue()));
                x8.d T = f2.e.T(0, 22);
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = T.iterator();
                while (true) {
                    x8.c cVar = (x8.c) it2;
                    if (cVar.R) {
                        Object next = cVar.next();
                        int intValue = ((Number) next).intValue();
                        c8.o oVar2 = xm.f2380i;
                        if (e9.l1().e.get(Integer.valueOf(intValue)) != null && !s8.j.b(e9.l1().e.get(Integer.valueOf(intValue)), "Toliman")) {
                            arrayList2.add(next);
                        }
                    } else {
                        ArrayList arrayList3 = new ArrayList(d8.p.T(arrayList2, 10));
                        int size = arrayList2.size();
                        int i12 = 0;
                        while (i12 < size) {
                            Object obj = arrayList2.get(i12);
                            i12++;
                            arrayList3.add(new ml(((Number) obj).intValue()));
                        }
                        ArrayList v02 = d8.o.v0(w02, arrayList3);
                        c8.o oVar3 = xm.f2380i;
                        x8.d u10 = z.c.u(e9.l1().f2387g);
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it3 = u10.iterator();
                        while (true) {
                            x8.c cVar2 = (x8.c) it3;
                            if (cVar2.R) {
                                Object next2 = cVar2.next();
                                int intValue2 = ((Number) next2).intValue();
                                c8.o oVar4 = xm.f2380i;
                                if (((vm) e9.l1().f2387g.get(intValue2)).f2316c == 1 || d8.l.q0(new String[]{"Crux", "Ursa Minor", "Lyra"}).contains(((vm) e9.l1().f2387g.get(intValue2)).f2314a)) {
                                    arrayList4.add(next2);
                                }
                            } else {
                                ArrayList arrayList5 = new ArrayList(d8.p.T(arrayList4, 10));
                                int size2 = arrayList4.size();
                                while (i11 < size2) {
                                    Object obj2 = arrayList4.get(i11);
                                    i11++;
                                    arrayList5.add(new kl(((Number) obj2).intValue()));
                                }
                                return d8.o.v0(v02, arrayList5);
                            }
                        }
                    }
                }
                break;
            case 12:
                qn.f2079b.setValue(Boolean.FALSE);
                return a0Var;
            case 13:
                qn.f2079b.setValue(Boolean.TRUE);
                return a0Var;
            case 14:
                wc wcVar = wc.f2330a;
                wc.a();
                return a0Var;
            case j1.d.f4950h /* 15 */:
                return (AudioManager) h7.g().getSystemService(AudioManager.class);
            case 16:
                return new AudioFocusRequest.Builder(3).setAudioAttributes(nm.e).build();
            case 17:
                return new TextToSpeech(h7.g(), new Object());
            case 18:
                return ym.a("Data/sky.json");
            case 19:
                c8.o oVar5 = xm.f2380i;
                return new xm(ym.a("Data/sky.json"));
            case 20:
                return new q9.d(q9.r.f7782a, 0);
            case 21:
                q9.c1 c1Var = q9.c1.f7711a;
                return new q9.h0(c1Var, c1Var);
            case 22:
                return new q9.d(sm.f2180a, 0);
            case 23:
                return new q9.d(q9.r.f7782a, 0);
            case 24:
                return new q9.d(q9.r.f7782a, 0);
            case 25:
                return new q9.d(new q9.d(q9.r.f7782a, 0), 0);
            case 26:
                File file = new File(h7.g().getFilesDir(), "Hardtack");
                file.mkdirs();
                return file;
            case 27:
                File file2 = new File(h7.g().getFilesDir(), "Modules");
                file2.mkdirs();
                return file2;
            case 28:
                c8.o oVar6 = ym.f2412a;
                File file3 = new File(ym.b(), "Atlas");
                file3.mkdirs();
                return file3;
            default:
                c8.o oVar7 = ym.f2412a;
                File file4 = new File(ym.b(), "Partial");
                file4.mkdirs();
                return file4;
        }
    }
}
