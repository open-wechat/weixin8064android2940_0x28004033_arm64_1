package yk;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f437473a = true;

    /* renamed from: b, reason: collision with root package name */
    public Integer[] f437474b;

    /* renamed from: c, reason: collision with root package name */
    public Integer[] f437475c;

    public a() {
        Integer[] numArr = new Integer[4];
        for (int i16 = 0; i16 < 4; i16++) {
            numArr[i16] = 0;
        }
        this.f437474b = numArr;
        Integer[] numArr2 = new Integer[4];
        for (int i17 = 0; i17 < 4; i17++) {
            numArr2[i17] = 0;
        }
        this.f437475c = numArr2;
    }

    public final void a(int i16, byte[] data) {
        o.g(data, "data");
        if (this.f437473a && i16 != 0) {
            int i17 = i16 / 2;
            short[] sArr = new short[i17];
            for (int i18 = 0; i18 < i17; i18++) {
                int i19 = i18 * 2;
                sArr[i18] = (short) (((data[i19 + 1] & 255) << 8) | (data[i19] & 255));
            }
            double d16 = 0.0d;
            for (int i26 = 0; i26 < i17; i26++) {
                short s16 = sArr[i26];
                d16 += s16 * s16;
            }
            double dSqrt = Math.sqrt(d16 / i17);
            if (dSqrt < 50.0d) {
                Integer[] numArr = this.f437474b;
                numArr[0] = Integer.valueOf(numArr[0].intValue() + 1);
            } else if (dSqrt < 300.0d) {
                Integer[] numArr2 = this.f437474b;
                numArr2[1] = Integer.valueOf(numArr2[1].intValue() + 1);
            } else if (dSqrt < 2000.0d) {
                Integer[] numArr3 = this.f437474b;
                numArr3[2] = Integer.valueOf(numArr3[2].intValue() + 1);
            } else {
                Integer[] numArr4 = this.f437474b;
                numArr4[3] = Integer.valueOf(numArr4[3].intValue() + 1);
            }
        }
    }

    public final void b(int i16, int i17, String featureKey, int i18) {
        o.g(featureKey, "featureKey");
        int iIntValue = 0;
        for (Integer num : this.f437474b) {
            iIntValue += num.intValue();
        }
        if (iIntValue != 0) {
            int iIntValue2 = (this.f437474b[0].intValue() * 100) / iIntValue;
            int iIntValue3 = (this.f437474b[1].intValue() * 100) / iIntValue;
            int iIntValue4 = (this.f437474b[2].intValue() * 100) / iIntValue;
            int iIntValue5 = (this.f437474b[3].intValue() * 100) / iIntValue;
            int iIntValue6 = (this.f437475c[0].intValue() * 100) / iIntValue;
            int iIntValue7 = (this.f437475c[1].intValue() * 100) / iIntValue;
            int iIntValue8 = (this.f437475c[2].intValue() * 100) / iIntValue;
            int iIntValue9 = (this.f437475c[3].intValue() * 100) / iIntValue;
            m2.j("MicroMsg.AudioPlayerReportUtil", "audioType = " + i16 + " ,scenes = " + i17 + ",featureKey=" + featureKey + ",pcmSilent=" + iIntValue2 + ", pcmLow=" + iIntValue3 + ",pcmMiddle=" + iIntValue4 + ",pcmHigh=" + iIntValue5 + ",systemSilent=" + iIntValue6 + ",systemLow=" + iIntValue7 + ",systemMiddle=" + iIntValue8 + ",systemHigh=" + iIntValue9 + ",streamType=" + i18 + '}', null);
            g0.INSTANCE.q(18554, true, true, Integer.valueOf(i16), Integer.valueOf(i17), featureKey, Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3), Integer.valueOf(iIntValue4), Integer.valueOf(iIntValue5), Integer.valueOf(iIntValue6), Integer.valueOf(iIntValue7), Integer.valueOf(iIntValue8), Integer.valueOf(iIntValue9), Integer.valueOf(i18));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(int r52) {
        /*
            Method dump skipped, instructions count: 1643
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yk.a.c(int):void");
    }

    public final void d(int i16) {
        this.f437473a = false;
        if (i16 == 0) {
            m2.j("MicroMsg.VoiceMsgPCMPlayerIDKeyStat", "markMsgPlayerReport", null);
            g0.INSTANCE.B(1206L, 0L, 1L);
        } else {
            if (i16 != 1) {
                return;
            }
            m2.j("MicroMsg.VOIPPCMPlayerIDKeyStat", "markMsgPlayerReport", null);
            g0.INSTANCE.B(1207L, 0L, 1L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(int r48) {
        /*
            Method dump skipped, instructions count: 1645
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: yk.a.e(int):void");
    }
}
