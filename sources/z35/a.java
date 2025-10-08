package z35;

import android.graphics.PointF;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class a {
    public static double a(List list, List list2) {
        int size = list.size();
        int size2 = list2.size();
        double dFloatValue = 0.0d;
        double dFloatValue2 = 0.0d;
        for (int i16 = 0; i16 < size && i16 < size2; i16 += 2) {
            int i17 = i16 + 1;
            dFloatValue += (((Float) list.get(i16)).floatValue() * ((Float) list2.get(i16)).floatValue()) + (((Float) list.get(i17)).floatValue() * ((Float) list2.get(i17)).floatValue());
            dFloatValue2 += (((Float) list.get(i16)).floatValue() * ((Float) list2.get(i17)).floatValue()) - (((Float) list.get(i17)).floatValue() * ((Float) list2.get(i16)).floatValue());
        }
        if (dFloatValue != 0.0d) {
            double dAtan = Math.atan(dFloatValue2 / dFloatValue);
            return Math.acos((dFloatValue * Math.cos(dAtan)) + (dFloatValue2 * Math.sin(dAtan)));
        }
        m2.e("MicroMsg.GestureRecognizer.ToIos", "devide a but a == 0", null);
        return 1.5707963267948966d;
    }

    public static List b(List list, double d16) {
        double d17 = d16 / 200.0d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PointF(((PointF) list.get(0)).x, ((PointF) list.get(0)).y));
        PointF pointF = (PointF) list.get(0);
        int size = list.size();
        double d18 = 0.0d;
        int i16 = 1;
        double d19 = 0.0d;
        while (i16 < size) {
            PointF pointF2 = (PointF) list.get(i16);
            double dHypot = (float) Math.hypot(pointF.x - pointF2.x, pointF.y - pointF2.y);
            double d26 = d19 + dHypot;
            if (d26 < d17) {
                pointF = (PointF) list.get(i16);
                i16++;
                d19 = d26;
            } else if (dHypot > d18) {
                double d27 = (d17 - d19) / dHypot;
                pointF = new PointF((float) (pointF.x + ((pointF2.x - r12) * d27)), (float) (pointF.y + (d27 * (pointF2.y - r4))));
                arrayList.add(pointF);
                d19 = 0.0d;
            }
            d18 = 0.0d;
        }
        return arrayList;
    }

    public static List c(List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            int size = list.size();
            arrayList.add((PointF) list.get(0));
            int size2 = arrayList.size() - 1;
            for (int i16 = 1; i16 < size; i16++) {
                if (!((PointF) list.get(i16)).equals(arrayList.get(size2))) {
                    arrayList.add((PointF) list.get(i16));
                    size2 = arrayList.size() - 1;
                }
            }
            m2.j("MicroMsg.GestureRecognizer", arrayList.toString(), null);
        }
        return arrayList;
    }

    public static List d(List list) {
        try {
            PointF pointF = (PointF) list.get(0);
            int size = list.size();
            double dHypot = 0.0d;
            for (int i16 = 1; i16 < size; i16++) {
                PointF pointF2 = (PointF) list.get(i16);
                dHypot += (float) Math.hypot(pointF.x - pointF2.x, pointF.y - pointF2.y);
                pointF = (PointF) list.get(i16);
            }
            return b(list, dHypot);
        } catch (Throwable th6) {
            m2.e("MicroMsg.GestureRecognizer.ToIos", th6.toString(), null);
            return new ArrayList();
        }
    }

    public static List e(List list) {
        int size = list.size();
        double d16 = 0.0d;
        double d17 = 0.0d;
        for (int i16 = 0; i16 < size; i16++) {
            PointF pointF = (PointF) list.get(i16);
            d16 += pointF.x;
            d17 += pointF.y;
        }
        double d18 = size;
        PointF pointF2 = new PointF((float) (d16 / d18), (float) (d17 / d18));
        for (int i17 = 0; i17 < size; i17++) {
            PointF pointF3 = (PointF) list.get(i17);
            pointF3.x -= pointF2.x;
            pointF3.y -= pointF2.y;
        }
        double dMax = -1.7976931348623157E308d;
        double dMin = Double.MAX_VALUE;
        double dMin2 = Double.MAX_VALUE;
        double dMax2 = -1.7976931348623157E308d;
        for (int i18 = 0; i18 < size; i18++) {
            PointF pointF4 = (PointF) list.get(i18);
            dMin = Math.min(dMin, pointF4.x);
            dMax = Math.max(dMax, pointF4.x);
            dMin2 = Math.min(dMin2, pointF4.y);
            dMax2 = Math.max(dMax2, pointF4.y);
        }
        double d19 = dMax - dMin;
        double d26 = dMax2 - dMin2;
        double dMax3 = Math.max(d19, d26);
        boolean z16 = Math.min(d19, d26) / dMax3 < 0.20000000298023224d;
        double d27 = 150.0d / d19;
        double d28 = 150.0d / d26;
        if (z16) {
            d27 = 150.0d / dMax3;
            d28 = 150.0d / dMax3;
        }
        for (int i19 = 0; i19 < size; i19++) {
            PointF pointF5 = (PointF) list.get(i19);
            pointF5.x = (float) (pointF5.x * d27);
            pointF5.y = (float) (pointF5.y * d28);
        }
        PointF pointF6 = (PointF) list.get(0);
        double dAtan2 = Math.atan2(pointF6.y, pointF6.x);
        double dFloor = (Math.floor((0.39269908169872414d + dAtan2) / 0.7853981633974483d) * 0.7853981633974483d) - dAtan2;
        double dCos = Math.cos(dFloor);
        double dSin = Math.sin(dFloor);
        for (int i26 = 0; i26 < size; i26++) {
            PointF pointF7 = (PointF) list.get(i26);
            float f16 = pointF7.y;
            float f17 = (float) ((pointF7.x * dCos) - (f16 * dSin));
            pointF7.x = f17;
            pointF7.y = (float) ((f17 * dSin) + (f16 * dCos));
        }
        ArrayList arrayList = new ArrayList();
        double dPow = 0.0d;
        for (int i27 = 0; i27 < size; i27++) {
            PointF pointF8 = (PointF) list.get(i27);
            arrayList.add(Float.valueOf(pointF8.x));
            arrayList.add(Float.valueOf(pointF8.y));
            dPow += Math.pow(pointF8.x, 2.0d) + Math.pow(pointF8.y, 2.0d);
        }
        double dSqrt = Math.sqrt(dPow);
        int size2 = arrayList.size();
        for (int i28 = 0; i28 < size2; i28++) {
            arrayList.set(i28, Float.valueOf((float) ((((Float) arrayList.get(i28)).floatValue() / dSqrt) + 1.0E-4d)));
        }
        return arrayList;
    }
}
