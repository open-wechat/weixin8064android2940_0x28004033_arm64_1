package yf;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public enum c {
    /* JADX INFO: Fake field, exist only in values array */
    DIMENSION_LEVEL_144(0, "144p"),
    /* JADX INFO: Fake field, exist only in values array */
    DIMENSION_LEVEL_224(1, "224p"),
    DIMENSION_LEVEL_360(2, "360p"),
    DIMENSION_LEVEL_480(3, "480p"),
    DIMENSION_LEVEL_540(4, "540p"),
    DIMENSION_LEVEL_720(5, "720p"),
    DIMENSION_LEVEL_1080(6, "1080p"),
    DIMENSION_LEVEL_1440(7, "1440p"),
    /* JADX INFO: Fake field, exist only in values array */
    DIMENSION_LEVEL_2160(8, "2160p");


    /* renamed from: n, reason: collision with root package name */
    public static final Map f435276n = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final int f435278d;

    static {
        for (c cVar : values()) {
            ((HashMap) f435276n).put(Integer.valueOf(cVar.f435278d), cVar);
        }
    }

    c(int i16, String str) {
        this.f435278d = i16;
    }

    public static c a(int i16) {
        return (c) ((HashMap) f435276n).get(Integer.valueOf(i16));
    }
}
