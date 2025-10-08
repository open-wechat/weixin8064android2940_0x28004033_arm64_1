package y7;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f432687a;

    static {
        HashMap map = new HashMap(6);
        f432687a = map;
        map.put("image/jpeg", v7.c.JPG);
        map.put("image/gif", v7.c.GIF);
        map.put("image/png", v7.c.PNG);
        v7.c cVar = v7.c.BMP;
        map.put("image/x-ms-bmp", cVar);
        map.put("image/bmp", cVar);
        map.put("image/webp", v7.c.WEBP);
        map.put("image/avif", v7.c.AVIF);
    }
}
