package y7;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v1 {
    public static final w1 e = new w1(2500.0d, 1.3d, 15000.0d, 2.0f);

    /* renamed from: a, reason: collision with root package name */
    public final i f10234a;

    /* renamed from: b, reason: collision with root package name */
    public final d2.h f10235b;

    /* renamed from: c, reason: collision with root package name */
    public final b1.g2 f10236c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicInteger f10237d;

    public v1(i iVar) {
        s8.j.f("store", iVar);
        this.f10234a = iVar;
        this.f10235b = new d2.h(4, new s1.i1(9));
        this.f10236c = new b1.g2(Math.min(62914560L, Runtime.getRuntime().maxMemory() / 8));
        this.f10237d = new AtomicInteger(-1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0567, code lost:
    
        r0 = r22;
        r9 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x056d, code lost:
    
        r6 = r0.f2680b;
        r31 = -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0576, code lost:
    
        if (r6 <= 0) goto L354;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0578, code lost:
    
        r12 = (float[]) r0.f2681c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0582, code lost:
    
        if (r12[0] >= r14) goto L355;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0584, code lost:
    
        r53 = r2;
        r2 = (long[]) r0.f2682d;
        r54 = r7;
        r6 = r2[0];
        r2 = r6 - 1;
        r0.f2680b = r2;
        r12 = r12[r2];
        r22 = r2[r2];
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x059b, code lost:
    
        r24 = r2 << 2;
        r25 = r2;
        r2 = r24 + 1;
        r26 = r9;
        r9 = r0.f2680b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x05a5, code lost:
    
        if (r2 >= r9) goto L358;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x05a7, code lost:
    
        r10 = r24 + 2;
        r55 = r2;
        r2 = java.lang.Math.min(r24 + 5, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x05b1, code lost:
    
        if (r10 >= r2) goto L360;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x05b3, code lost:
    
        r9 = (float[]) r0.f2681c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x05bd, code lost:
    
        if (r9[r10] >= r9[r55]) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x05bf, code lost:
    
        r55 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x05c1, code lost:
    
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x05c4, code lost:
    
        r2 = (float[]) r0.f2681c;
        r9 = r2[r55];
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x05cc, code lost:
    
        if (r9 >= r12) goto L359;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x05ce, code lost:
    
        r2[r25] = r9;
        r2 = (long[]) r0.f2682d;
        r2[r25] = r2[r55];
        r9 = r26;
        r2 = r55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x05dd, code lost:
    
        ((float[]) r0.f2681c)[r25] = r12;
        ((long[]) r0.f2682d)[r25] = r22;
        r2 = (int) (r6 >> 20);
        r9 = ((int) r6) & 1048575;
        r10 = r44;
        r12 = r10.get(r2);
        r44 = r11;
        r11 = r42;
        s8.j.e(r11, r12);
        r12 = (y7.x1) r12;
        r23 = r13;
        r13 = r12.f10263g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0604, code lost:
    
        if (r13[r9] != false) goto L269;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0606, code lost:
    
        r13[r9] = true;
        r13 = r0.f10281l + 1;
        r0.f10281l = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0612, code lost:
    
        if ((r13 & 1023) != 0) goto L193;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0614, code lost:
    
        r0.f10275f.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0619, code lost:
    
        r13 = r12.f10261d[r9];
        r13 = r12.f10262f[r9];
        r13 = r12.f10258a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0629, code lost:
    
        if (r6 != r46) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x062b, code lost:
    
        r56 = r13 + r53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x062f, code lost:
    
        if (r56 >= r14) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0631, code lost:
    
        r24 = r15;
        r22 = new y7.t0(r23, r24, 0.0f, r5.f10108c, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0640, code lost:
    
        r26 = r6;
        r51 = r22;
        r14 = r56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0669, code lost:
    
        r15 = r13.f10299n;
        r22 = r15[r9];
        r15 = r15[r9 + 1];
        r56 = r5;
        r5 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0675, code lost:
    
        if (r5 >= r15) goto L363;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0677, code lost:
    
        r22 = r5;
        r5 = r13.f10300o[r22];
        r25 = r5 >> 1;
        r58 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0686, code lost:
    
        if ((r5 & 1) != 1) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0688, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x068b, code lost:
    
        if (r5 == false) goto L213;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x068d, code lost:
    
        r14 = r12.f10260c[r25];
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0698, code lost:
    
        if (r14 != Float.POSITIVE_INFINITY) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x069a, code lost:
    
        r57 = r12;
        r16 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0703, code lost:
    
        r5 = r22 + 1;
        r15 = r16;
        r12 = r57;
        r14 = r58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x069f, code lost:
    
        if (r5 == false) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x06a1, code lost:
    
        r59 = r5;
        r5 = r13.f10290d[r25];
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x06a7, code lost:
    
        r60 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x06b5, code lost:
    
        if (r12.f10263g[r5] != false) goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x06b7, code lost:
    
        if (r59 == false) goto L225;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x06b9, code lost:
    
        r14 = r13.f10297l[r25];
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x06c2, code lost:
    
        r60 = (r13 + r60) + r1[(r14 - r13) & 255];
        r14 = r12.f10261d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x06d2, code lost:
    
        if (r60 >= r14[r5]) goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x06d4, code lost:
    
        r14[r5] = r60;
        r12.e[r5] = r5;
        r14 = r12.f10262f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x06dc, code lost:
    
        if (r59 == false) goto L232;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x06de, code lost:
    
        r57 = r12;
        r12 = r13.f10296k[r25];
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x06f0, code lost:
    
        r14[r5] = (byte) (r12 + 128);
        r16 = r15;
        r0.h(r0.a(r13, r5) + r60, y7.y1.c(r2, r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x06e9, code lost:
    
        r57 = r12;
        r12 = r13.f10297l[r25];
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x06be, code lost:
    
        r14 = r13.f10296k[r25];
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x06aa, code lost:
    
        r59 = r5;
        r5 = r13.e[r25];
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0692, code lost:
    
        r14 = r12.f10259b[r25];
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x068a, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x070d, code lost:
    
        r58 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0713, code lost:
    
        if (r13.e(r9) == false) goto L267;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0715, code lost:
    
        r5 = r10.get(r2);
        s8.j.e(r11, r5);
        r5 = (y7.x1) r5;
        r12 = r5.f10258a.f10289c[r9];
        r13 = r12 >> 16;
        r12 = r12 & 65535;
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x072c, code lost:
    
        if (r14 >= 4) goto L366;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x072f, code lost:
    
        if (r14 >= 2) goto L243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0731, code lost:
    
        r15 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0736, code lost:
    
        if ((r14 & 1) != 0) goto L247;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0738, code lost:
    
        r16 = r12;
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0740, code lost:
    
        if (r15 != r12) goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0746, code lost:
    
        if (r5.f10264h[r14] != null) goto L252;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0748, code lost:
    
        r0.b(r2, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x074b, code lost:
    
        r12 = r5.f10264h[r14];
        s8.j.c(r12);
        r15 = r5.f10265i[r14];
        s8.j.c(r15);
        r22 = r2;
        r2 = r12.length;
        r57 = r5;
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x075f, code lost:
    
        if (r5 >= r2) goto L367;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0761, code lost:
    
        r59 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0765, code lost:
    
        if (r12[r5] != r9) goto L262;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0767, code lost:
    
        r60 = r12;
        r12 = r15[r5];
        r61 = r14;
        r62 = r15;
        r14 = r10.get((int) (r12 >> 20));
        s8.j.e(r11, r14);
        r14 = (y7.x1) r14;
        r15 = ((int) r12) & 1048575;
        r63 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0785, code lost:
    
        if (r14.f10263g[r15] != false) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0787, code lost:
    
        r2 = r14.f10261d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x078d, code lost:
    
        if (r13 >= r2[r15]) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x078f, code lost:
    
        r2[r15] = r13;
        r2 = r14.e;
        r2 = r0.f10279j;
        r65 = r5;
        r2[r15] = (-2) - r2.f8493c;
        r2.a(r6);
        r14.f10262f[r15] = r13;
        r0.h(r0.a(r14.f10258a, r15) + r13, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x07bf, code lost:
    
        r5 = r65 + 1;
        r2 = r59;
        r12 = r60;
        r14 = r61;
        r15 = r62;
        r13 = r63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x07b2, code lost:
    
        r65 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x07b5, code lost:
    
        r65 = r5;
        r60 = r12;
        r63 = r13;
        r61 = r14;
        r62 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x07d6, code lost:
    
        r14 = r14 + 1;
        r12 = r16;
        r2 = r22;
        r5 = r57;
        r13 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x07d1, code lost:
    
        r22 = r2;
        r57 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x073c, code lost:
    
        r16 = r12;
        r12 = 4096;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0733, code lost:
    
        r15 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x07e2, code lost:
    
        r42 = r11;
        r13 = r23;
        r15 = r24;
        r11 = r44;
        r2 = r53;
        r7 = r54;
        r5 = r56;
        r14 = r58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x07f2, code lost:
    
        r44 = r10;
        r9 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0647, code lost:
    
        r24 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x064d, code lost:
    
        if (r6 != r48) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x064f, code lost:
    
        r56 = r13 + r44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x0653, code lost:
    
        if (r56 >= r14) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0655, code lost:
    
        r23 = r23;
        r22 = new y7.t0(r23, r24, r23.f10294i[r24], r5.f10108c, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0667, code lost:
    
        r23 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x07f8, code lost:
    
        r42 = r11;
        r13 = r23;
        r11 = r44;
        r2 = r53;
        r7 = r54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0803, code lost:
    
        r56 = r5;
        r54 = r7;
        r26 = r9;
        r11 = r42;
        r10 = r44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x080d, code lost:
    
        if (r51 != null) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x080f, code lost:
    
        r3 = null;
        r14 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x0819, code lost:
    
        if (r26 >= 0) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x081b, code lost:
    
        r3 = z.c.J(r51);
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x0820, code lost:
    
        r14 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x0823, code lost:
    
        r2 = z.c.a(r51);
        r5 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x082d, code lost:
    
        r3 = (int) (r5 >> 20);
        r7 = r10.get(r3);
        s8.j.e(r11, r7);
        r7 = (y7.x1) r7;
        r5 = ((int) r5) & 1048575;
        r6 = r7.e[r5];
     */
    /* JADX WARN: Code restructure failed: missing block: B:285:0x0841, code lost:
    
        if (r6 != (-1)) goto L294;
     */
    /* JADX WARN: Code restructure failed: missing block: B:286:0x087f, code lost:
    
        r5 = r31;
        r23 = r54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x0883, code lost:
    
        if (r6 > r5) goto L298;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x0885, code lost:
    
        r6 = r0.f10279j.f8492b[(-2) - r6];
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x088d, code lost:
    
        r31 = r5;
        r5 = r6;
        r54 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x0893, code lost:
    
        r48 = r6 >> 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x0898, code lost:
    
        if ((r6 & 1) != 1) goto L301;
     */
    /* JADX WARN: Code restructure failed: missing block: B:293:0x089a, code lost:
    
        r51 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x089f, code lost:
    
        r6 = r7.f10258a;
        r9 = r6.f10294i[r48];
     */
    /* JADX WARN: Code restructure failed: missing block: B:295:0x08a7, code lost:
    
        if (r51 == false) goto L305;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x08a9, code lost:
    
        r49 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:297:0x08ae, code lost:
    
        if (r51 == false) goto L309;
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x08b0, code lost:
    
        r50 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x08b8, code lost:
    
        r2.add(new y7.t0(r6, r48, r49, r50, r51));
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x08c0, code lost:
    
        if (r51 == false) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:302:0x08c2, code lost:
    
        r6 = r7.f10258a.e[r48];
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x08cf, code lost:
    
        r6 = y7.y1.c(r3, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:305:0x08c9, code lost:
    
        r6 = r7.f10258a.f10290d[r48];
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x08b5, code lost:
    
        r50 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:307:0x08ac, code lost:
    
        r49 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:308:0x089d, code lost:
    
        r51 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:311:0x0847, code lost:
    
        if (r1.e[r54] != r5) goto L289;
     */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x084d, code lost:
    
        if (r11[r54] >= Float.POSITIVE_INFINITY) goto L289;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x0853, code lost:
    
        if (r1.f10290d[r54] != r5) goto L288;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x0859, code lost:
    
        if (r7.f10262f[r5] != r9) goto L289;
     */
    /* JADX WARN: Code restructure failed: missing block: B:318:0x085b, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x085e, code lost:
    
        r5 = r4.f10108c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x0862, code lost:
    
        if (r3 == false) goto L293;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x0864, code lost:
    
        r45 = r1.f10294i[r54];
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x0868, code lost:
    
        r2.add(new y7.t0(r1, r54, r5, r45, !r3));
        java.util.Collections.reverse(r2);
        r3 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x085d, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x0549, code lost:
    
        r22 = r8;
        r24 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x04ff, code lost:
    
        r26 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x050e, code lost:
    
        r1 = r7;
        r7 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x0515, code lost:
    
        r14 = Float.POSITIVE_INFINITY;
        r51 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x04d6, code lost:
    
        r6 = r10;
        r9 = r6.f10260c[r14];
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x0511, code lost:
    
        r1 = r7;
        r7 = r14;
        r6 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x04c3, code lost:
    
        r2 = r9;
        r11 = Float.POSITIVE_INFINITY;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x04c6, code lost:
    
        r2 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x04b5, code lost:
    
        r21 = Float.POSITIVE_INFINITY;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x04a5, code lost:
    
        r9 = Float.POSITIVE_INFINITY;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x042c, code lost:
    
        r8.f10283n = y7.j.l(r3.f10211b, 14);
        r8.f10284o = y7.j.m(r3.f10210a, 14);
        r8.f10285p = (((float) y7.j.k(java.lang.Math.max(java.lang.Math.abs(r4.e.f10210a), java.lang.Math.abs(r3.f10210a)), 14)) * r0.f9990c) * r8.f10273c.f10249d;
        r0 = new d2.h(10);
        r0.f2681c = new float[4096];
        r0.f2682d = new long[4096];
        r2 = java.lang.Math.max(r13.f10294i[r15], 0.01f);
        r3 = java.lang.Math.max(r7.f10294i[r14], 0.01f);
        r46 = y7.y1.c(r6, r13.f10290d[r15]);
        r48 = y7.y1.c(r6, r13.e[r15]);
        r9 = r11.f10259b[r15];
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x049f, code lost:
    
        if (r9 >= Float.POSITIVE_INFINITY) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x04a1, code lost:
    
        r9 = (r9 * r3) / r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x04a6, code lost:
    
        r11 = r11.f10260c[r15];
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x04ac, code lost:
    
        if (r11 >= Float.POSITIVE_INFINITY) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x04ae, code lost:
    
        r21 = ((r2 - r3) * r11) / r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x04b9, code lost:
    
        if (r46 != r48) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x04bd, code lost:
    
        if (r21 >= r9) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x04bf, code lost:
    
        r2 = Float.POSITIVE_INFINITY;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x04c0, code lost:
    
        r11 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x04c8, code lost:
    
        if (r12 != r6) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x04ca, code lost:
    
        if (r14 != r15) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x04ce, code lost:
    
        if (r3 > r3) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x04d0, code lost:
    
        r9 = r11[r14];
        r6 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x04de, code lost:
    
        if (r9 >= Float.POSITIVE_INFINITY) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x04e0, code lost:
    
        r20 = (java.lang.Math.abs(r3 - r3) * r9) / r3;
        r9 = r4.f10108c;
        r1 = r5.f10108c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x04f2, code lost:
    
        if (r9 <= r1) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x04f4, code lost:
    
        r26 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0502, code lost:
    
        r21 = new y7.t0(r7, r14, r9, r1, r26);
        r1 = r7;
        r7 = r14;
        r14 = r20;
        r51 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0518, code lost:
    
        r9 = (byte) (r1.f10297l[r7] + 128);
        r0 = (byte) (r1.f10296k[r7] + 128);
        r10 = r11[r7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0530, code lost:
    
        if (r10 >= Float.POSITIVE_INFINITY) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0532, code lost:
    
        r22 = r8;
        r24 = r12;
        y7.y1.d(r6, r0, r22, r1, r24, r1.e[r7], ((r3 - r3) * r10) / r3, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x054e, code lost:
    
        r9 = r6.f10260c[r7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0554, code lost:
    
        if (r9 >= Float.POSITIVE_INFINITY) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0556, code lost:
    
        y7.y1.d(r6, r0, r22, r1, r24, r1.f10290d[r7], (r9 * r3) / r3, r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0964  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:232:0x031f -> B:17:0x0072). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable a(y7.u r68, y7.u r69, y7.c3 r70, j8.c r71) {
        /*
            Method dump skipped, instructions count: 2464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.v1.a(y7.u, y7.u, y7.c3, j8.c):java.io.Serializable");
    }

    public final z1 b(final int i10, final int i11, final a2 a2Var) {
        int i12;
        s1 s1Var;
        z1 z1Var;
        z1 z1Var2;
        int i13;
        int i14;
        byte b10;
        if (i10 < 0 || i11 < 0 || i10 >= 16384 || i11 >= 16384) {
            return null;
        }
        int i15 = (i10 << 15) | (i11 << 1);
        if (a2Var == a2.Q) {
            i12 = 1;
        } else {
            i12 = 0;
        }
        int i16 = i15 | i12;
        b1.g2 g2Var = this.f10236c;
        synchronized (g2Var) {
            s1Var = (s1) ((LinkedHashMap) g2Var.R).get(Integer.valueOf(i16));
        }
        if (s1Var != null) {
            return s1Var.f10192a;
        }
        if (a2Var == a2.P) {
            byte[] bArr = (byte[]) this.f10234a.U.c(new q1(i10, i11, 1));
            if (bArr != null) {
                if (bArr.length < 12) {
                    z1Var = null;
                } else {
                    ByteBuffer order = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                    int i17 = order.getInt();
                    int i18 = order.getInt();
                    int i19 = order.getInt();
                    if (i17 >= 0 && i18 >= 0 && i19 >= 0) {
                        long j7 = i19;
                        if (bArr.length != (4 * j7) + (i18 * 24) + (i17 * 4) + 12) {
                            z1Var2 = null;
                        } else {
                            int[] iArr = new int[i17];
                            for (int i20 = 0; i20 < i17; i20++) {
                                iArr[i20] = order.getInt();
                            }
                            int[] iArr2 = new int[i18];
                            int[] iArr3 = new int[i18];
                            int[] iArr4 = new int[i18];
                            short[] sArr = new short[i18];
                            z1Var2 = null;
                            short[] sArr2 = new short[i18];
                            float[] fArr = new float[i18];
                            byte[] bArr2 = new byte[i18];
                            byte[] bArr3 = new byte[i18];
                            byte[] bArr4 = new byte[i18];
                            int i21 = 0;
                            while (i21 < i18) {
                                iArr2[i21] = order.getInt();
                                iArr3[i21] = order.getInt();
                                iArr4[i21] = order.getInt();
                                sArr[i21] = order.getShort();
                                sArr2[i21] = order.getShort();
                                fArr[i21] = order.getFloat();
                                bArr2[i21] = order.get();
                                bArr3[i21] = order.get();
                                bArr4[i21] = order.get();
                                order.get();
                                int i22 = i21;
                                int i23 = iArr2[i22];
                                if (i23 >= 0 && i23 < i17 && (i13 = iArr3[i22]) >= 0 && i13 < i17 && (i14 = iArr4[i22]) >= 0) {
                                    short s10 = sArr[i22];
                                    if (i14 + (s10 & 65535) <= j7 && s10 != 0 && (b10 = bArr2[i22]) >= 0 && b10 < 17) {
                                        i21 = i22 + 1;
                                    }
                                }
                            }
                            int[] iArr5 = new int[i19];
                            for (int i24 = 0; i24 < i19; i24++) {
                                iArr5[i24] = order.getInt();
                            }
                            z1Var = new z1(i10, i11, iArr, iArr2, iArr3, iArr4, sArr, sArr2, fArr, bArr2, bArr3, bArr4, iArr5);
                        }
                        z1Var = z1Var2;
                        break;
                    }
                }
            }
            z1Var2 = null;
            z1Var = z1Var2;
            break;
        } else {
            z1Var = (z1) c(i10, i11, new r8.e() { // from class: y7.r1
                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    k kVar = (k) obj;
                    b2 b2Var = (b2) obj2;
                    s8.j.f("mvt", kVar);
                    s8.j.f("builder", b2Var);
                    return b2Var.e(i10, i11, kVar, a2Var);
                }
            });
        }
        b1.g2 g2Var2 = this.f10236c;
        synchronized (g2Var2) {
            try {
                if (((s1) ((LinkedHashMap) g2Var2.R).put(Integer.valueOf(i16), new s1(z1Var))) != null) {
                    g2Var2.Q -= r2.f10193b;
                }
                g2Var2.Q += r0.f10193b;
                Iterator it = ((LinkedHashMap) g2Var2.R).values().iterator();
                while (g2Var2.Q > g2Var2.P && it.hasNext()) {
                    g2Var2.Q -= ((s1) it.next()).f10193b;
                    it.remove();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z1Var;
    }

    public final Object c(int i10, int i11, r8.e eVar) {
        byte[] bArr = (byte[]) this.f10234a.U.c(new q1(i10, i11, 0));
        if (bArr == null) {
            return null;
        }
        return this.f10235b.l(new s1.h(8, eVar, bArr));
    }
}
