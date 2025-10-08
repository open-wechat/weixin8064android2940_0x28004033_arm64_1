package zr1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes3.dex */
public class b extends e {

    /* renamed from: a, reason: collision with root package name */
    public int f447203a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object[] f447204b;

    public b(Object[] objArr) {
        this.f447204b = objArr;
    }

    @Override // zr1.d
    public boolean a(Map map) {
        if (map == null) {
            return false;
        }
        for (Object obj : map.values()) {
            try {
                String strValueOf = obj instanceof String ? (String) obj : obj instanceof Number ? String.valueOf(obj) : null;
                if (strValueOf != null && strValueOf.length() > this.f447203a) {
                    this.f447203a = strValueOf.length();
                    this.f447204b[0] = obj;
                }
            } catch (Exception e16) {
                m2.e("Amoeba.ParamsUtils", "[getMaxLengthParam] throw Exception : " + e16.getMessage(), null);
            }
        }
        return false;
    }
}
