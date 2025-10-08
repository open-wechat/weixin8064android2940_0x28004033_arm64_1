package y72;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f432712a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f432713b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f432714c = new HashMap();

    public final void a(long j16) {
        StringBuilder sb6 = new StringBuilder("clearFluentList feedId: ");
        sb6.append(j16);
        sb6.append(" exitParamsSize: ");
        HashMap map = f432714c;
        sb6.append(map);
        sb6.append(" directorSize: ");
        HashMap map2 = f432713b;
        sb6.append(map2);
        m2.j("FinderFluentReplaySwitchManager", sb6.toString(), null);
        map2.remove(Long.valueOf(j16));
        map.remove(Long.valueOf(j16));
    }

    public final r b(long j16) {
        return (r) f432713b.get(Long.valueOf(j16));
    }
}
