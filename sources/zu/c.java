package zu;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.storage.i8;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class c {

    /* renamed from: a */
    public static final c f447437a = new c();

    /* renamed from: b */
    public static final HashMap f447438b = new HashMap();

    public final Map a(b type, i8 msgInfo) {
        Map mapC;
        o.g(type, "type");
        o.g(msgInfo, "msgInfo");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(type);
        sb6.append('_');
        sb6.append(msgInfo.getMsgId());
        sb6.append('_');
        sb6.append(msgInfo.P0());
        String string = sb6.toString();
        HashMap map = f447438b;
        if (map.get(string) != null) {
            return (Map) map.get(string);
        }
        int iOrdinal = type.ordinal();
        if (iOrdinal == 0) {
            mapC = da.c(msgInfo.j(), "msg", null);
        } else if (iOrdinal == 1) {
            mapC = da.c(msgInfo.G, "msgsource", null);
        } else {
            if (iOrdinal != 2) {
                throw new oh5.j();
            }
            mapC = da.c(msgInfo.j(), "avatar_url", null);
        }
        map.put(string, mapC);
        return mapC;
    }
}
