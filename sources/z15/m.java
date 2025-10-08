package z15;

import com.tencent.mm.modelimage.e0;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.gallery.w1;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f441110a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f441111b = new HashMap();

    public final String a(i8 msg, e0 img, boolean z16) {
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(img, "img");
        HashMap map = this.f441110a;
        String strX = (String) map.get(msg);
        if (strX == null) {
            strX = w1.x(msg, img, z16);
            if (strX == null || strX.length() == 0) {
                return null;
            }
            map.put(msg, strX);
        }
        return strX;
    }
}
