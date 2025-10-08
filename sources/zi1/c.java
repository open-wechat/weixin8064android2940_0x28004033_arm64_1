package zi1;

import com.tencent.mm.sdk.platformtools.m2;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Vector;

/* loaded from: classes10.dex */
public class c {

    /* renamed from: a */
    public final HashMap f444957a = new HashMap();

    /* renamed from: b */
    public final a f444958b;

    public c(a aVar) {
        this.f444958b = null;
        this.f444958b = aVar;
    }

    public void a(String str, int i16, String str2, d dVar) {
        m2.j("MicroMsg.exdevie.IBeaconManager", "advertismentProcess, brand = %s, rssi = %d", str, Integer.valueOf(i16));
        if (dVar == null) {
            m2.e("MicroMsg.exdevie.IBeaconManager", "null == aProtocal", null);
            return;
        }
        b bVar = new b();
        bVar.f444954a = dVar;
        bVar.f444956c = str2;
        HashMap map = this.f444957a;
        if (!map.containsKey(bVar)) {
            Vector vector = new Vector();
            vector.add(Integer.valueOf(i16));
            map.put(bVar, vector);
            return;
        }
        Vector vector2 = (Vector) map.get(bVar);
        vector2.add(Integer.valueOf(i16));
        try {
            if (1 <= vector2.size()) {
                try {
                    b(vector2, bVar);
                } catch (Exception e16) {
                    m2.e("MicroMsg.exdevie.IBeaconManager", "calDistance failed!!!, %s", e16.getMessage());
                }
            }
        } finally {
            vector2.clear();
        }
    }

    public final void b(Vector vector, b bVar) {
        m2.j("MicroMsg.exdevie.IBeaconManager", "calDistance", null);
        int size = vector.size();
        int[] iArr = new int[size];
        for (int i16 = 0; i16 < size; i16++) {
            iArr[i16] = ((Integer) vector.elementAt(i16)).intValue();
        }
        if (size == 0) {
            throw new NullPointerException("null == aDataGroup || 0 == aDataGroup.length");
        }
        if (1 != size) {
            for (int i17 = 0; i17 < size; i17++) {
                int i18 = iArr[i17];
            }
            double dA = r.a(iArr, 5);
            if (size == 0) {
                throw new NullPointerException("null == dataGroup || 0 == dataGroup.length");
            }
            double dA2 = r.a(iArr, 5);
            BigDecimal bigDecimal = new BigDecimal(0.0d);
            int i19 = 0;
            while (i19 < size) {
                bigDecimal = bigDecimal.add(new BigDecimal(iArr[i19]).subtract(new BigDecimal(dA2)).pow(2));
                i19++;
                iArr = iArr;
            }
            int[] iArr2 = iArr;
            double dPow = Math.pow(bigDecimal.divide(new BigDecimal(size - 1), 5, 4).doubleValue(), 0.5d);
            double dDoubleValue = new BigDecimal(0.15d).multiply(new BigDecimal(dPow)).add(new BigDecimal(dA)).doubleValue();
            double dDoubleValue2 = new BigDecimal(3.09d).multiply(new BigDecimal(dPow)).add(new BigDecimal(dA)).doubleValue();
            int[] iArr3 = new int[size];
            int i26 = 0;
            for (int i27 = 0; i27 < size; i27++) {
                int i28 = iArr2[i27];
                double d16 = i28;
                if (d16 >= dDoubleValue && d16 <= dDoubleValue2) {
                    iArr3[i26] = i28;
                    i26++;
                }
            }
            nh5.a.g(null, i26 != 0);
            iArr = new int[i26];
            for (int i29 = 0; i29 < i26; i29++) {
                iArr[i29] = iArr3[i29];
            }
            for (int i36 = 0; i36 < i26; i36++) {
                int i37 = iArr[i36];
            }
        }
        if (iArr.length == 0) {
            throw new NullPointerException("null == ret || 0 == ret.length");
        }
        double dA3 = r.a(iArr, 5);
        bVar.f444955b = new BigDecimal(dA3).divide(new BigDecimal(1), 3, 4).doubleValue();
        double d17 = bVar.f444954a.f444960b.f445000f;
        double d18 = (dA3 * 1.0d) / d17;
        double dPow2 = d18 < 1.0d ? Math.pow(d18, 10.0d) : (Math.pow(d18, 9.9476d) * 0.92093d) + 0.54992d;
        m2.j("MicroMsg.exdevie.IBeaconManager", "txPower = %f , rssi = %f,distance = %f", Double.valueOf(d17), Double.valueOf(dA3), Double.valueOf(dPow2));
        this.f444958b.d(dPow2, bVar);
    }
}
