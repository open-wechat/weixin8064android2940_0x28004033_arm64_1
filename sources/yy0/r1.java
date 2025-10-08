package yy0;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes10.dex */
public class r1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f440480a;

    /* renamed from: b, reason: collision with root package name */
    public final int f440481b;

    /* renamed from: c, reason: collision with root package name */
    public final String f440482c;

    /* renamed from: d, reason: collision with root package name */
    public final String f440483d;

    public r1(int i16, int i17, String str) {
        String str2;
        int i18;
        Map mapC;
        String str3 = "";
        int iIntValue = 0;
        try {
            mapC = da.c(str, "e", null);
        } catch (Exception e16) {
            e = e16;
            str2 = "";
            i18 = 0;
        }
        if (mapC == null) {
            throw new IllegalArgumentException("values == null");
        }
        int iIntValue2 = Integer.valueOf((String) mapC.get(".e.ShowType")).intValue();
        try {
            iIntValue = Integer.valueOf((String) mapC.get(".e.Action")).intValue();
            Integer.valueOf((String) mapC.get(".e.DispSec")).intValue();
            str2 = (String) mapC.get(".e.Url");
            try {
                str3 = (String) mapC.get(".e.Content");
            } catch (Exception e17) {
                e = e17;
                i18 = iIntValue;
                iIntValue = iIntValue2;
                m2.e("MicroMsg.UnifyErrorProcessor", e.toString(), null);
                int i19 = i18;
                iIntValue2 = iIntValue;
                iIntValue = i19;
                this.f440480a = iIntValue2;
                this.f440481b = iIntValue;
                this.f440482c = str3;
                this.f440483d = str2;
            }
        } catch (Exception e18) {
            e = e18;
            str2 = "";
        }
        this.f440480a = iIntValue2;
        this.f440481b = iIntValue;
        this.f440482c = str3;
        this.f440483d = str2;
    }
}
