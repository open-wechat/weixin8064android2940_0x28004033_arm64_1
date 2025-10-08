package zn;

import android.text.TextUtils;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.app.z;

/* loaded from: classes8.dex */
public abstract class d {
    public static String a() {
        String str = z.f51272c;
        return TextUtils.isEmpty(str) ? "" : str.contains(":") ? str.substring(str.lastIndexOf(":") + 1) : FlattProperty.PROC_MM;
    }
}
