package yn;

import com.tencent.mm.pointers.PBool;
import com.tencent.mm.pointers.PInt;

/* loaded from: classes13.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static Boolean f437904a;

    public static boolean a(String str, String str2, PInt pInt, PBool pBool) {
        if (str == null) {
            pBool.value = false;
            return false;
        }
        if (str2 == null) {
            pBool.value = true;
            return false;
        }
        if (!str.equals(str2)) {
            pBool.value = false;
            return false;
        }
        pInt.value++;
        pBool.value = true;
        return true;
    }
}
