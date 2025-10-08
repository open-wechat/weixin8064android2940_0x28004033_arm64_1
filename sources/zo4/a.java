package zo4;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class a {
    public static String a(String str, HashMap map) {
        String str2 = (String) map.get(str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        m2.e("MicroMsg.MallManager", "getWapPayKey key: " + str + " value is empty", null);
        return "";
    }
}
